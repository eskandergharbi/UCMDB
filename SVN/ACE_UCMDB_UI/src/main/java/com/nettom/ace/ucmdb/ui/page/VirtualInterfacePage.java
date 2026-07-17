package com.nettom.ace.ucmdb.ui.page;

import org.springframework.beans.factory.annotation.Qualifier;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvLogicalInterfaceService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.bridgedomain.BDInterfaceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.cpostrunk.CposTrunkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ethernettrunk.EthernetTrunkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.globalmpgroup.GlobalMpGroupViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.iptrunk.IpTrunkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.lag.LagViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.loopback.LoopbackViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mpgroup.MpGroupViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.portChannel.PortChannelViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ring.RingInterfaceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.serviceinterface.ServiceInterfaceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.system.SystemInterfaceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.tunnel.TunnelViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.virtualethernet.VirtualEthernetViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.vlan.VIVlanInterfaceViewContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(InventoryLayout.class)
public class VirtualInterfacePage extends UcmdbAbstractPage<InvLogicalInterface, String> { // VirtualInterfacePage

	private static final long serialVersionUID = -8025031360865521198L;

	private static final String LOOPBACK = getTranslation("ucmdb.view.network.loopback");
	private static final String ETHERNET_TRUNK = getTranslation("ucmdb.view.network.ethernet.trunk");
	private static final String VIRTUAL_ETHERNET = getTranslation("ucmdb.view.network.virtual.ethernet");
	private static final String TUNNEL = getTranslation("ucmdb.view.network.tunnel");
	private static final String LAG = getTranslation("ucmdb.view.network.lag");
	private static final String SERVICE = getTranslation("ucmdb.view.network.service");
	private static final String VLAN_INTERFACE = getTranslation("ucmdb.view.network.vlanInterface");
	private static final String IP_TRUNK = getTranslation("ucmdb.view.network.ip.trunk");
	private static final String MP_GROUP = getTranslation("ucmdb.view.network.mp.group");
	private static final String RING = getTranslation("ucmdb.view.network.ring");
	private static final String SYSTEM = getTranslation("ucmdb.view.network.system");
	private static final String BRIDGE_DOMAIN_INTERFACE = getTranslation("ucmdb.view.network.bridge.domain.interface");
	private static final String GLOBAL_MP_GROUP = getTranslation("ucmdb.view.network.global.mp.group");
	private static final String CPOS_TRUNK = getTranslation("ucmdb.view.network.cpos.trunk");
	private static final String PORT_CHANNEL = getTranslation("ucmdb.view.network.port.channel");
	private static final String EDIT_LOOPBACK = getTranslation("ucmdb.view.network.edit.loopback");

	public VirtualInterfacePage(InvLogicalInterfaceService invLogicalInterfaceService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super(invLogicalInterfaceService, googleMapOverlay);
		reportTab = openTab(LOOPBACK, LoopbackViewContainer.class, false, null,
				UcmdbActionConst.LOOPBACK_LOGICAL_INTERFACE);
		reportTab = openTab(ETHERNET_TRUNK, EthernetTrunkViewContainer.class, false, null,
				UcmdbActionConst.ETHERNET_TRUNK_LOGICAL_INTERFACE);
		reportTab = openTab(VIRTUAL_ETHERNET, VirtualEthernetViewContainer.class, false, null,
				UcmdbActionConst.VIRTUAL_ETHERNET_LOGICAL_INTERFACE);
		reportTab = openTab(TUNNEL, TunnelViewContainer.class, false, null, UcmdbActionConst.TUNNEL_LOGICAL_INTERFACE);
		reportTab = openTab(LAG, LagViewContainer.class, false, null, UcmdbActionConst.LAG_LOGICAL_INTERFACE);
		reportTab = openTab(SERVICE, ServiceInterfaceViewContainer.class, false, null,
				UcmdbActionConst.SERVICE_LOGICAL_INTERFACE);
		reportTab = openTab(VLAN_INTERFACE, VIVlanInterfaceViewContainer.class, false, null,
				UcmdbActionConst.VLAN_LOGICAL_INTERFACE);
		reportTab = openTab(IP_TRUNK, IpTrunkViewContainer.class, false, null,
				UcmdbActionConst.IP_TRUNK_LOGICAL_INTERFACE);
		reportTab = openTab(MP_GROUP, MpGroupViewContainer.class, false, null,
				UcmdbActionConst.MP_GROUP_LOGICAL_INTERFACE);
		reportTab = openTab(RING, RingInterfaceViewContainer.class, false, null,
				UcmdbActionConst.RING_LOGICAL_INTERFACE);
		reportTab = openTab(SYSTEM, SystemInterfaceViewContainer.class, false, null,
				UcmdbActionConst.SYSTEM_LOGICAL_INTERFACE);
		reportTab = openTab(BRIDGE_DOMAIN_INTERFACE, BDInterfaceViewContainer.class, false, null,
				UcmdbActionConst.BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE);
		reportTab = openTab(GLOBAL_MP_GROUP, GlobalMpGroupViewContainer.class, false, null,
				UcmdbActionConst.GLOBAL_MP_GROUP_LOGICAL_INTERFACE);
		reportTab = openTab(CPOS_TRUNK, CposTrunkViewContainer.class, false, null,
				UcmdbActionConst.CPOS_TRUNK_LOGICAL_INTERFACE);
		reportTab = openTab(PORT_CHANNEL, PortChannelViewContainer.class, false, null,
				UcmdbActionConst.PORT_CHANNEL_LOGICAL_INTERFACE);
	}

	@Override
	protected String getObjectId(InvLogicalInterface selectedElement) {
		return selectedElement.getId();
	}

	@Override
	protected InvLogicalInterface loadSelectedElement(String editedelementId) {
		return UcmdbServices.getInstance().getInvLogicalInterfaceService().findById(editedelementId);
	}

	@Override
	protected String getReportTabTitle() {
		return LOOPBACK;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
//		buidTabBeforeEnter("New Loopback", EDIT_LOOPBACK, InvLoopbackEditContainer.class, InvLoopbackEditContainer.class, event);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LOGICAL_INTERFACE_SHOW_REPORT);
	}
}