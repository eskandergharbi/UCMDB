package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.UnicastAttributesFamily;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface UnicastAttribtuesFamilyRepository extends UcmdbAbstractEntityRepository<UnicastAttributesFamily, String> {
	public UnicastAttributesFamily findByBgpIdAndVersionId(String bgpId, String versionId);
}
