package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.domain.service.NamingRulesService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.NamingRulesCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.nepgeneralpreferences.NamingRulesViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.EQUIPMENT_PREFERENCES)
public class NamingRulesPage extends UcmdbAbstractPage<NamingRules, String> {

	private static final long serialVersionUID = 6670234979015333668L;

	private static final String NAMING_RULES = getTranslation("ucmdb.view.mdf-cabinet.naming-rule");

//	private static final String NEW_NODE = getTranslation("ucmdb.page.tab.new-node");
//	private static final String EDIT_NODE = getTranslation("ucmdb.page.tab.node.edit");

	public NamingRulesPage(NamingRulesService namingRulesService) {
		super(namingRulesService, null);

		reportTab = openTab("Naming Rules", NamingRulesViewContainer.class, false, null, UcmdbActionConst.NAMING_RULES);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + NAMING_RULES, "EDIT " + NAMING_RULES, null, null,
				NamingRulesCsvImportContainer.class, event);
	}

//	@Override
//	protected boolean canActivate() {
//		return SecurityUtils.isAccessGranted(UcmdbActionConst.NAMING_RULES_SHOW_REPORT);
//	}
}