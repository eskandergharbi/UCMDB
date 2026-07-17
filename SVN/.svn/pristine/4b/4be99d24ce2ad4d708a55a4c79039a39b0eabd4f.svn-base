package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface SpliceModuleRepository extends UcmdbAbstractEntityRepository<SpliceModule, String> {
	Optional<SpliceModule> findByNameAndVersionId(String name, String versionId);

	SpliceModule findByVersionIdAndId(String versionId, String elementId);
}
