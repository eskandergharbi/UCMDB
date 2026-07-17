package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNV4Family;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VpnV4FamilyRepository extends UcmdbAbstractEntityRepository<VPNV4Family, String> {
	public VPNV4Family findByBgpIdAndVersionId(String bgpId, String versionId);
}
