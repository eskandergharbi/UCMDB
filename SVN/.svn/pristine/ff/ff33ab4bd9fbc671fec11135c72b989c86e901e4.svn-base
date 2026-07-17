package com.nettom.ace.ucmdb.ui.views.container.splicemodules;

import com.nettom.ace.ucmdb.domain.model.view.network.InvSpliceModules;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.SpliceModulesEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.SPLICE_MODULES_PAGE_GENERAL, layout = InvSpliceModulesDetailsView.class)
public class InvSpliceModulesEditContainer extends ContentContainer<InvSpliceModules> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvSpliceModulesEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new SpliceModulesEditComponent(elementObjectId, gmapBuilder));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_SPLICE_MODULE);
	}
}
