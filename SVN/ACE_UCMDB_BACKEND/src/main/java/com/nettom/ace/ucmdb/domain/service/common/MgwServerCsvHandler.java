package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.network.Mgw;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.domain.service.MgwService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.MgwTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MgwServerCsvHandler extends ServerCsvHandler{

	private SiteService siteService;
	private MgwTypeService mgwTypeService;
	private MgwService mgwService;
	InvMgw invMgw = null;
	
	public MgwServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,MgwTypeService mgwTypeService, MgwService mgwService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.mgwTypeService = mgwTypeService;
		this.mgwService = mgwService;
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
				String softwareVersion = valueTab[4];
				String bhca = valueTab[5];
				String simultaneousCallsPer = valueTab[6];
				String maxErlangs = valueTab[7];
				
				
				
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
					Mgw mgwBean = mgwService.findByObjectIdAndVersionId(objectId, versionId);
					
					if(mgwBean == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.mgw.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, objectId + " , " + name);
							return;
						}
						result = isOk && test(objectId, name, message);
					}
					
					
					
					
					if(!result && isOk) 
						addError("ucmdb.error.handler.mgw.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId, name);
				
					if(result)
					{
					    List<String> eb = new ArrayList<>();
					    eb.add(0, objectId);
					    eb.add(1, name);
					    eb.add(2, siteId);              
					    eb.add(3, type);               
					    eb.add(4, softwareVersion);   
					    eb.add(5, bhca);                
					    eb.add(6, simultaneousCallsPer); 
					    eb.add(7, maxErlangs);          
					    
					    lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.mgw.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.mgw.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	Mgw mgwBean = UcmdbServiceProvider.getInstance().getMgwService().findByObjectIdAndVersionId(link.get(0), versionId);
	                	invMgw = UcmdbServiceProvider.getInstance().getInvMgwService().findByObjectIdAndVersionId(link.get(0), versionId);
		                if(invMgw == null) {
		                	invMgw = new InvMgw();
		                }
	                	if(mgwBean == null){
	                		try {
	                		    invMgw.setObjectId(link.get(0));            
	                		    invMgw.setName(link.get(1));                 
	                		    invMgw.setNetStatus(getDefaultManual(PointElementType.MGW));
	                		    invMgw.setSiteObjectId(link.get(2));          
	                		    invMgw.setTypeName(link.get(3));             
	                		    invMgw.setSoftwareVersion(link.get(4));       
	                		    invMgw.setMgwBhca(Integer.parseInt(link.get(5)));        
	                		    invMgw.setSimCallsMgw(Integer.parseInt(link.get(6)));    
	                		    invMgw.setMaxNbErlangs(Float.parseFloat(link.get(7)));   
	                		    

	                		    MgwType mgwType = mgwTypeService.findMgwTypeByName(link.get(3));
	                		    invMgw.setTypeId(mgwType.getId());
	                		    

	                		    Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId); 
	                		    invMgw.setSiteId(site.getId());

	                		    UcmdbServiceProvider.getInstance().getMgwService().saveMgw(invMgw, versionId, true);
	                		} catch(UcmdbException e) {
	                            addError("ucmdb.exception.sgw.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                        invMgw.setObjectId(link.get(0));                           
	                        invMgw.setName(link.get(1));                               
	                        invMgw.setNetStatus(getDefaultManual(PointElementType.MGW));
	                        invMgw.setSiteObjectId(link.get(2));                      
	                        invMgw.setTypeName(link.get(3));                          
	                        invMgw.setSoftwareVersion(link.get(4));                   
	                        invMgw.setMgwBhca(Integer.parseInt(link.get(5)));         
	                        invMgw.setSimCallsMgw(Integer.parseInt(link.get(6)));      
	                        invMgw.setMaxNbErlangs(Float.parseFloat(link.get(7)));    
	                        
	                        MgwType mgwType = mgwTypeService.findMgwTypeByName(link.get(3)); 
	                        invMgw.setTypeId(mgwType.getId());
	                        
	                        Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId); 
	                        invMgw.setSiteId(site.getId());

	                        UcmdbServiceProvider.getInstance().getMgwService().saveMgw(invMgw, versionId, true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.sgw.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

}
