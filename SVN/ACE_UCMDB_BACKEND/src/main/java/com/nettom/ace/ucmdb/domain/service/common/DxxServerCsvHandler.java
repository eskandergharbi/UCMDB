package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.DxxType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QDxx;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvDxx;
import com.nettom.ace.ucmdb.domain.service.DxxService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.DxxTypeService;

public class DxxServerCsvHandler extends ServerCsvHandler{
	private static final Log log = LogFactory.getLog(DxxServerCsvHandler.class);

	SiteService siteService;
	DxxService dxxService;
	DxxTypeService dxxTypeService;
	
	public DxxServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, DxxService dxxService, DxxTypeService dxxTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.dxxService = dxxService;
		this.dxxTypeService = dxxTypeService;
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
				String siteid = valueTab[2];
				String type = valueTab[3];
				
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				if(dxxService.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.dxx.site.not.found", siteid, id));
						addError("ucmdb.exception.dxx.site.not.found", Category.MISSING_SITE, _lineNumber, siteid, id);
					}
					else
					{
						try
						{
							testDxx(id, name, aSite, versionId);
						}
						catch(UcmdbException e)
						{
						
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.dxx.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				
				if(!result && isOk)
					addError("ucmdb.error.handler.dxx.exist", Category.NE_AlREADY_EXIST, id, name);
					
				if (result)
				{
					List<String> dxx = new ArrayList<String>();
					dxx.add(0, id);
					dxx.add(1, name);
					dxx.add(2, siteid);
					dxx.add(3, type);
					lineList.add(dxx);
				}
			}
			catch(Exception e)
			{
				log.error(e);
			}
		}
	}
	
	@Override
	public void endDocument() {
		if(lineList.size() != 0)
		{
			for (int i = 0; i < lineList.size(); i++)
			{
				try
				{
					List<String> link = lineList.get(i);
					if(link != null)
					{
						Dxx dxx = dxxService.findByObjectIdAndVersionId(link.get(0), versionId);
						if(dxx == null){
							try
                            {
								
//								String generatedId = "";
//								String objectName="";
									
								InvDxx invDxx = new InvDxx();
								invDxx.setObjectId(link.get(0));
								invDxx.setName(link.get(1));
								
								Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								DxxType type = dxxTypeService.findByName(link.get(3));
								
								if (site != null) {
									invDxx.setSiteId(site.getID_NPT());
									invDxx.setSiteObjectId(site.getObjectId());
									invDxx.setSiteName(site.getName());
								}
								
								invDxx.setType(type);
								invDxx.setNetStatus(getDefaultManual(PointElementType.DXX));
								dxxService.saveDxx(invDxx, versionId, true);
//								Dxx addedObject = addService.createDxx(link.get(0), link.get(1), link.get(2), link.get(3), versionId);
								
//								if(addedObject!=null){
//									generatedId= addedObject.getID_NPT();
//									objectName =addedObject.getName();
//								}
//
//								ErrorHandler.getInstance().addImportAddedInfo(I18nManager.getTextParam("error.handler.dxx.successfullyAdded", link.get(1)), NeTypes.DXX, generatedId,Category.SUCCESSFULLY_ADDED,objectName);
                            }
							catch(UcmdbException e)
                            {
								addError("ucmdb.exception.dxx.importerror", e.getCat(), e.getMessage());
            				}						
                        }
						else
						{
							if(dxx != null)
							{
								Site site = null;
								DxxType type = null;
								
								if(link.get(2).equals(""))
								{
									if(dxx.getSite() != null)
										site = siteService.findByIdAndVersionId(dxx.getSite(), versionId);
								}
								else
								{
									site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);									
								}
																
								if(link.get(3).equals(""))
								{
									if(dxx.getType() != null)
									{
										type = dxxTypeService.findById(dxx.getType());
									}
								} else type = dxxTypeService.findByName(link.get(3));
								
								try
                                {
									InvDxx invDxx = new InvDxx();
									invDxx.setId(dxx.getID_NPT());
									invDxx.setObjectId(link.get(0));
									invDxx.setName((link.get(1).equals("")) ? dxx.getName() : link.get(1));
									
									if (site != null) {
										invDxx.setSiteId(site.getID_NPT());
										invDxx.setSiteObjectId(site.getObjectId());
										invDxx.setSiteName(site.getName());
									}
									
									invDxx.setType(type);
									invDxx.setNetStatus(getDefaultManual(PointElementType.DXX));
									dxxService.saveDxx(invDxx, versionId, true);
									result.addNode(invDxx);
                                }
                                catch(UcmdbException e)
                                {
                                	addError("ucmdb.exception.dxx.importerror", e.getCat(), e.getMessage());
                				}
							}
						}
						
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.dxx.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
			
			try
			{
				trafficManager.processAfterDimension(result, versionId);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.unexpectedError.redimension", Category.UNEXPECTED_ERROR_INREDIMENSION);
			}
			
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
	

	public void testDxx(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.dxx.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(dxxService.countAnyMatching(QDxx.dxx.versionId.eq(versionId).and(QDxx.dxx.name.eq(name).or(QDxx.dxx.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.dxx.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.DXX);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.DXX);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.dxx.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.dxx.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
	}
	
	
}
