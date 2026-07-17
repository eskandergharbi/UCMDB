package com.nettom.ace.ucmdb.ui.views.container.nodeb;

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

@Route(value = AppRouteConstant.NODEB_CELLS_DOCUMENTS, layout = ThreeGCellDetailsView.class)
public class ThreegCellManageDocumentContainer extends ManageDocumentContainer<InvNodeB>{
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
		setContent(new ManageDocumentPage(elementObjectId,PossibleNodeType.ThreeGCell,documentManagementRestApi,pageNum,pageSize,category));
	}
}
