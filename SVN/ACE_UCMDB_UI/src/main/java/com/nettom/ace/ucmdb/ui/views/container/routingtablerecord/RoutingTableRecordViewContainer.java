package com.nettom.ace.ucmdb.ui.views.container.routingtablerecord;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.IpRoutingProtocolRecordView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.IpRoutingTablePage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IP_ROUTING_TABLE_RECORD, layout = IpRoutingTablePage.class)
public class RoutingTableRecordViewContainer extends ContentContainer<RoutingTableRecord> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new IpRoutingProtocolRecordView(UcmdbServiceProvider.getInstance().getRoutingTableRecordService(),
				elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_ROUTING_TABLE_RECORD_SHOW_REPORT);
	}
}