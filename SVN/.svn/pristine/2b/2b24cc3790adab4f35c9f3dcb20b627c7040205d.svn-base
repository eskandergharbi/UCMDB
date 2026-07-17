package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.SRanControllerType;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.threeg.SRanController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.service.SRanControllerService;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.SRanControllerTypeService;

public class SRanControllerServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(SRanControllerServerCsvHandler.class);

	private SiteService siteService;
	private SRanControllerService sRanControllerService;
	private SRanControllerTypeService sRanControllerTypeService;

	public SRanControllerServerCsvHandler(Attribute[] attributes, String versionId, SiteService siteService,
			SRanControllerService sRanControllerService, SRanControllerTypeService sRanControllerTypeService) {
		super(attributes, versionId);
		this.siteService = siteService;
		this.sRanControllerService = sRanControllerService;
		this.sRanControllerTypeService = sRanControllerTypeService;
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {

			try {

				String objId = valueTab[0];
				String name = valueTab[1];
				String siteid = valueTab[2];
				String type = valueTab[3];

				Site aSite = siteService.findSiteByObjectId(siteid, versionId);

				StringBuffer message = new StringBuffer();
				boolean result = true;
				boolean isOk = true;

				SRanController sRanControllerBean = sRanControllerService.findByObjectIdAndVersionId(objId, versionId);
				if (null == sRanControllerBean) {

					if (aSite == null) {
						isOk = false;
						addError("ucmdb.exception.sranc.site.notFound", Category.MISSING_SITE);
					} else {
						try {
							testSRanController(objId, name, type, aSite, versionId);
						} catch (UcmdbException e) {
							isOk = false;
							addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
						}
					}
					result = isOk && test(objId, name, message);
				}

				if (!result && isOk)
					addError("ucmdb.error.handler.sranc.exist", Category.NE_AlREADY_EXIST, objId, name);

				if (result) {
					List<String> sRanController = new ArrayList<String>();
					sRanController.add(0, objId);
					sRanController.add(1, name);
					sRanController.add(2, siteid);
					sRanController.add(3, type);
					lineList.add(sRanController);
				}

			} catch (Exception e) {
				log.error("Error in 'line' method for SRanController !!", e);
			}
		}
	}

	/**
	 * 
	 */
	@Override
	public void endDocument() {

		if (lineList.isEmpty())
			return;

		try {

			int lineListSize = lineList.size();
			for (int i = 0; i < lineListSize; i++) {

				List<String> sRanControllerStr = lineList.get(i);

				if (sRanControllerStr != null) {

					String objId = sRanControllerStr.get(0);
					String name = sRanControllerStr.get(1);
					String siteid = sRanControllerStr.get(2);
					String type = sRanControllerStr.get(3);

					SRanController sRancBean = sRanControllerService.findByObjectIdAndVersionId(objId, versionId);
					if (null == sRancBean) {

						try {

							SRanController sRanController = new SRanController();
							sRanController.setObjectId(name);
							sRanController.setName(name);
							sRanController.setVersionId(versionId);
							Site siteBean = siteService.findSiteByObjectId(siteid, versionId);
							if (siteBean != null)
								sRanController.setSite(siteBean.getNptView().getObjectId());

							SRanControllerType sRanctype = sRanControllerTypeService.findByName(type);
							if (sRanctype != null)
								sRanController.setType(sRanctype.getName());

							sRancBean = sRanController;
							sRancBean.setVersionId(versionId);

							InvSRanController invSRanController = new InvSRanController();
							invSRanController.toInvSRanController(sRancBean);
							invSRanController.setSiteObjectId(siteid);
							invSRanController.setSiteName(siteBean.getName());

							sRancBean = sRanControllerService.saveSRanController(invSRanController, versionId, false);

							String generatedId = sRancBean.getID_NPT();
							String objectName = sRancBean.getName();

							addError("ucmdb.error.handler.sranc.successfullyAdded", Category.SUCCESSFULLY_ADDED, name);
						} catch (UcmdbException e) {
							addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
						}
					} else {

						if (!siteid.isEmpty()) {
							Site site = siteService.findSiteByObjectId(siteid, versionId);
							if (site != null)
								sRancBean.setSite(site.getObjectId());
						}

						if (type.isEmpty()) {
							SRanControllerType sRancTypeBean = sRanControllerTypeService
									.findByName(sRancBean.getType());
							if (sRancTypeBean != null)
								type = sRancTypeBean.getName();
						}

						try {
							name = name.isEmpty() ? sRancBean.getName() : name;

							sRancBean.setObjectId(objId);
							sRancBean.setName(name);
							sRancBean.getNptView().setNetStatus(getDefaultManual(PointElementType.SRAN_Controllor));

							InvSRanController invSRanController = new InvSRanController();
							invSRanController.setName(sRancBean.getName());
							invSRanController.setVersionId(sRancBean.getVersionId());
							invSRanController.setNetStatus(sRancBean.getNetStatus());
							invSRanController.setObjectId(sRancBean.getObjectId());
							invSRanController.setTypeId(sRancBean.getType());
							invSRanController.setSiteObjectId(siteid);
							invSRanController.setSiteName(sRancBean.getName());

							sRanControllerService.saveSRanController(invSRanController, versionId, true);
						} catch (UcmdbException e) {
							addError(e.getMessage(), Category.UNKNOWN_CATEGORY);
						}
					}
				}
			}
		} catch (Exception e) {
			throw new RuntimeException(e);
		}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public SRanControllerType testSRanController(String id, String name, String type, Site siteB, String versionId)
			throws UcmdbException {

		Category cat = null;
		String message = "";

		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.sranc.missing.data", name);

		boolean added = true;

		if (name == null || name.trim().isEmpty() || id == null || id.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("exception.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}

		if (sRanControllerService.findByNameAndVersionId(name, versionId) != null) {
			message = UcmdbI18nManager.getText("exception.sranc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}

		if (sRanControllerService.findByObjectIdAndVersionId(id, versionId) != null) {
			message = UcmdbI18nManager.getText("exception.sranc.same.nameOrId");
			cat = Category.SAME_DATA;
			added = false;
		}

		if (siteB == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.SRanController);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (siteService.findByIdAndVersionId(siteB.getID_NPT(), versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(siteB.getObjectId(), name, NeTypes.SRanController);
			cat = Category.MISSING_SITE;
			added = false;
		}
		if (name != null && name.length() > 100) {
			message = I18nManager.getText("exception.sranc.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (id != null && id.length() > 100) {
			message = I18nManager.getText("exception.sranc.id.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}

		SRanControllerType sRancTypeBean = sRanControllerTypeService.findByName(type);
		if (null == sRancTypeBean) {
			UcmdbException e = new UcmdbException(I18nManager.getTextParam("exception.sranc.type.undefined", type, id));
			e.setCat(Category.UNDEFINED_TYPE);
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message + ": " + name + "/ " + id);
			e.setCat(cat);
			throw e;
		}

		return sRancTypeBean;
	}
}