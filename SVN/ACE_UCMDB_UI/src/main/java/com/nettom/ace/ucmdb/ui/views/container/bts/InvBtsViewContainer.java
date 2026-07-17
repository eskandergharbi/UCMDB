package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.explorer.views.BtsView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.BtsPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BTS_PAGE, layout = BtsPage.class)
public class InvBtsViewContainer extends ContentContainer<InvBts>{

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new BtsView(UcmdbServices.getInstance().getInvBtsService()));
		
		QueryParameters param = new QueryParameters(queryParameters);
		
		NavigationParam navigationParam = new NavigationParam();
		navigationParam.setActionId(UcmdbActionConst.BTS_SHOW_REPORT);
		navigationParam.setLocation(AppRouteConstant.INV_BTS_PAGE);
		navigationParam.setQueryParameters(param);
		
		UcmdbUIUtils.navigateParam(navigationParam);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BTS_SHOW_REPORT);
	}
}
