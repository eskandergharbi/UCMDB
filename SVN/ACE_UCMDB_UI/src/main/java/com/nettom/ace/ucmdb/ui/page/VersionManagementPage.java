package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.nepgeneralpreferences.VersionManagementViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.VERSION_MANAGEMENT)
public class VersionManagementPage extends UcmdbAbstractPage<Version, String> {

	private static final long serialVersionUID = 6670234979015333668L;

	private static final String VERSION_MANAGEMENT = getTranslation("ucmdb.view.version.management");

//	private static final String NEW_NODE = getTranslation("ucmdb.page.tab.new-node");
//	private static final String EDIT_NODE = getTranslation("ucmdb.page.tab.node.edit");

	public VersionManagementPage(VersionService namingRulesService) {
		super(namingRulesService);

		reportTab = openTab("Version Management", VersionManagementViewContainer.class, false, null,
				UcmdbActionConst.VERSION_MANAGEMENT);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + VERSION_MANAGEMENT, "EDIT " + VERSION_MANAGEMENT, null, null, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VERSION_MANAGEMENT);
	}
}