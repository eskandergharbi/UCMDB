package com.nettom.ace.ucmdb.ui.views.container.smartextension;

import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.SmartExtensionLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.SmartExtensionEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SMART_EXTENSION_PAGE_GENERAL, layout = SmartExtensionDetailsView.class)
public class InvSmartExtensionEditContainer extends ContentContainer<InvSmartExtension> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvSmartExtensionEditContainer(GisContext builder,SmartExtensionLayerService smartExtensionLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new SmartExtensionEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_SMART_EXTENSION);
	}
}
