package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.domain.service.view.InvLambdaRouteService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.lambda.LambdaRouteEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambda.InvLambdaViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class LambdaRoutePage extends UcmdbAbstractPage<InvLambdaRoute, String> {

	private static final long serialVersionUID = 6668194178916474686L;

	private static final String LAMBDA = getTranslation("ucmdb.view.lambda.report");

	public LambdaRoutePage(InvLambdaRouteService invLambdaService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invLambdaService, googleMapOverlay);
		reportTab = openTab(LAMBDA, InvLambdaViewContainer.class, false, null, UcmdbActionConst.LAMBDA_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvLambdaRoute selectedElement) {
		return selectedElement.getName();
	}

	@Override
	protected InvLambdaRoute loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvLambdaRouteService().findByIdAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return LAMBDA;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Lambda ", "Edit ", LambdaRouteEditContainer.class, LambdaRouteEditContainer.class,
				event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SHOW_REPORT);
	}
}