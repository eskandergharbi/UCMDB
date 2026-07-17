package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.service.PsService;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PsServiceRepository extends UcmdbAbstractEntityRepository<PsService, String> {
	Optional<PsService> findById(String id);
}
