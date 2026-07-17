package com.nettom.ace.ucmdb.domain.service;

import com.mobinets.nep.client.app.HasLogger;
import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.client.backend.service.GenericEntityService;

public class UcmdbAbstractService<E, ID, R extends AbstractEntityRepository<E, ID>> extends GenericEntityService<E, ID> implements HasLogger {
	
	@Override
	public R getRepository() {
		return (R) super.getRepository();
	}
	
}