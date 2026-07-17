package com.nettom.ace.ucmdb.ui.views.container.lambda;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.LambdaRoutePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(LambdaRoutePage.class)
public class LambdaRouteDetailsView extends AbstractTabComponent<InvLambdaRoute> {

	private static final long serialVersionUID = 1L;

	private static final String MAP = getTranslation("ucmdb.view.tab.map");

	public LambdaRouteDetailsView(@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvLambdaRouteService());
	}

	protected void createTabs() {
		super.createTabs();

		createTab(DETAILS, LambdaRouteViewContainer.class, UcmdbActionConst.LAMBDA_SHOW_REPORT);

		createTab(ELEMENT, LambdaRouteEditContainer.class, UcmdbActionConst.EDIT_LAMBDA);

		createTab(MAP, LambdaRouteGisContainer.class, UcmdbActionConst.LAMBDA_SHOW_REPORT);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}