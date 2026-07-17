package com.nettom.ace.ucmdb.ui.views.container.coreelement;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.CoreElementView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvCoreelementPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CORE_ELEMENT, layout = InvCoreelementPage.class)
public class InvCoreElementViewContainer extends ContentContainer<InvCoreElement>{

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new CoreElementView(UcmdbServices.getInstance().getInvCoreElementService()));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CORE_ELEMENT_SHOW_REPORT);
	}
}
