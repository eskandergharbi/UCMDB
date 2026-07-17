package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvExchange;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvExchangeRepository extends UcmdbAbstractEntityRepository<InvExchange, String>{

	public Optional<InvExchange> findByCodeAndVersionId(String code, String versionId);

}
