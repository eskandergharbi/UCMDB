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
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeShelf;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeShelf;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class ShelfServerCsvHandler extends ServerCsvHandler{
	
	private InvNodeShelf invNodeShelf;
	public ShelfServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				
				String nodeType = valueTab[0];
				String objectId = valueTab[1];
				String cabinetIndex = valueTab[2];
				String shelfIndex = valueTab[3];
				String shelfDescription = valueTab[4];
				String shelfType = valueTab[5];
				String ruIndex = valueTab[6];
				String shelfManufacturer = valueTab[7];
				String shelfManufacturingDate = valueTab[8];
				String shelfPartNumber = valueTab[9];
				String shelfSn = valueTab[10];
				String shelfIssueNumber = valueTab[11];
				String typeCategory = valueTab[12];
				String siteId = valueTab[13];
				String siteName = valueTab[14];
				
				
				
				List<String> eb = new ArrayList<>();
				StringBuffer message = new StringBuffer();
				boolean result = true;
			
				try {
			
					if (nodeType == null) {
						result = false;
						message.append(UcmdbI18nManager.getText("ucmdb.exception.shelf.noNodeType"));
					}

					// check if telecom node exist
					if(objectId == null)
					{
						result = false;
						message.append(UcmdbI18nManager.getText("ucmdb.exception.shelf.noNode"));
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
					
					// check cabinet
					if(telNode != null)
					{
						NodeCabinet cabinetBean = UcmdbServiceProvider.getInstance()
								.getNodeCabinetService().findByCabinetIndexAndNodeId(telNode.getId(), Integer.parseInt(cabinetIndex));
						if(cabinetBean == null)
						{
							result = false;
							message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.cabinet.notFound", cabinetIndex, objectId));
						}
					}
					
					String shelfTypeCode = shelfType == null ? NodeShelf.SUB_RACK : shelfType;
					
					ShelfType shelfTypeBean = UcmdbServiceProvider.getInstance()
							.getShelfTypeService()
							.findAnyMatching(QShelfType.shelfType.shelfTypeCode.eq(shelfTypeCode)).stream().findAny().orElse(null);
							
					if(shelfTypeBean == null)
					{
						result = false;
						message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.shelfType.notFound",shelfType));
					}
					 
					
					
						Collections.addAll(eb, nodeType,objectId,cabinetIndex,shelfIndex,shelfDescription,shelfType,
								ruIndex,shelfManufacturer,shelfManufacturingDate,shelfPartNumber,
								shelfSn,shelfIssueNumber,typeCategory,siteId,siteName
								);
						lineList.add(eb);
				} catch (Exception e) {
					addError("ucmdb.exception.shelf.importerror", Category.UNKNOWN_CATEGORY, _lineNumber,
							e.getMessage());
				}
			} catch (Exception e) {
				addError("ucmdb.exception.shelf.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                					QNodeCabinet.nodeCabinet.nodeId.eq(invNetworkElement.getId())
	                					.and(QNodeCabinet.nodeCabinet.versionId.eq(versionId))
	                	)
            			.stream()
	                	.findFirst()
	                	.orElse(null);
	                	NodeShelf nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
	                	.findAnyMatching(
	                			QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId())
	                			.and(QNodeShelf.nodeShelf.versionId.eq(versionId))
	                	)
	                	.stream()
	                	.findFirst()
	                	.orElse(null);
	                	
	                	invNodeShelf = new InvNodeShelf();
	                	if(nodeShelf == null){
	                		invNodeShelf.setNodeType(link.get(0));
	                		invNodeShelf.setObjectId(link.get(1));
	                		invNodeShelf.setCabinetIndex((link.get(2) != null && !link.get(2).isEmpty()) ? Integer.parseInt(link.get(2)) : 0);
	                		invNodeShelf.setShelfIndex((link.get(3) != null && !link.get(3).isEmpty()) ? Integer.parseInt(link.get(3)) : 0);
	                		invNodeShelf.setDescription(link.get(4));
	                		invNodeShelf.setShelfTypeCode(link.get(5));
	                		invNodeShelf.setStartRu((link.get(6) != null && !link.get(6).isEmpty()) ? Integer.parseInt(link.get(6)) : 0);
	                		invNodeShelf.setManufacturer(link.get(7));
	                		invNodeShelf.setManufacturerDate(link.get(8));
	                		invNodeShelf.setPartNumber(link.get(9));
	                		invNodeShelf.setSerialNumber(link.get(10));
	                		invNodeShelf.setIssueNumber((link.get(11) != null && !link.get(11).isEmpty()) ? Long.parseLong(link.get(11)) : 0);
	                        invNodeShelf.setTypeCategory(link.get(12));
	                        invNodeShelf.setSiteObjectId(link.get(13));
	                        
	                        Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(13), versionId);
	                        if(site != null) {
	                        	invNodeShelf.setSiteObjectId(site.getObjectId());
	                        }
	                        invNodeShelf.setVersionId(versionId);
	                        UcmdbServiceProvider.getInstance().getNodeShelfService()
							.createNodeShelf(invNetworkElement.getId(), nodeType, (link.get(2) != null && !link.get(2).isEmpty()) ? Integer.parseInt(link.get(2)) : 0, (link.get(3) != null && !link.get(3).isEmpty()) ? Integer.parseInt(link.get(3)) : 0, 
									link.get(5),(link.get(6) != null && !link.get(6).isEmpty()) ? Integer.parseInt(link.get(6)) : 0, versionId);
							
	                    }else {
	                    	
	                    	invNodeShelf = UcmdbServiceProvider
	    								.getInstance()
	    								.getInvNodeShelfService()
	    								.findAnyMatching(
	    										QInvNodeShelf.invNodeShelf.nodeId.eq(invNetworkElement.getId())
	    										.and(QInvNodeShelf.invNodeShelf.objectId.eq(invNetworkElement.getObjectId()))
	    										.and(QInvNodeShelf.invNodeShelf.versionId.eq(versionId))
	    								)
	    								.stream()
	    								.findFirst()
	    								.orElse(null);
	                    	invNodeShelf.setNodeType(link.get(0));
	                		invNodeShelf.setObjectId(link.get(1));
	                		invNodeShelf.setCabinetIndex((link.get(2) != null && !link.get(2).isEmpty()) ? Integer.parseInt(link.get(2)) : 0);
	                		invNodeShelf.setShelfIndex((link.get(3) != null && !link.get(3).isEmpty()) ? Integer.parseInt(link.get(3)) : 0);
	                		invNodeShelf.setDescription(link.get(4));
	                		invNodeShelf.setShelfTypeCode(link.get(5));
	                		invNodeShelf.setStartRu((link.get(6) != null && !link.get(6).isEmpty()) ? Integer.parseInt(link.get(6)) : 0);
	                		invNodeShelf.setManufacturer(link.get(7));
	                		invNodeShelf.setManufacturerDate(link.get(8));
	                		invNodeShelf.setPartNumber(link.get(9));
	                		invNodeShelf.setSerialNumber(link.get(10));
	                		invNodeShelf.setIssueNumber((link.get(11) != null && !link.get(11).isEmpty()) ? Long.parseLong(link.get(11)) : 0);
	                        invNodeShelf.setTypeCategory(link.get(12));
	                        invNodeShelf.setSiteObjectId(link.get(13));
	                        
	                        Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(link.get(13), versionId);
	                        if(site != null) {
	                        	invNodeShelf.setSiteObjectId(site.getObjectId());
	                        }
	                        invNodeShelf.setVersionId(versionId);
	                        NodeShelf shelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
							.createNodeShelf(invNetworkElement.getId(), nodeType, (link.get(2) != null && !link.get(2).isEmpty()) ? Integer.parseInt(link.get(2)) : 0, (link.get(3) != null && !link.get(3).isEmpty()) ? Integer.parseInt(link.get(3)) : 0, 
									link.get(5),(link.get(6) != null && !link.get(6).isEmpty()) ? Integer.parseInt(link.get(6)) : 0, versionId);
							CabinetType cabinetType = UcmdbServiceProvider.getInstance().getCabinetTypeService()
									.findAnyMatching(
											QCabinetType.cabinetType.id.eq(nodeCabinet.getCabinetType())
							)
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
							ArrayList<Integer> RUsReserved_ = new ArrayList<Integer>();
	                        UcmdbServiceProvider.getInstance().getNodeShelfService().saveNodeShelf(invNetworkElement, nodeShelf, nodeCabinet, equipmentModelCabinetType, RUsReserved_);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.shelf.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
