package com.nettom.ace.ucmdb.ui.views.container.smartextension;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvSmartExtension;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.LightPhysicalConfigurationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SMART_EXTENSION_PAGE_PHYSICAL, layout = SmartExtensionDetailsView.class)
public class PhysicalConfigurationViewSmartExtensionContainer extends ContentContainer<InvSmartExtension> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new LightPhysicalConfigurationView(UcmdbServices.getInstance().getInvLightPhysicalConfigurationService(),
				PossibleNodeType.SmartExtension, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.INVENTORY_ON_SMART_EXTENSION);
	}
}
