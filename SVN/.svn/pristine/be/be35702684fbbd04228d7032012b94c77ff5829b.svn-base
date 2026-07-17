package com.nettom.ace.ucmdb.ui.views.container.rnc;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.InvRanInterfaceEditComponent;
import com.nettom.ace.ucmdb.ui.views.container.InterfaceContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RNC_RAN_INTERFACE_GENERAL, layout = RanInterfaceRncPage.class)
public class RanInterfaceEditRncContainer extends InterfaceContentContainer<InvRnc> {

	private static final long serialVersionUID = -5199272263064053691L;

	protected GMapOverlay googleMapOverlay;

	public RanInterfaceEditRncContainer() {

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvRanInterfaceEditComponent(elementObjectId, interfaceName, PossibleNodeType.RNC));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_RNC_INTERFACES);
	}
}
