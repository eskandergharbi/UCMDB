package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.service.network.ElementCustomizedAttributeService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.customizedconfigurationtemplates.CustomizedConfigurationTemplatesEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.customizedconfigurationtemplates.CustomizedConfigurationTemplatesViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.TEMPLATES)
public class CustomizedConfigurationTemplatesPage extends UcmdbAbstractPage<ElementCustomizedAttribute, String> {

	private static final long serialVersionUID = 6670234979015333668L;

	private static final String CUSTOMIZED_CONFIGURATION_TEMPLATES = getTranslation(
			"ucmdb.page.customized.configuration.templates");

	public CustomizedConfigurationTemplatesPage(ElementCustomizedAttributeService Service) {
		super(Service, null);

		reportTab = openTab(CUSTOMIZED_CONFIGURATION_TEMPLATES, CustomizedConfigurationTemplatesViewContainer.class, false, null,
				UcmdbActionConst.CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("NEW " + CUSTOMIZED_CONFIGURATION_TEMPLATES, "EDIT " + CUSTOMIZED_CONFIGURATION_TEMPLATES,
				CustomizedConfigurationTemplatesEditContainer.class,
				CustomizedConfigurationTemplatesEditContainer.class, /* NamingRulesCsvImportContainer.class, */ event);
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT);
	}
}