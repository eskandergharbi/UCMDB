package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaService;
import com.nettom.ace.ucmdb.domain.service.view.InvLambdaServiceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.lambdaservice.InvLambdaSEditContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambdaservice.LambdaServiceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class LambdaServicePage extends UcmdbAbstractPage<InvLambdaService, String> {

	private static final long serialVersionUID = 6668194178916474686L;

	private static final String LAMBDA_S = getTranslation("ucmdb.view.lambda.service.report");

	public LambdaServicePage(InvLambdaServiceService invLambdaSService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invLambdaSService, googleMapOverlay);
		reportTab = openTab(LAMBDA_S, LambdaServiceViewContainer.class, false, null,
				UcmdbActionConst.LAMBDA_SERVICE_SHOW_REPORT);
	}

	@Override
	protected String getObjectId(InvLambdaService selectedElement) {
		return selectedElement.getName();
	}

	@Override
	protected InvLambdaService loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvLambdaServiceService().findByNameAndVersionId(editedelementId,
				getSelectedVersionId());
	}

	@Override
	protected String getReportTabTitle() {
		return LAMBDA_S;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter("New Lambda S ", "Edit Lambda  S : ", InvLambdaSEditContainer.class,
				InvLambdaSEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SERVICE_SHOW_REPORT);
	}
}