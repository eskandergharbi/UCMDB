package com.nettom.ace.ucmdb.ui.views.container.router;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.ne.InvRouterPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.RouterLink;

@ParentLayout(InvRouterPage.class)
public class RouterDetailView extends AbstractTabComponent<InvRouter> {

	private static final long serialVersionUID = 1L;

	private static final String ROUTER_ASSET_HISTORY = getTranslation("ucmdb.view.router.asset.history");
	private static final String QOS_PROFILE = getTranslation("ucmdb.view.router.edit.qos-profile");
	private static final String ROUTING = getTranslation("ucmdb.view.router.edit.routing");
	
	protected RouterTypeCategory routeTypeCategory;

	public RouterDetailView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getInvRouterService());
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		// Read routeTypeCategory from query parameters
		Optional<String> routeTypeCategoryOpt = event.getLocation()
				.getQueryParameters()
				.getParameters()
				.getOrDefault(AppConst.TYPE_CATEGORY, Collections.emptyList())
				.stream()
				.findFirst();
		
		if (routeTypeCategoryOpt.isPresent()) {
			String categoryStr = UcmdbUIUtils.urlDecode(routeTypeCategoryOpt.get());
			this.routeTypeCategory = RouterTypeCategory.fromString(categoryStr);
		}
		
		super.beforeEnter(event);
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		// Get tab labels based on routeTypeCategory
		String elementTabLabel = getElementTabLabel();
		String reportTabLabel = getReportTabLabel();

		createTabWithCategory(elementTabLabel, InvRouterEditContainer.class, UcmdbActionConst.ROUTER_ELEMENT);
		createTabWithCategory(CONNECTED_TRANSMISSION, isEditElement, InvTrLinkRouterContainer.class,
				UcmdbActionConst.CONNECTION_ON_ROUTER);
		createTabWithCategory(PHYSICAL_CONFIGURATION, isEditElement, PhysicalConfigurationViewRouterContainer.class,
				UcmdbActionConst.INVENTORY_ON_ROUTER);
		createTabWithCategory(IP_DATA, isEditElement, IpConfigurationRouterContainer.class,
				UcmdbActionConst.IP_CONFIGURATION_ON_ROUTER);
		createTabWithCategory(VLAN, isEditElement, VlanRouterContainer.class, UcmdbActionConst.VLAN_ON_ROUTER);
		createTabWithCategory(NE_ASSOCIATION, isEditElement, NeAssociationRouterContainer.class,
				UcmdbActionConst.ROUTER_NE_ASSOCIATION);
		createTabWithCategory(QOS_PROFILE, isEditElement, QoSRouterContainer.class, UcmdbActionConst.ROUTER_QOS_PROFILE);
		createTabWithCategory(ROUTING, isEditElement, RoutingRouterContainer.class, UcmdbActionConst.ROUTER_ROUTING);
		createTabWithCategory(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationRouterContainer.class,
				UcmdbActionConst.ROUTER_CUSTOMIZABLE_CONFIGURATION);
		createTabWithCategory(DOCUMENT_MANAGEMENT, isEditElement, InvRouterManageDocumentContainer.class,
				UcmdbActionConst.ROUTER_MANAGE_DOCUMENTS);
		createTabWithCategory(USED_VLAN, isEditElement, InvUsedVlanRouterContainer.class, UcmdbActionConst.ROUTER_USED_VALN);
		createTabWithCategory(RESERVED_VLAN, isEditElement, InvReservedVlanRouterContainer.class,
				UcmdbActionConst.ROUTER_RESERVED_VALN);
		createTabWithCategory(OTHER_CONFIGS, isEditElement, RouterOpenNEConfigurationPage.class, UcmdbActionConst.LOGICAL_CONFIGURATION_ON_ROUTER);
		createTabWithCategory(NE_FAILURE_IMPACT_ANALYSIS, isEditElement, RouterFailureImpactAnalysisContainer.class, UcmdbActionConst.NE_FAILURE_IMPACT_ANALYSIS_ON_ROUTER);
		createTabWithCategory(VPN, isEditElement, VpnRoutingRouterContainer.class, UcmdbActionConst.ROUTER_VPN_L2VPN);
		createTabWithCategory(ROUTER_ASSET_HISTORY, isEditElement, RouterAssetHistoryContainer.class, UcmdbActionConst.ROUTER_ASSET_HISTORY);
		createTabWithCategory(SET_IP_SETTINGS, isEditElement, DeviceManagementRouterContainer.class,UcmdbActionConst.CONNECTION_ON_ROUTER);
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
	
	/**
	 * Create tab with routeTypeCategory in query parameters
	 */
	protected void createTabWithCategory(String title, boolean isEnabled, Class<? extends com.vaadin.flow.component.Component> viewClass, String permission_name) {
		RouterLink link = new RouterLink(title, viewClass);
		link.setRoute(viewClass);
		Map<String, List<String>> params = new java.util.HashMap<String, List<String>>();
		
		if(elementObjectId!=null) {
			params.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementObjectId, AppConst.ELEMENT_ID)));
		}
		
		// Add routeTypeCategory to query parameters if present
		if (routeTypeCategory != null) {
			params.put(AppConst.TYPE_CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode(routeTypeCategory.toString(), AppConst.TYPE_CATEGORY)));
		}
		
		if(title.equalsIgnoreCase(DOCUMENT_MANAGEMENT)) {
			params.put(AppConst.PAGE_NUM, Arrays.asList("0"));
			params.put(AppConst.PAGE_SIZE, Arrays.asList("5"));
			params.put(AppConst.CATEGORY, Arrays.asList(UcmdbUIUtils.urlEncode("ALL", AppConst.CATEGORY)));
		}
		
		if (!params.isEmpty()) {
			link.setQueryParameters(new QueryParameters(params));
		}
		 
		com.vaadin.flow.component.tabs.Tab tab = new com.vaadin.flow.component.tabs.Tab(link);
		tab.setEnabled(isEnabled);
		tabs.add(tab);
		com.vaadin.flow.router.Route routeAnnotation = viewClass.getAnnotation(com.vaadin.flow.router.Route.class);

		String routePath = routeAnnotation != null ? routeAnnotation.value() : null;

		if (routePath != null) {
			String[] segments = routePath.split("/");
			if (segments.length > 0) {
				String lastSegment = segments[segments.length - 1];
				mapUrlToTab.put(lastSegment, tabs.indexOf(tab));
			}
		}
		
		if (!com.nettom.ace.ucmdb.ui.security.SecurityUtils.isAccessGranted(permission_name))
			tab.setEnabled(false);
	}
	
	protected void createTabWithCategory(String title, Class<? extends com.vaadin.flow.component.Component> viewClass, String permission_name) {
		createTabWithCategory(title, true, viewClass, permission_name);
	}
	
	private String getElementTabLabel() {
		if (routeTypeCategory == null) {
			return ELEMENT;
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return getTranslation("ucmdb.view.firewall.element");
			case NAS:
				return getTranslation("ucmdb.view.nas.element");
			case LOAD_BALANCER:
				return getTranslation("ucmdb.view.load-balancer.element");
			case BRAS_BNG:
				return getTranslation("ucmdb.view.bras-bng.element");
			case PS_SWITCH:
				return getTranslation("ucmdb.view.ps-switch.element");
			case ROUTER:
			default:
				return ELEMENT;
		}
	}
	
	private String getReportTabLabel() {
		if (routeTypeCategory == null) {
			return getTranslation("ucmdb.page.tab.router");
		}
		switch (routeTypeCategory) {
			case FIREWALL:
				return getTranslation("ucmdb.page.tab.firewall");
			case NAS:
				return getTranslation("ucmdb.page.tab.nas");
			case LOAD_BALANCER:
				return getTranslation("ucmdb.page.tab.load-balancer");
			case BRAS_BNG:
				return getTranslation("ucmdb.page.tab.bras-bng");
			case PS_SWITCH:
				return getTranslation("ucmdb.page.tab.ps-switch");
			case IMS:
				return getTranslation("ucmdb.page.tab.ims");
			case ROUTER:
			default:
				return getTranslation("ucmdb.page.tab.router");
		}
	}
	
	public void selectTabByName(String name) {
	    tabs.getChildren()
	        .filter(component -> component instanceof com.vaadin.flow.component.tabs.Tab)
	        .map(component -> (com.vaadin.flow.component.tabs.Tab) component)
	        .filter(tab -> name.equalsIgnoreCase(tab.getLabel()))
	        .findFirst()
	        .ifPresent(tab -> tabs.setSelectedTab(tab));
	}
}
