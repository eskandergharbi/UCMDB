package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.AtmSwitchType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.AtmSwitchServcie;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.AtmSwitchTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class AtmSwitchServerCsvHandler extends ServerCsvHandler{
	private static final Log log = LogFactory.getLog(AtmSwitchServerCsvHandler.class);

	SiteService siteService;
	AtmSwitchServcie atmService;
	AtmSwitchTypeService atmTypeService;
	
	public AtmSwitchServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, AtmSwitchServcie atmService,
			AtmSwitchTypeService atmTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.atmService = atmService;
		this.atmTypeService = atmTypeService;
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
				String ethVcMapping = valueTab[4];
				String routingTableAbility = valueTab[5];
				String staticAbility = valueTab[6];
				String ospfAbility = valueTab[7];
				String isisAbility = valueTab[8];
				
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				if(atmService.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						addError("ucmdb.exception.atmSwitch.site.not.found", Category.MISSING_SITE, _lineNumber ,siteid, id);
					}
					else
					{
						try
						{
							testAtm(id, name, aSite, versionId);
							isOk = true;
						}
						catch(UcmdbException e)
						{
						
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.atmSwitch.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				
				if(!result && isOk)
//					ErrorHandler.getInstance().addImportError(I18nManager.getTextParam("error.handler.atmSwitch.exist", id , name), NeTypes.ATM,Category.NE_AlREADY_EXIST);
					addError("ucmdb.error.handler.atmSwitch.exist", Category.NE_AlREADY_EXIST, _lineNumber, id , name);
				
				if (result)
				{
					List<String> atm = new ArrayList<String>();
					atm.add(0, id);
					atm.add(1, name);
					atm.add(2, siteid);
					atm.add(3, type);
					atm.add(4, ethVcMapping);
					atm.add(5, routingTableAbility);
					atm.add(6, staticAbility);
					atm.add(7, ospfAbility);
					atm.add(8, isisAbility);
					lineList.add(atm);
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
						AtmSwitch atm = atmService.findByObjectIdAndVersionId(link.get(0), versionId);
						if(atm == null)
						{
							try
							{
//								String generatedId ="";
//								String objectName="";
								Boolean routingTableAbility ,staticAbility, ospfAbility,isisAbility;
								if(link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
									routingTableAbility = true;
								else if(link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
									routingTableAbility = false;
								else
									routingTableAbility = null;
								if(link.get(6) != null && link.get(6).equalsIgnoreCase("true"))
									staticAbility = true;
								else if(link.get(6) != null && link.get(6).equalsIgnoreCase("false"))
									staticAbility = false;
								else
									staticAbility = null;
								if(link.get(7) != null && link.get(7).equalsIgnoreCase("true"))
									ospfAbility = true;
								else if(link.get(7) != null && link.get(7).equalsIgnoreCase("false"))
									ospfAbility = false;
								else
									ospfAbility = null;
								if(link.get(8) != null && link.get(8).equalsIgnoreCase("true"))
									isisAbility = true;
								else if(link.get(8) != null && link.get(8).equalsIgnoreCase("false"))
									isisAbility = false;
								else
									isisAbility = null;
								
								AtmSwitchType type = atmTypeService.findByName(link.get(3));
								InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								
								InvAtmSwitch invAtm = new InvAtmSwitch();
								invAtm.setObjectId(link.get(0));
								invAtm.setName(link.get(1));
								invAtm.setRoutingTableAbility(routingTableAbility);
								invAtm.setStaticRoutingAbility(staticAbility);
								invAtm.setIsisRoutingAbility(isisAbility);
								invAtm.setOspfRoutingAbility(ospfAbility);
								invAtm.setEthVCMapping(VCMapping.valueOfVcMapping(link.get(4)));
								invAtm.setType(type);
								invAtm.setInvSite(site);
								invAtm.setNetStatus(getDefaultManual(PointElementType.ATMSwitch));
								invAtm.setVersionId(versionId);
								
								atmService.saveAtmSwitch(invAtm, versionId, true);
//								CreateNodeParameters createIpRoutingNodeParameters = new CreateNodeParameters(routingTableAbility, staticAbility, ospfAbility, isisAbility);
//								AtmSwitch addedObject = addService.createAtmSwitch(link.get(0), link.get(1), link.get(2), link.get(3), link.get(4), createIpRoutingNodeParameters, versionId);
//								if(addedObject!=null){
//									generatedId= addedObject.getID_NPT();
//									objectName =addedObject.getName();
//								}

//								ErrorHandler.getInstance().addImportAddedInfo(I18nManager.getTextParam("error.handler.atmSwitch.successfullyAdded", link.get(1)), NeTypes.ATM, generatedId,Category.SUCCESSFULLY_ADDED,objectName);
							}
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.atmSwitch.importerror", e.getCat(), e.getMessage());
//								ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.ATM,e.getCat());
							}
						}
						else
						{
							if(atm != null)
							{
								InvSite site = null;
								AtmSwitchType type = null;
								VCMapping vCMapping = null;

								if(link.get(2).equals(""))
								{
									if(atm.getSite() != null)
										site = UcmdbServiceProvider.getInstance().getInvSiteService().findByIdAndVersionId(atm.getSite(), versionId);
								}
								else site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								
								if(link.get(3).equals(""))
								{
									type = atmTypeService.findById(atm.getType());									
								}
								else type = atmTypeService.findByName(link.get(3)); 
									
								if(link.get(4).equals(""))
								{
									vCMapping = atm.getEthVCMapping();
								} else vCMapping = VCMapping.valueOfVcMapping(link.get(4));
								
								try
								{
									Boolean routingTableAbility ,staticAbility, ospfAbility,isisAbility;
									if(link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
										routingTableAbility = true;
									else if(link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
										routingTableAbility = false;
									else
										routingTableAbility = null;
									if(link.get(6) != null && link.get(6).equalsIgnoreCase("true"))
										staticAbility = true;
									else if(link.get(6) != null && link.get(6).equalsIgnoreCase("false"))
										staticAbility = false;
									else
										staticAbility = null;
									if(link.get(7) != null && link.get(7).equalsIgnoreCase("true"))
										ospfAbility = true;
									else if(link.get(7) != null && link.get(7).equalsIgnoreCase("false"))
										ospfAbility = false;
									else
										ospfAbility = null;
									if(link.get(8) != null && link.get(8).equalsIgnoreCase("true"))
										isisAbility = true;
									else if(link.get(8) != null && link.get(8).equalsIgnoreCase("false"))
										isisAbility = false;
									else
										isisAbility = null;
									
									
									InvAtmSwitch invAtm = new InvAtmSwitch();
									invAtm.setId(atm.getID_NPT());
									invAtm.setObjectId(link.get(0));
									invAtm.setName((link.get(1).equals("")) ? atm.getName() : link.get(1));
									invAtm.setRoutingTableAbility(routingTableAbility);
									invAtm.setStaticRoutingAbility(staticAbility);
									invAtm.setIsisRoutingAbility(isisAbility);
									invAtm.setOspfRoutingAbility(ospfAbility);
									invAtm.setEthVCMapping(vCMapping);
									invAtm.setType(type);
									invAtm.setInvSite(site);
									invAtm.setNetStatus(getDefaultManual(PointElementType.ATMSwitch));
									invAtm.setVersionId(versionId);
									
									atmService.saveAtmSwitch(invAtm, versionId, true);
									result.addNode(invAtm);
								}
								catch(UcmdbException e)
								{									
//									ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.ATM,e.getCat());
									addError("ucmdb.exception.atmSwitch.importerror", e.getCat(), e.getMessage());
								}
							}
						}
					}
				}
				catch(Exception e)
				{
//					ErrorHandler.getInstance().addImportError(e.getMessage(), NeTypes.ATM, Category.UNKNOWN_CATEGORY);
					addError("ucmdb.exception.atmSwitch.importerror", Category.UNKNOWN_CATEGORY ,e.getMessage());
				}
			}
			try
			{
//				trafficManager.processAfterDimension(result, versionId);
				//TODO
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
	
	
	public void testAtm(String id, String name, Site aSite, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.atm.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(atmService.countAnyMatching(QAtmSwitch.atmSwitch.versionId.eq(versionId).and(QAtmSwitch.atmSwitch.name.eq(name).or(QAtmSwitch.atmSwitch.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.atm.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.ATM);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.ATM);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.atm.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.atm.id.less.characters");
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
