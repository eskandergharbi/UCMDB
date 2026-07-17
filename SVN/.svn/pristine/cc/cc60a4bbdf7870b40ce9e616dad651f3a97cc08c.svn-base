package com.nettom.ace.ucmdb.ui.views.container.xdslbox;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLBox;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FailureImpactAnalysisReport;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_BOX_NE_FAILURE_IMPACT_ANALYSIS, layout = XDSLBoxDetailsView.class)
public class XdslBoxFailureImpactAnalysisContainer extends ContentContainer<InvXDSLBox> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4979715777540344586L;
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FailureImpactAnalysisReport(elementObjectId, PossibleNodeType.XDSL_BOX, false));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_BOX);
	}
}
