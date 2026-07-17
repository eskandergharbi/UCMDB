package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MssType;
import com.nettom.ace.ucmdb.domain.model.network.Mss;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMss;
import com.nettom.ace.ucmdb.domain.service.MssService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.MssTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MssServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private MssTypeService mssTypeService;
	private MssService mssService;
	
	
	public MssServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,MssTypeService mssTypeService, MssService mssService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.mssTypeService = mssTypeService;
		this.mssService = mssService;
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		
		if(valueTab != null)
		{
			try
			{

				String objectId = valueTab[0];
				String name     = valueTab[1];
				String siteId   = valueTab[2];
				String type     = valueTab[3];

				String maxErlangs               = valueTab[4];
				String maxSubscribers           = valueTab[5];
				String maxBscs                  = valueTab[6];
				String maxRncs                  = valueTab[7];
				String maxLinksInterfaceBoard   = valueTab[8];
				String maxLinksSignalingBoard   = valueTab[9];
				String maxPagingCap             = valueTab[10];
				String maxSignalingCards        = valueTab[11];
				String maxInterfaceCards        = valueTab[12];
				String maxE1PerBoard            = valueTab[13];
				String maxStmPerBoard           = valueTab[14];
				String maxSignalLinksPerBoard   = valueTab[15];
				String mssBhca                  = valueTab[16];

				String max2GErlangs                  = valueTab[17];
				String max2GCells                    = valueTab[18];
				String max2GSubscribers              = valueTab[19];
				String maxBcchSdcch                  = valueTab[20];
				String maxTrxs                       = valueTab[21];
				String max2GErlangs4EachLocArea      = valueTab[22];
				String max2GCells4EachLocArea        = valueTab[23];
				String max2GSubscribers4EachLocArea  = valueTab[24];
				String maxBcchSdcch4EachLocArea      = valueTab[25];
				String maxTrxs4EachLocArea           = valueTab[26];

				String max3GErlangs                  = valueTab[27];
				String max3GCells                    = valueTab[28];
				String max3GSubscribers              = valueTab[29];
				String max3GErlangs4EachLocArea      = valueTab[30];
				String max3GCells4EachLocArea        = valueTab[31];
				String max3GSubscribers4EachLocArea  = valueTab[32];
				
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
					Mss mssBean = mssService.findByObjectIdAndVersionId(objectId, versionId);
					
					if(mssBean == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.mss.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, objectId + " , " + name);
							return;
						}
						
						if(mssBean == null)
						{
							try
							{
								UcmdbServiceProvider.getInstance().getMssService().testMss(objectId, name, aSite, versionId);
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
						addError("ucmdb.error.handler.mss.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId, name);
				
					if(result)
					{
					
						List<String> eb = new ArrayList<>();

						eb.add(0, objectId);
						eb.add(1, name);
						eb.add(2, siteId);
						eb.add(3, type);
						eb.add(4, maxErlangs);
						eb.add(5, maxSubscribers);
						eb.add(6, maxBscs);
						eb.add(7, maxRncs);
						eb.add(8, maxLinksInterfaceBoard);
						eb.add(9, maxLinksSignalingBoard);
						eb.add(10, maxPagingCap);
						eb.add(11, maxSignalingCards);
						eb.add(12, maxInterfaceCards);
						eb.add(13, maxE1PerBoard);
						eb.add(14, maxStmPerBoard);
						eb.add(15, maxSignalLinksPerBoard);
						eb.add(16, mssBhca);
						eb.add(17, max2GErlangs);
						eb.add(18, max2GCells);
						eb.add(19, max2GSubscribers);
						eb.add(20, maxBcchSdcch);
						eb.add(21, maxTrxs);
						eb.add(22, max2GErlangs4EachLocArea);
						eb.add(23, max2GCells4EachLocArea);
						eb.add(24, max2GSubscribers4EachLocArea);
						eb.add(25, maxBcchSdcch4EachLocArea);
						eb.add(26, maxTrxs4EachLocArea);
						eb.add(27, max3GErlangs);
						eb.add(28, max3GCells);
						eb.add(29, max3GSubscribers);
						eb.add(30, max3GErlangs4EachLocArea);
						eb.add(31, max3GCells4EachLocArea);
						eb.add(32, max3GSubscribers4EachLocArea);

						lineList.add(eb);

					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.mss.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.mss.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
			}
		}
	}
	
	@Override
	public void endDocument() {
		InvMss invMss = null;
	    if(lineList.size() != 0) {
	        for (int i = 0; i < lineList.size(); i++) {
	            try {
	                List<String> link = lineList.get(i);
	                if(link != null) {
	                	Mss mssBean = UcmdbServiceProvider.getInstance().getMssService().findByObjectIdAndVersionId(link.get(0), versionId);
	                	invMss = new InvMss();
	                	
	                	if(mssBean == null){
	                        try {
	                        
	                        	invMss.setObjectId(link.get(0));                   
	                        	invMss.setName(link.get(1));                       
	                        	invMss.setNetStatus(getDefaultManual(PointElementType.MSS));

	                        	invMss.setMaxerLangs(parseFloatOrDefault(link.get(4), 0.0f));          
	                        	invMss.setMaxSubscribers(parseIntOrDefault(link.get(5), 0));           
	                        	invMss.setMaxBscs(parseIntOrDefault(link.get(6), 0));                  
	                        	invMss.setMaxRncs(parseIntOrDefault(link.get(7), 0));                  
	                        	invMss.setMaxLinksInterfaceBoard(parseIntOrDefault(link.get(8), 0));   
	                        	invMss.setMaxLinksSignalingBoard(parseIntOrDefault(link.get(9), 0));   
	                        	invMss.setMaxPagingCap(parseIntOrDefault(link.get(10), 0));            
	                        	invMss.setMaxSignalingCards(parseIntOrDefault(link.get(11), 0));       
	                        	invMss.setMaxInterfaceCards(parseIntOrDefault(link.get(12), 0));       
	                        	invMss.setMaxe1PerBoard(parseIntOrDefault(link.get(13), 0));          
	                        	invMss.setMaxsTmperBoard(parseIntOrDefault(link.get(14), 0));         
	                        	invMss.setMaxSignalLinksPerBoard(parseIntOrDefault(link.get(15), 0));  
	                        	invMss.setMssBhCa(parseIntOrDefault(link.get(16), 0));                 

	                        	// 2G
	                        	invMss.setMax2GErlangs(parseDoubleOrDefault(link.get(17), 0.0));       
	                        	invMss.setMax2GCells(parseIntOrDefault(link.get(18), 0));              
	                        	invMss.setMax2GSubscribers(parseIntOrDefault(link.get(19), 0));        
	                        	invMss.setMaxBcChSDcCh(parseIntOrDefault(link.get(20), 0));            
	                        	invMss.setMaxTrxs(parseIntOrDefault(link.get(21), 0));                 

	                        	invMss.setMax2GErlangs4EachLocarea(parseIntOrDefault(link.get(22), 0)); 
	                        	invMss.setMax2GCells4EachLocarea(parseIntOrDefault(link.get(23), 0));   
	                        	invMss.setMax2GSubscribers4EachLocarea(parseIntOrDefault(link.get(24), 0)); 
	                        	invMss.setMaxBcChsDcch4EachLocarea(parseIntOrDefault(link.get(25), 0)); 
	                        	invMss.setMaxTrxs4EachLocarea(parseIntOrDefault(link.get(26), 0));      

	                        	// 3G
	                        	invMss.setMax3GErlangs(parseDoubleOrDefault(link.get(27), 0.0));        
	                        	invMss.setMax3GCells(parseIntOrDefault(link.get(28), 0));               
	                        	invMss.setMax3GSubscribers(parseIntOrDefault(link.get(29), 0));         
	                        	invMss.setMax3GErlangs4EachLocarea(parseDoubleOrDefault(link.get(30), 0.0)); 
	                        	invMss.setMax3GCells4EachLocarea(parseIntOrDefault(link.get(31), 0));   
	                        	invMss.setMax3GSubscribers4EachLocarea(parseIntOrDefault(link.get(32), 0)); 

	                        	
	                        	MssType mssType = mssTypeService.findMssTypeByName(link.get(3));
	                            invMss.setTypeId(mssType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
	                            invMss.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getMssService().saveMss(invMss, versionId, true);
	                        	
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.mss.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
                        	invMss.setObjectId(link.get(0));
                        	invMss.setName(link.get(1));
	                    	 UcmdbServiceProvider.getInstance().getMssService().saveMss(invMss, versionId, true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.mss.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private int parseIntOrDefault(String value, int defaultValue) {
	    try {
	        return (value != null && !value.trim().isEmpty()) ? Integer.parseInt(value.trim()) : defaultValue;
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}

	private double parseDoubleOrDefault(String value, double defaultValue) {
	    try {
	        return (value != null && !value.trim().isEmpty()) ? Double.parseDouble(value.trim()) : defaultValue;
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}

	private float parseFloatOrDefault(String value, float defaultValue) {
	    try {
	        return (value != null && !value.trim().isEmpty()) ? Float.parseFloat(value.trim()) : defaultValue;
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}


}
