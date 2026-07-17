package com.nettom.ace.ucmdb.domain.repository.network.mpls;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRouterInstance;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface VpnRouterInstanceRepository extends UcmdbAbstractEntityRepository<VpnRouterInstance, String> {
	List<VpnRouterInstance> findByVpnIdAndVersionId(String vpnId, String versionId);
	List<VpnRouterInstance> findByVpnId(String vpnId);
}
