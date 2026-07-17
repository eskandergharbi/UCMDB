package com.nettom.ace.ucmdb.ui.views.container.coppercable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_CABLE_DOCUMENTS, layout = CopperCableDetailsView.class)
public class InvCopperCableManageDocumentContainer extends ManageDocumentContainer<InvCopperCable> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId, PossibleNodeType.CopperCable, documentManagementRestApi, pageNum,
				pageSize, category));
	}
}
