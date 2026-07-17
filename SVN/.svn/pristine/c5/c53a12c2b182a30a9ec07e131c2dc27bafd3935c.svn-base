package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QVersion;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SiteWarehouseAssociation;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;
import com.nettom.ace.ucmdb.domain.model.warehouse.Warehouse;
import com.nettom.ace.ucmdb.domain.service.SiteService;
import com.nettom.ace.ucmdb.domain.service.SiteWarehouseAssociationService;
import com.nettom.ace.ucmdb.domain.service.WarehouseService;

public class SiteWarehouseAssociationServerCsvhandler extends ServerCsvHandler {

	private Map<String, SiteWarehouseAssociation> siteWarehouseAssociationBySiteObjectID;
	private Map<String, String> siteNameByObjectId;
	private Map<String, String> siteObjectIdByName;
	private Map<String, String> warehouseNameByObjectId;
	private Map<String, String> warehouseObjectIdByName;

	private SiteService siteService;
	private WarehouseService warehouseService;
	private SiteWarehouseAssociationService siteWarehouseAssociationService;

	public SiteWarehouseAssociationServerCsvhandler(Attribute[] attributes, String versionId, SiteService siteService,
			WarehouseService warehouseService, SiteWarehouseAssociationService siteWarehouseAssociationService) {
		super(attributes, versionId);

		this.siteService = siteService;
		this.warehouseService = warehouseService;
		this.siteWarehouseAssociationService = siteWarehouseAssociationService;
	}

	@Override
	public void startDocument() {
		super.startDocument();

		List<Warehouse> allWArehouses = null;
		siteWarehouseAssociationBySiteObjectID = new HashMap<>();
		List<Site> allSites = new ArrayList<>();
		siteNameByObjectId = new HashMap<>();
		siteObjectIdByName = new HashMap<>();
		warehouseNameByObjectId = new HashMap<>();
		warehouseObjectIdByName = new HashMap<>();

		allSites.addAll(siteService.findAnyMatching(QSite.site.versionId.eq(versionId)));
		allWArehouses = warehouseService.findAnyMatching();

		for (Site site : allSites) {
			siteNameByObjectId.put(site.getObjectId(), site.getName());
			siteObjectIdByName.put(site.getName(), site.getObjectId());
		}

		for (Warehouse warehouse : allWArehouses) {
			warehouseNameByObjectId.put(warehouse.getWarehouseId(), warehouse.getWarehouseName());
			warehouseObjectIdByName.put(warehouse.getWarehouseName(), warehouse.getWarehouseId());
		}
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {
		super.line(_cols, _lineNumber);
		if (valueTab != null) {
			SiteWarehouseAssociation siteWarehouseAssociation = null;
			try {
				String siteIdOrName = NptUtils.trimAll(valueTab[0]);
				String warehouseIdOrName = NptUtils.trimAll(valueTab[1]);

				try {
					validateSiteWarehouseAssociation(siteIdOrName, warehouseIdOrName);
				} catch (UcmdbException e) {
					addError(e.getMessage(), Category.VALIDATION_FAILED, _lineNumber);
					return;
				}

				siteWarehouseAssociation = new SiteWarehouseAssociation();

				// Validate if Site exists
				if (siteNameByObjectId.containsKey(siteIdOrName)) {
					siteWarehouseAssociation.setSiteObjectId(siteIdOrName);
					siteWarehouseAssociation.setSiteName(siteNameByObjectId.get(siteIdOrName));
				} else {
					if (siteObjectIdByName.containsKey(siteIdOrName)) {
						siteWarehouseAssociation.setSiteObjectId(siteObjectIdByName.get(siteIdOrName));
						siteWarehouseAssociation.setSiteName(siteIdOrName);
					} else {
						String siteError = "Site " + siteIdOrName + " does not exist";
						addError(siteError, Category.VALIDATION_FAILED, _lineNumber);
						return;
					}
				}

				// Validate if Warehouse exists
				if (warehouseNameByObjectId.containsKey(warehouseIdOrName)) {
					siteWarehouseAssociation.setWarehouseObjectId(warehouseIdOrName);
					siteWarehouseAssociation.setWarehouseName(warehouseNameByObjectId.get(warehouseIdOrName));
				} else {
					if (warehouseObjectIdByName.containsKey(warehouseIdOrName)) {
						siteWarehouseAssociation.setWarehouseObjectId(warehouseObjectIdByName.get(warehouseIdOrName));
						siteWarehouseAssociation.setWarehouseName(warehouseIdOrName);
					} else {
						String warehouseError = "Warehouse " + warehouseIdOrName + " does not exist";
						addError(warehouseError, Category.VALIDATION_FAILED, _lineNumber);
						return;
					}
				}
				siteWarehouseAssociation.setVersionId(versionId);
				siteWarehouseAssociation.setVersionName(
						versionService.findAnyMatching(QVersion.version.id.eq(versionId)).get(0).getName());

				if (!siteWarehouseAssociationBySiteObjectID.containsKey(siteIdOrName))
					siteWarehouseAssociationBySiteObjectID.put(siteIdOrName, siteWarehouseAssociation);
				else {
					String siteDuplicationError = "Site Id/Name " + siteIdOrName + " is duplicated";
					addError(siteDuplicationError, Category.VALIDATION_FAILED, _lineNumber);
				}
			} catch (Exception e) {
				getLogger().error(e.toString());
			}
		}
	}

	@Override
	public void endDocument() {
		List<SiteWarehouseAssociation> associationToImport = new ArrayList<>();

		if (siteWarehouseAssociationBySiteObjectID != null && !siteWarehouseAssociationBySiteObjectID.isEmpty())
			for (String key : siteWarehouseAssociationBySiteObjectID.keySet())
				associationToImport.add(siteWarehouseAssociationBySiteObjectID.get(key));

		if (associationToImport.size() > 0)
			try {
				siteWarehouseAssociationService.saveSiteWarehouseAssociation(associationToImport.get(0), versionId);
			} catch (UcmdbException e) {
				addError(e.getMessage(), NeTypes.SITE_WAREHOUSE_ASSOCIATION, e.getCat());
				throw new RuntimeException(new UcmdbWarning(e.getMessage()));
			}

		if (getErrorList().size() > 0)
			ucmdbErrorImportLineService.saveAll(getErrorList());
	}

	public void validateSiteWarehouseAssociation(String siteIdOrName, String warehouseIdOrName) throws UcmdbException {
		String message = "";
		boolean added = true;

		if (siteIdOrName == null || siteIdOrName.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Site Id/Name") + " ";
			added = false;
		}

		if (warehouseIdOrName == null || warehouseIdOrName.trim().isEmpty()) {
			message += UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Warehouse Id/Name") + " ";
			added = false;
		}

		if (!added) {
			UcmdbException e = new UcmdbException(message);
			throw e;
		}
	}
}