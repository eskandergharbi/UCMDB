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
import com.nettom.ace.ucmdb.domain.model.catalog.MduType;
import com.nettom.ace.ucmdb.domain.model.network.MDU;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMdu;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.MduTypeService;
import com.nettom.ace.ucmdb.domain.service.network.MduService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MduServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(MduServerCsvHandler.class);

	private SiteService siteService;
	private MduService mduService;
	private MduTypeService mduTypeService;

	public MduServerCsvHandler(Attribute[] attribute, String versionId, MduTypeService mduTypeService,
			SiteService siteService, MduService mduService) {
		super(attribute, versionId);
		this.mduTypeService = mduTypeService;
		this.siteService = siteService;
		this.mduService = mduService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String id = valueTab[0];
				String name = valueTab[1];
				String siteid = valueTab[2];
				Site aSite = siteService.findByObjectIdAndVersionId(siteid, versionId);
				String type = valueTab[3];
				String exchangeCode = valueTab[4];

				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
//
//				MduType mduType = mduTypeService.findMduTypeByName(type);
//
//				if (mduType == null) {
//					addError("ucmdb.exception.type.null.mdu.type",
//							Category.MISSING_TYPE, _lineNumber, type));
//					return;
//				}
//
//				Site site = siteService.findByObjectIdAndVersionId(siteid, versionId);
//
//				if (site == null) {
//					addError("ucmdb.exception.type.null.site",
//							Category.MISSING_SITE, _lineNumber, siteid));
//					return;
//				}

				if (mduService.findByObjectIdAndVersionId(id, versionId) == null) {
					if (aSite == null) {
						isOk = false;
						addError("exception.mdu.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteid, id);
						return;
					} else {
						try {
							testMdu(id, name, aSite, versionId);
						} catch (UcmdbException e) {
							isOk = false;
							addError(e.getMessage(), e.getCat(), _lineNumber);
							return;
						}
					}
					result = isOk && test(id, name, message);
				}
				if (!result && isOk) {
					addError("error.handler.mdu.alreadyExist",
							Category.NE_AlREADY_EXIST, _lineNumber, id, name);
					return;
				} else {
					List<String> Mdu = new ArrayList<String>();
					Mdu.add(0, id);
					Mdu.add(1, name);
					Mdu.add(2, siteid);
					Mdu.add(3, type);
					Mdu.add(4, exchangeCode);
					lineList.add(Mdu);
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
						MDU mdu = mduService.findByObjectIdAndVersionId(link.get(0), versionId);
						if (mdu == null) {
							String generatedId = "";
							String objectName = "";
							try {
								Site site = siteService.findByObjectIdAndVersionId(link.get(2), versionId);
								MDU mduView = new MDU(link.get(0), link.get(1), link.get(2), link.get(3), null);
								MduType mduType = mduTypeService.findMduTypeByName(mduView.getType());

								mdu = mduView;
								mdu.setVersionId(versionId);
								mdu.setExchangeCode(link.get(4));

								InvMdu invMdu = new InvMdu();
								invMdu.setName(mdu.getName());
								invMdu.setObjectId(mdu.getObjectId());
								invMdu.setSubNetStatus(mdu.getSubNetStatus());
								invMdu.setNetStatusName(mdu.getNetStatus());
								invMdu.setVersionId(mdu.getVersionId());
								invMdu.setTypeName(mduType.getName());
								invMdu.setTypeId(mduType.getId());
								invMdu.setExternalCode(mdu.getExternalCode());
								invMdu.setSiteObjectId(site.getObjectId());
								invMdu.setSiteId(site.getId());
								invMdu.setExchangeCode(mdu.getExchangeCode());
								invMdu.setParentId(mdu.getParentId());
								invMdu.setNetStatus(getDefaultManual(PointElementType.MDU));

								MDU addedObject = mduService.saveMdu(invMdu, false, versionId);

								if (addedObject != null) {
									generatedId = addedObject.getID_NPT();
									objectName = addedObject.getName();
								}

//								addError(
//										"error.handler.mdu.successfullyAdded", Category.SUCCESSFULLY_ADDED, link.get(1)), generatedId, objectName));
//								return;
							} catch (UcmdbException e) {
								addError(e.getMessage(), e.getCat());
								// TODO
//								if(Category.UNDEFINED_TYPE.equals(e.getCat()))
//									addError(e.getMessage(), e.getCat()));
								return;
							} catch (Exception ex) {
								addError(ex.getMessage(), Category.UNKNOWN_CATEGORY);
								log.error(ex.getMessage(), ex);
								return;
							}
						} else {
							InvSite site = null;
							String[] data = new String[4];
							data[0] = link.get(0);
							data[1] = (link.get(1).equals("")) ? mdu.getName() : link.get(1);
							data[2] = "";

							if (link.get(2).equals("")) {
								if (mdu.getSite() != null) {
									data[2] = mdu.getSite();
									site = UcmdbServiceProvider.getInstance().getInvSiteService()
											.findByObjectIdAndVersionId(mdu.getSite(), versionId);
								}
							} else {
								site = UcmdbServiceProvider.getInstance().getInvSiteService()
										.findByObjectIdAndVersionId(link.get(2), versionId);
								if (site != null)
									data[2] = site.getObjectId();
							}

							data[3] = link.get(3);

							if (link.get(3).equals("")) {
								MduType nbTypeBean = mduTypeService.loadById(mdu.getType());

								if (nbTypeBean != null)
									data[3] = nbTypeBean.getName();
							}

							try {
								MduType type = mduTypeService.findMduTypeByName(data[3]);
								
								InvMdu invMdu = new InvMdu();
								invMdu.setId(mdu.getId());
								invMdu.setObjectId(data[0]);
								invMdu.setName(data[1]);
								invMdu.setSubNetStatus(mdu.getSubNetStatus());
								invMdu.setNetStatus(mdu.getNetStatus());
								invMdu.setNetStatusName(mdu.getNetStatus());
								invMdu.setVersionId(mdu.getVersionId());
								invMdu.setExternalCode(mdu.getExternalCode());
								invMdu.setExchangeCode(link.get(4));
								invMdu.setParentId(mdu.getParentId());
								invMdu.setInvSite(site);
								invMdu.setType(type);
								
								mduService.saveMdu(invMdu, true, versionId);
								mdu.getNptView().setNetStatus(getDefaultManual(PointElementType.MDU));
							} catch (UcmdbException e) {
								addError(e.getMessage(), e.getCat());
								// TODO
//								if(Category.UNDEFINED_TYPE.equals(e.getCat()))
//									ErrorHandler.getInstance().addNewCatalogNeError(link.get(0),link.get(1), PossibleNodeType.MDU, link.get(2), link.get(3), mdu.getTypeCategory()!=null?mdu.getTypeCategory().name():null);
								return;
							} catch (Exception ex) {
								addError(ex.getMessage(), Category.UNKNOWN_CATEGORY);
								log.error(ex.getMessage(), ex);
								return;
							}
						}
					}
				} catch (Exception e) {
					log.error(e.getMessage(), e);
				}
			}
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testMdu(String objectId, String name, Site aSite, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.mdu.missing.data", name);
		boolean added = true;

		if (name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (mduService.findByNameAndVersionId(name, versionId) != null) {
			message += UcmdbI18nManager.getText("exception.mdu.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}

		if (mduService.findByObjectIdAndVersionId(objectId, versionId) != null) {
			message += UcmdbI18nManager.getText("exception.mdu.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}

		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.MDU);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (siteService.findByIdAndVersionId(aSite.getID_NPT(), versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.MDU);
			cat = Category.MISSING_SITE;
			added = false;
		}

		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("exception.mdu.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (objectId != null && objectId.length() > 100) {
			message = UcmdbI18nManager.getText("exception.mdu.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			e.setCat(cat);
			throw e;
		}
	}

}