package com.nettom.ace.ucmdb.ui.views.container.repeater;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRepeater;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.RepeaterView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvRepeaterPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.REPEATER, layout = InvRepeaterPage.class)
public class InvRepeaterViewContainer extends ContentContainer<InvRepeater> {

	private static final long serialVersionUID = -7809195344906591439L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new RepeaterView(UcmdbServices.getInstance().getInvRepeaterService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.REPEATER_SHOW_REPORT);
	}
}
