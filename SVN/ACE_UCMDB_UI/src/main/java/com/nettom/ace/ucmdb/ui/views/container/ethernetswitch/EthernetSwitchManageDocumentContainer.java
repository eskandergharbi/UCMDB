package com.nettom.ace.ucmdb.ui.views.container.ethernetswitch;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvEthernetSwitch;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ETHERNET_SWITCH_PAGE_DOCUMENTS, layout = EthernetSwitchDetailsView.class)
public class EthernetSwitchManageDocumentContainer extends ManageDocumentContainer<InvEthernetSwitch>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId,PossibleNodeType.EthernetSwitch,documentManagementRestApi,pageNum,pageSize,category));
	}
}
