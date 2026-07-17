package com.nettom.ace.ucmdb.ui.views.container.site;

import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.SiteLayerService;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.location.SiteMiscellaneousDetailsEdit;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SITE_MISCELLANEOUS, layout = SiteDetailsView.class)
public class SiteMiscellaneousDetailsEditContainer extends ContentContainer<InvSite> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public SiteMiscellaneousDetailsEditContainer(GisContext builder,SiteLayerService siteLayerService) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SiteMiscellaneousDetailsEdit(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.SITE_MISCELLANEOUS);
	}
}
