package com.nettom.ace.ucmdb.ui.views.container.misctraffic;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MISC_TRAFFIC_DOCUMENTS, layout = InvMiscTrafficDetailsView.class)
public class InvMiscTrafficManageDocumentContainer extends ManageDocumentContainer<InvMiscTraffic>{
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId,PossibleNodeType.MiscTraffic,documentManagementRestApi,pageNum,pageSize,category));
	}
}