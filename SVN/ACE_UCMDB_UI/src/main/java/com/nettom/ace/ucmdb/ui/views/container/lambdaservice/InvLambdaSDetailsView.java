package com.nettom.ace.ucmdb.ui.views.container.lambdaservice;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.LambdaServicePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(LambdaServicePage.class)
public class InvLambdaSDetailsView extends AbstractTabComponent<InvLambdaService> {

	private static final long serialVersionUID = 1L;

	public InvLambdaSDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvLambdaServiceService());

	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, InvLambdaSEditContainer.class, UcmdbActionConst.LAMBDA_SERVICE_SHOW_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}