package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COAX_CABLE_DOCUMENTS, layout = CoaxCableDetailsView.class)
public class InvCoaxCableManageDocumentContainer extends ManageDocumentContainer<InvCoaxCable> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId, PossibleNodeType.COAX_CABLE, documentManagementRestApi, pageNum,
				pageSize, category));
	}
}