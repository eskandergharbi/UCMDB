package com.nettom.ace.ucmdb.ui.views.container.coaxcable;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.explorer.views.CoaxCableView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COAX_CABLE, layout = CoaxCablePage.class)
public class CoaxCableViewContainer extends ContentContainer<InvCoaxCable>{

	private static final long serialVersionUID = -1656770747248563375L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CoaxCableView(UcmdbServices.getInstance().getInvCoaxCableService()));
		
		QueryParameters param = new QueryParameters(queryParameters);
		
		NavigationParam navigationParam = new NavigationParam();
		navigationParam.setActionId(UcmdbActionConst.COAX_CABLE_SHOW_REPORT);
		navigationParam.setLocation(AppRouteConstant.INV_COAX_CABLE);
		navigationParam.setQueryParameters(param);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COAX_CABLE_SHOW_REPORT);
	}
}
