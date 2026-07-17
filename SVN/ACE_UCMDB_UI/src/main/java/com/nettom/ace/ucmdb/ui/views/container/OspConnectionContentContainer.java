package com.nettom.ace.ucmdb.ui.views.container;

import java.util.Collections;
import java.util.Optional;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.router.BeforeEnterEvent;

public abstract class OspConnectionContentContainer<E extends PersistentEntity<?>> extends ContentContainer<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3334980175196008401L;
	protected String ospConnectionId;
	
	public OspConnectionContentContainer() {
		super();
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		ospConnectionId = null;
		super.beforeEnter(event);
		
		boolean create = queryParameters
			    .getOrDefault(AppConst.CREATE, Collections.emptyList())
			    .stream()
			    .findFirst()
			    .map(Boolean::parseBoolean)
			    .orElse(false);
		
		if(!create) {
			Optional<String> ospConnectionIdOpt = queryParameters.getOrDefault(AppConst.OSPCONEECTIONID, Collections.emptyList())
                                      .stream()
                                      .findFirst();
	        
			if(ospConnectionIdOpt.isPresent())
				ospConnectionId = UcmdbUIUtils.urlDecode(ospConnectionIdOpt.get());
			
//			if (ospConnectionId == null) {
//		        throw new IllegalArgumentException("Missing route parameters: ospConnectionId is null");
//			}
		}
		
//		
//		if (elementObjectId == null) {
//	        throw new IllegalArgumentException("Missing route parameters: elementId is null");
//		}
	}
}
