package com.nettom.ace.ucmdb.ui.common;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLayout;
import com.vaadin.flow.router.RouterLink;

public class AbstractTabbedPageLayout extends VerticalLayout implements RouterLayout, BeforeEnterObserver {
	private static final long serialVersionUID = 1L;

	protected Tabs tabs;
	protected HorizontalLayout tabsContainer;
	protected int previousTabIndex = -1;
	protected int realPreviousTabIndex = 0;
	protected HashMap<String, Integer> mapUrlToTab;
	protected String elementObjectId;
	protected static final String VLAN = getTranslation("ucmdb.view.tab.vlan");
	protected static final String CUSTOMIZABLE_CONFIGURATION = getTranslation(
			"ucmdb.view.tab.customizable_configuration");
	protected static final String ELEMENT = getTranslation("ucmdb.view.tab.element");
	protected static final String CONNECTED_TRANSMISSION = getTranslation("ucmdb.view.connected.transmission");
	protected static final String GSM_CELL = getTranslation("ucmdb.view.gsmcell.edit");
	protected static final String THREE_G_CELL = getTranslation("ucmdb.view.threegcell.edit");
	protected static final String PHYSICAL_CONFIGURATION = getTranslation("ucmdb.view.tab.physical.configuration");
	protected static final String NE_ASSOCIATION = getTranslation("ucmdb.view.tab.ne.association");
	protected static final String IP_DATA = getTranslation("ucmdb.view.tab.ip.configuration");
	protected static final String DIMENSIONING_TAB = getTranslation("ucmdb.view.tab.dimensioning");
	protected static final String NETWORKING_TAB = getTranslation("ucmdb.view.tab.networking");
	protected static final String RAN_INTERFACES = getTranslation("ucmdb.view.tab.ran.interfaces");
	protected static final String SITE_CONFIGURATION = getTranslation("ucmdb.view.tab.site.configuration");
	protected static final String CONFIGURE_MDFCABINET = getTranslation("ucmdb.view.mdf-cabinet.configure");
	protected static final String CONFIGURE_MDFMAGAZINE = getTranslation("ucmdb.view.mdf-magazine.configure");
	protected static final String SAC = getTranslation("ucmdb.view.threeg.sac");
	protected static final String URA = getTranslation("ucmdb.view.threeg.ura");
	protected static final String TWOG_CELL_NUMBER = getTranslation("ucmdb.view.twogcell.number");
	protected static final String THREE_G_CELL_NUMBER = getTranslation("ucmdb.view.threegcell.number");
	protected static final String FOURG_CELL_NUMBER = getTranslation("ucmdb.view.fourgcell.number");
	protected static final String MISCELLANEOUS = getTranslation("ucmdb.view.mss.miscellaneous");

	protected boolean isEditElement = true;

	public AbstractTabbedPageLayout() {
		mapUrlToTab = new HashMap<>();
		tabsContainer = new HorizontalLayout();
		setFlexGrow(1, this);
		setWidthFull();
		add(tabsContainer);
		tabsContainer.setPadding(false);
		tabsContainer.setMargin(false);
 		tabsContainer.setWidthFull();
		setMargin(false);
		setPadding(false);
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	protected void openTab(String title, Class<? extends Component> viewClass, boolean closableTab) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList())) {
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return;
			}
		}

		Tab newTab = createTab(title, viewClass, closableTab);
		tabs.add(newTab);
		tabs.setSelectedTab(newTab);
	}

	private Tab createTab(String title, Class<? extends Component> viewClass, boolean closableTab) {
		Button closeButton = new Button(VaadinIcon.CLOSE.create());
		closeButton.addClickListener(event -> tabs.remove(event.getSource().getParent().get()));

		RouterLink link = new RouterLink(title, viewClass);
		HorizontalLayout tabLayout;
		if (closableTab)
			tabLayout = new HorizontalLayout(link, closeButton);
		else
			tabLayout = new HorizontalLayout(link);
		return new Tab(tabLayout);
	}

	protected void createTab(String title, boolean isEnabled, Class<? extends Component> viewClass) {
		RouterLink link = new RouterLink(title, viewClass);
		if(elementObjectId != null){
			Map<String, List<String>> params = new HashMap<String, List<String>>();
			params.put(AppConst.ELEMENT_ID, Arrays.asList(elementObjectId));
			link.setQueryParameters(new QueryParameters(params));
		}
		Tab tab = new Tab(link);
		tab.setEnabled(isEnabled);
		tabs.add(tab);
		Route routeAnnotation = viewClass.getAnnotation(Route.class);

		String routePath = routeAnnotation != null ? routeAnnotation.value() : null;

		if (routePath != null) {

			String[] segments = routePath.split("/");

			if (segments.length > 0) {
				String lastSegment = segments[segments.length - 1];
				mapUrlToTab.put(lastSegment, tabs.indexOf(tab));
			}
		}
	}

	protected void createTab(String title, Class<? extends Component> viewClass) {

		createTab(title, true, viewClass);

	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		Map<String, List<String>> queryParameters = event.getLocation().getQueryParameters().getParameters();

		Optional<String> elementIdOpt = queryParameters
                    .getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                    .stream()
                    .findFirst();
		if (elementIdOpt.isPresent()) {
			isEditElement = true;
			this.elementObjectId = UcmdbUIUtils.urlDecode(elementIdOpt.get());
		} else {
			List<String> createParam = event.getLocation().getQueryParameters().getParameters().get(AppConst.CREATE);
			if (createParam != null && createParam.size() > 0 && Boolean.parseBoolean(createParam.get(0))) {
				isEditElement = false;
			}
		}
		if (tabs == null) {
			createTabs();
			tabs.addSelectedChangeListener(event1 -> {
				int currentTabIndex = tabs.indexOf(event1.getSelectedTab());
				if (previousTabIndex != -1) {
					realPreviousTabIndex = previousTabIndex;
				}
				previousTabIndex = currentTabIndex;
			});

		}
		List<String> segments = event.getLocation().getSegments();

		if (!segments.isEmpty()) {
			String lastSegment = segments.get(segments.size() - 1);
			int index = 0;
			if (mapUrlToTab.containsKey(lastSegment))
				index = mapUrlToTab.get(lastSegment);
			if (index < 0) {
				index = 0;
			}
			tabs.setSelectedIndex(index);
		}

	}

	protected void createTabs() {
		tabs = new Tabs();
		tabs.addClassName("sticky-sub-tabs");
		tabs.setWidthFull();
		tabs.getStyle().set("margin", "0");
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}

	public Tabs getTabs() {
		return tabs;
	}

	public int getPreviousTabIndex() {
		return realPreviousTabIndex;
	}

	@Override
	protected void onDetach(DetachEvent detachEvent) {
		super.onDetach(detachEvent);
		this.isEditElement = true;
	}

}
