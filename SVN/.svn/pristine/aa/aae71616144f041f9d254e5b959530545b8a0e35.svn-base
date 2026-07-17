package com.nettom.ace.ucmdb.ui.views.container.virtualethernet;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.VirtualEthernetView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.VirtualEthernetPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VIRTUAL_ETHERNET, layout = VirtualEthernetPage.class)
public class VirtualEthernetViewContainer extends ContentContainer<InvLogicalInterface> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VirtualEthernetView());
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VIRTUAL_ETHERNET_LOGICAL_INTERFACE);
	}
}
