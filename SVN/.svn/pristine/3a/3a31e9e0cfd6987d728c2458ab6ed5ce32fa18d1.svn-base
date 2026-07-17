package com.nettom.ace.ucmdb.ui.explorer.views.failure;

import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.failure.ElementFailureResult;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;

public class ElementImpactFailureReport extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4127282421348031242L;
	private static final String TAB_TITLE_TRAFFIC_IMPACT_FAILURE = "Traffic Impact Failure";
	private static final String TAB_TITLE_NODE_IMPACT_FAILURE = "Node Impact Failure";
	private static final String TAB_TITLE_SITE_IMPACT_FAILURE = "Site Impact Failure";
	private VerticalLayout tabContentLayout;
	private Map<Tab, Component> tabContentMap = new HashMap<>();

	public ElementImpactFailureReport(ElementFailureResult result) {
		setSizeFull();
		setPadding(false);
		setMargin(false);

		// Creating tabs
		Tab trafficImpactFailureTab = new Tab(TAB_TITLE_TRAFFIC_IMPACT_FAILURE);
		Tab nodeImpactFailureTab = new Tab(TAB_TITLE_NODE_IMPACT_FAILURE);
		Tab siteImpactFailureTab = new Tab(TAB_TITLE_SITE_IMPACT_FAILURE);

		Tabs tabs = new Tabs(trafficImpactFailureTab, nodeImpactFailureTab, siteImpactFailureTab);
		tabs.setWidthFull();

		TrafficImpactReport trafficImpactReport = buildTrafficImpactReport(result);
		NodeImpactReport nodeImpactReport = buildNodeImpactReport(result);
		SiteImpactReport siteImpactReport = buildSiteImpactReport(result);

		tabContentMap.put(trafficImpactFailureTab, trafficImpactReport);
		tabContentMap.put(nodeImpactFailureTab, nodeImpactReport);
		tabContentMap.put(siteImpactFailureTab, siteImpactReport);

		// Show first tab content
		tabContentLayout = new VerticalLayout();
		tabContentLayout.add(tabContentMap.get(trafficImpactFailureTab));
		tabContentLayout.setSizeFull();

		// Handle tab selection
		tabs.addSelectedChangeListener(event -> {
			Tab selected = event.getSelectedTab();
			tabContentLayout.removeAll();
			tabContentLayout.addAndExpand(tabContentMap.get(selected));	
		});

		VerticalLayout tabsLayout = new VerticalLayout(tabs);
		tabsLayout.setWidthFull();
		tabsLayout.setPadding(false);
		tabsLayout.setMargin(false);

		add(tabsLayout, tabContentLayout);
		expand(tabContentLayout);
	}

	private NodeImpactReport buildNodeImpactReport(ElementFailureResult result) {
		NodeImpactReport nodeReport = new NodeImpactReport(result.getNodeImpactData());
		return nodeReport;
	}

	private TrafficImpactReport buildTrafficImpactReport(ElementFailureResult result) {
		TrafficImpactReport trafficReport = new TrafficImpactReport(result.getTrafficImpactData());
		return trafficReport;
	}

	private SiteImpactReport buildSiteImpactReport(ElementFailureResult result) {
		SiteImpactReport siteReport = new SiteImpactReport(result.getSiteImpactData());
		return siteReport;
	}
}
