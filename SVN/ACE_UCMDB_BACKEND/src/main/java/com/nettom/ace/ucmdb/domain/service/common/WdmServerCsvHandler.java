	package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.WdmType;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.WdmService;
import com.nettom.ace.ucmdb.domain.service.catalog.WdmTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class WdmServerCsvHandler extends ServerCsvHandler {
	
	private static final Log log = LogFactory.getLog(AdmServerCsvHandler.class);
	SiteService siteService;
	WdmService wdmService;
	WdmTypeService wdmTypeService;
	
	public WdmServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, WdmService wdmService, WdmTypeService wdmTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.wdmService = wdmService;
		this.wdmTypeService = wdmTypeService;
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
				String routingTableAbility = valueTab[4];
				String staticAbility = valueTab[5];
				String ospfAbility = valueTab[6];
				String isisAbility = valueTab[7];
				String isTunnelNode = valueTab[8];
				String externalCode = valueTab.length > 9 ? valueTab[9] : "";
				
				StringBuffer message = new StringBuffer();
				
				boolean result = true;
				boolean isOk = false;
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				
				if(wdmService.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.wdm.site.not.found", siteid, id));
						addError("ucmdb.exception.wdm.site.not.found", Category.MISSING_SITE, _lineNumber, siteid, id);
					}
					else
					{
						try
						{
							testWDM(id, name, aSite, versionId);
							isOk = true;
						}
						catch(UcmdbException e)
						{
							
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.wdm.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				
				if(!result && isOk)
					addError("ucmdb.error.handler.wdm.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
				if (result)
				{
					List<String> adm = new ArrayList<String>();
					adm.add(0, id);
					adm.add(1, name);
					adm.add(2, siteid);
					adm.add(3, type);
					adm.add(4, routingTableAbility);
					adm.add(5, staticAbility);
					adm.add(6, ospfAbility);
					adm.add(7, isisAbility);
					adm.add(8, isTunnelNode);
					adm.add(9, externalCode);
					lineList.add(adm);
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
						Wdm wdm = wdmService.findByObjectIdAndVersionId(link.get(0), versionId);
						if(wdm == null)
						{
							try
							{
								Boolean routingTableAbility, staticAbility, ospfAbility, isisAbility, isTunnelNode;
								if(link.get(4) != null && link.get(4).equalsIgnoreCase("true"))
									routingTableAbility = true;
								else if(link.get(4) != null && link.get(4).equalsIgnoreCase("false"))
									routingTableAbility = false;
								else
									routingTableAbility = null;
								if(link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
									staticAbility = true;
								else if(link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
									staticAbility = false;
								else
									staticAbility = null;
								if(link.get(6) != null && link.get(6).equalsIgnoreCase("true"))
									ospfAbility = true;
								else if(link.get(6) != null && link.get(6).equalsIgnoreCase("false"))
									ospfAbility = false;
								else
									ospfAbility = null;
								if(link.get(7) != null && link.get(7).equalsIgnoreCase("true"))
									isisAbility = true;
								else if(link.get(7) != null && link.get(7).equalsIgnoreCase("false"))
									isisAbility = false;
								else
									isisAbility = null;
								if(link.get(8) != null && link.get(8).equalsIgnoreCase("true"))
									isTunnelNode = true;
								else if(link.get(8) != null && link.get(8).equalsIgnoreCase("false"))
									isTunnelNode = false;
								else
									isTunnelNode = null;
								
								WdmType type = wdmTypeService.findByName(link.get(3));
								InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								
								InvWdm invWdm = new InvWdm();
								invWdm.setObjectId(link.get(0));
								invWdm.setName(link.get(1));
								invWdm.setRoutingTableAbility(routingTableAbility);
								invWdm.setIsisRoutingAbility(isisAbility);
								invWdm.setOspfRoutingAbility(ospfAbility);
								invWdm.setStaticRoutingAbility(staticAbility);
								invWdm.setIsTunnelNode(isTunnelNode);
								invWdm.setNetStatus(getDefaultManual(PointElementType.WDM));
								invWdm.setExternalCode(link.get(9));
								invWdm.setType(type);
								invWdm.setInvSite(site);
								
								wdmService.saveWdm(invWdm, versionId);
							}
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.wdm.importerror", e.getCat(), e.getMessage());
							}
						}
						else
						{
							if(wdm != null)
							{
								InvSite site = null;
								WdmType type = null;
								
								if(link.get(2).equals(""))
								{
									if(wdm.getSite() != null)
										site =  UcmdbServiceProvider.getInstance().getInvSiteService().findByIdAndVersionId(wdm.getSite(), versionId);
								}
								else
								{
									site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								}
								
								if(link.get(3).equals(""))
								{
									type = wdmTypeService.findById(wdm.getType());
								} else {
									type = wdmTypeService.findByName(link.get(3));
								}
								
								Boolean routingTableAbility, staticAbility, ospfAbility, isisAbility, isTunnelNode;
								if(link.get(4) != null && link.get(4).equalsIgnoreCase("true"))
									routingTableAbility = true;
								else if(link.get(4) != null && link.get(4).equalsIgnoreCase("false"))
									routingTableAbility = false;
								else
									routingTableAbility = null;
								if(link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
									staticAbility = true;
								else if(link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
									staticAbility = false;
								else
									staticAbility = null;
								if(link.get(6) != null && link.get(6).equalsIgnoreCase("true"))
									ospfAbility = true;
								else if(link.get(6) != null && link.get(6).equalsIgnoreCase("false"))
									ospfAbility = false;
								else
									ospfAbility = null;
								if(link.get(7) != null && link.get(7).equalsIgnoreCase("true"))
									isisAbility = true;
								else if(link.get(7) != null && link.get(7).equalsIgnoreCase("false"))
									isisAbility = false;
								else
									isisAbility = null;
								if(link.get(8) != null && link.get(8).equalsIgnoreCase("true"))
									isTunnelNode = true;
								else if(link.get(8) != null && link.get(8).equalsIgnoreCase("false"))
									isTunnelNode = false;
								else
									isTunnelNode = null;

								try
								{
									InvWdm invWdm = new InvWdm();
									invWdm.setId(wdm.getID_NPT());
									invWdm.setObjectId(link.get(0));
									invWdm.setName((link.get(1).equals("")) ? wdm.getName() : link.get(1));
									invWdm.setRoutingTableAbility(routingTableAbility);
									invWdm.setIsisRoutingAbility(isisAbility);
									invWdm.setOspfRoutingAbility(ospfAbility);
									invWdm.setStaticRoutingAbility(staticAbility);
									invWdm.setIsTunnelNode(isTunnelNode);
									invWdm.setNetStatus(getDefaultManual(PointElementType.WDM));
									invWdm.setExternalCode(link.get(9));
									invWdm.setType(type);
									invWdm.setInvSite(site);
									
									wdmService.saveWdm(invWdm, versionId);									
								}
								catch(UcmdbException e)
								{
									addError("ucmdb.exception.wdm.importerror", e.getCat(), e.getMessage());
								}
							}
						}
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.wdm.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
		
			try
			{
				redimension();
			}
			catch(UcmdbException e)
			{
				addError("ucmdb.exception.unexpectedError.redimension", Category.UNEXPECTED_ERROR_INREDIMENSION);
			}
			catch(Exception e)
			{
				addError("ucmdb.exception.adm.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
			}
		}
		
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
		
	}
	
	public void testWDM(String id, String name, Site aSite, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.wdm.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(wdmService.countAnyMatching(QWdm.wdm.versionId.eq(versionId).and(QWdm.wdm.name.eq(name).or(QWdm.wdm.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.wdm.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.WDM);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.WDM);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.wdm.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.wdm.id.less.characters");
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
