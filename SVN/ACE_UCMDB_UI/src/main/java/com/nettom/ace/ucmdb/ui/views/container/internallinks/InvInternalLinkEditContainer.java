package com.nettom.ace.ucmdb.ui.views.container.internallinks;

import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.TransmissionLinkLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.TransmissionLinkEditComponent;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.INTERNAL_LINK_GENERAL, layout = InternalLinkDetailsView.class)
public class InvInternalLinkEditContainer extends ContentContainer<InvTransmissionLink> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvInternalLinkEditContainer(GisContext builder,TransmissionLinkLayerService transmissionLinkLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
 		setContent(new TransmissionLinkEditComponent(elementObjectId, gmapBuilder, queryParameters));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_INTERNAL_LINK);
	}
}
