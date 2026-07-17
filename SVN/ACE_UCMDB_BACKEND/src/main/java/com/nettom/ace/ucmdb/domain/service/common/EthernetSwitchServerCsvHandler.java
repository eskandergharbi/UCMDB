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
import com.nettom.ace.ucmdb.domain.model.catalog.EthernetSwitchType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.EthernetSwitchService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.EthernetSwitchTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class EthernetSwitchServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(EthernetSwitchServerCsvHandler.class);
	
	private SiteService siteService;
	private EthernetSwitchService ethernetSwitchService;
	private EthernetSwitchTypeService ethernetSwitchTypeService;
	
	public EthernetSwitchServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService, EthernetSwitchService ethernetSwitchService,
			EthernetSwitchTypeService ethernetSwitchTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.ethernetSwitchService = ethernetSwitchService;
		this.ethernetSwitchTypeService = ethernetSwitchTypeService;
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
				String isTunnelNode = valueTab[9];
				String totalPower = valueTab[10];
				String powerThreshold = valueTab[11];
				String externalCode = valueTab.length > 12 ? valueTab[12] : "";
				
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				
				if(ethernetSwitchService.findByObjectIdAndVersionId(id, versionId) == null)
				{
					if(aSite == null)
					{
						isOk = false;
						message.append(UcmdbI18nManager.getTextParam("exception.ethernetSwitch.site.not.found", siteid, id));
						addError("ucmdb.exception.ethernetSwitch.site.not.found", Category.MISSING_SITE, _lineNumber, siteid, id);
					}
					else
					{
						try
						{
							testEthernetSwitch(id, name, aSite, totalPower, powerThreshold, versionId);
						}
						catch(UcmdbException e)
						{
							
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.ethernetSwitch.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					
					result = isOk && test(id, name, message);
				}
				if(!result && isOk)
					addError("ucmdb.error.handler.ethernetSwitch.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
				if(result)
				{
					List<String> EthernetSwitch = new ArrayList<String>();
					EthernetSwitch.add(0, id);
					EthernetSwitch.add(1, name);
					EthernetSwitch.add(2, siteid);
					EthernetSwitch.add(3, type);
					EthernetSwitch.add(4, ethVcMapping);
					EthernetSwitch.add(5, routingTableAbility);
					EthernetSwitch.add(6, staticAbility);
					EthernetSwitch.add(7, ospfAbility);
					EthernetSwitch.add(8, isisAbility);
					EthernetSwitch.add(9, isTunnelNode);
					EthernetSwitch.add(10, totalPower);
					EthernetSwitch.add(11, powerThreshold);
					EthernetSwitch.add(12, externalCode);
					lineList.add(EthernetSwitch);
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
						EthernetSwitch ethernetSwitch = ethernetSwitchService.findByObjectIdAndVersionId(link.get(0), versionId);
						if(ethernetSwitch == null)
						{
							try
							{
								Boolean routingTableAbility, staticAbility, ospfAbility, isisAbility, isTunnelNode;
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
								
								if(link.get(9) != null && link.get(9).equalsIgnoreCase("true"))
									isTunnelNode = true;
								else if(link.get(9) != null && link.get(9).equalsIgnoreCase("false"))
									isTunnelNode = false;
								else
									isTunnelNode = null;
								
								Float totalPower = link.get(10) == null || link.get(10).isEmpty() ? null : Float.parseFloat(link.get(10));
								Float powerThreshold = link.get(11) == null || link.get(11).isEmpty() ? null : Float.parseFloat(link.get(11));

								InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								EthernetSwitchType type =  ethernetSwitchTypeService.findByName(link.get(3));
								
								InvEthernetSwitch invEthernetSwitch = new InvEthernetSwitch();
								invEthernetSwitch.setObjectId(link.get(0));
								invEthernetSwitch.setName(link.get(1));
								invEthernetSwitch.setType(type);
								invEthernetSwitch.setInvSite(site);
								invEthernetSwitch.setIsisRoutingAbility(isisAbility);
								invEthernetSwitch.setOspfRoutingAbility(ospfAbility);
								invEthernetSwitch.setStaticRoutingAbility(staticAbility);
								invEthernetSwitch.setRoutingTableAbility(routingTableAbility);
								invEthernetSwitch.setIsTunnelNode(isTunnelNode);
								invEthernetSwitch.setTotalPower(totalPower);
								invEthernetSwitch.setPowerThreShold(powerThreshold);
								invEthernetSwitch.setExternalCode(link.get(12));
								invEthernetSwitch.setEthVCMapping(VCMapping.valueOfVcMapping(link.get(4)));
								invEthernetSwitch.setNetStatus(getDefaultManual(PointElementType.EthernetSwitch));
								
								ethernetSwitchService.saveEthernetSwitch(invEthernetSwitch, versionId, true);
							}
							catch(UcmdbException e)
							{
								addError("ucmdb.exception.ethernetSwitch.importerror", e.getCat(), e.getMessage());
							}
						}
						else
						{
							if(ethernetSwitch != null)
							{
								InvSite site = null;
								EthernetSwitchType type = null;
								VCMapping vCMapping = null;
								
								if(link.get(2).equals(""))
								{
									if(ethernetSwitch.getSite() != null) 
										site = UcmdbServiceProvider.getInstance().getInvSiteService().findByIdAndVersionId(ethernetSwitch.getSite(), versionId);
								}
								else
								{
									site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(link.get(2), versionId);
								}
								
								if(link.get(3).equals(""))
								{
									if(ethernetSwitch.getType() != null)
									{
										type = ethernetSwitchTypeService.findById(ethernetSwitch.getType());
									}
								} else type = ethernetSwitchTypeService.findByName(link.get(3));
								
								
								if(link.get(4).equals(""))
								{
									vCMapping = ethernetSwitch.getEthVCMapping();
								} else {
									vCMapping = VCMapping.valueOfVcMapping(link.get(4));
								}
								
								try
								{
									Boolean routingTableAbility, staticAbility, ospfAbility, isisAbility, isTunnelNode;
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
									
									if(link.get(9) != null && link.get(9).equalsIgnoreCase("true"))
										isTunnelNode = true;
									else if(link.get(9) != null && link.get(9).equalsIgnoreCase("false"))
										isTunnelNode = false;
									else
										isTunnelNode = null;
									
									Float totalPower = link.get(10) == null || link.get(10).isEmpty() ? null : Float.parseFloat(link.get(10));
									Float powerThreshold = link.get(11) == null || link.get(11).isEmpty() ? null : Float.parseFloat(link.get(11));

									
									InvEthernetSwitch invEthernetSwitch = new InvEthernetSwitch();
									invEthernetSwitch.setId(ethernetSwitch.getID_NPT());
									invEthernetSwitch.setObjectId(link.get(0));
									invEthernetSwitch.setName((link.get(1).equals("")) ? ethernetSwitch.getName() : link.get(1));
									invEthernetSwitch.setType(type);
									invEthernetSwitch.setInvSite(site);
									invEthernetSwitch.setIsisRoutingAbility(isisAbility);
									invEthernetSwitch.setOspfRoutingAbility(ospfAbility);
									invEthernetSwitch.setStaticRoutingAbility(staticAbility);
									invEthernetSwitch.setRoutingTableAbility(routingTableAbility);
									invEthernetSwitch.setIsTunnelNode(isTunnelNode);
									invEthernetSwitch.setTotalPower(totalPower);
									invEthernetSwitch.setPowerThreShold(powerThreshold);
									invEthernetSwitch.setEthVCMapping(vCMapping);
									invEthernetSwitch.setNetStatus(getDefaultManual(PointElementType.EthernetSwitch));
									invEthernetSwitch.setExternalCode(link.get(12));
									ethernetSwitchService.saveEthernetSwitch(invEthernetSwitch, versionId, true);
									result.addNode(invEthernetSwitch);
								}
								catch(UcmdbException e)
								{
									addError("ucmdb.exception.ethernetSwitch.importerror", e.getCat(), e.getMessage());
								}
							}
						}
						
					}
				}
				catch(Exception e)
				{
					addError("ucmdb.exception.ethernetSwitch.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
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
	
	
	public void testEthernetSwitch(String id, String name, Site aSite, String totalPower, String powerThreshold, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.ethernetSwitch.missing.data", name);
		boolean added = true;
		if(name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty())
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if(ethernetSwitchService.countAnyMatching(QEthernetSwitch.ethernetSwitch.versionId.eq(versionId)
					.and(QEthernetSwitch.ethernetSwitch.name.eq(name).or(QEthernetSwitch.ethernetSwitch.objectId.eq(id)))) > 0)
		{
			message += UcmdbI18nManager.getText("ucmdb.exception.ethernetSwitch.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if(aSite == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.ETHERNETSWITCH);
			cat = Category.MISSING_SITE;
			added = false;
		}
		else if(siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null)
		{
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.ETHERNETSWITCH);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if(name != null && name.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ethernet.switch.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if(id != null && id.length() > 100)
		{
			message = UcmdbI18nManager.getText("ucmdb.exception.ethernet.switch.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		
		if(totalPower != null && !totalPower.isEmpty())
		{
			try
			{
				Float.parseFloat(totalPower);
			}
			catch(NumberFormatException e)
			{
				message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.totalPower.wrongFormat");
				cat = Category.TOTAL_POWER_WRONG_FORMAT;
				added = false;
			}
		}
		if(powerThreshold != null && !powerThreshold.isEmpty())
		{
			try
			{
				Float.parseFloat(powerThreshold);
			}
			catch(NumberFormatException e)
			{
				message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.powerThreshold.wrongFormat");
				added = false;
			}
		}
		
		if(!added)
		{
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
		
	}
	
}
