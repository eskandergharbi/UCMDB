package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.GgsnType;
import com.nettom.ace.ucmdb.domain.model.network.Ggsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGgsn;
import com.nettom.ace.ucmdb.domain.service.GgsnService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.GgsnTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class GgsnServerCsvHandler extends ServerCsvHandler{

	private SiteService siteService;
	private GgsnTypeService ggsnTypeService;
	private GgsnService ggsnService;
	InvGgsn invGgsn = null;
	
	public GgsnServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,GgsnTypeService ggsnTypeService, GgsnService ggsnService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.ggsnTypeService = ggsnTypeService;
		this.ggsnService = ggsnService;
		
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
				String maxNbThroughput = valueTab[2];
				String siteId = valueTab[3];
				String type = valueTab[4];
				
				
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
					Ggsn ggsnBean = ggsnService.findByObjectIdAndVersionId(objectId, versionId);
					
					if(ggsnBean == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.ggsn.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, objectId + " , " + name);
							return;
						}else {
						
							try
							{
								UcmdbServiceProvider.getInstance().getGgsnService().testGGSN(objectId, name, aSite, versionId);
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
						addError("ucmdb.error.handler.ggsn.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId, name);
				
					if(result)
					{
						List<String> eb = new ArrayList<>();
						eb.add(0, objectId);
						eb.add(1, name);
						eb.add(2,maxNbThroughput);
						eb.add(3, siteId);
						eb.add(4, type);
						
						lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.ggsn.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.ggsn.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                    Ggsn ggsnBean = UcmdbServiceProvider.getInstance().getGgsnService().findByObjectIdAndVersionId(link.get(0), versionId);
	                    if(ggsnBean == null){
	                        try {
	                        	
	                            invGgsn = new InvGgsn();
	                            invGgsn.setObjectId(link.get(0));
	                            invGgsn.setName(link.get(1));
	                            invGgsn.setNetStatus(getDefaultManual(PointElementType.SGSN));
	                            invGgsn.setMaxNbThroughput(Integer.parseInt(link.get(2)));
	                            invGgsn.setSiteObjectId(link.get(3));
	                            invGgsn.setTypeName(link.get(4));
	                            
	                            GgsnType ggsnType = ggsnTypeService.findByName(link.get(4));
	                            invGgsn.setTypeId(ggsnType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(3),versionId);
	                            invGgsn.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getGgsnService().saveGgsn(invGgsn, versionId,true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.ggsn.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
	                    	 UcmdbServiceProvider.getInstance().getGgsnService().saveGgsn(invGgsn, versionId,true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.ggsn.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
