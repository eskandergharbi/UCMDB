package com.nettom.ace.ucmdb.domain.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.common.configuredring.ConfiguredRingNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.configuredring.QConfiguredRingNeRelation;
import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;
import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvConfiguredRing;
import com.nettom.ace.ucmdb.domain.repository.view.ConfiguredRingNeRelationRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class ConfiguredRingNeRelationService
		extends UcmdbGenericEntityService<ConfiguredRingNeRelation, String, ConfiguredRingNeRelationRepository> {

	public String getConfiguredRingName(ConfiguredRingNeRelation ent) {
		ConfiguredRing configuredRing = null;

		if (ent != null)
			configuredRing = UcmdbServiceProvider.getInstance().getConfiguredRingService()
					.loadById(ent.getConfiguredRing());

		return configuredRing.getName();
	}

	@Transactional
	public void saveConfiguredRingNeRelations(String versionId, ConfiguredRingNeRelation configuredRingNeRelation)
			throws UcmdbException {
		try {
			if (versionId == null || versionId.isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

			if (configuredRingNeRelation == null)
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input",
						"Configured Ring NE Relations"));

			Map<String, ConfiguredRingNeRelation> relationsByKey = NeRelation.getRelationsKeys(versionId,
					_getConfiguredRingNeRelations(versionId));

			_validateConfiguredRingNeRelationFields(configuredRingNeRelation);

//			relation.setFollowedAttributes(Appuser.getUserName(SecurityContextHolder.getContext()), new Date());

			if (configuredRingNeRelation.getRelationKey() != null
					&& relationsByKey.containsKey(configuredRingNeRelation.getRelationKey()))
				configuredRingNeRelation.setId(relationsByKey.get(configuredRingNeRelation.getRelationKey()).getId());
			else
				configuredRingNeRelation.setId(getIdStatic());

			save(configuredRingNeRelation);
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.saving", "Configured Ring NE Relations")
							+ e.getMessage());
		}
	}

	private List<ConfiguredRingNeRelation> _getConfiguredRingNeRelations(String versionId) throws UcmdbException {
		if (versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", " VersionId"));
		try {
			return findAnyMatching(QConfiguredRingNeRelation.configuredRingNeRelation.versionId.eq(versionId));
		} catch (Exception e) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.error.loading", "Configured Ring NE Relation")
							+ e.getMessage());
		}
	}

	private void _validateConfiguredRingNeRelationFields(ConfiguredRingNeRelation configuredRingNeRelation)
			throws UcmdbException {

		if (configuredRingNeRelation == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "Configured Ring NE Relation"));

		if (configuredRingNeRelation.getVersionId() == null || configuredRingNeRelation.getVersionId().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input",
					"Configured Ring NE Relation VersionId"));

		if (configuredRingNeRelation.getConfiguredRing() == null
				|| configuredRingNeRelation.getConfiguredRing().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "Configured Ring Id"));

		if (configuredRingNeRelation.getNeId() == null || configuredRingNeRelation.getNeId().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input",
					"Configured Ring NE Relation NeId"));

		if (configuredRingNeRelation.getNeType() == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input",
					"Configured Ring NE Relation NeType"));
	}
	@Transactional
	public void updateOrRemoveForNode(TelecomNodeBean node, InvConfiguredRing ring) throws UcmdbException {
	    if (node == null) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "Node"));
	    }

	    ConfiguredRingNeRelation existing = findAnyMatching(
	        QConfiguredRingNeRelation.configuredRingNeRelation.neId.eq(node.getID_NPT())
	            .and(QConfiguredRingNeRelation.configuredRingNeRelation.versionId.eq(node.getVersionId()))
	    ).stream().findFirst().orElse(null);

	    if (ring == null) {
	        if (existing != null) {
	            delete(existing);
	        }
	    } else {
	        if (existing == null) {
	            existing = new ConfiguredRingNeRelation();
	            existing.setNeId(node.getID_NPT());
	            existing.setNeType(node.getNeType());
	            existing.setVersionId(node.getVersionId());
		        existing.setId(getIdStatic());   

	        }

	        existing.setConfiguredRing(ring.getId());  

	        save(existing);
	    }
	}
}
