package com.nettom.ace.ucmdb.ui.views.container.nepgeneralpreferences;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.explorer.views.VersionManagementView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.VersionManagementPage;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.VERSION_MANAGEMENT, layout = VersionManagementPage.class)
public class VersionManagementViewContainer extends ContentContainer<Version>{

	private static final long serialVersionUID = 2845916831598803187L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new VersionManagementView(UcmdbServiceProvider.getInstance().getVersionService(), elementObjectId));
	}
}