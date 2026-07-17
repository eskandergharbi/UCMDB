package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.Generator;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface GeneratorRepository extends UcmdbAbstractEntityRepository<Generator, String>{
	public Generator findByVersionIdAndId(String versionId, String elementId);
	Optional<Generator> findByObjectIdAndVersionId(String objectId, String versionId);
}
