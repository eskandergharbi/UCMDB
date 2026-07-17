package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class CabinetServerCsvHandler extends ServerCsvHandler{
	
	InvNodeCabinet invNodeCabinet;
	
	public CabinetServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				
				String nodeType = valueTab[0];
				String objectId = valueTab[1];
				String cabinetDescription = valueTab[2];
				String cabinetIndex = valueTab[3];
				String cabinetType = valueTab[4];
				String cabinetManufacturer = valueTab[5];
				String cabinetManufacturingDate = valueTab[6];
				String cabinetPartNumber = valueTab[7];
				String cabinetSn = valueTab[8];
				String cabinetIssueNumber = valueTab[9];
				String typeCategory = valueTab[10];
				String siteId = valueTab[11];
				String siteName = valueTab[12];
				
				
				
				List<String> eb = new ArrayList<>();
				StringBuffer message = new StringBuffer();
				boolean result = true;
			
				try {
			
					if (nodeType == null) {
						result = false;
						message.append(UcmdbI18nManager.getText("ucmdb.exception.cabinet.noNodeType"));
					}

					// check if telecom node exist
					if(objectId == null)
					{
						result = false;
						message.append(UcmdbI18nManager.getText("ucmdb.exception.cabinet.noNode"));
					}
					
					InvNetworkElement telNode = null;
					if(nodeType != null && objectId != null)
					{
						telNode = UcmdbServiceProvider.getInstance().
	                			getInvNetworkElementService().findByObjectIdAndNodeType(objectId,PossibleNodeType.valueOf(nodeType), versionId);
						if(telNode == null)
						{
							result = false;
							message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.nodeNotFound", objectId));
						}
					}
					
					if(telNode != null)
					{
						if(cabinetType == null)
						{
							// cabinet not found
							result = false;
							message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.cabinet.noCabinetType", cabinetDescription, telNode.getObjectId()));
						}
						else {
							CabinetType cabinetTypeBean = UcmdbServiceProvider.getInstance().getCabinetTypeService()
						
									.findAnyMatching(QCabinetType.cabinetType.cabinetTypeCode.eq(cabinetType))
									.stream()
									.findFirst()
									.orElse(null);
						
							if(cabinetTypeBean == null)
							{
								result = false;
								message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.cabinet.noCabinetType.notFound", cabinetType));
							}
						}
					}
					
						Collections.addAll(eb, nodeType,objectId,cabinetDescription,cabinetIndex,cabinetType,cabinetManufacturer,cabinetManufacturingDate,cabinetPartNumber,cabinetSn,cabinetIssueNumber,
								typeCategory,siteId,siteName
								);
						lineList.add(eb);
				} catch (Exception e) {
					addError("ucmdb.exception.trau.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.trau.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
			}
			
		}
	}
	
	@Override
	public void endDocument() {
	    if(lineList.size() != 0) {
	        for (int i = 0; i < lineList.size(); i++) {
	            try {
	                List<String> link = lineList.get(i);
	                if(link != null) {
	                	
	                	 PossibleNodeType nodeType = PossibleNodeType.valueOf(link.get(0));
	                	InvNetworkElement invNetworkElement = UcmdbServiceProvider.getInstance().
	                			getInvNetworkElementService()
	                			.findAnyMatching(
	                					QInvNetworkElement.invNetworkElement.objectId.eq(link.get(1))
	                					.and(QInvNetworkElement.invNetworkElement.nodeType.eq(nodeType))
	                					.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))
	                		)
	                		.stream()
	                		.findFirst()
	                		.orElse(null);
	                	NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
	                			.findAnyMatching(
	                					(QNodeCabinet.nodeCabinet.nodeId.eq(invNetworkElement.getId()))
	                					.and(QNodeCabinet.nodeCabinet.versionId.eq(versionId))
	                	)
	                	.stream()
	                	.findFirst()
	                	.orElse(null);
	                	invNodeCabinet = new InvNodeCabinet();
	                	if(nodeCabinet == null){
	                		invNodeCabinet.setNodeType(link.get(0));
	                		invNodeCabinet.setObjectId(link.get(1));
	                		invNodeCabinet.setDescription(link.get(2));
	                		invNodeCabinet.setCabinetIndex((link.get(3) != null && !link.get(3).isEmpty())
	                				? Integer.parseInt(link.get(3)) : 0);
	                		invNodeCabinet.setCabinetTypeCode(link.get(4));
	                		invNodeCabinet.setManufacturer(link.get(5));
	                        invNodeCabinet.setManufacturerDate(link.get(6));
	                        invNodeCabinet.setPartNumber(link.get(7));
	                        invNodeCabinet.setSerialNumber(link.get(8));
	                        invNodeCabinet.setIssueNumber((link.get(9) != null && !link.get(9).isEmpty())
	                				? Long.parseLong(link.get(9)) : 0);
	                        invNodeCabinet.setTypeCategory(link.get(10));
	                        invNodeCabinet.setSiteObjectId(link.get(11));
	                        invNodeCabinet.setSiteName(link.get(12));
	                        CabinetType cabinetType = UcmdbServiceProvider.getInstance().getCabinetTypeService()
	                        		.findAnyMatching(QCabinetType.cabinetType.cabinetTypeCode.eq(link.get(4)))
	                        		.stream()
	                        		.findFirst()
	                        		.orElse(null);
	                       
	                        Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(11), versionId);
	                        if(site != null) {
	                        	invNodeCabinet.setSiteObjectId(site.getObjectId());
	                        }
	                        invNodeCabinet.setVersionId(versionId);
	                        int cabinetIndex = ((link.get(3) != null && !link.get(3).isEmpty())
            				? Integer.parseInt(link.get(3)) : 0);
	                        
							UcmdbServiceProvider.getInstance().getNodeCabinetService().createNodeCabinet(invNetworkElement.getId(),nodeType,
									cabinetIndex,link.get(4),versionId);
							
	                    }else {
	                    	
	                    	invNodeCabinet = UcmdbServiceProvider
	    								.getInstance()
	    								.getInvNodeCabinetService().findByObjectIdAndVersionId(link.get(1), versionId);
							
	                    	invNodeCabinet.setNodeType(link.get(0));
	                		invNodeCabinet.setObjectId(link.get(1));
	                		invNodeCabinet.setDescription(link.get(2));
	                		invNodeCabinet.setCabinetIndex((link.get(3) != null && !link.get(3).isEmpty())
	                				? Integer.parseInt(link.get(3)) : 0);
	                		invNodeCabinet.setCabinetTypeCode(link.get(4));
	                		invNodeCabinet.setManufacturer(link.get(5));
	                        invNodeCabinet.setManufacturerDate(link.get(6));
	                        invNodeCabinet.setPartNumber(link.get(7));
	                        invNodeCabinet.setSerialNumber(link.get(8));
	                        invNodeCabinet.setIssueNumber((link.get(9) != null && !link.get(9).isEmpty())
	                				? Long.parseLong(link.get(9)) : 0);
	                        invNodeCabinet.setTypeCategory(link.get(10));
	                        invNodeCabinet.setSiteObjectId(link.get(11));
	                        invNodeCabinet.setSiteName(link.get(12));
	                        
	                        Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(11), versionId);
	                        if(site != null) {
	                        	invNodeCabinet.setSiteObjectId(site.getObjectId());
                           }
	                        invNodeCabinet.setVersionId(versionId);
	                        int cabinetIndex = ((link.get(3) != null && !link.get(3).isEmpty())
	                				? Integer.parseInt(link.get(3)) : 0);
	    							UcmdbServiceProvider.getInstance().getNodeCabinetService().createNodeCabinet(invNetworkElement.getId(),nodeType,
	    									cabinetIndex,link.get(4),versionId);
	    					
	    				    CabinetType cabinetType = UcmdbServiceProvider.getInstance().getCabinetTypeService().
	    				    		findAnyMatching(QCabinetType.cabinetType.cabinetTypeCode.eq(link.get(4)))
	    				    		.stream()
	    				    		.findFirst()
	    				    		.orElse(null);
							EquipmentModelCabinetType equipmentModelCabinetType = UcmdbServiceProvider.getInstance().getEquipmentModelCabinetTypeService()
									.findAnyMatching(
											QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeId.eq(cabinetType.getId())
											.and(QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeCode.eq(cabinetType.getCabinetTypeCode()))
							)
									.stream()
									.findFirst()
									.orElse(null);
	    					UcmdbServiceProvider.getInstance().getNodeCabinetService().saveNodeCabinet(invNetworkElement, cabinetIndex, equipmentModelCabinetType, nodeCabinet);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.cabinet.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
