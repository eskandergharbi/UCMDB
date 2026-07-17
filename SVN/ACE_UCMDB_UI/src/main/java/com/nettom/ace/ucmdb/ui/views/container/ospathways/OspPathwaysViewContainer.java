package com.nettom.ace.ucmdb.ui.views.container.ospathways;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.OspPathwayView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OSP_PATHWAY, layout = OspPathwaysPage.class)
public class OspPathwaysViewContainer extends ContentContainer<InvOspPathway> {

	private static final long serialVersionUID = -6531281044262567665L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new OspPathwayView(UcmdbServices.getInstance().getInvOspPathwayService()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OSP_PATHWAY_SHOW_REPORT);
	}
}
