package com.nettom.ace.ucmdb.domain.service.common;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class OpticalSplitterServerCsvHandler extends ServerCsvHandler {

	private static final Log log = LogFactory.getLog(OpticalSplitterServerCsvHandler.class);

	private Set<String> opsParentTypes;

//	private NetworkElementCache<Exchange> exchangeCache;
//	private NetworkElementCache<Odf> odfCache;
//	private NetworkElementCache<Odf> apCache;
//	private NetworkElementCache<OpticalSplitterType> osTypeCache;

	private OpticalSplitterService opticalSplitterService = UcmdbServiceProvider.getInstance()
			.getOpticalSplitterService();

	public OpticalSplitterServerCsvHandler(Attribute[] attribute, String versionId,
			OpticalSplitterService opticalSplitterService) {
		super(attribute, versionId);
		this.opticalSplitterService = opticalSplitterService;
	}

	@Override
	public void startDocument() {
		super.startDocument();

//		exchangeCache = new NetworkElementCache<>(Exchange::getCode, Exchange::getName);
//		exchangeCache.init(NepServices.getVersionService().getExchanges(versionId));
//		
//		odfCache = new NetworkElementCache<>(Odf::getName, Odf::getObjectId);
//		odfCache.init(NepServices.getVersionService().getOdfByCategory(versionId, FiberDistributionCategoryType.ODF));
//		
//		apCache = new NetworkElementCache<>(Odf::getName, Odf::getObjectId);
//		apCache.init(NepServices.getVersionService().getOdfByCategory(versionId, FiberDistributionCategoryType.AP));
//		
//		osTypeCache = new NetworkElementCache<>(OpticalSplitterType::getName, OpticalSplitterType::getName);
//		osTypeCache.init(NepServices.getCatalogViewService().getOpticalSplitterTypes());
//		
		opsParentTypes = Stream.of(OspParentType.EXCHANGE.toString().toUpperCase(),
				OspParentType.ODF.toString().toUpperCase(), OspParentType.AP.toString().toUpperCase())
				.collect(Collectors.toSet());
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
				String parentTypeName = valueTab[4];
				String parentName = valueTab[5];
				String exchangeCode = valueTab[6];
				String code = valueTab[7];
				String code2 = valueTab[8];

				if (id == null || id.trim().isEmpty()) {
					addError("ucmdb.opticalsplitter.import.missing_mandatory_attribute",
									Category.VALIDATION_FAILED, "ID", name);
					return;// ignore line
				}

				if (name == null || name.trim().isEmpty()) {
					addError("ucmdb.opticalsplitter.import.missing_mandatory_attribute",
									Category.VALIDATION_FAILED, "Name", id);
					return;// ignore line
				}

				if (exchangeCode == null || exchangeCode.trim().isEmpty()) {
					addError("ucmdb.exchange.mandatory",
							Category.VALIDATION_FAILED, "Optical Splitter", id);
					return;
				}

				Exchange exc = UcmdbServiceProvider.getInstance().getExchangeService().findByName(exchangeCode); // or

				if (exc == null) {
					addError("ucmdb.opticalsplitter.import.exchange.notexisting",
							Category.VALIDATION_FAILED, exchangeCode, id);
					return;
				}

				if (parentTypeName != null && !parentTypeName.isEmpty()
						&& (parentName == null || parentName.isEmpty())) {
					addError("ucmdb.opticalsplitter.import.parentName.missing",
							Category.VALIDATION_FAILED, id);
					parentTypeName = null;
					parentName = null;
				}

				if (parentName != null && !parentName.isEmpty()
						&& (parentTypeName == null || parentTypeName.isEmpty())) {
					addError("ucmdb.opticalsplitter.import.parentType.missing",
							Category.VALIDATION_FAILED, id);
					parentTypeName = null;
					parentName = null;
				}

				if (parentTypeName != null && !parentTypeName.isEmpty()
						&& !opsParentTypes.contains(parentTypeName.toUpperCase())) {
					addError("ucmdb.opticalsplitter.import.parenttype.notmatching",
									Category.VALIDATION_FAILED, parentTypeName, id);
					parentTypeName = null;
					parentName = null;
				}

				String parentId = null;
				OspParentType parentType = null;

				if (parentName != null && !parentName.isEmpty()) {
					if (OspParentType.EXCHANGE.equals(OspParentType.valueOfString(parentTypeName))) {
						Exchange exchange = UcmdbServiceProvider.getInstance().getExchangeService()
								.findByName(exchangeCode); // or object id

						if (exchange == null)
							addError("ucmdb.opticalsplitter.import.missing.parent",
											Category.VALIDATION_FAILED, parentTypeName, parentName, id);
						else {
							parentId = exchange.getId();
							parentType = OspParentType.EXCHANGE;
						}
					}

					else if (OspParentType.ODF.equals(OspParentType.valueOfString(parentTypeName))) {
						Odf parentOdf = UcmdbServiceProvider.getInstance().getOdfService()
								.findByNameOrObjectId(parentName);

						if (parentOdf == null)
							addError("ucmdb.opticalsplitter.import.missing.parent",
											Category.VALIDATION_FAILED, parentTypeName, parentName, id);
						else {
							parentId = parentOdf.getId();
							parentType = OspParentType.ODF;
						}
					}

					else if (OspParentType.AP.equals(OspParentType.valueOfString(parentTypeName))) {
						Odf parentAp = UcmdbServiceProvider.getInstance().getOdfService()
								.findByNameOrObjectId(parentName);

						if (parentAp == null)
							addError("ucmdb.opticalsplitter.import.missing.parent",
											Category.VALIDATION_FAILED, parentTypeName, parentName, id);
						else {
							parentId = parentAp.getId();
							parentType = OspParentType.AP;
						}
					}
				}

				Site site = UcmdbServiceProvider.getInstance().getSiteService().findByObjectIdAndVersionId(siteid,
						versionId);

				OpticalSplitterType osType = UcmdbServiceProvider.getInstance().getOpticalSplitterTypeService()
						.findByName(type);

				OpticalSplitter existingSplitter = opticalSplitterService.findByObjectIdAndVersionId(id, versionId);

				if (existingSplitter == null) // new splitter
				{
					if (site == null) {
						addError("ucmdb.handler.couldnotFound.site",
								Category.VALIDATION_FAILED, siteid, "Optical Splitter", id);
						return;
					} else if (type == null || type.isEmpty()) {
						addError("ucmdb.type.empty", Category.VALIDATION_FAILED, id, name);
						return;
					} else if (osType == null) {
						addError("ucmdb.type.not_found", Category.VALIDATION_FAILED, type, name);
						return;
					} else {
						testOpticalSplitter(id, name, site, versionId);

						InvOpticalSplitter os = new InvOpticalSplitter();
						os.setVersionId(versionId);
						os.setName(name);
						os.setObjectId(id);
						os.setType(osType);
						os.setExchangeCode(exchangeCode);
						os.setParentId(parentId);
						if (parentType != null)
							os.setParentType(parentType.toString());
						os.setSiteId(site.getId());
						os.setCode(code);
						os.setCode2(code2);
						os.setVersionId(versionId);
						os.setNetStatus(getDefaultManual(PointElementType.Optical_Splitter));

						opticalSplitterService.saveOpticalSplitter(os, versionId);
//						addService.createOpticalSplitter(os, osType.getName(), versionId);
					}
				} else {
					if (site == null)
						addError("ucmdb.handler.couldnotFound.site",
								Category.VALIDATION_FAILED, siteid, "Optical Splitter", id);
					else if (type == null || type.isEmpty())
						addError("ucmdb.type.empty", Category.VALIDATION_FAILED, id, name);
					else if (osType == null)
						addError("ucmdb.type.not_found", Category.VALIDATION_FAILED, type, name);

					InvOpticalSplitter os = new InvOpticalSplitter();

					os.setVersionId(versionId);
					os.setName(name);
					os.setObjectId(id);
					os.setTypeId(osType != null ? osType.getId() : existingSplitter.getType());
					os.setExchangeCode(exchangeCode);
					os.setParentId(parentId);
					if (parentType != null)
						os.setParentType(parentType.toString());
					os.setSiteId(site != null ? site.getId() : existingSplitter.getSite());
					os.setId(existingSplitter.getId());
					os.setCode(code);
					os.setCode2(code2);
					os.setNetStatus(getDefaultManual(PointElementType.Optical_Splitter));

					opticalSplitterService.saveOpticalSplitter(os, versionId);

				}
			} catch (UcmdbException e) {
				addError("error.type.not_found", Category.VALIDATION_FAILED, e.getMessage());
			} catch (Exception e) {
				log.error(e, e);
			}
		}
	}

	@Override
	public void endDocument() {

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void testOpticalSplitter(String objectId, String name, Site aSite, String versionId) throws UcmdbException {
		Category cat = null;
		String message = "";
		message += "\n";
		message += UcmdbI18nManager.getTextParam("exception.opticalSplitter.missing.data", name); // no translation
		boolean added = true;
		if (name == null || name.trim().isEmpty() || objectId == null || objectId.trim().isEmpty()) {
			message += UcmdbI18nManager.getText("ucmdb.node.fillNameAndId");
			cat = Category.MISSING_DATA;
			added = false;
		}
		if (opticalSplitterService.opticalSplitterExist(versionId, name, objectId)) {
			message += UcmdbI18nManager.getText("exception.opticalSplitter.same.nameOrId"); // no translation
			cat = Category.SAME_DATA;
			added = false;
		}
		if (aSite == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage("", name, NeTypes.OPTICAL_SPLITTER);
			cat = Category.MISSING_SITE;
			added = false;
		} else if (UcmdbServiceProvider.getInstance().getSiteService().findByIdAndVersionId(aSite.getId(),
				versionId) == null) {
			message += ImporterErrorTemplate.getMissingSiteMessage(aSite.getObjectId(), name, NeTypes.OPTICAL_SPLITTER);
			cat = Category.MISSING_SITE;
			added = false;
		}

		if (name != null && name.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.opticalSplitter.name.less.characters");
			cat = Category.LESS_CHARACTTERS;
			added = false;
		}
		if (objectId != null && objectId.length() > 100) {
			message = UcmdbI18nManager.getText("ucmdb.opticalSplitter.id.less.characters");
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
