package com.nettom.ace.ucmdb.domain.repository.vlan;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.vlan.ReservedVlan;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ReservedVlanRepository extends UcmdbAbstractEntityRepository<ReservedVlan, String> {
	Optional<ReservedVlan> findByVersionIdAndId(String versionId, String id);

	List<ReservedVlan> findByNodeIdAndVersionId(String nodeId, String versionId);
}
