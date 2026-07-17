package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.MfsType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMfs;
import com.nettom.ace.ucmdb.domain.service.MfsService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.MfsTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MfsServerCsvHandler extends ServerCsvHandler{
	
	private SiteService siteService;
	private MfsTypeService mfsTypeService;
	private MfsService mfsService;
	InvMfs invMfs = null;
	
	public MfsServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,MfsTypeService mfsTypeService, MfsService mfsService) {
		super(attributes, versionId);
		this.siteService = siteService;
		
		this.mfsTypeService = mfsTypeService;
		this.mfsService = mfsService;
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
					Mfs mfsBean = mfsService.findByObjectIdAndVersionId(objectId, versionId);
					
					if(mfsBean == null) {
						if(aSite == null)
						{
							isOk = false;
							addError("ucmdb.exception.mfs.site.not.found", Category.MISSING_SITE, _lineNumber, siteId, objectId + " , " + name);
							return;
						}
						
						if(mfsBean == null)
						{
							try
							{
								UcmdbServiceProvider.getInstance().getMfsService().testMfs(objectId, name, aSite, versionId);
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
						addError("ucmdb.error.handler.mfs.exist", Category.NE_AlREADY_EXIST, _lineNumber, objectId, name);
				
					if(result)
					{
						List<String> eb = new ArrayList<>();
						eb.add(0, objectId);
						eb.add(1, name);
						eb.add(2, siteId);
						eb.add(3, type);
			
						lineList.add(eb);
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.mfs.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
				}
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.mfs.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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
	                	Mfs mfsBean = UcmdbServiceProvider.getInstance().getMfsService().findByObjectIdAndVersionId(link.get(0), versionId);
	                    if(mfsBean == null){
	                        try {
	                        	
	                        	invMfs = new InvMfs();
	                        	invMfs.setObjectId(link.get(0));
	                        	invMfs.setName(link.get(1));
	                        	invMfs.setNetStatus(getDefaultManual(PointElementType.MFS));
	                        	invMfs.setSiteObjectId(link.get(2));
	                        	invMfs.setTypeName(link.get(3));
	                           
	                            MfsType mfsType = mfsTypeService.findMfsTypeByName(link.get(3));
	                            invMfs.setTypeId(mfsType.getId());
	                            Site site = siteService.findByObjectIdAndVersionId(link.get(2),versionId);
	                            invMfs.setSiteId(site.getId());
	                            UcmdbServiceProvider.getInstance().getMfsService().saveMfs(invMfs, versionId, true);
	                        } catch(UcmdbException e) {
	                            addError("ucmdb.exception.mfs.importerror", e.getCat(), e.getMessage());
	                        }
	                    }else {
							invMfs.setObjectId(link.get(0));
							invMfs.setName(link.get(1));
							invMfs.setSiteObjectId(link.get(2));
                        	invMfs.setTypeName(link.get(3));
							UcmdbServiceProvider.getInstance().getMfsService().saveMfs(invMfs, versionId, true);
	                    }
	                }
	            } catch(Exception e) {
	                addError("ucmdb.exception.mfs.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	            }
	        }
	    }
		
		if (!getErrorList().isEmpty() && getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}


}
