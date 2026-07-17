package com.nettom.ace.ucmdb.ui.views.container.transmissionlink;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FailureImpactAnalysisReport;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TR_LINK_FAILURE_IMPACT_ANALYSIS, layout = TransmissionLinkDetailsView.class)
public class TransmissionLinkFailureImpactAnalysis extends ContentContainer<InvTransmissionLink> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1295104594488255671L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FailureImpactAnalysisReport(elementObjectId, PossibleNodeType.trlink, false));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FAILURE_IMPACT_ANALYSIS_ON_LINK);
	}
}
