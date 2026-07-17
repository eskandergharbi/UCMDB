package com.nettom.ace.ucmdb.ui.views.container.systempreferences;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.SystemPreferencesEditComponent;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SYSTEM_PREFERENCES_GENERAL, layout = SettingsLayout.class)
public class SystemPreferencesEditContainer extends ContentContainer<NepGeneralPreferences> {

	private static final long serialVersionUID = 1L;

	protected GMapOverlay googleMapOverlay;

	public SystemPreferencesEditContainer(GMapOverlay googleMapOverlay) {
		this.googleMapOverlay = googleMapOverlay;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SystemPreferencesEditComponent(UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SYSTEM_PREFERENCES);
	}
}