package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.vlan.Vlan;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VlanRepository extends UcmdbAbstractEntityRepository<Vlan, String>{
	Optional<Vlan> findByVersionIdAndVlanTag(String versionId, Integer vlanTag);
}
