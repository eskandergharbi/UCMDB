package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNFamily;
import com.nettom.ace.ucmdb.domain.repository.version.VPNFamilyRepository;

@Service
public class VPNFamilyService extends UcmdbGenericEntityService<VPNFamily, String, VPNFamilyRepository> {
	public VPNFamily findByBgpIdAndVersionId(String bgpId, String versionId) {
		return getRepository().findByBgpIdAndVersionId(bgpId, versionId);
	}
	
	@Transactional
	public void deleteByBgpIdAndVersionId(String bgpId, String versionId) {
		VPNFamily vpnFamily = findByBgpIdAndVersionId(bgpId, versionId);
		if (vpnFamily == null)
			return;
		
		// the related models that reference the vpn family such as
		// bgp vpn instance are deleted automatically in db (cascade)
		delete(vpnFamily);
	}

	@Transactional
	public VPNFamily saveVpnFamily(VPNFamily vpnFamily) {
		VPNFamily vpnFamilyToSave = null;
		if(vpnFamily.getId() == null) {
			vpnFamily.setId(getIdStatic());
			vpnFamilyToSave = vpnFamily;
		}else {
			vpnFamilyToSave = loadById(vpnFamily.getId());
			
			vpnFamilyToSave.setBgpId(vpnFamily.getBgpId());
			vpnFamilyToSave.setVersionId(vpnFamily.getVersionId());
			vpnFamilyToSave.setCommandLine(vpnFamily.getCommandLine());
			vpnFamilyToSave.setFamilyCommand(vpnFamily.getFamilyCommand());
			vpnFamilyToSave.setDumpsScript(vpnFamily.getDumpsScript());
		}
		return save(vpnFamilyToSave);
	}
}
