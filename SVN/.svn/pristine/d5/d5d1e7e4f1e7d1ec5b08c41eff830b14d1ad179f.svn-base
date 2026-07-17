package com.nettom.ace.ucmdb.ui.views.container.nodeb;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.InvRanInterfaceEditComponent;
import com.nettom.ace.ucmdb.ui.views.container.InterfaceContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODEB_RAN_INTERFACE_GENERAL, layout = RanInterfaceNodeBPage.class)
public class RanInterfaceEditNodeBContainer extends InterfaceContentContainer<InvNodeB> {

	private static final long serialVersionUID = -5199272263064053691L;

	protected GMapOverlay googleMapOverlay;

	public RanInterfaceEditNodeBContainer() {

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvRanInterfaceEditComponent(elementObjectId, interfaceName, PossibleNodeType.NodeB));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_NODE_B_INTERFACES);
	}
}
