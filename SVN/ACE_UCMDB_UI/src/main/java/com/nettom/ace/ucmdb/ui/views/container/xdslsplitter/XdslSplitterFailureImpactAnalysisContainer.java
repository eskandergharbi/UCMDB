package com.nettom.ace.ucmdb.ui.views.container.xdslsplitter;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FailureImpactAnalysisReport;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_SPLITTER_NE_FAILURE_IMPACT_ANALYSIS, layout = XDSLSplitterDetailsView.class)
public class XdslSplitterFailureImpactAnalysisContainer extends ContentContainer<InvXDSLSplitter> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5831995631782510332L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FailureImpactAnalysisReport(elementObjectId, PossibleNodeType.XDSL_SPLITTER, false));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_SPLITTER);
	}
}
