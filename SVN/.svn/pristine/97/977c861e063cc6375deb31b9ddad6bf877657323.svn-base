package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.OntType;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.domain.service.network.OntService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class OntServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(OntServerCsvHandler.class);

	private OntService ontService = UcmdbServiceProvider.getInstance().getOntService();

	public OntServerCsvHandler(Attribute[] attribute, String versionId, OntService ontService) {
		super(attribute, versionId);
	}

	public Map<String, ONT> ontsByObjectId = new HashMap<>();
	public Map<String, ONT> ontsByName = new HashMap<>();

	@Override
	public void startDocument() {
		super.startDocument();
		for (ONT ont : ontService.findOntByVersionId(versionId)) {
			ontsByObjectId.put(ont.getObjectId().toLowerCase(), ont);
			ontsByName.put(ont.getName().toLowerCase(), ont);
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String objectId = valueTab[0];
				String name = valueTab[1];
				String siteid = valueTab[2];
				String typeName = valueTab[3];
				String exchangeCode = valueTab[4];

				boolean isOk = true;

				if (objectId == null || objectId.trim().isEmpty()) {
					addError("ucmdb.exception.ont.missing.id", Category.MISSING_TYPE, _lineNumber);
					return;
				}
				ONT existingOnt = ontsByObjectId.get(objectId.trim().toLowerCase());

				Site aSite = null;
				if (siteid != null && !siteid.trim().isEmpty())
					aSite = UcmdbServiceProvider.getInstance().getSiteService().findSiteByObjectId(siteid, versionId);

				OntType typeBean = null;
				if (typeName != null && !typeName.trim().isEmpty())
					typeBean = UcmdbServiceProvider.getInstance().getOntTypeService().findOntTypeByName(typeName);

				if (existingOnt == null) {
					if (aSite == null) {
						isOk = false;
						addError("ucmdb.ont.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteid, objectId);
					}

					if (name == null || name.trim().isEmpty()) {
						isOk = false;
						addError("ucmdb.ont.should.have.name",
								Category.MISSING_DATA, _lineNumber, objectId);
					} else {
						ONT existingOntByName = ontsByName.get(name.trim().toLowerCase());
						if (existingOntByName != null) {
							isOk = false;
							addError("ucmdb.ont.same.nameOrId",
									Category.DUPLICATED, _lineNumber, objectId, name);
						}
					}

					if (typeBean == null) {
						isOk = false;
						addError("ucmdb.ont.shouldhave.type",
								Category.MISSING_SITE, _lineNumber, objectId);
					}

					if (isOk) {
						try {
							InvOnt xdslBean = new InvOnt();
							xdslBean.setVersionId(versionId);
							xdslBean.setObjectId(objectId);
							xdslBean.setName(name);
							xdslBean.setSiteId(aSite.getId());
							xdslBean.setType(typeBean);
							xdslBean.setNetStatus(getDefaultManual(PointElementType.ONT));
							xdslBean.setExcCode(exchangeCode);
							ONT addedObject = ontService.saveOnt(xdslBean, versionId, true);

							ontsByObjectId.put(addedObject.getObjectId().toLowerCase(), addedObject);
							ontsByName.put(addedObject.getName().toLowerCase(), addedObject);

						} catch (UcmdbException e) {
							addError("ucmdb.ont.import.error", e.getCat(),
									_lineNumber, e.getMessage());
						} catch (Exception e) {
							log.error(e.getMessage(), e);
							addError("ucmdb.ont.import.error",
									Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
						}
					}

				} else {
					if (aSite == null)
						aSite = UcmdbServiceProvider.getInstance().getSiteService()
								.findByIdAndVersionId(existingOnt.getSite(), versionId);
					if (typeBean == null) {
						typeBean = UcmdbServiceProvider.getInstance().getOntTypeService()
								.loadById(existingOnt.getType());
					}

					if (name == null || name.trim().isEmpty()) {
						name = existingOnt.getName();
					} else {
						ONT existingOntByName = ontsByName.get(name.trim().toLowerCase());
						if (existingOntByName != null && !existingOntByName.equals(existingOnt)) {
							isOk = false;
							addError("ucmdb.ont.same.nameOrId",
									Category.DUPLICATED, _lineNumber, objectId, name);
						}
					}

					try {
						String oldName = existingOnt.getName();
						InvOnt ont = new InvOnt(existingOnt.getID_NPT(), versionId, typeBean.toString(),
								aSite.getNptView().toString(), name, objectId);
						InvOnt ontBean = ont;
						ontBean.setVersionId(versionId);
						ontBean.setSiteId(aSite.getId());
						ontBean.setType(typeBean);
						ontBean.setExcCode(exchangeCode);
						ontBean.setNetStatus(getDefaultManual(PointElementType.ONT));
						ontService.saveOnt(ontBean, versionId, true);
						ONT editONTBean = ontsByName.remove(oldName);
						ontsByName.put(name, editONTBean);
					} catch (UcmdbException e) {
						addError(e.getMessage(), e.getCat(), _lineNumber);

					} catch (Exception e) {
						log.error(e.getMessage(), e);
						addError("ucmdb.ont.import.error",
								Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
					}

				}
			} catch (Exception e) {
				log.error(e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

}
