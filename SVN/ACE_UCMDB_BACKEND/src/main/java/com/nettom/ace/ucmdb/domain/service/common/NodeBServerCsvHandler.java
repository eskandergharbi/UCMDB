package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.service.NodeBService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.NodeBTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class NodeBServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private NodeBTypeService nodeBTypeService;
	private NodeBService nodeBService;
	InvNodeB invNodeB = null;
	
	public NodeBServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,NodeBTypeService nodeBTypeService, NodeBService nodeBService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.nodeBTypeService = nodeBTypeService;
		this.nodeBService = nodeBService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String objectId = valueTab[0];
				String name = valueTab[1];
				String siteId = valueTab[2];
				String type = valueTab[3];
				String maxnbofcells = valueTab[4];
				String maxnbearlangs = valueTab[5];
				String maxnbofpsusers = valueTab[6];
				String maxnbofcsusers = valueTab[7];
				String maxCsDLTrput = valueTab[8];
				String maxCsULTrput = valueTab[9];
				String maxPsDLTrput = valueTab[10];
				String maxPsULTrput = valueTab[11];
				String maxDLTrput = valueTab[12];
				String availablechannelelementsDownlink = valueTab[13];
				String availablechannelelementsUplink = valueTab[14];
				String availableCesPerCellinDownLink = valueTab[15];
				String availableCesPerCellinUpLink = valueTab[16];
				String maxTransmitPowerPerCell = valueTab[17];
				String maxRtwpPerCell = valueTab[18];
				String maxTransmitPower = valueTab[19];
				String operator = valueTab[20];
				//String parentRnc = valueTab[21];
				
				
				
				boolean result = true;
				boolean isOk = true;
				try
				{
					StringBuffer message = new StringBuffer();
					
					if(objectId == null || name == null)
					{
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING, _lineNumber);
						return;
					}
					
					Site aSite = siteService.findByObjectIdAndVersionId(siteId,versionId);
					NodeB nodeB = nodeBService.findByObjectIdAndVersionId(objectId, versionId);
					
					if(nodeB == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.nodeb.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, objectId + " , " + name);
							return;
						}
						
						if(nodeB == null)
						{
							try
							{
								UcmdbServiceProvider.getInstance().getNodeBService().testNodeB(objectId, name, aSite, versionId);
							}
							catch(UcmdbException e)
							{
								isOk = false;
								message.append(e.getMessage());
								//ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SGSN, e.getCat());
								
							}
						}
						result = isOk && test(objectId, name, message);
					}
					
					
					
					
					if(!result && isOk) 
						addError("ucmdb.error.handler.nodeb.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId, name);
				
					if(result)
					{
						List<String> eb = new ArrayList<>();
						eb.add(0, objectId);
						eb.add(1, name);
						eb.add(2, siteId);
						eb.add(3, type);
						eb.add(4, maxnbofcells);
						eb.add(5, maxnbearlangs);
						eb.add(6, maxnbofpsusers);
						eb.add(7, maxnbofcsusers);
						eb.add(8, maxCsDLTrput);
						eb.add(9, maxCsULTrput);
						eb.add(10, maxPsDLTrput);
						eb.add(11, maxPsULTrput);
						eb.add(12, maxDLTrput);
						eb.add(13, availablechannelelementsDownlink);
						eb.add(14, availablechannelelementsUplink);
						eb.add(15, availableCesPerCellinDownLink);
						eb.add(16, availableCesPerCellinUpLink);
						eb.add(17, maxTransmitPowerPerCell);
						eb.add(18, maxRtwpPerCell);
						eb.add(19, maxTransmitPower);
						eb.add(20, operator);
						//eb.add(21, parentRnc);
						
						
						lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.nodeb.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.nodeb.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	NodeB nodeB = UcmdbServiceProvider.getInstance().getNodeBService().findByObjectIdAndVersionId(link.get(0), versionId);
	                	invNodeB = new InvNodeB();
	                	if(nodeB == null){
	                        try {
	                        	
	                        	invNodeB.setObjectId(link.get(0));
	                        	invNodeB.setName(link.get(1));
	                        	invNodeB.setNetStatus(getDefaultManual(PointElementType.NodeB));
	                        	invNodeB.setSiteObjectId(link.get(2));
	                        	invNodeB.setTypeName(link.get(3));
	                        	invNodeB.setMaxNbCells(safeParseLong(link.get(4), 0L));
	                        	invNodeB.setMaxNbErlangs(safeParseFloat(link.get(5), 0.0f));
	                        	invNodeB.setMaxNbPsUsersSupp(safeParseInt(link.get(6), 0));
	                        	invNodeB.setMaxNbCsUsersSupp(safeParseInt(link.get(7), 0));
	                        	invNodeB.setMaxCsdltrPut(safeParseFloat(link.get(8), 0.0f));
	                        	invNodeB.setMaxCsultrPut(safeParseFloat(link.get(9), 0.0f));
	                        	invNodeB.setMaxPsultrPut(safeParseFloat(link.get(10), 0.0f));
	                        	invNodeB.setMaxDltrPut(safeParseFloat(link.get(11), 0.0f));
	                        	invNodeB.setMaxUltrPut(safeParseFloat(link.get(12), 0.0f));
	                        	invNodeB.setMaxAvailableChannelDownlink(safeParseInt(link.get(13), 0));
	                        	invNodeB.setMaxAvailableChannelUplink(safeParseInt(link.get(14), 0));
	                        	invNodeB.setAvailableCesPerCellIndl(safeParseInt(link.get(15), 0));
	                        	invNodeB.setAvailableCesPerCellInul(safeParseInt(link.get(16), 0));
	                        	invNodeB.setMaxTrPowerPerCell(safeParseFloat(link.get(17), 0.0f));
	                        	invNodeB.setMaxRtwpPerCell(safeParseFloat(link.get(18), 0.0f));
	                        	invNodeB.setMaxTrPower(safeParseFloat(link.get(19), 0.0f));
	                        	invNodeB.setOperatorName(link.get(20));
	                            NodeBType nodeBType = nodeBTypeService.findNodeBTypeByName(link.get(3));
	                            invNodeB.setTypeId(nodeBType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
	                            invNodeB.setSiteId(site.getId());
	                            Operator operator = UcmdbServiceProvider.getInstance().getOperatorService().findByName(link.get(20));
	                            invNodeB.setOperatorId(operator.getId());
	                            invNodeB.setVersionId(versionId);
	                            UcmdbServiceProvider.getInstance().getNodeBService().saveNodeB(invNodeB, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.nodeb.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	
	                    	invNodeB = UcmdbServiceProvider.getInstance().getInvNodeBService().findByObjectIdAndVersionId(link.get(0), versionId);
	                    	invNodeB.setObjectId(link.get(0));
                        	invNodeB.setName(link.get(1));
                        	invNodeB.setNetStatus(getDefaultManual(PointElementType.NodeB));
                        	invNodeB.setSiteObjectId(link.get(2));
                        	invNodeB.setTypeName(link.get(3));
                        	invNodeB.setMaxNbCells(safeParseLong(link.get(4), 0L));
                        	invNodeB.setMaxNbErlangs(safeParseFloat(link.get(5), 0.0f));
                        	invNodeB.setMaxNbPsUsersSupp(safeParseInt(link.get(6), 0));
                        	invNodeB.setMaxNbCsUsersSupp(safeParseInt(link.get(7), 0));
                        	invNodeB.setMaxCsdltrPut(safeParseFloat(link.get(8), 0.0f));
                        	invNodeB.setMaxCsultrPut(safeParseFloat(link.get(9), 0.0f));
                        	invNodeB.setMaxPsultrPut(safeParseFloat(link.get(10), 0.0f));
                        	invNodeB.setMaxDltrPut(safeParseFloat(link.get(11), 0.0f));
                        	invNodeB.setMaxUltrPut(safeParseFloat(link.get(12), 0.0f));
                        	invNodeB.setMaxAvailableChannelDownlink(safeParseInt(link.get(13), 0));
                        	invNodeB.setMaxAvailableChannelUplink(safeParseInt(link.get(14), 0));
                        	invNodeB.setAvailableCesPerCellIndl(safeParseInt(link.get(15), 0));
                        	invNodeB.setAvailableCesPerCellInul(safeParseInt(link.get(16), 0));
                        	invNodeB.setMaxTrPowerPerCell(safeParseFloat(link.get(17), 0.0f));
                        	invNodeB.setMaxRtwpPerCell(safeParseFloat(link.get(18), 0.0f));
                        	invNodeB.setMaxTrPower(safeParseFloat(link.get(19), 0.0f));
                        	invNodeB.setOperatorName(link.get(20));
                            NodeBType nodeBType = nodeBTypeService.findNodeBTypeByName(link.get(3));
                            invNodeB.setTypeId(nodeBType.getId());
                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
                            invNodeB.setSiteId(site.getId());
                            Operator operator = UcmdbServiceProvider.getInstance().getOperatorService().findByName(link.get(20));
                            invNodeB.setOperatorId(operator.getId());
	                    	 UcmdbServiceProvider.getInstance().getNodeBService().saveNodeB(invNodeB, versionId, true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.nodeb.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	
	private Long safeParseLong(String value, Long defaultValue) {
	    try {
	        return (value == null || value.trim().isEmpty()) ? defaultValue : Long.parseLong(value.trim());
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}

	private Integer safeParseInt(String value, Integer defaultValue) {
	    try {
	        return (value == null || value.trim().isEmpty()) ? defaultValue : Integer.parseInt(value.trim());
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}

	private Float safeParseFloat(String value, Float defaultValue) {
	    try {
	        return (value == null || value.trim().isEmpty()) ? defaultValue : Float.parseFloat(value.trim());
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}


}
