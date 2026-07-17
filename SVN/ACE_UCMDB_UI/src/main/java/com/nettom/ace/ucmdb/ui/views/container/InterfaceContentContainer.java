package com.nettom.ace.ucmdb.ui.views.container;

import java.util.Collections;
import java.util.Optional;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.router.BeforeEnterEvent;

public abstract class InterfaceContentContainer<E extends PersistentEntity<?>> extends ContentContainer<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1285648868071616179L;
	protected String interfaceName;
	
	public InterfaceContentContainer() {
		super();
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		interfaceName = null;
		super.beforeEnter(event);
		boolean create = queryParameters
			    .getOrDefault(AppConst.CREATE, Collections.emptyList())
			    .stream()
			    .findFirst()
			    .map(Boolean::parseBoolean)
			    .orElse(false);
		
		if(!create) {
			Optional<String> interfaceNameOpt = queryParameters.getOrDefault(AppConst.INTERFACE_NAME, Collections.emptyList())
                                      .stream()
                                      .findFirst();
	        
			if(interfaceNameOpt.isPresent())
				interfaceName = UcmdbUIUtils.urlDecode(interfaceNameOpt.get());
		}
		
//		if (elementObjectId == null) {
//	        throw new IllegalArgumentException("Missing route parameters: elementId is null");
//		}
	}
}
