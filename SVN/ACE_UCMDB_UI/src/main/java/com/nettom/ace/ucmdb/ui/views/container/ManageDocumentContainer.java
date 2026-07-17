package com.nettom.ace.ucmdb.ui.views.container;

 

import org.springframework.beans.factory.annotation.Autowired;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.ui.common.dm.service.DocumentManagementRestApi;

public class ManageDocumentContainer<E extends PersistentEntity<?>> extends ContentContainer<E> {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@Autowired
	protected DocumentManagementRestApi documentManagementRestApi;
 
}
