package com.nettom.ace.ucmdb.ui.views.container.customizedconfigurationtemplates;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.CustomizedConfigurationTemplateEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CUSTOMIZED_CONFIGURATION_TEMPLATES_GENERAL, layout = CustomizedConfigurationTemplatesDetailsView.class)
public class CustomizedConfigurationTemplatesEditContainer extends ContentContainer<ElementCustomizedAttribute> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public CustomizedConfigurationTemplatesEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CustomizedConfigurationTemplateEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_TWOG_LAC);
	}
}