package com.nettom.ace.ucmdb.ui.views.container.transmissionlink;

import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.TransmissionLinkEditComponent;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TR_LINK_GENERAL, layout = TransmissionLinkDetailsView.class)
public class TransmissionLinkEditContainer extends ContentContainer<InvTransmissionLink> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public TransmissionLinkEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new TransmissionLinkEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_TRANSMISSION_LINK);
	}
}
