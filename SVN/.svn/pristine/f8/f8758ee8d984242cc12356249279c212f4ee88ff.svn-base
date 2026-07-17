package com.nettom.ace.ucmdb.ui.views.container.bts;

import java.util.Collections;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BTS_PAGE_CELLS_DOCUMENTS, layout = GsmCellDetailsView.class)
public class GsmCellManageDocumentContainer extends ManageDocumentContainer<InvNodeB> {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		queryParameters = event.getLocation().getQueryParameters().getParameters();
	      
		Optional<String> elementIdOpt = queryParameters.getOrDefault(UcmdbConstant.CELL_NAME, Collections.emptyList())
                                      .stream()
                                      .findFirst();
        
		if(elementIdOpt.isPresent())
			elementObjectId = UcmdbUIUtils.urlDecode(elementIdOpt.get());
		setContent(new ManageDocumentPage(elementObjectId, PossibleNodeType.GSM_CELL, documentManagementRestApi, pageNum, pageSize, category));
	}
}
