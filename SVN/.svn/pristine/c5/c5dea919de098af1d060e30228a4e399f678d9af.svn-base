package com.nettom.ace.ucmdb.ui.views.container.ont;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOnt;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FailureImpactAnalysisReport;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ONT_FAILURE_IMPACT_ANALYSIS, layout = OntDetailsView.class)
public class OntFailureImpactAnalysisContainer extends ContentContainer<InvOnt> {
	/**
	 * 
	 */
	private static final long serialVersionUID = 4294572159748249979L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FailureImpactAnalysisReport(elementObjectId, PossibleNodeType.ONT, false));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_ONT);
	}
}
