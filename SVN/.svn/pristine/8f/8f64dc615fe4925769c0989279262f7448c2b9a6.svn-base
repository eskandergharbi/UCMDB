package com.nettom.ace.ucmdb.ui.views.container.bts;

import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.GsmCellView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.BTS_GSM_CELL_LIST, layout = BtsDetailsView.class)
public class GsmCellBtsContainer extends ContentContainer<InvGsmCell> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new GsmCellView(UcmdbServices.getInstance().getInvGsmCellService(), null, null, elementObjectId,false));
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.BTS_2G_CELL);
	}
}
