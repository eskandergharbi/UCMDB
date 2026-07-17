package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.QIduType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.SatelliteCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.network.CreateIduNodeParameters;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.QIdu;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.service.IduService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.IduTypeService;
import com.nettom.ace.ucmdb.domain.service.catalog.SatelliteCategoryService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class IduServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(IduServerCsvHandler.class);

	private SiteService siteService;
	private IduService iduService;
	private IduTypeService iduTypeService;
	private SatelliteCategoryService satelliteCategoryService;

	private Boolean isAutoImporter;

	public IduServerCsvHandler(Attribute[] attribute, String versionId, SiteService siteService,
			SatelliteCategoryService satelliteCategoryService, IduTypeService iduTypeService, IduService iduService) {
		super(attribute, versionId);
		this.siteService = siteService;
		this.satelliteCategoryService = satelliteCategoryService;
		this.iduTypeService = iduTypeService;
		this.iduService = iduService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String id = valueTab[0];
				String name = valueTab[1];
				String siteid = valueTab[2];
				Site aSite = siteService.findSiteByObjectId(siteid, versionId);
				String type = valueTab[3];
				String neId = valueTab[4];
				String routingTableAbility = valueTab[5];
				String staticAbility = valueTab[6];
				String ospfAbility = valueTab[7];
				String isisAbility = valueTab[8];
				String xpicAbility = valueTab[9];
				String isTunnelNode = valueTab[10];
				String farEndSiteId = valueTab.length > 11 ? valueTab[11] : "";
				String statteliteCategory = valueTab.length > 12 ? valueTab[12] : "";
				String docketNo = valueTab.length > 13 ? valueTab[13] : "";
				String externalCode = valueTab.length > 14 ? valueTab[14] : "";
				String preCfg = valueTab.length > 15 ? valueTab[15] : "";
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = false;

				if (valueTab.length < 15)
					isAutoImporter = false;
				else
					isAutoImporter = true;

				if (iduService.findByObjectIdAndVersionId(id, versionId) == null) {
					if (aSite == null) {
						isOk = false;
						addError("ucmdb.exception.idu.site.not.found", Category.MISSING_SITE, _lineNumber, siteid,
								(id + " , " + name));
					} else {
						try {
							testIdu(id, name, aSite, "", versionId);
							isOk = true;
						} catch (UcmdbException e) {
							isOk = false;
							addError(e.getMessage(), e.getCat(), _lineNumber);
						}
					}
					result = isOk && test(id, name, message);
				}

				IduType iduType = null;
				if (type != null && !type.trim().isEmpty())
					iduType = iduTypeService.findByName(type);

				if (iduType == null) {
					result = false;
					addError("ucmdb.exception.type.undefined.idu", Category.MISSING_TYPE, _lineNumber, type, id);
				}

				if (!result && isOk)
					addError("ucmdb.error.handler.idu.exist", Category.NE_AlREADY_EXIST, _lineNumber, id, name);

				if (result) {
					// Remove NE_ID Validation as requested
//					try
//					{
//						validationService.validateNeIdFormat(neId);
//					}
//					catch(NptException e)
//					{
//						ErrorHandler.getInstance().addImportWarn("Invalid NE-ID format (" + neId + ") for IDU " + name, NeTypes.IDU, Category.WRONG_FORMAT);
//						neId = "";
//					}

					List<String> idu = new ArrayList<String>();
					idu.add(0, id);
					idu.add(1, name);
					idu.add(2, siteid);
					idu.add(3, type);
					idu.add(4, neId);
					idu.add(5, routingTableAbility);
					idu.add(6, staticAbility);
					idu.add(7, ospfAbility);
					idu.add(8, isisAbility);
					idu.add(9, xpicAbility);
					idu.add(10, isTunnelNode);
					idu.add(11, farEndSiteId != null ? farEndSiteId.trim() : "");
					idu.add(12, statteliteCategory != null ? statteliteCategory.trim() : "");
					idu.add(13, externalCode);// externalCode
					idu.add(14, preCfg);//
					idu.add(15, docketNo);
					lineList.add(idu);
				}
			} catch (Exception e) {
				log.error(e);
			}
		}

	}

	@Override
	public void endDocument() {

		if (lineList.size() != 0) {
			try {
				Map<String, SatelliteCategory> satelliteCategoriesByUpperName = getSatelliteCategoriesByUpperName();
				Map<String, IduType> iduTypes = getIduTypesByUpperName();
				Collection<Idu> vsatIdus = getIdusByCategory(versionId, IduTypeCategory.VSAT_IDU);
				Map<String, Idu> vsatIdusByDocketNo = new HashMap<>();
				for (Idu idu : vsatIdus)
					if (idu.getDocketNo() != null && !idu.getDocketNo().isEmpty())
						vsatIdusByDocketNo.put(idu.getDocketNo(), idu);

				for (int i = 0; i < lineList.size(); i++) {
					try {
						List<String> link = lineList.get(i);
						if (link != null) {
							String farEndSiteObjectId = null;
							SatelliteCategory satteliteCategory = null;
							Site farEndSite = null;
							if (link.get(11) != null && !link.get(11).isEmpty()) {
								farEndSite = siteService.findSiteByObjectId(link.get(11), versionId);
								if (farEndSite != null)
									farEndSiteObjectId = farEndSite.getObjectId();
							}

							if (link.get(12) != null && !link.get(12).isEmpty()
									&& satelliteCategoriesByUpperName.containsKey(link.get(12).toUpperCase())) {
								satteliteCategory = satelliteCategoriesByUpperName.get(link.get(12).toUpperCase());
							}
							String externalCode = link.get(13);
							String preCfg = link.get(14);

							if (iduService.findByObjectIdAndVersionId(link.get(0), versionId) == null) {
								String generatedId = "";
								String objectName = "";

								Boolean routingTableAbility, staticAbility, ospfAbility, isisAbility, xpicCapability,
										isTunnelNode;
								if (link.get(5) != null && link.get(5).equalsIgnoreCase("true"))
									routingTableAbility = true;
								else if (link.get(5) != null && link.get(5).equalsIgnoreCase("false"))
									routingTableAbility = false;
								else
									routingTableAbility = null;
								if (link.get(6) != null && link.get(6).equalsIgnoreCase("true"))
									staticAbility = true;
								else if (link.get(6) != null && link.get(6).equalsIgnoreCase("false"))
									staticAbility = false;
								else
									staticAbility = null;
								if (link.get(7) != null && link.get(7).equalsIgnoreCase("true"))
									ospfAbility = true;
								else if (link.get(7) != null && link.get(7).equalsIgnoreCase("false"))
									ospfAbility = false;
								else
									ospfAbility = null;
								if (link.get(8) != null && link.get(8).equalsIgnoreCase("true"))
									isisAbility = true;
								else if (link.get(8) != null && link.get(8).equalsIgnoreCase("false"))
									isisAbility = false;
								else
									isisAbility = null;

								if (link.get(9) != null && link.get(9).equalsIgnoreCase("true"))
									xpicCapability = true;
								else if (link.get(9) != null && link.get(9).equalsIgnoreCase("false"))
									xpicCapability = false;
								else
									xpicCapability = null;

								if (link.get(10) != null && link.get(10).equalsIgnoreCase("true"))
									isTunnelNode = true;
								else if (link.get(10) != null && link.get(10).equalsIgnoreCase("false"))
									isTunnelNode = false;
								else
									isTunnelNode = null;

								CreateIduNodeParameters createIduNodeParameters = new CreateIduNodeParameters(routingTableAbility, staticAbility, ospfAbility, isisAbility, xpicCapability);	createIduNodeParameters.setHasTunnelAbility(isTunnelNode);

								String docketNo = null;
								if (!isAutoImporter && iduTypes != null && link.get(3) != null
										&& iduTypes.containsKey(link.get(3).toUpperCase())
										&& iduTypes.get(link.get(3).toUpperCase()).getTypeCategory() != null
										&& iduTypes.get(link.get(3).toUpperCase()).getTypeCategory()
												.equals(IduTypeCategory.VSAT_IDU.name())) {
									docketNo = link.get(15);
									if (docketNo == null || docketNo.isEmpty()) {
										addError("ucmdb.general.exception.missing.input", Category.UNKNOWN_CATEGORY,
												link.get(0));
										continue;
									}

									if (!docketNo.matches("\\d{4}")) {
										addError("ucmdb.exception.idu.docketNo.format", Category.UNKNOWN_CATEGORY,
												link.get(0));
										continue;
									}

									if (vsatIdusByDocketNo.containsKey(docketNo)) {
										addError("ucmdb.general.exception.duplicate", Category.UNKNOWN_CATEGORY,
												UcmdbI18nManager.getText("ucmdb.docket.no") + docketNo
														+ UcmdbI18nManager.getText("ucmdb.for.idu") + link.get(0));
										continue;
									}
								}

								try {
									
									InvIdu invIdu = new InvIdu();
									invIdu.setName(link.get(1));
									invIdu.setObjectId(link.get(0));
									invIdu.setNeId(link.get(4));
									invIdu.setExternalCode(externalCode);
									invIdu.setPreCfg(preCfg);
									invIdu.setDocketNo(docketNo);
									invIdu.setTypeName(link.get(3));
									invIdu.setVersionId(versionId);
									invIdu.setNetStatus(getDefaultManual(PointElementType.IDU));
									invIdu.setRoutingTableAbility(routingTableAbility);
									invIdu.setStaticRoutingAbility(staticAbility);
									invIdu.setOspfRoutingAbility(ospfAbility);
									invIdu.setIsisRoutingAbility(isisAbility);
									invIdu.setXpicAbility(xpicCapability);
									invIdu.setIsTunnelNode(isTunnelNode);
									IduType iduType = UcmdbServiceProvider.getInstance().getIduTypeService().
											findAnyMatching(
													QIduType.iduType.name.eq(link.get(3))
									)
									.stream()
									.findFirst()
									.orElse(null);
									if(iduType != null) {
										invIdu.setTypeId(iduType.getId());
									}
									invIdu.setTypeCategory(iduType.getTypeCategory());
									invIdu.setSiteObjectId(link.get(2));

									Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
									if (site != null && site.getId() != null)
										invIdu.setSiteId(site.getId());

									if (satteliteCategory != null && satteliteCategory.getId() != null)
										invIdu.setSatelliteCategory(satteliteCategory.getId());

									if (farEndSite != null && farEndSiteObjectId != null)
										invIdu.setFarEndSiteId(farEndSiteObjectId);

//									invIdu.setTypeModel(type.getEqModelfamily());
//									invIdu.setParentId(mdu.getParentId());

									Idu addedObject = null;
									 addedObject = iduService.saveIdu(invIdu, versionId, false);
									if (addedObject != null) {
										generatedId = addedObject.getID_NPT();
										objectName = addedObject.getName();
									}

//									if (iduService.findByObjectIdAndVersionId(link.get(0), versionId) != null
//											&& (iduService.findByObjectIdAndVersionId(link.get(0), versionId)
//													.getId() == null
//													|| iduService.findByObjectIdAndVersionId(link.get(0), versionId)
//															.getId().equals("")))
//										addError("ucmdb.error.handler.idu.successfullyAdded.withUndefinedType",
//												Category.SUCCESSFULLY_ADDED_WITH_UNDEFINED_TYPE, link.get(1));
//									else
//										addError("ucmdb.error.handler.idu.successfullyAdded",
//												Category.SUCCESSFULLY_ADDED, link.get(1));

									if (docketNo != null)
										vsatIdusByDocketNo.put(docketNo, addedObject);
								} catch (UcmdbException e) {
									addError("ucmdb.idu.message.exception", e.getCat(), link.get(1), link.get(3),
											e.getMessage());

									// TODO
//									if (Category.UNDEFINED_TYPE.equals(e.getCat()))
//										ErrorHandler.getInstance().addNewCatalogNeError(link.get(0), link.get(1),
//												PossibleNodeType.IDU, link.get(2), link.get(3), null);
								}
								catch (Exception e) {
									e.printStackTrace();
								}

							} else {
								Idu idu = iduService.findByObjectIdAndVersionId(link.get(0), versionId);

								idu.setObjectId(link.get(0));
								idu.setName(link.get(1));
								idu.setNeId(link.get(4));
								idu.setRoutingTableAbility(Boolean.valueOf(link.get(5)));
								idu.setStaticRoutingAbility(Boolean.valueOf(link.get(6)));
								idu.setOspfRoutingAbility(Boolean.valueOf(link.get(7)));
								idu.setIsisRoutingAbility(Boolean.valueOf(link.get(8)));
								idu.setXpicAbility(Boolean.valueOf(link.get(9)));
								idu.setIsTunnelNode(Boolean.valueOf(link.get(10)));
								idu.setExternalCode(externalCode);
								idu.setPreCfg(preCfg);
								idu.setFarEndSiteId(valueTab[11]);
								idu.setDocketNo(link.get(15));
								idu.setNetStatus(getDefaultManual(PointElementType.IDU));
								idu.setVersionId(versionId);
								Site site_ = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								if (site_ != null && site_.getId() != null)
									idu.setSite(site_.getId());
								
							    farEndSite = UcmdbServiceProvider.getInstance().getSiteService().
							    		findAnyMatching(QSite.site.objectId.eq(link.get(11))
							    		.and(QSite.site.versionId.eq(versionId))
							    )
							    .stream()
							    .findFirst()
							    .orElse(null);
							    if(farEndSite != null && farEndSite.getId() != null) {
							    	idu.setFarEndSiteId(farEndSite.getObjectId());
							    }
								IduType iduType = iduTypeService.findByName(link.get(3));
								if(iduType.getId() != null)
									idu.setType(iduType.getId());

								InvIdu invIdu = new InvIdu();
								invIdu = invIdu.toInvIdu(idu);

								if (idu != null) {

									idu.setName((link.get(1).equals("")) ? idu.getName() : link.get(1));
									if (link.get(2).equals("")) {
										if (idu.getSite() != null) {
											Site site = siteService.findByObjectIdAndVersionId(idu.getSite(),
													versionId);
											invIdu.setSiteObjectId(site.getObjectId());
										}
									} else {
										Site site = siteService.findSiteByObjectId(link.get(2), versionId);
										if (site != null)
											invIdu.setSiteObjectId(site.getObjectId());
									}

									invIdu.setTypeName(link.get(3));

									if (link.get(3).equals("")) {

										IduType nbTypeBean = iduTypeService.loadById(idu.getType());
										if (nbTypeBean != null)
											invIdu.setTypeName(nbTypeBean.getName());

									}

									String docketNo = null;
									if (!isAutoImporter && iduTypes != null && link.get(3) != null
											&& iduTypes.containsKey(link.get(3).toUpperCase())
											&& iduTypes.get(link.get(3).toUpperCase()).getTypeCategory() != null
											&& iduTypes.get(link.get(3).toUpperCase()).getTypeCategory()
													.equals(IduTypeCategory.VSAT_IDU.name())) {
										docketNo = link.get(15);
										if (docketNo == null || docketNo.isEmpty()) {
											addError("ucmdb.general.exception.missing.input", Category.UNKNOWN_CATEGORY,
													link.get(0));
											continue;
										}

										if (!docketNo.matches("\\d{4}")) {
											addError("ucmdb.exception.idu.docketNo.format", Category.UNKNOWN_CATEGORY,
													link.get(0));
											continue;
										}

										if (vsatIdusByDocketNo.containsKey(docketNo) && !(idu.getID_NPT()
												.equals(vsatIdusByDocketNo.get(docketNo).getID_NPT()))) {
											addError("ucmdb.general.exception.duplicate", Category.UNKNOWN_CATEGORY,
													link.get(0));
											continue;
										}
									}

									try {

										iduService.saveIdu(invIdu, versionId, true);

										if (docketNo != null)
											vsatIdusByDocketNo.put(docketNo, idu);
									} catch (UcmdbException e) {
                                          e.printStackTrace(); 
										addError(e.getMessage(), e.getCat());

									} catch (Exception e) {
										addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
									}
								}
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
						addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	private Map<String, IduType> getIduTypesByUpperName() {
		Map<String, IduType> res = new HashMap<>();
		try {
			for (IduType iduType : iduTypeService.findAll())
				res.put(iduType.getName().toUpperCase(), iduType);
		} catch (Exception e) {
			log.error("Error while loading Idu Types");
		}
		return res;
	}

	public Map<String, SatelliteCategory> getSatelliteCategoriesByUpperName() {
		Map<String, SatelliteCategory> res = new HashMap<>();
		try {
			return SatelliteCategory.getSatelliteCategoriesByUpperName(satelliteCategoryService.findAll());
		} catch (Exception e) {
			log.error("Error while loading Sattelite Categories");
		}
		return res;
	}

	public void testIdu(String id, String name, Site aSite, String neId, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";

		message += "\n";
//		message += UcmdbI18nManager.getTextParam("exception.idu.missing.data", name);

		boolean added = true;

		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += I18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (iduService.findByNameAndVersionId(name, versionId) != null) {
			message += UcmdbI18nManager.getText("exception.idu.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}

		if (iduService.findByObjectIdAndVersionId(id, versionId) != null) {
			message += UcmdbI18nManager.getText("exception.idu.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}

		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.IDU);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.IDU);
			cat = Category.MISSING_SITE;
			added = false;
		}

		if (name != null && name.length() > 255) {
			message = UcmdbI18nManager.getText("exception.idu.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (id != null && id.length() > 255) {
			message = UcmdbI18nManager.getText("exception.idu.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}

	public Collection<Idu> getIdusByCategory(String versionId, IduTypeCategory iduTypeCategory) {
		if (versionId == null || iduTypeCategory == null)
			return new ArrayList<>();
		List<IduType> types = iduTypeService.findAnyMatching(QIduType.iduType.typeCategory.isNotNull()
				.and(QIduType.iduType.typeCategory.eq(iduTypeCategory.name())));

		List<Idu> idus = new ArrayList<>();

		for (int i = 0; i < types.size(); i++)
			idus = iduService.findAnyMatching(QIdu.idu.type.eq(types.get(i).toString()));

		return idus;
	}
}