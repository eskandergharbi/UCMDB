package com.nettom.ace.ucmdb.ui.views.container;

import java.util.Collections;
import java.util.Optional;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.router.BeforeEnterEvent;

public abstract class CellContentContainer<E extends PersistentEntity<?>> extends ContentContainer<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4089049599974497357L;
	protected String cellName;
	
	public CellContentContainer() {
		super();
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		cellName = null;
		super.beforeEnter(event);
		boolean create = queryParameters
			    .getOrDefault(AppConst.CREATE, Collections.emptyList())
			    .stream()
			    .findFirst()
			    .map(Boolean::parseBoolean)
			    .orElse(false);
		
		if(!create) {
			Optional<String> cellNameOpt = queryParameters.getOrDefault(AppConst.CELL_NAME, Collections.emptyList())
                                      .stream()
                                      .findFirst();
			if(cellNameOpt.isPresent())
				cellName = UcmdbUIUtils.urlDecode(cellNameOpt.get());
		}
		
//		if (elementObjectId == null) {
//	        throw new IllegalArgumentException("Missing route parameters: elementId is null");
//		}
	}
}
