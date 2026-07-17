package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.ConfiguredRing;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface ConfiguredRingRepository extends UcmdbAbstractEntityRepository<ConfiguredRing, String>{
	Optional<ConfiguredRing> findByIdAndVersionId(String id, String versionId);
	Optional<ConfiguredRing> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<ConfiguredRing> findByNameAndVersionId(String name, String versionId);
}
