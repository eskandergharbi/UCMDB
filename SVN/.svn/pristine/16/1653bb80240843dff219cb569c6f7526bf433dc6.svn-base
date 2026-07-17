package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface ExchangeRepository extends UcmdbAbstractEntityRepository<Exchange, String>{
	Optional<Exchange> findByCodeAndVersionId(String code, String versionId);

	Optional<Exchange> findByName(String exchangeCode);
	Optional<Exchange> findByIdAndVersionId(String id, String versionId);
}
