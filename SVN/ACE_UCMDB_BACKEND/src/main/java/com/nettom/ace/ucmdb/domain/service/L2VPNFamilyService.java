package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.L2VPNFamily;
import com.nettom.ace.ucmdb.domain.repository.version.L2VPNFamilyRepository;

@Service
public class L2VPNFamilyService extends UcmdbGenericEntityService<L2VPNFamily, String, L2VPNFamilyRepository> {
	public L2VPNFamily findByBgpIdAndVersionId(String bgpId, String versionId) {
		return getRepository().findByBgpIdAndVersionId(bgpId, versionId);
	}
	
	@Transactional
	public void deleteByBgpIdAndVersionId(String bgpId, String versionId) {
		L2VPNFamily l2vpnFamily = findByBgpIdAndVersionId(bgpId, versionId);
		if(l2vpnFamily != null)
			delete(l2vpnFamily);
	}

	@Transactional
	public L2VPNFamily saveL2VPNFamily(L2VPNFamily l2VpnFamily) {
		L2VPNFamily l2VpnFamilyToSave = null;
		if(l2VpnFamily.getId() == null) {
			l2VpnFamily.setId(getIdStatic());
			l2VpnFamilyToSave = l2VpnFamily;
		}else {
			l2VpnFamilyToSave = loadById(l2VpnFamily.getId());
			l2VpnFamilyToSave.setBgpId(l2VpnFamily.getBgpId());
			l2VpnFamilyToSave.setVersionId(l2VpnFamily.getVersionId());
			l2VpnFamilyToSave.setFamilyCommand(l2VpnFamily.getFamilyCommand());
			l2VpnFamilyToSave.setDumpsScript(l2VpnFamily.getDumpsScript());
		}
		return save(l2VpnFamilyToSave);
	}
}
