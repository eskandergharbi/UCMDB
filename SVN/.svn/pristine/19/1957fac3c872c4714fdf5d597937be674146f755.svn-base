package com.nettom.ace.ucmdb.ui.views.container.passivenode;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.InvPassiveNodeView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.staticelement.PassiveCatalogPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PASSIVE_CATALOG, layout = PassiveCatalogPage.class)
public class InvPassiveCatalogViewContainer extends ContentContainer<InvPassiveElement> {

	private static final long serialVersionUID = 8715370879692143070L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvPassiveNodeView(UcmdbServices.getInstance().getInvPassiveElementService(),
				PossibleNodeType.PassiveCatalog));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PASSIVE_CATALOG_SHOW_REPORT);
	}
}
