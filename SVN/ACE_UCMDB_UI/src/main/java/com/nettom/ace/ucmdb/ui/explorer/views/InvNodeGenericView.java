package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeService;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.querydsl.core.types.EntityPath;

public class InvNodeGenericView<E extends InvNode> //extends GenericEntityCrudView<InvNode,String>
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public InvNodeGenericView(EntityPath<E> entityPath, InvNodeService<E> service) {
		//super(entityPath, service);
 	}

}
