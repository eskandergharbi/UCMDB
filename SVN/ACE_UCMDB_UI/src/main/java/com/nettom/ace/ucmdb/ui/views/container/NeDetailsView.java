package com.nettom.ace.ucmdb.ui.views.container;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;

public abstract class NeDetailsView<E extends InvNode> extends AbstractTabComponent <E>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NeDetailsView(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService) {
		super(entityService);
 	}

}
