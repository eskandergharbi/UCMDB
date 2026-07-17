package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.views.container.elementsstatus.NepStatusAttributesConfigurationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.elementsstatus.NetStatusConfigurationViewContainer;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.RoutePrefix;
import com.vaadin.flow.router.RouterLayout;

/**
 *
 * @author tarbass :)
 *
 */

@ParentLayout(SettingsLayout.class)
@RoutePrefix(value = AppRouteConstant.STATUS_ELEMENTS)
public class NepStatusAttributesConfigurationPage extends VerticalLayout implements RouterLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2928494041897833677L;

	public NepStatusAttributesConfigurationPage() {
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
		NepStatusAttributesConfigurationViewContainer container = new NepStatusAttributesConfigurationViewContainer();
		container.setSizeFull();

		Tab statusTab = new Tab("Status Elements");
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
