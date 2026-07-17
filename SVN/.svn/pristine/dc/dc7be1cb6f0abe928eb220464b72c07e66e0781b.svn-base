package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;


import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.domain.service.network.MdfCabinetService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.MdfCabinetView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_PAGE_CONFIGURE_MDF_CABINET, layout = CopperDistributionFrameDetailsView.class)
public class InvCopperDistributionFrameConfigureMdfCabinetContainer extends ContentContainer<InvCopperDistributionFrame>{

	private static final long serialVersionUID = -281914987158449227L;

	MdfCabinetService mdfCabinetService;
	MdfCabinetView mdfCabinetView;
	 
	public InvCopperDistributionFrameConfigureMdfCabinetContainer(MdfCabinetService mdfCabinetService) {
		this.mdfCabinetService = mdfCabinetService;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		mdfCabinetView = new MdfCabinetView(mdfCabinetService,elementObjectId);
		add(mdfCabinetView);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_CABINET);
	}
}
