package com.nettom.ace.ucmdb.ui.views.container.customizedconfigurationtemplates;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.CustomizedConfigurationTemplatesView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.CustomizedConfigurationTemplatesPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CUSTOMIZED_CONFIGURATION_TEMPLATES, layout = CustomizedConfigurationTemplatesPage.class)
public class CustomizedConfigurationTemplatesViewContainer extends ContentContainer<ElementCustomizedAttribute> {

	private static final long serialVersionUID = 2845916831598803187L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CustomizedConfigurationTemplatesView(
				UcmdbServices.getInstance().getElementCustomizedAttributeService(), PossibleNodeType.physical_conf));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT);
	}
}