package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.service.PsServiceForVersion;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PsServiceForVersionRepository extends UcmdbAbstractEntityRepository<PsServiceForVersion, String> {
	Optional<PsServiceForVersion> findByIdAndVersionId(String id, String versionId);
}
