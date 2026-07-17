package com.nettom.ace.ucmdb.ui.views.container.xdslsplitter;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.LightPhysicalConfigurationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_SPLITTER_PAGE_PHYSICAL, layout = XDSLSplitterDetailsView.class)
public class PhysicalConfigurationViewXDSLSplitterContainer extends ContentContainer<InvXDSLSplitter> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new LightPhysicalConfigurationView(UcmdbServices.getInstance().getInvLightPhysicalConfigurationService(),
				PossibleNodeType.XDSL_SPLITTER, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.INVENTORY_ON_XDSL_SPLITTER);
	}
}