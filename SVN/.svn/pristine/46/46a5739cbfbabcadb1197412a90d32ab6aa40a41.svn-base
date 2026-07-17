package com.nettom.ace.ucmdb.ui.views.container.capacityplanninginfo;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCapacityPlanningInfo;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.explorer.views.CapacityPlanningInfoView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.CapacityPlanningInfoPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CPACITY_PLANINNG_INFO_CONTAINER, layout = CapacityPlanningInfoPage.class)
public class CapacityPlanningInfoViewContainer extends ContentContainer<InvCapacityPlanningInfo> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CapacityPlanningInfoView(UcmdbServiceProvider.getInstance().getInvCapacityPlanningInfoService()));
		
		QueryParameters param = new QueryParameters(queryParameters);
		
		NavigationParam navigationParam = new NavigationParam();
		navigationParam.setActionId(UcmdbActionConst.CAPACITY_PLANNING_INFO_SHOW_REPORT);
		navigationParam.setLocation(AppRouteConstant.INV_CPACITY_PLANINNG_INFO_CONTAINER);
		navigationParam.setQueryParameters(param);
		
		UcmdbUIUtils.navigateParam(navigationParam);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CAPACITY_PLANNING_INFO_SHOW_REPORT);
	}
}