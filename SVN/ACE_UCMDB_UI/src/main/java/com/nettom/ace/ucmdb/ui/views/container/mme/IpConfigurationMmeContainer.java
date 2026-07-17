package com.nettom.ace.ucmdb.ui.views.container.mme;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMme;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.IpDataTabView;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.MME_IP_CONFIGURATION, layout = InvMmeDetailsView.class)
public class IpConfigurationMmeContainer extends ContentContainer<InvMme> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new IpDataTabView(elementObjectId, PossibleNodeType.MME,
				UcmdbServices.getInstance().getInvIPDataService(),
				UcmdbServices.getInstance().getInvIPDataV6Service()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_CONFIGURATION_ON_MME);
	}
}
