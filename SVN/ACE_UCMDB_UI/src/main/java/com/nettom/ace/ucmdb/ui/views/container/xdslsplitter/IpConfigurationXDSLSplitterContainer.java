package com.nettom.ace.ucmdb.ui.views.container.xdslsplitter;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.IpDataTabView;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.XDSL_SPLITTER_PAGE_IP_CONFIGURATION, layout = XDSLSplitterDetailsView.class)
public class IpConfigurationXDSLSplitterContainer extends ContentContainer<InvXDSLSplitter> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new IpDataTabView(elementObjectId, PossibleNodeType.XDSL_SPLITTER,
				UcmdbServices.getInstance().getInvIPDataService(),
				UcmdbServices.getInstance().getInvIPDataV6Service()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_CONFIGURATION_ON_XDSL_SPLITTER);
	}
}
