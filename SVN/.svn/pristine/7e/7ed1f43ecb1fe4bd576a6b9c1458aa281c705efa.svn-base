package com.nettom.ace.ucmdb.ui.page.ne;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.common.AbstractSubPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;

public class CellAbstractPage<E extends PersistentEntity<ID>, ID> extends AbstractSubPage<E, ID> {

	private static final long serialVersionUID = 1L;

	public CellAbstractPage(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService) {
		super(entityService);

	}

	@Override
	protected String getSubParamName() {
		return UcmdbConstant.CELL_NAME;
	}

}