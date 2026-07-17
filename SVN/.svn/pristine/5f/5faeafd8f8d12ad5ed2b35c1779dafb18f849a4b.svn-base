package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsPageDto;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;


public class CircuitDetailsPage extends VerticalLayout {


	private static final long serialVersionUID = 1L;

	public CircuitDetailsPage(CircuitTraffic circuitTraffic, CircuitTrafficDetailsPageDto details) {
		CircuitDetailsGrid grid = new CircuitDetailsGrid(details.getTrafficDetails());
		CircuitDetailsGraph routes = new CircuitDetailsGraph(circuitTraffic, details);
		Tab gridTab = new Tab("Grid");
		Tab routesTab = new Tab("Routes");
		Tabs gridroutesTab = new Tabs(gridTab, routesTab);
		
		grid.setVisible(true);
		routes.setVisible(false);
		
		gridroutesTab.addSelectedChangeListener(e -> {
			
			Tab selectedTab = e.getSelectedTab();
			grid.setVisible(selectedTab == gridTab);
			routes.setVisible(selectedTab == routesTab);
		});
		
		setSizeFull();
		add(gridroutesTab, grid, routes);
		grid.setSizeFull();
	}
	

	
	
}