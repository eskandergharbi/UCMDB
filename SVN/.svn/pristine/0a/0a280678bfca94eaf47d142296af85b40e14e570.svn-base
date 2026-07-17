package com.nettom.ace.ucmdb.ui.common;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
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

public abstract class AbstractTabComponent<E> extends VerticalLayout implements RouterLayout, BeforeEnterObserver {
	private static final long serialVersionUID = 1L;
	protected Tabs tabs;
	protected HorizontalLayout tabsContainer;
	protected int previousTabIndex = -1;
	protected int realPreviousTabIndex = 0;
	protected HashMap<String, Integer> mapUrlToTab;
	protected String elementObjectId;
	protected Integer pageNum;
	protected Integer pageSize;
	protected String category; 
	protected static final String VLAN = getTranslation("ucmdb.view.tab.vlan");
	protected static final String CUSTOMIZABLE_CONFIGURATION = getTranslation(
			"ucmdb.view.tab.customizable_configuration");
	protected static final String ELEMENT = getTranslation("ucmdb.view.tab.element");
    protected static final String DETAILS = getTranslation("ucmdb.view.tab.details");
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
	protected static final String CONFIGURE_MDFPORT = getTranslation("ucmdb.view.mdf-port.configure");
	protected static final String CONFIGURE_MDFMAGAZINE = getTranslation("ucmdb.view.mdf-magazine.configure");
	protected static final String SAC = getTranslation("ucmdb.view.threeg.sac");
	protected static final String URA = getTranslation("ucmdb.view.threeg.ura");
	protected static final String TWOG_CELL_NUMBER = getTranslation("ucmdb.view.twogcell.number");
	protected static final String THREE_G_CELL_NUMBER = getTranslation("ucmdb.view.threegcell.number");
	protected static final String FOURG_CELL_NUMBER = getTranslation("ucmdb.view.fourgcell.number");
	protected static final String MISCELLANEOUS = getTranslation("ucmdb.view.mss.miscellaneous");
	protected static final String DOCUMENT_MANAGEMENT = getTranslation("ucmdb.view.document.management");
	protected static final String OSP_CONNECTION = getTranslation("ucmdb.view.osp.connection");
	protected static final String USED_VLAN = getTranslation("ucmdb.page.tab.used.vlan");
	protected static final String RESERVED_VLAN = getTranslation("ucmdb.page.tab.reserved.vlan");
	protected static final String LOGICAL_CONFIGURATION = getTranslation("ucmdb.view.logical-configuration");
	protected static final String OTHER_CONFIGS = getTranslation("ucmdb.view.other-configs");
	protected static final String ASSET_HISTORY = getTranslation("ucmdb.view.tab.asset.history");
	protected static final String ASSIGNED_CIRCUIT = getTranslation("ucmdb.view.tab.assigned.circuit");
	protected static final String CIRCUIT_DETAILS = getTranslation("ucmdb.view.tab.circuit.details");
	protected static final String CREATE_PCU_CARD = getTranslation("ucmdb.view.tab.bsc.create-pcu-card");
	protected static final String DEVICE_IP_MANAGEMENT = getTranslation("ucmdb.view.tab.device.ip.management");
	protected static final String SET_IP_SETTINGS = getTranslation("ucmdb.view.tab.device.ip.settings");
	protected static final String NE_FAILURE_IMPACT_ANALYSIS = getTranslation("ucmdb.view.edit.ne.failure.impact.analysis");
	protected static final String TR_LINK_FAILURE_IMPACT_ANALYSIS = getTranslation("ucmdb.view.edit.tr.link.failure.impact.analysis");
	protected static final String SITE_FAILURE_IMPACT_ANALYSIS = getTranslation("ucmdb.view.edit.site.failure.impact.analysis");
	protected static final String VPN = getTranslation("ucmdb.view.vpn.report");
	protected static final String LAMBDA_ROUTES = getTranslation("ucmdb.view.tab.lambda.routes");
	protected static final String GIS = getTranslation("ucmdb.view.tab.gis");
	protected static final String ADD_LAMBDA_SERVICE = getTranslation("ucmdb.view.edit.lambda.service");

	protected boolean isEditElement = true;
	protected Map<String, List<String>> queryParameters = new HashMap<>();
 

	public AbstractTabComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService) {
		mapUrlToTab = new HashMap<>();
		tabsContainer = new HorizontalLayout();
		setFlexGrow(1, this);
		setWidthFull();
		add(tabsContainer);
		tabsContainer.setPadding(false);
		tabsContainer.setMargin(false);
		tabsContainer.getStyle().set("margin", "0");
		tabsContainer.setWidthFull();
		setMargin(false);
		setPadding(false);
		setId("abstract-tab-component");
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
		if(elementObjectId!=null) {
			Map<String, List<String>> params = new HashMap<String, List<String>>();
			params.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)));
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

	protected void createTab(String title, boolean isEnabled, Class<? extends Component> viewClass, String permission_name) {
		RouterLink link = new RouterLink(title, viewClass);
		link.setRoute(viewClass);
		if(elementObjectId!=null) {
			Map<String, List<String>> params = new HashMap<String, List<String>>();
			params.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)));
			link.setQueryParameters(new QueryParameters(params));
		}
		if(  title.equalsIgnoreCase(DOCUMENT_MANAGEMENT)) {
			Map<String, List<String>> params = new HashMap<String, List<String>>();
			if(elementObjectId!=null)
			params.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)));
			
			params.put(AppConst.PAGE_NUM, Arrays.asList("0"));
			params.put(AppConst.PAGE_SIZE, Arrays.asList("5"));
			params.put(AppConst.CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode("ALL", AppConst.CATEGORY)));
			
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
		
		if (!SecurityUtils.isAccessGranted(permission_name))
			tab.setEnabled(false);
	}
	
	protected void createTab(String title, Class<? extends Component> viewClass, String permission_name) {
		createTab(title, true, viewClass, permission_name);
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		queryParameters = event.getLocation().getQueryParameters().getParameters();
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
		Optional<String> pageNumOpt =queryParameters
	               .getOrDefault(AppConst.PAGE_NUM, Collections.emptyList())
	               .stream()
	               .findFirst();
			if (pageNumOpt.isPresent()) {
				this.pageNum =Integer.valueOf( pageNumOpt.get());
			} 
			Optional<String> pageSizeOpt = queryParameters
		               .getOrDefault(AppConst.PAGE_SIZE, Collections.emptyList())
		               .stream()
		               .findFirst();
				if (pageSizeOpt.isPresent()) {
					this.pageSize = Integer.valueOf( pageSizeOpt.get());
				}
				Optional<String> categoryOpt = queryParameters
			               .getOrDefault(AppConst.CATEGORY, Collections.emptyList())
			               .stream()
			               .findFirst();
					if (categoryOpt.isPresent()) {
						this.category = UcmdbUIUtils.urlDecode(categoryOpt.get());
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
		if (segments.size() > 3) {
			String lastSegment = segments.get(3);
			int index = 0;
			if (mapUrlToTab.containsKey(lastSegment))
				index = mapUrlToTab.get(lastSegment);
			if (index < 0) {
				index = 0;
			}
			tabs.setSelectedIndex(index);
		}else
		if (!segments.isEmpty()) {
			String lastSegment = segments.get(segments.size() - 1);
			int index = 0;
			if(mapUrlToTab.containsKey(lastSegment))
				index=mapUrlToTab.get(lastSegment) ;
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
		this.isEditElement=true ;
	}
}
