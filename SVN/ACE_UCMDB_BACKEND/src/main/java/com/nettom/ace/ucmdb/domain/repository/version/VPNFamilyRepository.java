package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNFamily;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VPNFamilyRepository extends UcmdbAbstractEntityRepository<VPNFamily, String> {
	VPNFamily findByBgpIdAndVersionId(String bgpId, String versionId);
}
