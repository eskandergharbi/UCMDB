package com.nettom.ace.ucmdb.ui.views.container;

import java.util.Collections;
import java.util.Optional;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.router.BeforeEnterEvent;

public abstract class CommandContentContainer<E extends PersistentEntity<?>> extends ContentContainer<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9115124790855731782L;
	protected String commandName;
	
	public CommandContentContainer() {
		super();
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		commandName = null;
		super.beforeEnter(event);
		
		boolean create = queryParameters
			    .getOrDefault(AppConst.CREATE, Collections.emptyList())
			    .stream()
			    .findFirst()
			    .map(Boolean::parseBoolean)
			    .orElse(false);
		
		if(!create) {
			Optional<String> commandNameOpt = queryParameters.getOrDefault(AppConst.COMMAND_NAME, Collections.emptyList())
					.stream().findFirst();
			if(commandNameOpt.isPresent()) {
				this.commandName = UcmdbUIUtils.urlDecode(commandNameOpt.get()); 
			}
		}
//		
//		if (elementObjectId == null) {
//	        throw new IllegalArgumentException("Missing route parameters: elementId is null");
//		}
	}
}
