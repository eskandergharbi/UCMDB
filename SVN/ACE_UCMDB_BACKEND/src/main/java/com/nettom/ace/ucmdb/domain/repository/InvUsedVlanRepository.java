package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.InvUsedVlan;

public interface InvUsedVlanRepository extends UcmdbAbstractEntityRepository<InvUsedVlan, String>{
	Optional<InvUsedVlan> findByIdAndVersionId(String id, String versionId);
}
