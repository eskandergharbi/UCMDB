package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.PsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PsServiceForNetworkRepository extends UcmdbAbstractEntityRepository<PsServiceForNetwork, String>{
	Optional<PsServiceForNetwork> findById(String id);
}
