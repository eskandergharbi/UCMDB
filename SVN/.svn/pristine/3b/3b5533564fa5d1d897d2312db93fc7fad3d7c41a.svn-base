package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.repository.view.InvVpnRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.VpnService;

@Service
public class InvVpnService extends UcmdbGenericEntityService<InvVpn, String, InvVpnRepository> {

	@Autowired
	private VpnService vpnService;
	
	public InvVpn findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}
	
	public void deleteVPN(InvVpn invVpn) throws UcmdbException {
		vpnService.deleteVpn(invVpn);
	}
	
	public void saveVpn(InvVpn invVpn, String versionId) throws UcmdbException {
		vpnService.saveVpn(invVpn, versionId);
	}
	
}
