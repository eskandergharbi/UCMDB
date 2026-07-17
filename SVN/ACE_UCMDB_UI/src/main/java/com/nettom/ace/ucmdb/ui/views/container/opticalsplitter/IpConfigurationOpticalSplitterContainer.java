package com.nettom.ace.ucmdb.ui.views.container.opticalsplitter;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.IpDataTabView;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.OPTICAL_SPLITTER_PAGE_IP_CONFIGURATION, layout = OpticalSplitterDetailsView.class)
public class IpConfigurationOpticalSplitterContainer extends ContentContainer<InvOpticalSplitter> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new IpDataTabView(elementObjectId, PossibleNodeType.Optical_Splitter,
				UcmdbServices.getInstance().getInvIPDataService(),
				UcmdbServices.getInstance().getInvIPDataV6Service()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.OPTICAL_SPLITTER_IP_CONFIGURATION);
	}
}
