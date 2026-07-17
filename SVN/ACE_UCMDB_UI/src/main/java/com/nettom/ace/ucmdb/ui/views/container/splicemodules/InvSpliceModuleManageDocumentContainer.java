package com.nettom.ace.ucmdb.ui.views.container.splicemodules;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SPLICE_MODULES_PAGE_DOCUMENTS, layout = InvSpliceModulesDetailsView.class)
public class InvSpliceModuleManageDocumentContainer extends ManageDocumentContainer<InvSpliceModules> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId, PossibleNodeType.SpliceModule, documentManagementRestApi,
				pageNum, pageSize, category));
	}
}