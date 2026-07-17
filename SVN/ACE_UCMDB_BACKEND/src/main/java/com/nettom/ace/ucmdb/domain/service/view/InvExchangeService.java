package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvExchange;
import com.nettom.ace.ucmdb.domain.repository.view.InvExchangeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvExchangeService extends UcmdbGenericEntityService<InvExchange, String, InvExchangeRepository> {

	public InvExchange findByCodeAndVersionId(String code, String versionId) {
		return getRepository().findByCodeAndVersionId(code, versionId).orElse(null);
	}
	
}
