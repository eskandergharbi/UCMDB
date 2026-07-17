package com.nettom.ace.ucmdb.ui.views.container.passivenode;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PASSIVE_NODE_DOCUMENTS, layout = PassiveNodeDetailsView.class)
public class PassiveNodeManageDocumentContainer extends ManageDocumentContainer<InvPassiveElement>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId,PossibleNodeType.PASSIVENODE,documentManagementRestApi,pageNum,pageSize,category));
	}
}