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
import com.nettom.ace.ucmdb.domain.model.catalog.AdmType;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.QAdm;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.AdmService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.AdmTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class AdmServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(AdmServerCsvHandler.class);

	private SiteService siteService;
	private AdmService admService;
	private AdmTypeService admTypeService;
	
	public AdmServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, AdmService admService, AdmTypeService admTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.admService = admService;
		this.admTypeService = admTypeService;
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
				String preCfg = valueTab.length > 10 ? valueTab[10] : "";
				
				StringBuffer message = new StringBuffer();
				
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				
				boolean result = true;
				boolean isOk = false;
				if(admService.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						addError("ucmdb.exception.adm.site.missing", Category.MISSING_SITE, _lineNumber);
					}
					else
					{
					try
					{
						testADM(id, name, aSite, versionId);
						isOk = true;
					}
					catch(UcmdbException e)
					{
						
						isOk = false;
						message.append(e.getMessage());
						addError("ucmdb.exception.adm.importerror", e.getCat(), _lineNumber, e.getMessage());
					}}
					result = isOk && test(id, name, message);
				}
				
				if(!result && isOk)
					addError("ucmdb.error.handler.adm.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);

//				if(result == false)
//					buffer.append(message.toString());
//				
				if (result != false)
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
					adm.add(10, preCfg);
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
						if(admService.findByObjectIdAndVersionId(link.get(0), versionId) == null)
						{
								try
								{
									
//									String generatedId ="";
//									String objectName="";
									Boolean routingTableAbility ,staticAbility, ospfAbility,isisAbility,isTunnelNode;
									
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
									
									InvSite invSite = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
									AdmType type =  admTypeService.findByName(link.get(3));
									
									InvAdm invAdm = new InvAdm();
									invAdm.setObjectId(link.get(0));
									invAdm.setName(link.get(1));
									
									invAdm.setInvSite(invSite);	
									invAdm.setType(type);
									
									invAdm.setExternalCode(link.get(9));
									invAdm.setPreCfg(link.get(10));
									
									invAdm.setRoutingTableAbility(routingTableAbility);
									invAdm.setStaticRoutingAbility(staticAbility);
									invAdm.setOspfRoutingAbility(ospfAbility);
									invAdm.setIsisRoutingAbility(isisAbility);
									invAdm.setIsTunnelNode(isTunnelNode);
									
									invAdm.setNetStatus(getDefaultManual(PointElementType.ADM));
									
									admService.saveAdm(invAdm, versionId, true);
									
									Adm addedObject = admService.findByObjectIdAndVersionId(link.get(0), versionId);
									
//									if(addedObject!=null){
//										generatedId= addedObject.getID_NPT();
//										objectName =addedObject.getName();
//									}
									
									if(addedObject != null
									 		&& (addedObject.getType() == null || addedObject.getType().equals("")))
										addError("ucmdb.error.handler.adm.successfullyAdded.withUndefinedType", Category.SUCCESSFULLY_ADDED_WITH_UNDEFINED_TYPE, link.get(1));

								}
						    	catch(UcmdbException e)
						    	{
						    		addError("ucmdb.exception.adm.importerror", e.getCat(), e.getMessage());
							   		
//						    		if(Category.UNDEFINED_TYPE.equals(e.getCat()))
//										ErrorHandler.getInstance().addNewCatalogNeError(link.get(0), link.get(1), PossibleNodeType.ADM,link.get(2), link.get(3),null);
							   		
								}
						}
						else
						{
							Adm adm = admService.findByObjectIdAndVersionId(link.get(0), versionId);
							InvSite site = null;
							AdmType type = null;
							
							if(adm != null)
							{
								if(link.get(2).equals(""))
								{
									if(adm.getSite() != null) {
										site = UcmdbServiceProvider.getInstance().getInvSiteService().findByIdAndVersionId(adm.getSite(), versionId);
									}	
								}
								else
								{
									site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);	
								}
								
								
								if(link.get(3).equals(""))
								{
									type = admTypeService.findById(adm.getType());
									
								} else {
									type = admTypeService.findByName(link.get(3));
								}
								
								
								Boolean routingTableAbility ,staticAbility, ospfAbility,isisAbility,isTunnelNode;
								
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
									InvAdm invAdm = new InvAdm();
									invAdm.setId(adm.getID_NPT());
									invAdm.setObjectId(link.get(0));
									invAdm.setName((link.get(1).equals("")) ? adm.getName() : link.get(1));
									
									invAdm.setInvSite(site);	
									invAdm.setType(type);
									
									invAdm.setExternalCode(link.get(9));
									invAdm.setPreCfg(link.get(10));
									
									invAdm.setRoutingTableAbility(routingTableAbility);
									invAdm.setStaticRoutingAbility(staticAbility);
									invAdm.setOspfRoutingAbility(ospfAbility);
									invAdm.setIsisRoutingAbility(isisAbility);
									invAdm.setIsTunnelNode(isTunnelNode);
									invAdm.setNetStatus(getDefaultManual(PointElementType.ADM));
									
									admService.saveAdm(invAdm, versionId, true);
								}
								catch(UcmdbException e)
								{	
									addError("ucmdb.exception.adm.importerror", e.getCat(), e.getMessage());
									
//									if(Category.UNDEFINED_TYPE.equals(e.getCat()))
//										ErrorHandler.getInstance().addNewCatalogNeError(link.get(0), link.get(1), PossibleNodeType.ADM,link.get(2), link.get(3),adm.getTypeCategory()!=null?adm.getTypeCategory().name():null);
								}
							}
						}
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.adm.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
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
	
	
	public void testADM(String id, String name, Site aSite, String versionId) throws UcmdbException {
		
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.adm.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(admService.countAnyMatching(QAdm.adm.versionId.eq(versionId).and(QAdm.adm.name.eq(name).or(QAdm.adm.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.adm.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.ADM);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.ADM);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.adm.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.adm.id.less.characters");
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
