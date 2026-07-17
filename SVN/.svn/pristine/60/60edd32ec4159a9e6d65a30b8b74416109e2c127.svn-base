package com.nettom.ace.ucmdb.ui.views.container.circuittraffic;

import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsPageDto;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.CircuitDetailsGraph;
import com.nettom.ace.ucmdb.ui.page.CircuitDetailsPage;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CIRCUIT_TRAFFIC_CIRCUIT_DETAILS, layout = CircuitTrafficDetailsView.class)
public class CircuitTrafficShowCircuitDetailsContainer extends ContentContainer<InvCircuitTraffic>{
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		CircuitTraffic c = UcmdbServiceProvider.getInstance().getCircuitTrafficService().findByVersionIdAndObjectId(UcmdbConstantUtils.getSelectedVersionId(), elementObjectId);
		List<CircuitTrafficDetailsPageDto> details = UcmdbServiceProvider.getInstance().getCircuitTrafficService().getRouteDetailsTable(c, false, UcmdbConstantUtils.getSelectedVersionId());
	
		Tab mainTab = new Tab(c.getName());
		Tab spareTab = new Tab(c.getName() + "\\spare");
		Tabs mainspareTab = new Tabs(mainTab);
			
		CircuitDetailsPage mainPage = new CircuitDetailsPage(c, details.get(0));
		mainPage.setVisible(true);
		
		CircuitDetailsPage sparePage = null;
		
		if (details.size() > 1) {
			sparePage = new CircuitDetailsPage(c, details.get(1));
			sparePage.setVisible(false);
			mainspareTab.add(spareTab);
		}
		
		CircuitDetailsPage sparePage2 = sparePage;
		
		mainspareTab.addSelectedChangeListener(e -> {
			
			Tab selectedTab = e.getSelectedTab();
			mainPage.setVisible(selectedTab == mainTab);
			if (sparePage2 != null) sparePage2.setVisible(selectedTab == spareTab);
		
		});
		
		setContent(mainspareTab);
		add(mainPage);
		if (sparePage != null)
			add(sparePage);
	}
}