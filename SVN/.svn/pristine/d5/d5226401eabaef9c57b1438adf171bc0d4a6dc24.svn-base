package com.nettom.ace.ucmdb.ui.views.container.lambdaroute;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.LambdaRouteHopPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(LambdaRouteHopPage.class)
public class InvLambdaRouteHopDetailsView extends AbstractTabComponent<InvLambdaRouteHop> {

	private static final long serialVersionUID = 1L;

	public InvLambdaRouteHopDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvLambdaRouteHopService());

	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvLambdaRouteEditContainer.class, UcmdbActionConst.EDIT_LAMBDA_ROUTE);
		createTab(ELEMENT, LambdaRouteHopViewContainer.class, UcmdbActionConst.LAMBDA_ROUTE_SHOW_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}