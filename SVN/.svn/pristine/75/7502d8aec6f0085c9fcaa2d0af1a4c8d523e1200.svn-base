package com.nettom.ace.ucmdb.ui.views.container.elementsstatus;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.ui.explorer.views.NetStatusConfigurationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.NetStatusConfigurationPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

/**
*
* @author tarbass :)
* 
**/

@Route(value = AppRouteConstant.NET_STATUS, layout = NetStatusConfigurationPage.class)
public class NetStatusConfigurationViewContainer extends ContentContainer<InvPassiveCategory> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3775605781958330851L;
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);		
		setContent(new NetStatusConfigurationView(UcmdbServices.getInstance().getNetStatusService()));
	}
}
