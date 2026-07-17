package com.nettom.ace.ucmdb.ui.views.container.traffic;

import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.TrafficReportDto;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TRAFFIC_REPORT, layout = InventoryLayout.class)
public class TrafficReportContainer extends ContentContainer<InvNetworkElement>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new Div());
		
		List<TrafficReportDto> data = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().getTrafficReportForAllTunnels(UcmdbConstantUtils.getSelectedVersionId());
		
		add(new TrafficReportGrid(data));
	}
	
}
