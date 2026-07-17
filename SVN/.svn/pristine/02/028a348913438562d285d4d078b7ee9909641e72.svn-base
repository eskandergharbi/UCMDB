package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.ui.explorer.views.MdfPortView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.COPPER_DISTRIBUTION_PAGE_CONFIGURE_MDF_PORT, layout = CopperDistributionFrameDetailsView.class)
public class InvCopperDistributionFrameConfigureMdfPortContainer extends ContentContainer<InvCopperDistributionFrame>{
	private static final long serialVersionUID = -281914987158449227L;

	MdfPortView mdfPortView;
	 
	public InvCopperDistributionFrameConfigureMdfPortContainer() {
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new MdfPortView(elementObjectId));
	}
}
