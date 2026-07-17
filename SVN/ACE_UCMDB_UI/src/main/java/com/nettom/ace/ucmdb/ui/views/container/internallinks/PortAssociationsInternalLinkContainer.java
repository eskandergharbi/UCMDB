package com.nettom.ace.ucmdb.ui.views.container.internallinks;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.TrLinkPortAssociationsComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.INTERNAL_LINK_PORT, layout = InternalLinkDetailsView.class)
public class PortAssociationsInternalLinkContainer extends ContentContainer<InvTransmissionLink> {

	private static final long serialVersionUID = 1L;

	public PortAssociationsInternalLinkContainer() {

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new TrLinkPortAssociationsComponent(UcmdbServices.getInstance().getInvTransmissionLinkService(),
				PossibleNodeType.trlink, elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.INTERNAL_LINK_PORT_ASSOCIATIONS);
	}
}
