package com.nettom.ace.ucmdb.ui.views.container.adm;

import com.nettom.ace.ucmdb.domain.model.view.network.InvAdm;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NavigationParam;
import com.nettom.ace.ucmdb.ui.explorer.views.AdmView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvAdmPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ADM_PAGE, layout = InvAdmPage.class)
public class InvAdmViewContainer extends ContentContainer<InvAdm> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new AdmView(UcmdbServices.getInstance().getInvAdmService()));
		
		QueryParameters param = new QueryParameters(queryParameters);
		
		NavigationParam navigationParam = new NavigationParam();
		navigationParam.setActionId(UcmdbActionConst.ADM_SHOW_REPORT);
		navigationParam.setLocation(AppRouteConstant.INV_ADM);
		navigationParam.setQueryParameters(param);
		
		UcmdbUIUtils.navigateParam(navigationParam);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ADM_SHOW_REPORT);
	}
}
