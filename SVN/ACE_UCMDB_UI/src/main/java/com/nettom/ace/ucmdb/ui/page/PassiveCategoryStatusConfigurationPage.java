package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;
import com.nettom.ace.ucmdb.domain.service.PassiveElementStatusService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryStatusConfigurationEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivecategory.PassiveCategoryStatusConfigurationViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.PASSIVECATEGORY)
public class PassiveCategoryStatusConfigurationPage extends UcmdbAbstractPage<PassiveElementStatus, String> {

	private static final long serialVersionUID = 6670234979015333668L;

	private static final String STATUS_CONFIGURATION = getTranslation(
			"ucmdb.view.passive-category.status.configuration.report");

	public PassiveCategoryStatusConfigurationPage(PassiveElementStatusService invPassiveCategoryService) {
		super(invPassiveCategoryService, null);

		reportTab = openTab(STATUS_CONFIGURATION, PassiveCategoryStatusConfigurationViewContainer.class, false, null,
				UcmdbActionConst.PASSIVE_ELEMENTS_PREFERENCES_STATUS_CONFIGURATION);
	}

	@Override
	protected String getReportTabTitle() {
		return STATUS_CONFIGURATION;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New " + STATUS_CONFIGURATION, "Edit " + STATUS_CONFIGURATION,
				PassiveCategoryStatusConfigurationEditContainer.class,
				PassiveCategoryStatusConfigurationEditContainer.class, event);
	}
}