package com.nettom.ace.ucmdb.domain.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.QSiteWarehouseAssociation;
import com.nettom.ace.ucmdb.domain.model.network.SiteWarehouseAssociation;
import com.nettom.ace.ucmdb.domain.repository.version.SiteWarehouseAssociationRepository;

@Service
public class SiteWarehouseAssociationService
		extends FollowedEntityService<SiteWarehouseAssociation, String, SiteWarehouseAssociationRepository> {

	public List<SiteWarehouseAssociation> findAllBySiteObjectIdAndVersionId(String objectId, String versionId) {
		// TODO Auto-generated method stub
		return getRepository().findAllBySiteObjectIdAndVersionId(objectId, versionId);
	}

	public void deleteAll(List<SiteWarehouseAssociation> existingAssociation) {
		getRepository().deleteAll(existingAssociation);

	}

	public void saveSiteWarehouseAssociation(SiteWarehouseAssociation siteWarehouseAssociation, String versionId)
			throws UcmdbException {
		try {

			if (versionId == null || versionId.isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

			if (siteWarehouseAssociation == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "SiteWarehouseAssociations"));

			List<SiteWarehouseAssociation> existingSiteWarehouseAssociation = getAllSiteWarehouseAssociations(
					versionId);
			Map<String, SiteWarehouseAssociation> existingAssociationsBySiteId = existingSiteWarehouseAssociation != null
					? existingSiteWarehouseAssociation.stream()
							.collect(Collectors.toMap(SiteWarehouseAssociation::getSiteObjectId, Function.identity(),
									(key1, key2) -> key2))
					: new HashMap<>();

			_validateSiteWarehouseAssociationFields(siteWarehouseAssociation);
//			association.setFollowedAttributes(Appuser.getUserName(SecurityContextHolder.getContext()), new Date());

			if (existingAssociationsBySiteId.containsKey(siteWarehouseAssociation.getSiteObjectId()))
				siteWarehouseAssociation
						.setId(existingAssociationsBySiteId.get(siteWarehouseAssociation.getSiteObjectId()).getId());
			else
				siteWarehouseAssociation.setId(getIdStatic());

			save(siteWarehouseAssociation);
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.saving", "SiteWarehouseAssociation")
							+ e.getMessage());
		}
	}

	public List<SiteWarehouseAssociation> getAllSiteWarehouseAssociations(String versionId) throws UcmdbException {
		List<SiteWarehouseAssociation> result = null;

		if (versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));
		try {
			result = findAnyMatching(QSiteWarehouseAssociation.siteWarehouseAssociation.versionId.eq(versionId));
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "SiteWarehouseAssociation")
							+ e.getMessage());
		}

		return result;
	}

	private void _validateSiteWarehouseAssociationFields(SiteWarehouseAssociation siteWarehouseAssociation)
			throws UcmdbException {
		if (siteWarehouseAssociation == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "Site-Warehouse Association"));

		if (siteWarehouseAssociation.getSiteObjectId() == null || siteWarehouseAssociation.getSiteObjectId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Site ObjectID"));

		if (siteWarehouseAssociation.getSiteName() == null || siteWarehouseAssociation.getSiteName().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Site Name"));

		if (siteWarehouseAssociation.getWarehouseObjectId() == null
				|| siteWarehouseAssociation.getWarehouseObjectId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Warehouse ObjectID "));

		if (siteWarehouseAssociation.getWarehouseName() == null
				|| siteWarehouseAssociation.getWarehouseName().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Warehouse Name "));

		if (siteWarehouseAssociation.getVersionId() == null || siteWarehouseAssociation.getVersionId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Version ID"));

		if (siteWarehouseAssociation.getVersionName() == null || siteWarehouseAssociation.getVersionName().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Version Name"));
	}
}
