package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmLocationArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface GsmLocationAreaRepository extends UcmdbAbstractEntityRepository<GsmLocationArea, String> {
	Optional<GsmLocationArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<GsmLocationArea> findByNameAndVersionId(String name, String versionId);
	Optional<GsmLocationArea> findByIdAndVersionId(String id, String versionId);
}
