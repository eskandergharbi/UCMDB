package com.nettom.ace.ucmdb.ui.views.container.mask;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMasks;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.MasksEditComponent;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MASKS_PAGE_GENERAL, layout = InvMasksDetailsView.class)
public class InvMasksEditContainer extends ContentContainer<InvMasks> {

	private static final long serialVersionUID = 1L;

	protected GisContext gmapBuilder;

	public InvMasksEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new MasksEditComponent(elementObjectId, gmapBuilder));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_MASK);
	}
}
