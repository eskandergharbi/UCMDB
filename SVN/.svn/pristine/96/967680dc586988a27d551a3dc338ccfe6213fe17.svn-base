package com.nettom.ace.ucmdb.ui.views.container.router;

import java.util.Collections;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.RouterView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvRouterPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ROUTER, layout = InvRouterPage.class)
public class InvRouterViewContainer extends ContentContainer<InvRouter> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		// Read routeTypeCategory from query parameters
		RouterTypeCategory routeTypeCategory = null;
		Optional<String> routeTypeCategoryOpt = queryParameters
				.getOrDefault(AppConst.TYPE_CATEGORY, Collections.emptyList())
				.stream()
				.findFirst();
		
		if (routeTypeCategoryOpt.isPresent()) {
			String categoryStr = UcmdbUIUtils.urlDecode(routeTypeCategoryOpt.get());
			routeTypeCategory = RouterTypeCategory.fromString(categoryStr);
		}
		else
		{
			 
			queryParameters.put(AppConst.TYPE_CATEGORY, Collections.singletonList(RouterTypeCategory.ROUTER.toString()));
			UcmdbUIUtils.navigate("inv/router",new QueryParameters(queryParameters));
		}
		
		setContent(new RouterView(UcmdbServices.getInstance().getInvRouterService(), routeTypeCategory));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_SHOW_REPORT);
	}
}
