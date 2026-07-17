package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractDetailsComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.AccessListRecordView;
import com.nettom.ace.ucmdb.ui.explorer.views.IPPrefixRecordView;
import com.nettom.ace.ucmdb.ui.explorer.views.IpExtendedView;
import com.nettom.ace.ucmdb.ui.explorer.views.NeighbordRecordView;
import com.nettom.ace.ucmdb.ui.explorer.views.OspfRoutingProtocolView;
import com.nettom.ace.ucmdb.ui.explorer.views.RoutePolicyView;
import com.nettom.ace.ucmdb.ui.explorer.views.StaticRoutingTableView;
import com.nettom.ace.ucmdb.ui.explorer.views.ValidRoutingTableView;
import com.nettom.ace.ucmdb.ui.explorer.views.VrfRoutingTableView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.data.binder.Binder;

public class RouterRoutingForm extends AbstractDetailsComponent {

	private static final long serialVersionUID = 5551102186012496441L;

	private static final String ACCESS_LIST = getTranslation("ucmdb.view.router.edit.access-list");
	private static final String BGP = getTranslation("ucmdb.view.menu.ip-interface-protocol.bgp.report");
	private static final String BGP_CONFIG = getTranslation(
			"ucmdb.view.menu.ip-interface-protocol.bgp.bgp-config.report");
	private static final String BGP_FAMILIES = getTranslation(
			"ucmdb.view.menu.ip-interface-protocol.bgp.bgp-families.report");
	private static final String IP_PREFIX_LIST = getTranslation("ucmdb.view.router.edit.ip-prefix-list");
	private static final String ISIS_TABLE = getTranslation("ucmdb.view.router.edit.routing-protocol.isis");
	private static final String L2VPN = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.l2vpn");
	private static final String NEIGHBORS = getTranslation("ucmdb.view.router.edit.neighbors");
	private static final String OSPF = getTranslation("ucmdb.view.menu.ip-interface-protocol.ospf.report");
	private static final String ROUTE_POLICY = getTranslation("ucmdb.view.router.edit.route-policy");
	private static final String ROUTING_PROTOCOL = getTranslation("ucmdb.view.router.edit.routing-protocol");
	private static final String UNICAST = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.unicast");
	private static final String MULTICAST = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.multicast");
	private static final String VALID_ROUTING_TABLE = getTranslation("ucmdb.view.router.edit.valid-routing-table");
	private static final String VPLS = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpls");
	private static final String VPN = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpn");
	private static final String VPNV4 = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4");
	private static final String VRF_ROUTING_TABLE = getTranslation("ucmdb.view.router.edit.vrf-routing-table");
	private static final String STANDARD = getTranslation("ucmdb.page.tab.access.list.standard");
	private static final String IP_EXTENDED = getTranslation("ucmdb.page.tab.access.list.ip.extended");
	private static final String STATIC = getTranslation("ucmdb.view.menu.ip-interface-protocol.static.report");

	private InvRouter editedElement;
	private Binder<InvRouter> invElementBinder;

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public RouterRoutingForm(String elementObjectId, PossibleNodeType possibleNodeType) {
		super();
		loadElement(elementObjectId);
		setWidthFull();
		VerticalLayout routingTable = buildRoutingTbale();
		add(routingTable);
	}

	private Component buildAccessListComponent() {
		VerticalLayout routingProtocol = new VerticalLayout();
		VerticalLayout routingProtocolContent = new VerticalLayout();

		routingProtocolContent.setWidthFull();
		routingProtocolContent.setPadding(false);
		routingProtocolContent.setSpacing(false);

		Tabs routingProtocolTabs = new Tabs();
		Tab standard = new Tab(STANDARD);
		Tab ipExtended = new Tab(IP_EXTENDED);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_ACCESS_LIST_STANDARD_REPORT))
			standard.setEnabled(false);
		else
			standard.setEnabled(true);

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_REPORT))
			ipExtended.setEnabled(false);
		else
			ipExtended.setEnabled(true);

		routingProtocolContent.add(buildStandardAccessListComponent());
		standard.setSelected(true);
		routingProtocolTabs.add(standard, ipExtended);

		routingProtocolTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(standard)) {
				routingProtocolContent.removeAll();
				routingProtocolContent.add(buildStandardAccessListComponent());
			} else if (event.getSelectedTab().equals(ipExtended)) {
				routingProtocolContent.removeAll();
				routingProtocolContent.add(buildIpExtendedAccessListComponent());
			}
		});

		routingProtocolTabs.setOrientation(Orientation.HORIZONTAL);
		routingProtocol.add(routingProtocolTabs, routingProtocolContent);
		return routingProtocol;
	}

	private Component buildBgpComponent() {
		VerticalLayout bgpVerticalLayout = new VerticalLayout();
		bgpVerticalLayout.setWidthFull();
		bgpVerticalLayout.setPadding(false);
		bgpVerticalLayout.setSpacing(false);
		VerticalLayout bgpContent = new VerticalLayout();
		bgpContent.setWidthFull();
		bgpContent.setPadding(false);
		bgpContent.setSpacing(false);
		Tabs bgpTabs = new Tabs();
		Tab bgpConfigTab = new Tab(BGP_CONFIG);
		Tab bgpFamillesTab = new Tab(BGP_FAMILIES);

		bgpContent.add(buildBgpConfigComponent());
		bgpConfigTab.setSelected(true);
		bgpTabs.add(bgpConfigTab, bgpFamillesTab);
		bgpTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(bgpConfigTab)) {
				bgpContent.removeAll();
				bgpContent.add(buildBgpConfigComponent());
			} else if (event.getSelectedTab().equals(bgpFamillesTab)) {
				bgpContent.removeAll();
				bgpContent.add(buildBgpFamillesComponent());
			}
		});
		bgpTabs.setOrientation(Orientation.HORIZONTAL);
		bgpVerticalLayout.add(bgpTabs, bgpContent);
		return bgpVerticalLayout;
	}

	private Component buildBgpConfigComponent() {
	    try {
	        InvNetworkElement editedNE = UcmdbServiceProvider.getInstance().getInvNetworkElementService().loadById(editedElement.getId());
	        BGPForm bgpForm = new BGPForm(editedNE);
	        return bgpForm.getBgpLayout();
	    } catch(Exception ex) {
	        ex.printStackTrace();
	        return new Span("Erreur lors du chargement du formulaire BGP : " + ex.getMessage());
	    }
	}


	private Component buildBgpFamillesComponent() {

		VerticalLayout bgpFamillesVerticalLayout = new VerticalLayout();
		bgpFamillesVerticalLayout.setWidthFull();
		bgpFamillesVerticalLayout.setPadding(false);
		bgpFamillesVerticalLayout.setSpacing(false);
		VerticalLayout bgpFamiliesContent = new VerticalLayout();
		bgpFamiliesContent.setWidthFull();
		bgpFamiliesContent.setPadding(false);
		bgpFamiliesContent.setSpacing(false);
		Tabs bgpFamiliesTabs = new Tabs();
		Tab vpnV4Tab = new Tab(VPNV4);
		Tab vpnTab = new Tab(VPN);
		Tab vplsTab = new Tab(VPLS);
		Tab l2vpnTab = new Tab(L2VPN);
		Tab unicastTab = new Tab(UNICAST);
		Tab multicastTab = new Tab(MULTICAST);
		bgpFamiliesContent.add(buildBgpFamilyVPNv4Component());
		vpnV4Tab.setSelected(true);
		bgpFamiliesTabs.add(vpnV4Tab, vpnTab, vplsTab, l2vpnTab, unicastTab, multicastTab);
		bgpFamiliesTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(vpnV4Tab)) {
				bgpFamiliesContent.removeAll();
				bgpFamiliesContent.add(buildBgpFamilyVPNv4Component());
			} else if (event.getSelectedTab().equals(vpnTab)) {
				bgpFamiliesContent.removeAll();
				bgpFamiliesContent.add(buildBgpFamilyVPNComponent());
			} else if (event.getSelectedTab().equals(vplsTab)) {
				bgpFamiliesContent.removeAll();
				bgpFamiliesContent.add(buildBgpFamilyVPLSComponent());
			} else if (event.getSelectedTab().equals(l2vpnTab)) {
				bgpFamiliesContent.removeAll();
				bgpFamiliesContent.add(buildBgpFamilyL2VPNComponent());
			} else if (event.getSelectedTab().equals(unicastTab)) {
				bgpFamiliesContent.removeAll();
				bgpFamiliesContent.add(buildBgpFamilyUnicastComponent());
			}
			else if (event.getSelectedTab().equals(multicastTab)) {
				bgpFamiliesContent.removeAll();
				bgpFamiliesContent.add(buildBgpFamilyMulticastComponent());
			}
		});
		bgpFamiliesTabs.setOrientation(Orientation.HORIZONTAL);
		bgpFamillesVerticalLayout.add(bgpFamiliesTabs, bgpFamiliesContent);
		return bgpFamillesVerticalLayout;
	}
	
	private Component buildBgpFamilyMulticastComponent() {
		BGPFamilyMulticastForm bgpFamilyMulticastForm = new BGPFamilyMulticastForm(editedElement);
		return bgpFamilyMulticastForm.getBgpFamilyMulticastLayout();
	}

	private Component buildBgpFamilyL2VPNComponent() {
		BGPFamilyL2VPNForm bgpFamilyL2VPNForm = new BGPFamilyL2VPNForm(editedElement);
		return bgpFamilyL2VPNForm.getBgpFamilyL2VpnLayout();
	}

	private Component buildBgpFamilyUnicastComponent() {
		BGPFamilyUnicastForm bgpFamilyUnicastForm = new BGPFamilyUnicastForm(editedElement);
		return bgpFamilyUnicastForm.getUnicastLayout();
	}

	private Component buildBgpFamilyVPLSComponent() {
		BGPFamilyVPLSForm bgpFamilyVPLSForm = new BGPFamilyVPLSForm(editedElement);
		return bgpFamilyVPLSForm.getBgpFamilyVplsLayout();
	}

	private Component buildBgpFamilyVPNComponent() {
		BGPFamilyVPNForm bgpFamilyVPNForm = new BGPFamilyVPNForm(editedElement);
		return bgpFamilyVPNForm.getBgpFamilyVpnLayout();
	}

	private Component buildBgpFamilyVPNv4Component() {
		BGPFamilyVPNv4Form bgpFamilyVPNv4Form = new BGPFamilyVPNv4Form(editedElement);
		return bgpFamilyVPNv4Form.getBgpFamilyVpnV4Layout();
	}

	private Component buildIpPrefixListComponent() {
		IPPrefixRecordView ipPrefixRecordView = new IPPrefixRecordView(
				UcmdbServices.getInstance().getInvIPPrefixRecordService(), this.editedElement.getId());
		return ipPrefixRecordView;
	}

	private Component buildIsisComponent() {
		InvNetworkElement invNetworkElement = null;
		if(editedElement != null) {
			invNetworkElement = UcmdbServiceProvider.getInstance().getInvNetworkElementService()
					.findAnyMatching(QInvNetworkElement.invNetworkElement.id.eq(editedElement.getId())
					.and(QInvNetworkElement.invNetworkElement.versionId.eq(editedElement.getVersionId())))
					.stream().findFirst().orElse(null);
		}
		ISISForm isisForm = new ISISForm(invNetworkElement);
		return isisForm.getIsisLayout();
	}

	private Component buildNeighborsComponent() {
		NeighbordRecordView neighbordRecordView = new NeighbordRecordView(
				UcmdbServices.getInstance().getInvNeighbordRecordService(), this.editedElement.getId());
		return neighbordRecordView;
	}

	private Component buildOspfComponent() {
		List<OspfRoutingProtocol> lst = UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService()
				.findByNodeIdAndVersionId(editedElement.getId(), editedElement.getVersionId());
		return new OspfRoutingProtocolView(UcmdbServiceProvider.getInstance().getOspfRoutingProtocolService(), editedElement.getId());
	}

	private Component buildRoutePolicyComponent() {
		return new RoutePolicyView(UcmdbServices.getInstance().getInvRoutePolicyService(), this.editedElement.getId());
	}

	private VerticalLayout buildRoutingProtocolComponent() {
		VerticalLayout routingProtocol = new VerticalLayout();
		VerticalLayout routingProtocolContent = new VerticalLayout();
		routingProtocolContent.setWidthFull();
		routingProtocolContent.setPadding(false);
		routingProtocolContent.setSpacing(false);

		Tabs routingProtocolTabs = new Tabs();
		Tab isisTab = new Tab(ISIS_TABLE);
		Tab ospfTab = new Tab(OSPF);
		Tab staticTab = new Tab(STATIC);
		Tab bgpTab = new Tab(BGP);

		routingProtocolContent.add(buildIsisComponent());
		isisTab.setSelected(true);
		routingProtocolTabs.add(isisTab, ospfTab, staticTab, bgpTab);
		routingProtocolTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(isisTab)) {
				routingProtocolContent.removeAll();
				routingProtocolContent.add(buildIsisComponent());
			} else if (event.getSelectedTab().equals(ospfTab)) {
				routingProtocolContent.removeAll();
				routingProtocolContent.add(buildOspfComponent());
			} else if (event.getSelectedTab().equals(staticTab)) {
				routingProtocolContent.removeAll();
				routingProtocolContent.add(buildStaticComponent(editedElement));
			} else if (event.getSelectedTab().equals(bgpTab)) {
				routingProtocolContent.removeAll();
				routingProtocolContent.add(buildBgpComponent());
			}
		});

		routingProtocolTabs.setOrientation(Orientation.HORIZONTAL);
		routingProtocol.add(routingProtocolTabs, routingProtocolContent);
		return routingProtocol;
	}

	protected VerticalLayout buildRoutingTbale() {
		VerticalLayout routing = new VerticalLayout();
		VerticalLayout routingContent = new VerticalLayout();
		routing.setSpacing(false);
		routing.setWidthFull();
		routingContent.setWidthFull();
		routingContent.setMargin(false);
		routing.setPadding(isTemplateMapped());
		Tabs routingTabs = new Tabs();

		Tab validRoutingTab = new Tab(VALID_ROUTING_TABLE);
		Tab vrfRoutingTab = new Tab(VRF_ROUTING_TABLE);
		Tab neighborsTab = new Tab(NEIGHBORS);
		Tab accessListTab = new Tab(ACCESS_LIST);
		Tab ipPrefixListTab = new Tab(IP_PREFIX_LIST);
		Tab routePolicyTab = new Tab(ROUTE_POLICY);
		Tab routingProtocolTab = new Tab(ROUTING_PROTOCOL);
		VerticalLayout routingProtocol = buildRoutingProtocolComponent();
		routingProtocol.setWidthFull();
		routingProtocol.setPadding(false);
		routingProtocol.setSpacing(false);
		routingTabs.setOrientation(Orientation.HORIZONTAL);
		routingContent.add(buildValidRoutingComponent(editedElement));
		routingTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(validRoutingTab)) {
				routingContent.removeAll();
				routingContent.add(buildValidRoutingComponent(editedElement));
			} else if (event.getSelectedTab().equals(vrfRoutingTab)) {
				routingContent.removeAll();
				routingContent.add(buildVrfRoutingComponent(editedElement));
			} else if (event.getSelectedTab().equals(neighborsTab)) {
				routingContent.removeAll();
				routingContent.add(buildNeighborsComponent());
			} else if (event.getSelectedTab().equals(accessListTab)) {
				routingContent.removeAll();
				routingContent.add(buildAccessListComponent());
			} else if (event.getSelectedTab().equals(ipPrefixListTab)) {
				routingContent.removeAll();
				routingContent.add(buildIpPrefixListComponent());
			} else if (event.getSelectedTab().equals(routePolicyTab)) {
				routingContent.removeAll();
				routingContent.add(buildRoutePolicyComponent());
			} else if (event.getSelectedTab().equals(routingProtocolTab)) {
				routingContent.removeAll();
				routingContent.add(routingProtocol);
			}
		});
		routingTabs.add(validRoutingTab, vrfRoutingTab, neighborsTab, accessListTab, ipPrefixListTab, routePolicyTab,
				routingProtocolTab);
		routing.add(routingTabs, routingContent);

		return routing;
	}

	private Component buildValidRoutingComponent(InvRouter invRouter) {
		ValidRoutingTableView validRoutingTableView = new ValidRoutingTableView(
				UcmdbServices.getInstance().getInvValidRoutingTableService(), this.editedElement);
		return validRoutingTableView;
	}

	private Component buildVrfRoutingComponent(InvRouter invRouter) {
		this.editedElement = invRouter;
		VrfRoutingTableView vrfRoutingTableView = new VrfRoutingTableView(
				UcmdbServices.getInstance().getInvVrfRoutingTableService(), this.editedElement);
		return vrfRoutingTableView;
	}

	protected InvRouter loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvRouterService()
					.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());

		invElementBinder = new Binder<InvRouter>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	private Component buildStandardAccessListComponent() {
		AccessListRecordView accessListRecordView = new AccessListRecordView(
				UcmdbServices.getInstance().getInvAccessListRecordService(), this.editedElement.getId());
		return accessListRecordView;
	}

	private Component buildIpExtendedAccessListComponent() {
		IpExtendedView ipExtended = new IpExtendedView(UcmdbServices.getInstance().getInvAccessListRecordService(),
				this.editedElement.getId());
		return ipExtended;
	}

	private Component buildStaticComponent(InvRouter router) {
		this.editedElement = router;
		StaticRoutingTableView staticRoutingProtocolView = new StaticRoutingTableView(
				UcmdbServices.getInstance().getInvStaticRoutingProtocolService(), this.editedElement);
		return staticRoutingProtocolView;
	}
}
