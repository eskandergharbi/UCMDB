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
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.RouterType;
import com.nettom.ace.ucmdb.domain.model.network.QAdm;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QRouter;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.RouterTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class RouterServerCsvHandler extends ServerCsvHandler {
	private static final Log log = LogFactory.getLog(RouterServerCsvHandler.class);

	SiteService siteService;
	RouterService routerService;
	RouterTypeService routerTypeService;

	public RouterServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService,
			RouterService routerService, RouterTypeService routerTypeService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.routerService = routerService;
		this.routerTypeService = routerTypeService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String id = valueTab[0];
				String name = valueTab[1];
				String siteid = valueTab[2];
				String type = valueTab[3];
				String ethVcMapping = valueTab[4];
				String isTunnelNode = valueTab[5];
				String totalPower = valueTab[6];
				String powerThreshold = valueTab[7];
				String externalCode = valueTab.length > 8 ? valueTab[8] : "";

				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;

				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);

				if (routerService.findByObjectIdAndVersionId(id, versionId) == null) {
					if (aSite == null) {
						isOk = false;
						message.append(UcmdbI18nManager.getTextParam("exception.router.site.not.found", siteid, id));
						addError("ucmdb.exception.router.site.not.found", Category.MISSING_SITE, _lineNumber, siteid, id);
					} else {
						try {
							testRouter(id, name, aSite, totalPower, powerThreshold, versionId);
						} catch (UcmdbException e) {
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.router.importerror", e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				if(!result && isOk)
					addError("ucmdb.error.handler.router.alreadyExist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);
				
				if (result) {
					List<String> router = new ArrayList<String>();
					router.add(0, id);
					router.add(1, name);
					router.add(2, siteid);
					router.add(3, type);
					router.add(4, ethVcMapping);
					router.add(5, isTunnelNode);
					router.add(6, totalPower);
					router.add(7, powerThreshold);
					router.add(8, externalCode);
					lineList.add(router);
				}
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {

		if (lineList.size() != 0) {
			for (int i = 0; i < lineList.size(); i++) {
				try {
					List<String> link = lineList.get(i);

					if (link != null) {
						Router router = routerService.findByObjectIdAndVersionId(link.get(0), versionId);
						if (router == null) {
//							String generatedId = "";
//							String objectName = "";
							try {
								InvSite site = UcmdbServiceProvider.getInstance().getInvSiteService()
										.findByObjectIdAndVersionId(link.get(2), versionId);
								RouterType type = routerTypeService.findByName(link.get(3));
								
								Boolean isTunnelNode;
								if (link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
									isTunnelNode = true;
								else if (link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
									isTunnelNode = false;
								else
									isTunnelNode = routerService.getTunnelSupport(type);

								Float totalPower = link.get(6) == null || link.get(6).isEmpty() ? null
										: Float.parseFloat(link.get(6));
								Float powerThreshold = link.get(7) == null || link.get(7).isEmpty() ? null
										: Float.parseFloat(link.get(7));

								InvRouter invRouter = new InvRouter();
								invRouter.setObjectId(link.get(0));
								invRouter.setName(link.get(1));
								invRouter.setTotalPower(totalPower);
								invRouter.setPowerThreshold(powerThreshold);
								invRouter.setIsTunnelNode(isTunnelNode);
								invRouter.setVersionId(versionId);
								invRouter.setExternalCode(link.get(8));
								invRouter.setEthVCMapping(VCMapping.valueOfVcMapping(link.get(4)));
								invRouter.setType(type);
								invRouter.setInvSite(site);
								invRouter.setNetStatus(getDefaultManual(PointElementType.Router));

								routerService.editRouter(invRouter, versionId, true);

//								Router addedObject = addService.createRouter(link.get(0), link.get(1), link.get(2), link.get(3), link.get(4), link.get(8), totalPower, powerThreshold,
//								        createNodeParameters, versionId);

//								if(addedObject != null)
//								{
//									generatedId = addedObject.getID_NPT();
//									objectName = addedObject.getName();
//								}

							} catch (UcmdbException e) {
								addError("ucmdb.exception.router.importerror", e.getCat(), e.getMessage());
//								if(Category.UNDEFINED_TYPE.equals(e.getCat()))
//									ErrorHandler.getInstance().addNewCatalogNeError(link.get(0), link.get(1), PossibleNodeType.Router,link.get(2), link.get(3),null);

							}
						} else {
							if (router != null) {
								InvSite site = null;
								RouterType type = null;
								VCMapping vCMapping = null;

								if (link.get(2).equals("")) {
									if (router.getSite() != null)
										site = UcmdbServiceProvider.getInstance().getInvSiteService()
												.findByIdAndVersionId(router.getSite(), versionId);
								} else
									site = UcmdbServiceProvider.getInstance().getInvSiteService()
											.findByObjectIdAndVersionId(link.get(2), versionId);

								if (link.get(3).equals("")) {
									if (router.getType() != null)
										type = routerTypeService.findById(router.getType());
								} else
									type = routerTypeService.findByName(link.get(3));

								if (link.get(4).equals("")) {
									if (router.getEthVCMapping() != null) {
										vCMapping = router.getEthVCMapping();
									}
								} else
									vCMapping = VCMapping.valueOfVcMapping(link.get(4));

								try {
									Boolean isTunnelNode;
									if (link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
										isTunnelNode = true;
									else if (link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
										isTunnelNode = false;
									else
										isTunnelNode = routerService.getTunnelSupport(type);

									Float totalPower = link.get(6) == null || link.get(6).isEmpty() ? null
											: Float.parseFloat(link.get(6));
									Float powerThreshold = link.get(7) == null || link.get(7).isEmpty() ? null
											: Float.parseFloat(link.get(7));

									InvRouter invRouter = new InvRouter();
									invRouter.setId(router.getID_NPT());
									invRouter.setObjectId(link.get(0));
									invRouter.setName((link.get(1).equals("")) ? router.getName() : link.get(1));
									invRouter.setTotalPower(totalPower);
									invRouter.setPowerThreshold(powerThreshold);
									invRouter.setIsTunnelNode(isTunnelNode);
									invRouter.setVersionId(versionId);
									invRouter.setExternalCode(link.get(8));
									invRouter.setEthVCMapping(vCMapping);
									invRouter.setType(type);
									invRouter.setInvSite(site);
									invRouter.setNetStatus(getDefaultManual(PointElementType.Router));

									routerService.editRouter(invRouter, versionId, true);
									result.addNode(invRouter);

								} catch (UcmdbException e) {
									addError("ucmdb.exception.router.importerror", e.getCat(), e.getMessage());
								}
							}
						}
					}
				} catch (Exception e) {
					addError("ucmdb.exception.router.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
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

	public void testRouter(String id, String name, Site aSite, String totalPower, String powerThreshold,
			String versionId) throws UcmdbException {

		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.router.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if (routerService.countAnyMatching(QRouter.router.versionId.eq(versionId)
				.and(QRouter.router.name.eq(name).or(QRouter.router.objectId.eq(id)))) > 0) {
			message += UcmdbI18nManager.getText("ucmdb.exception.router.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.ROUTER);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.ROUTER);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.router.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (id != null && id.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.router.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (totalPower != null && !totalPower.isEmpty()) {
			try {
				Float.parseFloat(totalPower);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.totalPower.wrongFormat");
				cat = Category.TOTAL_POWER_WRONG_FORMAT;
				added = false;
			}
		}
		if (powerThreshold != null && !powerThreshold.isEmpty()) {
			try {
				Float.parseFloat(powerThreshold);
			} catch (NumberFormatException e) {
				message += "\n" + UcmdbI18nManager.getText("ucmdb.exception.powerThreshold.wrongFormat");
				added = false;
			}
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}

	}

}
