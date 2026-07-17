package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.UnicastAttributesFamily;
import com.nettom.ace.ucmdb.domain.repository.version.UnicastAttribtuesFamilyRepository;

@Service
public class UnicastAttributesFamilyService
		extends UcmdbGenericEntityService<UnicastAttributesFamily, String, UnicastAttribtuesFamilyRepository> {
	public UnicastAttributesFamily findByBgpIdAndVersionId(String bgpId, String versionId) {
		return getRepository().findByBgpIdAndVersionId(bgpId, versionId);
	}

	@Transactional
	public void deleteByBgpIdAndVersiondId(String bgpId, String versionId) {
		UnicastAttributesFamily unicastAttributesFamily = findByBgpIdAndVersionId(bgpId, versionId);
		// records referencing it are deleted automatically in db
		if (unicastAttributesFamily != null)
			delete(unicastAttributesFamily);
	}

	@Transactional
	public UnicastAttributesFamily saveUnicastAttributesFamily(UnicastAttributesFamily unicastAttributesFamily) {
		UnicastAttributesFamily unicastToSave = null;
		if (unicastAttributesFamily.getId() == null) {
			unicastAttributesFamily.setId(getIdStatic());
			unicastToSave = unicastAttributesFamily;
		} else {
			unicastToSave = loadById(unicastAttributesFamily.getId());
			unicastToSave.setVersionId(unicastAttributesFamily.getVersionId());
			unicastToSave.setBgpId(unicastAttributesFamily.getBgpId());
			unicastToSave.setClusterId(unicastAttributesFamily.getClusterId());
			unicastToSave.setActiveRouteAdvertise(unicastAttributesFamily.getActiveRouteAdvertise());
			unicastToSave.setAutoFrr(unicastAttributesFamily.getAutoFrr());
			unicastToSave.setBestRouteAlgorithm(unicastAttributesFamily.getBestRouteAlgorithm());
			unicastToSave.setDefaultLocalPreference(unicastAttributesFamily.getDefaultLocalPreference());
			unicastToSave.setDefaultMed(unicastAttributesFamily.getDefaultMed());
			unicastToSave.setDefaultRoute(unicastAttributesFamily.getDefaultRoute());
			unicastToSave.setFilterPolicyImport(unicastAttributesFamily.getFilterPolicyImport());
			unicastToSave.setFilterPolicyExport(unicastAttributesFamily.getFilterPolicyExport());
			unicastToSave.setProtocol(unicastAttributesFamily.getProtocol());
			unicastToSave.setProcessId(unicastAttributesFamily.getProcessId());
			unicastToSave.setNexthopRecursive(unicastAttributesFamily.getNexthopRecursive());
			unicastToSave.setLookup(unicastAttributesFamily.getLookup());
			unicastToSave.setPreference(unicastAttributesFamily.getPreference());
			unicastToSave.setCommandLine(unicastAttributesFamily.getCommandLine());
			unicastToSave.setPreferenceType(unicastAttributesFamily.getPreferenceType());
			unicastToSave.setFamilyCommand(unicastAttributesFamily.getFamilyCommand());
			unicastToSave.setDumpsScript(unicastAttributesFamily.getDumpsScript());
		}
		return save(unicastToSave);
	}
}
