package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.views.container.sitehistory.SiteHistoryViewContainer;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RouterLayout;

@ParentLayout(InventoryLayout.class)
public class SiteHistoryPage extends VerticalLayout implements RouterLayout{

	/**
	 * 
	 */
	private static final long serialVersionUID = -757670139585904535L;
	public SiteHistoryPage() {
		super();
		setPadding(false);
		setMargin(false);
		setSizeFull();

		// Create tabs
		Tabs tabs = new Tabs();
		tabs.setWidthFull();

		// content area of the tabs
		Div content = new Div();
		content.setSizeFull();

		// the container
		SiteHistoryViewContainer container = new SiteHistoryViewContainer();
		container.setSizeFull();

		Tab statusTab = new Tab("Site History");
		tabs.add(statusTab);

		// Show container when tab is selected
		tabs.addSelectedChangeListener(event -> {
			content.removeAll();
			if (event.getSelectedTab() == statusTab) {
				content.add(container);
			}
		});

		// Add components to layout
		add(tabs);

		// Select first tab by default
		tabs.setSelectedIndex(0);
	}
}
