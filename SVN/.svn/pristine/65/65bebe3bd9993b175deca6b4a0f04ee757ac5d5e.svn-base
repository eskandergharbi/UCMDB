package com.nettom.ace.ucmdb.ui.views.container.circuittraffic;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.explorer.views.CircuitTrafficView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.CircuitTrafficPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CIRCUIT_TRAFFIC, layout = CircuitTrafficPage.class)
public class CircuitTrafficViewContainer extends ContentContainer<InvCircuitTraffic>{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new CircuitTrafficView(UcmdbServices.getInstance().getInvCircuitTrafficService()));
		
		QueryParameters param = new QueryParameters(queryParameters);
		
		NavigationParam navigationParam = new NavigationParam();
		navigationParam.setActionId(UcmdbActionConst.CIRCUIT_TRAFFIC_SHOW_REPORT);
		navigationParam.setLocation(AppRouteConstant.INV_CIRCUIT_TRAFFIC);
		navigationParam.setQueryParameters(param);
		
		UcmdbUIUtils.navigateParam(navigationParam);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CIRCUIT_TRAFFIC_SHOW_REPORT);
	}
}