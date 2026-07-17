package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.network.InvMdfMagazineService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.MdfMagazineView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_PAGE_CONFIGURE_MDF_MAGAZINE, layout = CopperDistributionFrameDetailsView.class)
public class InvCopperDistributionFrameConfigureMdfMagazineContainer extends ContentContainer<InvCopperDistributionFrame>{

	private static final long serialVersionUID = 4610112714007497970L;
	
	InvMdfMagazineService invMdfMagazineService;
	MdfMagazineView mdfMagazineView;
	 
	public InvCopperDistributionFrameConfigureMdfMagazineContainer(InvMdfMagazineService invMdfMagazineService) {
		this.invMdfMagazineService = invMdfMagazineService;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
 		super.beforeEnter(event);
 		mdfMagazineView = new MdfMagazineView(invMdfMagazineService,elementObjectId);
		add(mdfMagazineView);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_MAGAZINE_REPORT);
	}
}
