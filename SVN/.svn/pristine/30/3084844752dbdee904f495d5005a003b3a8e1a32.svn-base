package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGLocationArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ThreeGLocationAreaRepository extends UcmdbAbstractEntityRepository<ThreeGLocationArea, String>{
	Optional<ThreeGLocationArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<ThreeGLocationArea> findByNameAndVersionId(String name, String versionId);
	Optional<ThreeGLocationArea> findByIdAndVersionId(String id, String versionId);
}
