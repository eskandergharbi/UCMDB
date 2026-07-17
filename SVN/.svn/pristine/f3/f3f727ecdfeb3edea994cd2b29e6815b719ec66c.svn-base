package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.IpDataTabView;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODEB_IP_CONFIGURATION, layout = NodeBDetailsView.class)
public class IpConfigurationNodeBContainer extends ContentContainer<InvNodeB> {

	private static final long serialVersionUID = -3640748180435470693L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		setContent(new IpDataTabView(elementObjectId, PossibleNodeType.NodeB,
				UcmdbServices.getInstance().getInvIPDataService(),
				UcmdbServices.getInstance().getInvIPDataV6Service()));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_CONFIGURATION_ON_NODE_B);
	}
}
