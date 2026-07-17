package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.domain.service.view.InvLambdaRouteHopService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.lambdaroute.InvLambdaRouteEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambdaroute.LambdaRouteHopViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class LambdaRouteHopPage extends UcmdbAbstractPage<InvLambdaRouteHop, String> {

	private static final long serialVersionUID = 6668194178916474686L;

	private static final String LAMBDA_ROUTE = getTranslation("ucmdb.view.lambda.route.report");

	public LambdaRouteHopPage(InvLambdaRouteHopService invLambdaRouteService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invLambdaRouteService, googleMapOverlay);
		reportTab = openTab(LAMBDA_ROUTE, LambdaRouteHopViewContainer.class, false, null,
				UcmdbActionConst.LAMBDA_ROUTE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvLambdaRouteHop selectedElement) {
		return selectedElement.getName();
	}

	@Override
	protected InvLambdaRouteHop loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvLambdaRouteHopService().findByNameAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return LAMBDA_ROUTE;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Lambda Route ", "Edit Lambda Route : ", InvLambdaRouteEditContainer.class,
				InvLambdaRouteEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_ROUTE_SHOW_REPORT);
	}
}