package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.service.CsServiceForNetwork;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CsServiceForNetworkRepository extends UcmdbAbstractEntityRepository<CsServiceForNetwork, String> {
	Optional<CsServiceForNetwork> findById(String id);
}
