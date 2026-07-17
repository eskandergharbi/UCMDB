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
import com.nettom.ace.ucmdb.domain.model.catalog.SmartExtensionType;
import com.nettom.ace.ucmdb.domain.model.network.QSmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.SmartExtensionService;
import com.nettom.ace.ucmdb.domain.service.catalog.SmartExtensionTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class SmartExtensionServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(SmartExtensionServerCsvHandler.class);

	private SiteService siteService;
	private SmartExtensionService smartExtensionSerivce;
	private SmartExtensionTypeService smartExtensionTypeService;
	
	public SmartExtensionServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, SmartExtensionService smartExtensionService, 
				SmartExtensionTypeService smartExtensionTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.smartExtensionSerivce = smartExtensionService;
		this.smartExtensionTypeService = smartExtensionTypeService;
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
				
				StringBuffer message = new StringBuffer();
				
				Site aSite = siteService.findSiteByObjectId(siteid, versionId);
				
				boolean result = true;
				boolean isOk = true;
				
				if(smartExtensionSerivce.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.smartExtension.site.not.found", siteid, id));
						addError("ucmdb.exception.smartExtension.site.not.found", Category.MISSING_SITE, _lineNumber, siteid, id);
					}
					else
					{
						try
						{
							testSmartExtension(id, name, aSite, versionId);
						}
						catch(UcmdbException e)
						{
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.smartExtension.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				if(!result && isOk)
					addError("ucmdb.error.handler.smartExtension.alreadyExist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
				if (result != false)
				{
					List<String> smartExtension = new ArrayList<String>();
					smartExtension.add(0, id);
					smartExtension.add(1, name);
					smartExtension.add(2, siteid);
					smartExtension.add(3, type);
					lineList.add(smartExtension);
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
						if(smartExtensionSerivce.findByObjectIdAndVersionId(link.get(0), versionId) == null)
						{
							try
                            {
								InvSmartExtension invSmartExtension = new InvSmartExtension();
								invSmartExtension.setObjectId(link.get(0));
								invSmartExtension.setName(link.get(1));
								invSmartExtension.setNetStatus(getDefaultManual(PointElementType.SmartExtension));
								
								InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								invSmartExtension.setInvSite(site);
								
								SmartExtensionType smartExtensionType = smartExtensionTypeService.findByName(link.get(3));
								invSmartExtension.setType(smartExtensionType);
								
								smartExtensionSerivce.saveSmartExtension(invSmartExtension, versionId, true);
    							
                            }
                            catch(UcmdbException e)
                            {
                            	addError("ucmdb.exception.smartExtension.importerror", e.getCat(), e.getMessage());
            				}
						}
						else
						{
							SmartExtension smartExtension = smartExtensionSerivce.findByObjectIdAndVersionId(link.get(0), versionId);
							if(smartExtension != null)
							{
								InvSite site = null; 
								SmartExtensionType type = null;					
								
								if(link.get(2).equals(""))
								{
									if(smartExtension.getSite() != null)
										site = UcmdbServiceProvider.getInstance().getInvSiteService().findByIdAndVersionId(smartExtension.getSite(), versionId);
								}
								else
								{
									site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);		
								}
								
								if(link.get(3).equals(""))
								{
									type = smartExtensionTypeService.findById(smartExtension.getType());
							
								} else {
									type = smartExtensionTypeService.findByName(link.get(3));
								}
								
								try
                                {
									InvSmartExtension invSmartExtension = new InvSmartExtension();
									invSmartExtension.setId(smartExtension.getID_NPT());
									invSmartExtension.setObjectId(smartExtension.getObjectId());
									invSmartExtension.setType(type);
									invSmartExtension.setInvSite(site);
									invSmartExtension.setName((link.get(1).equals("")) ? smartExtension.getName() : link.get(1));
									invSmartExtension.setNetStatus(getDefaultManual(PointElementType.SmartExtension));
									
									smartExtensionSerivce.saveSmartExtension(invSmartExtension, versionId, true);
                                }
                                catch(UcmdbException e)
                                {
                                	addError("ucmdb.exception.smartExtension.importerror", e.getCat(), e.getMessage());
                				}
							}
						}
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.smartExtension.importerror", Category.UNKNOWN_CATEGORY , e.getMessage());
				}
			}
		}
		

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
		
		
		}
	
	
	public void testSmartExtension(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.smartExtension.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(smartExtensionSerivce.countAnyMatching(QSmartExtension.smartExtension.versionId.eq(versionId)
				.and(QSmartExtension.smartExtension.name.eq(name).or(QSmartExtension.smartExtension.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.smartExtension.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.Smart_Extension);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.Smart_Extension);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.smartExtension.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.smartExtension.id.less.characters");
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
