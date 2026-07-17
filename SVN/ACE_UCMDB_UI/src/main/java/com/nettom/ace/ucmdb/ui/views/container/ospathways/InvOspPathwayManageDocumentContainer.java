package com.nettom.ace.ucmdb.ui.views.container.ospathways;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.common.dm.ui.ManageDocumentPage;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ManageDocumentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OSP_PATHWAY_PAGE_DOCUMENTS, layout = OspPathwaysDetailsView.class)
public class InvOspPathwayManageDocumentContainer extends ManageDocumentContainer<InvOspPathway> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new ManageDocumentPage(elementObjectId, PossibleNodeType.OspPathway, documentManagementRestApi, pageNum,
				pageSize, category));
	}
}