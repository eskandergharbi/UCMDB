package com.nettom.ace.ucmdb.ui.views.container.gnodeb;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvGNodeB;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.GNODEB_DOCUMENTS, layout = GNodeBDetailsView.class)
public class InvGNodeBManageDocumentContainer extends ManageDocumentContainer<InvGNodeB>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId,PossibleNodeType.gNodeB,documentManagementRestApi,pageNum,pageSize,category));
	}
}
