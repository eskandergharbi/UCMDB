package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.MultiTechnologyAccessType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.MultiTechnologyAccessService;
import com.nettom.ace.ucmdb.domain.service.catalog.MultiTechnologyAccessTypeService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class MtaServerCsvHandler extends ServerCsvHandler {

	private MultiTechnologyAccessService multiTechnologyAccessService;
	private MultiTechnologyAccessTypeService multiTechnologyAccessTypeService;

	public MtaServerCsvHandler(Attribute[] attribute, String versionId,
			MultiTechnologyAccessService multiTechnologyAccessService,
			MultiTechnologyAccessTypeService multiTechnologyAccessTypeService) {
		super(attribute, versionId);

		this.multiTechnologyAccessService = multiTechnologyAccessService;
		this.multiTechnologyAccessTypeService = multiTechnologyAccessTypeService;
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
				String exchangeCode = valueTab[4];

				Site aSite = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteid,
						versionId);
				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;
				if (multiTechnologyAccessService.findByObjectIdAndVersionId(id, versionId) == null) {
					if (aSite == null) {
						isOk = false;
						addError("ucmdb.exception.multiTechnologyAccess.shouldhave.site",
										Category.MISSING_SITE, _lineNumber);
					} else {
						try {
							testMultiTechnologyAccess(id, name, aSite, versionId);
						} catch (UcmdbException e) {
							isOk = false;
							message.append(e.getMessage());
							addError("ucmdb.exception.multiTechnologyAccess.importerror",
											e.getCat(), _lineNumber, e.getMessage());
						}
					}
					result = isOk && test(id, name, message);
				}
				if (!result && isOk)
					addError("ucmdb.error.handler.multiTechnologyAccess.alrt",
							Category.NE_AlREADY_EXIST, _lineNumber, id, name);

				if (result == false)
					addError("ucmdb.exception.multiTechnologyAccess.importerror",
							_lineNumber, message.toString());
				else {
					List<String> MultiTechnologyAccess = new ArrayList<String>();
					MultiTechnologyAccess.add(0, id);
					MultiTechnologyAccess.add(1, name);
					MultiTechnologyAccess.add(2, siteid);
					MultiTechnologyAccess.add(3, type);
					MultiTechnologyAccess.add(4, exchangeCode);
					lineList.add(MultiTechnologyAccess);
				}
			} catch (Exception e) {
				addError("ucmdb.exception.multiTechnologyAccess.importerror",
						_lineNumber, e.getMessage());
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
						String id = link.get(0);
						String name = link.get(1);
						String siteid = link.get(2);
						String type = link.get(3);
						String exchangeCode = link.get(4);

						InvMultiTechnologyAccess multiTechnologyAccess = UcmdbServiceProvider.getInstance()
								.getInvMultiTechnologyAccessService().findByObjectIdAndVersionId(id, versionId);
						if (multiTechnologyAccess == null) {
							String generatedId = "";
							String objectName = "";
							try {
								Site site = UcmdbServiceProvider.getInstance().getSiteService()
										.findSiteByObjectId(siteid, versionId);
								InvMultiTechnologyAccess multiTechnologyAccessView = new InvMultiTechnologyAccess();
								multiTechnologyAccessView.setVersionId(versionId);
								multiTechnologyAccessView.setSiteId(site.getId());
								multiTechnologyAccessView.setSiteName(site.getName());
								multiTechnologyAccessView.setName(name);
								multiTechnologyAccessView.setObjectId(id);
								multiTechnologyAccessView
										.setNetStatus(getDefaultManual(PointElementType.MultiTechnologyAccess));
								multiTechnologyAccess = multiTechnologyAccessView;// new
																					// MultiTechnologyAccess(versionService.getVersion(versionId).getIdVersion()
																					// ,
																					// multiTechnologyAccessView.getId());
								multiTechnologyAccess.setExchangeCode(exchangeCode);
								multiTechnologyAccess.setVersionId(versionId);

								MultiTechnologyAccessType mType = multiTechnologyAccessTypeService.findByName(type);
								multiTechnologyAccess.setType(mType);

								multiTechnologyAccessService.saveMta(multiTechnologyAccess, versionId, true);

							} catch (UcmdbException e) {
								addError("ucmdb.exception.multiTechnologyAccess.importerror",
												e.getCat(), e.getMessage());
//								TODO
//								if (Category.UNDEFINED_TYPE.equals(e.getCat()))
//									ErrorHandler.getInstance().addNewCatalogNeError(link.get(0), link.get(1), PossibleNodeType.MultiTechnologyAccess, link.get(2), link.get(3), null);
							}
						} else {

							InvSite site = null;
							MultiTechnologyAccessType mType = null;
							if (multiTechnologyAccess != null) {
								String[] data = new String[4];
								data[0] = id;
								data[1] = (name.equals("")) ? multiTechnologyAccess.getName() : name;
								data[2] = "";
								if (siteid.equals("")) {
									if (multiTechnologyAccess.getInvSite() != null) {
										data[2] = multiTechnologyAccess.getSiteObjectId();
										site = multiTechnologyAccess.getInvSite();
									}
								} else {
									site = UcmdbServiceProvider.getInstance().getInvSiteService()
											.findByObjectIdAndVersionId(link.get(2), versionId);
									if (site != null)
										data[2] = site.getObjectId();

								}
								data[3] = type;

								if (type.equals("")) {
									NodeType nbTypeBean = multiTechnologyAccess.getType();

									if (nbTypeBean != null)
										data[3] = nbTypeBean.getName();

								}

								try {
									mType = multiTechnologyAccessTypeService.findByName(data[3]);
									InvMultiTechnologyAccess o = new InvMultiTechnologyAccess();
									o.setId(multiTechnologyAccess.getId());
									o.setObjectId(data[0]);
									o.setName(data[1]);
									o.setInvSite(site);
									o.setExchangeCode(exchangeCode);

									multiTechnologyAccess.setType(mType);

									o.setType(mType);

									o.setNetStatus(getDefaultManual(PointElementType.MultiTechnologyAccess));
									multiTechnologyAccessService.saveMta(o, versionId, true);
								} catch (UcmdbException e) {
									addError("ucmdb.exception.multiTechnologyAccess.importerror",
													e.getCat(), e.getMessage());
									// TODO
//									if (Category.UNDEFINED_TYPE.equals(e.getCat()))
//										ErrorHandler.getInstance().addNewCatalogNeError(link.get(0), link.get(1), PossibleNodeType.MultiTechnologyAccess, link.get(2), link.get(3), null);
								} catch (Exception e) {
									addError("ucmdb.exception.multiTechnologyAccess.importerror",
													Category.UNKNOWN_CATEGORY, e.getMessage());
								}
							}
						}
					}
				} catch (Exception e) {
					addError("ucmdb.exception.multiTechnologyAccess.importerror",
							Category.UNKNOWN_CATEGORY, e.getMessage());
				}
			}
		}
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testMultiTechnologyAccess(String objectId, String name, Site aSite, String versionId)
			throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("ucmdb.exception.multiTechnologyAccess.missing.data", name);
		boolean added = true;
		if (name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if (multiTechnologyAccessService.MultiTechnologyAccessExists(versionId, name, objectId)) {
			message += UcmdbI18nManager.getText("ucmdb.exception.multiTechnologyAccess.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}
		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.MULTI_TECHNOLOGY_ACCESS);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (UcmdbServiceProvider.getInstance().getSiteService().findByIdAndVersionId(aSite.getID_NPT(),
				versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name,
					NeTypes.MULTI_TECHNOLOGY_ACCESS);
			cat = Category.MISSING_SITE;
			added = false;
		}

		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.multiTechnologyAccess.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (objectId != null && objectId.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.exception.multiTechnologyAccess.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (!added) {
			addError("ucmdb.exception.multiTechnologyAccess.importerror", cat, message);
		}
	}

}
