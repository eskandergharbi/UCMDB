package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPLSAttributesFamily;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VplsAttributesFamilyRepository extends UcmdbAbstractEntityRepository<VPLSAttributesFamily, String> {
	public VPLSAttributesFamily findByBgpIdAndVersionId(String bgpId, String versionId);
}
