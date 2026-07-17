package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.MulticastFamily;
import com.nettom.ace.ucmdb.domain.repository.version.MulticastFamilyRepository;

@Service
public class MulticastFamilyService extends UcmdbGenericEntityService<MulticastFamily, String, MulticastFamilyRepository> {
	public MulticastFamily findByBgpIdAndVersionId(String bgpId, String versionId) {
		return getRepository().findByBgpIdAndVersionId(bgpId, versionId);
	}

	@Transactional
	public void deleteByBgpIdAndVersiondId(String bgpId, String versionId) {
		MulticastFamily multicastFamily = findByBgpIdAndVersionId(bgpId, versionId);
		if(multicastFamily != null)
			delete(multicastFamily);
	}

	@Transactional
	public MulticastFamily saveMulticastFamily(MulticastFamily multicastFamily) {
		MulticastFamily multicastFamilyToSave = null;
		if(multicastFamily.getId() == null) {
			multicastFamily.setId(getIdStatic());
			multicastFamilyToSave = multicastFamily;
		}else {
			multicastFamilyToSave = loadById(multicastFamily.getId());
			multicastFamilyToSave.setBgpId(multicastFamily.getBgpId());
			multicastFamilyToSave.setVersionId(multicastFamily.getVersionId());
			multicastFamilyToSave.setFamilyCommand(multicastFamily.getFamilyCommand());
			multicastFamilyToSave.setDumpsScript(multicastFamily.getDumpsScript());
		}
		return save(multicastFamilyToSave);
	}
}
