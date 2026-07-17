package com.nettom.ace.ucmdb.ui.views.container.powerbudgeting;

import com.nettom.ace.ucmdb.domain.model.view.network.InvPowerBudgeting;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.InvPowerBudgetingView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvPowerBudgetingPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.POWER_BUDGETING, layout = InvPowerBudgetingPage.class)
public class PowerBudgetingViewContainer extends ContentContainer<InvPowerBudgeting> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvPowerBudgetingView());
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.POWER_BUDGETING_SHOW_REPORT);
	}
}
