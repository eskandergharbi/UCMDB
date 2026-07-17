package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvSpliceModulesRepository extends UcmdbAbstractEntityRepository<InvSpliceModules, String>{
	Optional<InvSpliceModules> findByNameAndVersionId(String name, String versionId);
}
