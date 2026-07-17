package com.nettom.ace.ucmdb.ui.views.container.site;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.FailureImpactAnalysisReport;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_FAILURE_IMPACT_ANALYSIS, layout = SiteDetailsView.class)
public class SiteFailureImpactAnalysisContainer extends ContentContainer<InvSite> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1063862114389550414L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new FailureImpactAnalysisReport(elementObjectId, PossibleNodeType.Site, false));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.FAILURE_IMPACT_ANALYSIS_ON_SITE);
	}
}
