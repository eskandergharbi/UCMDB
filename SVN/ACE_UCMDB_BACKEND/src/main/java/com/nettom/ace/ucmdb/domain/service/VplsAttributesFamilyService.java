package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPLSAttributesFamily;
import com.nettom.ace.ucmdb.domain.repository.version.VplsAttributesFamilyRepository;

@Service
public class VplsAttributesFamilyService extends UcmdbGenericEntityService<VPLSAttributesFamily, String, VplsAttributesFamilyRepository> {
	public VPLSAttributesFamily findByBgpIdAndVersionId(String bgpId, String versionId){
		return getRepository().findByBgpIdAndVersionId(bgpId, versionId);
	}
	
	@Transactional
	public void deleteByBgpIdAndVersionId(String bgpId, String versionId) {
		VPLSAttributesFamily vplsAttributesFamily = findByBgpIdAndVersionId(bgpId, versionId);
		
		// the bgpVplsPeers related to it are automatically delete it in db
		if(vplsAttributesFamily != null)
			delete(vplsAttributesFamily);
	}

	@Transactional
	public VPLSAttributesFamily saveBgpVplsAttributesFamily(VPLSAttributesFamily vplsAttributesFamily) {
		VPLSAttributesFamily vplsTosave = null;
		if(vplsAttributesFamily.getId() == null) {
			vplsAttributesFamily.setId(getIdStatic());
			vplsTosave = vplsAttributesFamily;
		}else {
			vplsTosave= loadById(vplsAttributesFamily.getId());
			vplsTosave.setBgpId(vplsAttributesFamily.getBgpId());
			vplsTosave.setVersionId(vplsAttributesFamily.getVersionId());
			vplsTosave.setFamilyCommand(vplsAttributesFamily.getFamilyCommand());
			vplsTosave.setDumpsScript(vplsAttributesFamily.getDumpsScript());
			vplsTosave.setClusterId(vplsAttributesFamily.getClusterId());
			vplsTosave.setPolicyVpnTarget(vplsAttributesFamily.isPolicyVpnTarget());
			vplsTosave.setExtcommFilterName(vplsAttributesFamily.getExtcommFilterName());
			vplsTosave.setExtcommFilterNumber(vplsAttributesFamily.getExtcommFilterNumber());
			vplsTosave.setCommandLine(vplsAttributesFamily.getCommandLine());
		}		
		return getRepository().save(vplsTosave);
	}
}
