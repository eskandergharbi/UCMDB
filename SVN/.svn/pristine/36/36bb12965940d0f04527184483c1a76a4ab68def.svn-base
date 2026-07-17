package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family;
import com.nettom.ace.ucmdb.domain.repository.version.VpnV4FamilyRepository;

@Service
public class VpnV4FamilyService extends UcmdbGenericEntityService<VPNV4Family, String, VpnV4FamilyRepository> {	
	public VPNV4Family findByBgpIdAndVersionId(String bgpId, String versionId) {
		return getRepository().findByBgpIdAndVersionId(bgpId, versionId);
	}

	@Transactional
	public void deleteByBgpIdAndVersionId(String bgpId, String versionId) {
		VPNV4Family vpnv4Family = findByBgpIdAndVersionId(bgpId, versionId);
		// bgp peers related to it are auto delete it in db
		
		if (vpnv4Family != null)
			delete(vpnv4Family);		
	}

	// validation is supposed to be done before calling it
	@Transactional
	public VPNV4Family saveVPNV4Family(VPNV4Family vpnV4Family) {
		VPNV4Family vpnv4FamilyToSave = null;
		if(vpnV4Family.getId() == null) {
			vpnv4FamilyToSave = vpnV4Family;
			vpnv4FamilyToSave.setId(getIdStatic());
		}else {
			vpnv4FamilyToSave = loadById(vpnV4Family.getId()); 
			vpnv4FamilyToSave.setBgpId(vpnV4Family.getBgpId());
			vpnv4FamilyToSave.setVersionId(vpnV4Family.getVersionId());
			vpnv4FamilyToSave.setFamilyCommand(vpnV4Family.getCommandLine());
			vpnv4FamilyToSave.setDumpsScript(vpnV4Family.getDumpsScript());
			vpnv4FamilyToSave.setAutFrr(vpnV4Family.getAutFrr());
			vpnv4FamilyToSave.setBestRoute(vpnV4Family.getBestRoute());
			vpnv4FamilyToSave.setDefaultLocalPreference(vpnV4Family.getDefaultLocalPreference());
			vpnv4FamilyToSave.setDefaultMed(vpnV4Family.getDefaultMed());
			vpnv4FamilyToSave.setFilterPolicyImport(vpnV4Family.getFilterPolicyImport());
			vpnv4FamilyToSave.setFilterPolicyExport(vpnV4Family.getFilterPolicyExport());
			vpnv4FamilyToSave.setNextHopRecursiveLookup(vpnV4Family.getNextHopRecursiveLookup());
			vpnv4FamilyToSave.setVpnTarget(vpnV4Family.getVpnTarget());
			vpnv4FamilyToSave.setClusterId(vpnV4Family.getClusterId());
			vpnv4FamilyToSave.setRrFilter(vpnV4Family.getRrFilter());
			vpnv4FamilyToSave.setCommandLine(vpnV4Family.getCommandLine());
		}
		
		return save(vpnv4FamilyToSave);
	}
}
