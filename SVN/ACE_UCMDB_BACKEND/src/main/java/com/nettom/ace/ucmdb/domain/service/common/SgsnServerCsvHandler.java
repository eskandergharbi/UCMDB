package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.SgsnType;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSgsn;
import com.nettom.ace.ucmdb.domain.service.SgsnService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.SgsnTypeService;
import com.nettom.ace.ucmdb.utils.IPAddressValidation;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class SgsnServerCsvHandler extends ServerCsvHandler{
	
	private static final Log log = LogFactory.getLog(SgsnServerCsvHandler.class);


	private SiteService siteService;
	private SgsnTypeService sgsnTypeService;
	private SgsnService sgsnService;
	private Map<String/*object Id*/,Sgsn> sgsnByObjectId;
	private ArrayList<Map<String, Object>> lstMap = new ArrayList<Map<String, Object>>();
	private InvSgsn invSgsn = null;
	
	public SgsnServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,SgsnTypeService sgsnTypeService, SgsnService sgsnService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.sgsnTypeService = sgsnTypeService;
		this.sgsnService = sgsnService;
		
		this.sgsnByObjectId = new HashMap<String, Sgsn>();
		for(Sgsn bean:sgsnService.findSgsnByVersionId(versionId))
			sgsnByObjectId.put(bean.getObjectId(), bean);
		
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{
				String id = valueTab[0];
				String name = valueTab[1];
				String maxAttachedSubscribers = valueTab[2];
				String maxNb2gCells = valueTab[3];
				String maxNb2gPsSubscribers = valueTab[4];
				String maxNb2gThroughput = valueTab[5];
				String maxNb3gCells = valueTab[6];
				
				String maxNb3gPsSubscribers = valueTab[7];
				String maxNb3gThroughput = valueTab[8];
				String maxNbAssignedPdch = valueTab[9];
				String maxNbAssignedPdch4eachRA = valueTab[10];
				String maxNbBcchSdcch = valueTab[11];
				String maxNbBcchSdcch4eachRA = valueTab[12];
				
				
				String maxNbCells4each2GRA = valueTab[13];
				String maxNbCells4each3GRA = valueTab[14];
				String maxNbOfBscs = valueTab[15];
				String maxNbOfRncs = valueTab[16];
				String maxNbPsSubscribers4each2GRA = valueTab[17];
				//String maxNb3gPsSubscribersForEachRoutingArea = valueTab[18];
				//String maxNbTrxsForEachRoutingArea = valueTab[18];
				
				String maxNbTrxs = valueTab[18];
				String maxThroughput = valueTab[19];
				String maxTrputKbps4each2GRA = valueTab[20];
				//String maxNb3gThroughputForEachRoutingArea = valueTab[21];
				String maxPagingCapacity = valueTab[21];
				
				String siteId = valueTab[22];
				String type = valueTab[23];
				
				
				boolean result = true;
				boolean isOk = true;
				try
				{
					StringBuffer message = new StringBuffer();
					
					if(id == null || name == null)
					{
						addError("ucmdb.exception.node.fillNameAndId.notfilled", Category.MANDATORY_FIELD_MISSING, _lineNumber);
						return;
					}
					
					Site aSite = siteService.findByObjectIdAndVersionId(siteId,versionId);
					Sgsn sgsnBean = sgsnService.findByObjectIdAndVersionId(id, versionId);
					
					if(sgsnBean == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.sgsn.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, id + " , " + name);
							return;
						}
						if(sgsnByObjectId.get(id) == null)
						{
							try
							{
								UcmdbServiceProvider.getInstance().getSgsnService().testSGSN(id, name, aSite, versionId);
							}
							catch(UcmdbException e)
							{
								isOk = false;
								message.append(e.getMessage());
								//ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.SGSN, e.getCat());
								
							}
						}
						result = isOk && test(id, name, message);
					}
					
					
					
					
					if(!result && isOk) 
						addError("ucmdb.error.handler.sgsn.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
					if(result)
					{
						List<String> eb = new ArrayList<>();
						eb.add(0, id);
						eb.add(1, name);
						eb.add(2, maxAttachedSubscribers);
						eb.add(3, maxNb2gCells);
						eb.add(4, maxNb2gPsSubscribers);
						eb.add(5, maxNb2gThroughput);
						eb.add(6, maxNb3gCells);
						eb.add(7, maxNb3gPsSubscribers);
						eb.add(8, maxNb3gThroughput);
						eb.add(9, maxNbAssignedPdch);
						eb.add(10, maxNbAssignedPdch4eachRA);
						eb.add(11, maxNbBcchSdcch);
						eb.add(12, maxNbBcchSdcch4eachRA);
						
						
						eb.add(13, maxNbCells4each2GRA);
						eb.add(14, maxNbCells4each3GRA);
						eb.add(15, maxNbOfBscs);
						eb.add(16, maxNbOfRncs);
						eb.add(17, maxNbPsSubscribers4each2GRA);
						//eb.add(18, maxNb3gPsSubscribersForEachRoutingArea);
						//eb.add(18, maxNbTrxsForEachRoutingArea);
						eb.add(18, maxNbTrxs);
						eb.add(19, maxThroughput);
						eb.add(20, maxTrputKbps4each2GRA);
						//eb.add(21, maxNb3gThroughputForEachRoutingArea);
						eb.add(21, maxPagingCapacity);
						eb.add(22, siteId);
						eb.add(23, type);
						
						lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.sgsn.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.sgsn.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                    Sgsn sgsnBean = UcmdbServiceProvider.getInstance().getSgsnService().findByObjectIdAndVersionId(link.get(0), versionId);
	                    if(sgsnBean == null){
	                        try {
	                        	
	                            invSgsn = new InvSgsn();
	                            invSgsn.setObjectId(link.get(0));
	                            invSgsn.setName(link.get(1));
	                            invSgsn.setNetStatus(getDefaultManual(PointElementType.SGSN));
	                            
	                            invSgsn.setMaxAttachedSubscribers(Double.parseDouble(link.get(2)));
	                            invSgsn.setMaxNb2gCells(Double.parseDouble(link.get(3)));
	                            invSgsn.setMaxNb2gPsSubscribers(Double.parseDouble(link.get(4)));
	                            invSgsn.setMaxNb2gThroughput(Double.parseDouble(link.get(5)));
	                            invSgsn.setMaxNb3gCells(Double.parseDouble(link.get(6)));
	                            invSgsn.setMaxNb3gPsSubscribers(Double.parseDouble(link.get(7)));
	                            invSgsn.setMaxNb3gThroughput(Double.parseDouble(link.get(8)));
	                            invSgsn.setMaxNbAssignedPdch(Double.parseDouble(link.get(9)));
	                            invSgsn.setMaxNbAssignedPdch4eachRA(Double.parseDouble(link.get(10)));
	                            invSgsn.setMaxNbBcchSdcch(Double.parseDouble(link.get(11)));
	                            invSgsn.setMaxNbBcchSdcch4eachRA(Double.parseDouble(link.get(12)));
	                            invSgsn.setMaxNbCells4each2GRA(Double.parseDouble(link.get(13)));
	                            invSgsn.setMaxNbCells4each3GRA(Double.parseDouble(link.get(14)));
	                            invSgsn.setMaxNbOfBscs(Double.parseDouble(link.get(15)));
	                            invSgsn.setMaxNbOfRncs(Double.parseDouble(link.get(16)));
	                            invSgsn.setMaxNbPsSubscribers4each2GRA(Double.parseDouble(link.get(17)));
	                            invSgsn.setMaxNbTrxs(Double.parseDouble(link.get(18)));
	                            invSgsn.setMaxThroughput(Double.parseDouble(link.get(19)));
	                            invSgsn.setMaxTrputKbps4each2GRA(Double.parseDouble(link.get(20)));
	                            invSgsn.setMaxPagCapacity(Double.parseDouble(link.get(21)));
	                            invSgsn.setSiteObjectId(link.get(22));
	                            invSgsn.setTypeName(link.get(23));
	                            
	                            SgsnType sgsnType = sgsnTypeService.findByName(link.get(23));
	                            invSgsn.setTypeId(sgsnType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(22),versionId);
	                            invSgsn.setSiteId(site.getId());
	                            invSgsn.setVersionId(versionId);
	                            UcmdbServiceProvider.getInstance().getSgsnService().saveSgsn(invSgsn, versionId);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.sgsn.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	 try {
	                    		 UcmdbServiceProvider.getInstance().getSgsnService().saveSgsn(invSgsn, versionId);
							} catch (Exception e) {
								e.printStackTrace();
							}
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.sgsn.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private Boolean validateIp(String ipToValidate){
	    IPAddressValidation ipValidation = new IPAddressValidation();
	    try {
	        ipValidation.validateIpData(ipToValidate, "255.255.255.0", null, false);
	    } catch(Exception e) {
	        return false;
	    }
	    return true;
	}

	
}
