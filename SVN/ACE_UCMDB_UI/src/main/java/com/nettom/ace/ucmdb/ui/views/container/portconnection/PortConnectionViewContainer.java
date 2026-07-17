package com.nettom.ace.ucmdb.ui.views.container.portconnection;

import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.PortConnection;
import com.nettom.ace.ucmdb.ui.explorer.views.PortConnectionView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.PortConnectionPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PORT_CONNECTIONS, layout = PortConnectionPage.class)
public class PortConnectionViewContainer extends ContentContainer<PortConnection>{

	private static final long serialVersionUID = 2845916831598803187L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new PortConnectionView(UcmdbServices.getInstance().getPortConnectionService()));
	}
}