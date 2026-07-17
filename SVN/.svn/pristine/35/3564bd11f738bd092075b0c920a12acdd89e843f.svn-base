package com.nettom.ace.ucmdb.domain.service;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;
import com.nettom.ace.ucmdb.domain.model.common.sla.QSlaNERelation;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaNERelation;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.repository.view.SlaNERelationRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SlaNERelationService extends UcmdbGenericEntityService<SlaNERelation, String, SlaNERelationRepository> {

	public Object getSlaConfigurationCategory(SlaNERelation ent) {
		SlaConfiguration slaConfiguration = null;

		if (ent != null) {
			slaConfiguration = UcmdbServiceProvider.getInstance().getConfigurationService()
					.loadById(ent.getSlaConfiguration());
			return slaConfiguration.getCategory();
		}

		return null;
	}

	@Transactional
	public void saveSlaNeRelations(String versionId, SlaNERelation slaNERelation) throws UcmdbException {
		try {
			if (versionId == null || versionId.isEmpty())
				throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.input", "versionId"));

			if (slaNERelation == null)
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("general.exception.missing.input", "hqCeRelations"));

			Map<String, SlaNERelation> relationsByKey = NeRelation.getRelationsKeys(versionId,
					_getAllSlaNeRelations(versionId));

			_validateSlaNERelationFields(slaNERelation);

//				relation.setFollowedAttributes(Appuser.getUserName(SecurityContextHolder.getContext()), new Date());

			if (slaNERelation.getRelationKey() != null && relationsByKey.containsKey(slaNERelation.getRelationKey()))
				slaNERelation.setId(relationsByKey.get(slaNERelation.getRelationKey()).getId());
			else
				slaNERelation.setId(getIdStatic());

			save(slaNERelation);
		} catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.error.saving", "SLA NE Relation")
					+ e.getMessage());
		}
	}

	private List<SlaNERelation> _getAllSlaNeRelations(String versionId) throws UcmdbException {
		if (versionId == null || versionId.isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", " VersionId"));
		try {
			return findAnyMatching(QSlaNERelation.slaNERelation.versionId.eq(versionId));
		} catch (Exception e) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.error.loading", "Sla NE Relation")
					+ e.getMessage());
		}
	}

	private void _validateSlaNERelationFields(SlaNERelation slaNERelation) throws UcmdbException {
		if (slaNERelation == null)
			throw new UcmdbException();

		if (slaNERelation.getVersionId() == null || slaNERelation.getVersionId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "SlaNERelation VersionId"));

		if (slaNERelation.getSlaConfiguration() == null || slaNERelation.getSlaConfiguration().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("general.exception.missing.input", "SlaNERelation SlaId"));

		if (slaNERelation.getNeId() == null || slaNERelation.getNeId().isEmpty())
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "SlaNERelation NeId"));

		if (slaNERelation.getNeType() == null)
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "SlaNERelation NeType"));

	}
	@Transactional
	public void saveOrUpdateForNode(TelecomNodeBean node, InvSlaConfiguration sla) throws UcmdbException {
	    if (node == null) {
	        throw new UcmdbException(UcmdbI18nManager.getTextParam("ucmdb.general.exception.missing.input", "Node"));
	    }

	    SlaNERelation existing = findAnyMatching(
	        QSlaNERelation.slaNERelation.neId.eq(node.getID_NPT())
	            .and(QSlaNERelation.slaNERelation.versionId.eq(node.getVersionId()))
	    ).stream().findFirst().orElse(null);

	    if (sla != null) {
	        if (existing == null) {
	            existing = new SlaNERelation();
	            existing.setNeId(node.getID_NPT());
	            existing.setNeType(node.getNeType());
	            existing.setVersionId(node.getVersionId());
		        existing.setId(UUID.randomUUID().toString());   

	        }

	        existing.setSlaConfiguration(sla.getId());  // ou existing.setSlaConfiguration(sla)

	        save(existing);
	    }
	    // Pas de suppression
	}
}