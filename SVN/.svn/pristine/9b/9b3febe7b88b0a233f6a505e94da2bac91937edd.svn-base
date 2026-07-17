package com.nettom.ace.ucmdb.domain.service.common;

import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.model.network.QXDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.XDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.catalog.XdslBoxTypeService;
import com.nettom.ace.ucmdb.domain.service.network.XdslBoxService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class XDSLBoxServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(XDSLBoxServerCsvHandler.class);

	private Map<String, XDSLBox> xDslBoxMapByObjectId = new HashMap<String, XDSLBox>();
	private Map<String, XDSLBox> xDslBoxMapByName = new HashMap<String, XDSLBox>();

	private XdslBoxService xdslBoxService;
	private XdslBoxTypeService xdslBoxTypeService;

	public XDSLBoxServerCsvHandler(Attribute[] attribute, String versionId, XdslBoxService xdslBoxService,
			XdslBoxTypeService xdslBoxTypeService) {
		super(attribute, versionId);
		this.xdslBoxService = xdslBoxService;
		this.xdslBoxTypeService = xdslBoxTypeService;
	}

	@Override
	public void startDocument() {
		super.startDocument();
		for (XDSLBox x : xdslBoxService.findAnyMatching(QXDSLBox.xDSLBox.versionId.eq(versionId))) {
			xDslBoxMapByObjectId.put(x.getObjectId().toLowerCase(), x);
			xDslBoxMapByName.put(x.getName().toLowerCase(), x);
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

		super.line(_cols, _lineNumber);

		if (valueTab != null) {
			try {
				String id = valueTab[0];
				String name = valueTab[1];
				String siteId = valueTab[2];
				String typeName = valueTab[3];

				if ((id == null || id.trim().isEmpty()) && (name == null || name.trim().isEmpty()))
					return;
//
//				if (xdslBoxService.countAnyMatching(
//						QXDSLBox.xDSLBox.versionId.eq(versionId).and(QXDSLBox.xDSLBox.name.eq(name))) > 0) {
//					ucmdbErrorImportLines.add(fillErrorMessageLine("ucmdb.exception.item.already.exist",
//							Category.MISSING_TYPE, _lineNumber, name));
//					return;
//				}


				InvSite site = null;
				if (siteId != null && !siteId.trim().isEmpty())
					site = UcmdbServiceProvider.getInstance().getInvSiteService().findByObjectIdAndVersionId(siteId, versionId);
				
				XdslBoxType type = null;
				if (typeName != null && !typeName.trim().isEmpty())
					type = xdslBoxTypeService.findXdslBoxTypeByName(typeName);

				XDSLBox existingBox = xDslBoxMapByObjectId.get(id.trim().toLowerCase());

				if (existingBox == null) {
					boolean isValid = true;

					if (site == null) {
						isValid = false;
						addError("ucmdb.exception.xdsl_box.shouldhave.site",
								Category.MISSING_SITE, _lineNumber, siteId, id);
						return;
					}

					if (type == null) {
						isValid = false;
						addError("ucmdb.exception.type.undefined.xdsl_box",
								Category.MISSING_TYPE, _lineNumber, typeName, id);
						return;
					}

					XDSLBox existingBoxByName = xDslBoxMapByName.get(name.trim().toLowerCase());

					if (existingBoxByName != null) {
						isValid = false;
						addError("ucmdb.exception.xdsl_box.same.nameOrId",
								Category.DUPLICATED, _lineNumber, id, name);
						return;
					}

					if (isValid) {
						try {
							InvXDSLBox invXDSLBox = new InvXDSLBox();
							invXDSLBox.setObjectId(id);
							invXDSLBox.setName(name);
							invXDSLBox.setType(type);
							invXDSLBox.setInvSite(site);
							invXDSLBox.setNetStatus(getDefaultManual(PointElementType.XDSL_BOX));
							invXDSLBox.setVersionId(versionId);

							XDSLBox addedObject = xdslBoxService.saveXdslBox(invXDSLBox, versionId, true);

							xDslBoxMapByObjectId.put(addedObject.getObjectId().toLowerCase(), addedObject);
							xDslBoxMapByName.put(addedObject.getName().toLowerCase(), addedObject);

//							addError(
//									"ucmdb.error.handler.xdsl_box.successfullyAdded", Category.SUCCESSFULLY_ADDED, _lineNumber, name, addedObject.getName()));
						} catch (UcmdbException e) {
							addError(e.getMessage() + " " + e.getCat(), _lineNumber);
						} catch (Exception e) {
							log.error(e.getMessage(), e);
							addError(name + ": " + e.getMessage(),
									Category.UNKNOWN_CATEGORY, _lineNumber);
						}
					}
				} else {
					if (site == null)
						site = UcmdbServiceProvider.getInstance().getInvSiteService()
						.findByIdAndVersionId(existingBox.getSite(), versionId);
					if (type == null)
						type = xdslBoxTypeService.loadById(existingBox.getType());

					XDSLBox existingBoxByName = xDslBoxMapByName.get(name.trim().toLowerCase());

					if (existingBoxByName != null && !existingBoxByName.equals(existingBox))
						addError("ucmdb.exception.xdsl_box.same.nameOrId",
								Category.DUPLICATED, _lineNumber, id, name);

					try {
						String oldName = existingBox.getName();

						InvXDSLBox invXDSLBox = new InvXDSLBox();
						invXDSLBox = invXDSLBox.toInvXDSLBox(existingBox);
						
						invXDSLBox.setType(type);
						invXDSLBox.setInvSite(site);
						invXDSLBox.setName(name);
						invXDSLBox.setVersionId(versionId);
						invXDSLBox.setNetStatus(getDefaultManual(PointElementType.XDSL_BOX));
						
						XDSLBox addedObject = xdslBoxService.saveXdslBox(invXDSLBox, versionId,true);

						XDSLBox editedBox = xDslBoxMapByName.remove(oldName.toLowerCase());
						xDslBoxMapByName.put(editedBox.getName().toLowerCase(), editedBox);
					} catch (UcmdbException e) {
						addError(e.getMessage() + " " + e.getCat(), _lineNumber);
					} catch (Exception e) {
						log.error(e.getMessage(), e);
						addError(name + ": " + e.getMessage(), Category.UNKNOWN_CATEGORY);
					}
				}
			}

			catch (Exception e) {
				addError(
						"Error while parsing line: " + _lineNumber + ": " + e.getMessage() + "\n", _lineNumber);
				log.error(e.getMessage(), e);
			}
		}
	}

	@Override
	public void endDocument() {
		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}
}
