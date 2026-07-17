package com.nettom.ace.ucmdb.ui.views.container.circuittraffic;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.CircuitTrafficEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CIRCUIT_TRAFFIC_GENERAL, layout = CircuitTrafficDetailsView.class)
public class CircuitTrafficEditContainer extends ContentContainer<InvCircuitTraffic> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public CircuitTrafficEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CircuitTrafficEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_CIRCUIT_TRAFFIC);
	}
}