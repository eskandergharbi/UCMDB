package com.nettom.ace.ucmdb.ui.views.container.xdslbox;

import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.XDSLBoxView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvXdslBoxPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_BOX, layout = InvXdslBoxPage.class)
public class InvXDSLBoxViewContainer extends ContentContainer<InvXDSLBox> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new XDSLBoxView(UcmdbServices.getInstance().getInvXDSLBoxService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.XDSL_BOX_SHOW_REPORT);
	}
}
