package com.nettom.ace.ucmdb.ui;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import com.mobinets.nep.vaadin.custom.ui.navigation.AnchorTab;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.RouterTypeCategory;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.autoImporter.AutoImporterReportView;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.container.nodeTraffic.NodeTrafficContainer;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.preferences.SettingsLayout;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.views.NeTicketHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.views.AssetTrackingView;
import com.nettom.ace.ucmdb.ui.explorer.views.AutoDeducedConfiguredRingView;
import com.nettom.ace.ucmdb.ui.explorer.views.AutoDeducedRingView;
import com.nettom.ace.ucmdb.ui.explorer.views.BgpRouteReflectorsRecordView;
import com.nettom.ace.ucmdb.ui.explorer.views.BoardOccupancyView;
import com.nettom.ace.ucmdb.ui.explorer.views.BoardView;
import com.nettom.ace.ucmdb.ui.explorer.views.CoaxCableDetailsView;
import com.nettom.ace.ucmdb.ui.explorer.views.ConfiguredRingHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperCablesDetailsView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFrameCabinetView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFrameMagazineView;
import com.nettom.ace.ucmdb.ui.explorer.views.CopperDistributionFramePortView;
import com.nettom.ace.ucmdb.ui.explorer.views.DdfConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.DdfConnectivityView;
import com.nettom.ace.ucmdb.ui.explorer.views.DistributionFrameConnectivityView;
import com.nettom.ace.ucmdb.ui.explorer.views.DxxConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.FOCableDetailsView;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameCabinetView;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFrameMagazineView;
import com.nettom.ace.ucmdb.ui.explorer.views.FiberDistributionFramePortView;
import com.nettom.ace.ucmdb.ui.explorer.views.IPDataV6View;
import com.nettom.ace.ucmdb.ui.explorer.views.IPDataView;
import com.nettom.ace.ucmdb.ui.explorer.views.IPRangeView;
import com.nettom.ace.ucmdb.ui.explorer.views.IPVRFRecordsView;
import com.nettom.ace.ucmdb.ui.explorer.views.ISISView;
import com.nettom.ace.ucmdb.ui.explorer.views.InterfaceView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvELineHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvOSPFView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvTrLinkView;
import com.nettom.ace.ucmdb.ui.explorer.views.InvVrfView;
import com.nettom.ace.ucmdb.ui.explorer.views.NeighbordRecordView;
import com.nettom.ace.ucmdb.ui.explorer.views.NetworkElementsHistoryView;
import com.nettom.ace.ucmdb.ui.explorer.views.NodeCabinetView;
import com.nettom.ace.ucmdb.ui.explorer.views.NodeInterfaceView;
import com.nettom.ace.ucmdb.ui.explorer.views.NodeShelfView;
import com.nettom.ace.ucmdb.ui.explorer.views.OLTSubscriberView;
import com.nettom.ace.ucmdb.ui.explorer.views.OdfConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.OperatorView;
import com.nettom.ace.ucmdb.ui.explorer.views.PhysicalConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.ServiceInstanceInterfaceView;
import com.nettom.ace.ucmdb.ui.explorer.views.ServiceTypeConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.SiteMilestoneView;
import com.nettom.ace.ucmdb.ui.explorer.views.SubInterfaceView;
import com.nettom.ace.ucmdb.ui.explorer.views.TrLinkE1StatusView;
import com.nettom.ace.ucmdb.ui.explorer.views.TrLinkVCStatusView;
import com.nettom.ace.ucmdb.ui.explorer.views.TributariesConfigurationView;
import com.nettom.ace.ucmdb.ui.explorer.views.VlanView;
import com.nettom.ace.ucmdb.ui.explorer.views.VsatView;
import com.nettom.ace.ucmdb.ui.history.AceHistoryView;
import com.nettom.ace.ucmdb.ui.page.ElementAdditionalInformationPage;
import com.nettom.ace.ucmdb.ui.page.SiteComponentPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.BreadcrumbRegistry;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.adm.InvAdmViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.atmswitches.InvAtmSwitchViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.bsc.InvBscViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.bts.InvBtsViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.capacityplanninginfo.CapacityPlanningInfoViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ccinformation.InvCCInformationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.circuittraffic.CircuitTrafficViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.coaxcable.CoaxCableViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.configuredring.InvConfiguredRingViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.coppercable.CopperCableViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe.InvCopperDistributionFrameViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.coreelement.InvCoreElementViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.deviceIpManagement.DeviceIpManagementViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.dxx.InvDxxViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.enodeb.InvENodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ethernetswitch.InvEthernetSwitchViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe.InvFiberDistributionFrameViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.focable.FoCableViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ggsn.InvGgsnViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.gnodeb.InvGNodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.hlr.InvHlrViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.hsrp.HsrpViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.hss.InvHssViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.idu.InvIduViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.internallinks.InvInternalLinkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ipclocks.InvIpclkViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambda.InvLambdaViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.lambdaservice.LambdaServiceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.loopback.LoopbackViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mask.InvMasksViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mdu.InvMduViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mfs.InvMfsViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mgw.InvMgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mme.InvMmeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.msc.InvMscViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mss.InvMssViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.mta.InvMtaViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.muxRatio.MultiplexingRatioViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodeb.InvNodeBViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer.NodeRoutesReportContainer;
import com.nettom.ace.ucmdb.ui.views.container.nodesroutescontainer.TrLinkRoutesReportContainer;
import com.nettom.ace.ucmdb.ui.views.container.ont.InvOntViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.opticalsplitter.InvOpticalSplitterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ospathways.OspPathwaysViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.InvPassiveCatalogViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.passivenode.PassiveNodeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.pgw.InvPgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.portconnection.PortConnectionViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.powerbudgeting.PowerBudgetingViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.ranbs.RanBsVNodeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rancontroller.InvRanControllerViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.repeater.InvRepeaterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rnc.InvRncViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.router.InvRouterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.routingtablerecord.RoutingTableRecordViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.rsvp.RsvpViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.sgsn.InvSgsnViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.sgw.InvSgwViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.site.InvSiteViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.siteoverlapping.InvSiteOverlappingViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.smartextension.InvSmartExtensionViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.splicemodules.InvSpliceModulesViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.CustomerServiceViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.HqCeRelationViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.kqiticketmanagement.KqiTicketManagementViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.tac.InvTacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.threeglac.InvThreeGLacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.threegrac.InvThreeGRacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.traffic.TrafficReportContainer;
import com.nettom.ace.ucmdb.ui.views.container.transmissionlink.InvTrLinkContainer;
import com.nettom.ace.ucmdb.ui.views.container.trau.InvTrauViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.trauboard.InvTrauBoardViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.twoglac.InvTwoGLacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.twograc.InvTwoGRacViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.vpn.InvVpnViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.wdm.InvWdmViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslbox.InvXDSLBoxViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.xdslsplitter.InvXDSLSplitterViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.zone.InvZoneViewContainer;
import com.nettom.ace.ucmdb.ui.views.demands.BtsAggregatedDemandsView;
import com.nettom.ace.ucmdb.ui.views.demands.BtsDemandsView;
import com.nettom.ace.ucmdb.ui.views.demands.MultiplexingRatioView;
import com.nettom.ace.ucmdb.ui.views.demands.NonRoutedSiteView;
import com.nettom.ace.ucmdb.ui.views.demands.RouteHopsCheckView;
import com.nettom.ace.ucmdb.ui.views.networkelement.CustomNeView;
import com.nettom.ace.ucmdb.ui.views.networkelement.RedundancyView;
import com.nettom.ace.ucmdb.ui.views.networkelement.ReservedVlanView;
import com.nettom.ace.ucmdb.ui.views.networkelement.SignalFlowView;
import com.nettom.ace.ucmdb.ui.views.networkelement.TransceiverView;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ComponentUtil;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.AccordionPanel;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.theme.lumo.Lumo;

public class SideBarComponent extends VerticalLayout {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private static final String TAB_TEXT_KEY = "TAB_TEXT";
	private static final String TAB_NAVIGATION_KEY = "TAB_NAVIGATION";
	private static final String BTS_REPORT = getTranslation("ucmdb.view.bts.report");
	private static final String REPEATER_MENU = getTranslation("ucmdb.view.repeater.report");

	private static final String ENODEB_REPORT = getTranslation("ucmdb.view.enodeb.report");
	private static final String NODEB_REPORT = getTranslation("ucmdb.view.nodeb.report");
	private static final String BSC_REPORT = getTranslation("ucmdb.view.bsc.report");
	private static final String RNC_REPORT = getTranslation("ucmdb.view.rnc.report");
	private static final String CORE_ELEMENT_REPORT = getTranslation("ucmdb.view.core-element.report");
	private static final String TRAU_REPORT = getTranslation("ucmdb.view.trau.report");
	private static final String MSS_REPORT = getTranslation("ucmdb.view.mss.report");
	private static final String EXPLORER = getTranslation("ucmdb.view.explorer.home");

	private static final String SRAN_CONTROLLER = getTranslation("ucmdb.view.sran-controller.report");
	private static final String MFS = getTranslation("ucmdb.view.mfs.report");
	private static final String TRAU_BOARD = getTranslation("ucmdb.view.trau-board.report");
	private static final String MSC = getTranslation("ucmdb.view.msc.report");
	private static final String MGW = getTranslation("ucmdb.view.mgw.report");
	private static final String MME = getTranslation("ucmdb.view.mme.report");
	private static final String SGSN = getTranslation("ucmdb.view.sgsn.report");
	private static final String GGSN = getTranslation("ucmdb.view.ggsn.report");
	private static final String SGW = getTranslation("ucmdb.view.sgw.report");
	private static final String HSS = getTranslation("ucmdb.view.hss.report");
	private static final String HLR = getTranslation("ucmdb.view.hlr.report");
	private static final String PGW = getTranslation("ucmdb.view.pgw.report");
	private static final String IP_CLOCKS = getTranslation("ucmdb.view.ip-clocks.report");
	private static final String RAN_BS = getTranslation("ucmdb.view.ran-bs.report");
	private static final String ETHERNET_SWITCHES = getTranslation("ucmdb.view.ethernet-switches.report");
	private static final String BLAD_SERVERS = getTranslation("ucmdb.view.blad.servers.report");
	private static final String IDU = getTranslation("ucmdb.view.idu.report");
	private static final String WDM = getTranslation("ucmdb.view.wdm.report");
	private static final String WDM_EQUIPMENT = getTranslation("ucmdb.view.wdm.eq.report");
	private static final String ADM = getTranslation("ucmdb.view.adm.report");
	private static final String ATM_SWITCH = getTranslation("ucmdb.view.atm-switch.report");
	private static final String SMART_EXTENSION = getTranslation("ucmdb.view.smart-extension.report");
	private static final String DXX = getTranslation("ucmdb.view.dxx.report");
	private static final String VSAT = getTranslation("ucmdb.view.vsat.report");
	private static final String DDF = getTranslation("ucmdb.view.ddf.report");
	private static final String ROUTER = getTranslation("ucmdb.view.router.report");
	private static final String DDF_CONNECTIVITY = getTranslation("ucmdb.view.ddf-connectivity.report");
	private static final String CONFIGURED_RING = getTranslation("ucmdb.view.configured-ring.report");
	private static final String PHYSICALCONFIGURATION = getTranslation("ucmdb.view.menu.physical.configuration");
	private static final String IP_MPLS = getTranslation("ucmdb.view.menu.ip.mpls");
	private static final String DXX_CONFIGURATION = getTranslation("ucmdb.view.dxx-configuration.report");
	private static final String DDF_CONFIGURATION = getTranslation("ucmdb.view.ddf-configuration.report");
	private static final String AUTO_DEDUCED_RING = getTranslation("ucmdb.view.auto-deduced-ring.report");
	private static final String TRIBUTARIES_CONFIGURATION = getTranslation(
			"ucmdb.view.tributaries-configuration.report");
	private static final String CC_INFORMATION = getTranslation("ucmdb.view.cc-information.report");
	private static final String AUTO_DEDUCED_CONFIGURED_RING = getTranslation(
			"ucmdb.view.auto-deduced-configured-ring.report");
	private static final String COPPER_CABLE = getTranslation("ucmdb.view.copper-cable.report");
	private static final String TR = getTranslation("ucmdb.view.tr.report");
	private static final String Internal_Links = getTranslation("ucmdb.view.Internal-Links.report");
	private static final String E1STATUS = getTranslation("ucmdb.view.e1status.report");
	private static final String VCSTATUS = getTranslation("ucmdb.view.vcstatus.report");
	private static final String COAX_CABLE = getTranslation("ucmdb.view.coax-cable.report");
	private static final String COPPER_CABLE_DETAIL = getTranslation("ucmdb.view.copper-cables-details.report");
	private static final String SPLICE_MODULES = getTranslation("ucmdb.view.splice-modules.report");
	private static final String MASKS = getTranslation("ucmdb.view.masks.report");
	private static final String OSP_PATHWAY = getTranslation("ucmdb.view.osp-pathway.report");
	private static final String ONT = getTranslation("ucmdb.view.ont.report");
	private static final String COPPER_DISTRIBUTION_MAGAZINE = getTranslation(
			"ucmdb.view.copper-distribution-frame-magazine.report");
	private static final String COPPER_DISTRIBUTION_CABINET = getTranslation(
			"ucmdb.view.copper-distribution-frame-cabinet.report");
	private static final String FIBER_DISTRIBUTION_MAGAZINE = getTranslation(
			"ucmdb.view.fiber-distribution-frame-magazine.report");
	private static final String FIBER_DISTRIBUTION_CABINET = getTranslation(
			"ucmdb.view.fiber-distribution-frame-cabinet.report");
	private static final String OPTICAL_SPLITTER = getTranslation("ucmdb.view.optical-splitter.report");
	private static final String MDU = getTranslation("ucmdb.view.mdu.report");
	private static final String FO_CABLE = getTranslation("ucmdb.view.fo-cable.report");
	private static final String DISTRIBUTION_CONNECTIVITY = getTranslation(
			"ucmdb.view.distribution-frame-connectivity.report");
	private static final String COAX_CABLE_DETAILS = getTranslation("ucmdb.view.coax-cable-details.report");
	private static final String FO_CABLE_DETAILS = getTranslation("ucmdb.view.fo-cable-details.report");
	private static final String OLT_SUBSCRIBER = getTranslation("ucmdb.view.olt-subscriber.report");
	private static final String XDSL_BOX = getTranslation("ucmdb.view.xdsl-box.report");
	private static final String XDSL_SPLITTER = getTranslation("ucmdb.view.xdsl-splitter.report");
	private static final String ODF_CONFIGURATION = getTranslation("ucmdb.view.odf-configuration.report");
	private static final String SITE_REPORT = getTranslation("ucmdb.view.site.report");
	private static final String SITE_COMPONENT = getTranslation("ucmdb.view.site-component.report");
	private static final String LOCATION = getTranslation("ucmdb.view.site.location");
	private static final String PHYSICALINFRASTRUCTURE = getTranslation("ucmdb.view.site.physical.infrastructure");

	private static final String RAN = getTranslation("ucmdb.view.network.category.ran");
	private static final String MTR = getTranslation("ucmdb.view.network.category.mtr");
	private static final String TWOG = getTranslation("ucmdb.view.network.category.twog");
	private static final String THREEG = getTranslation("ucmdb.view.network.category.threeg");
	private static final String FOURG = getTranslation("ucmdb.view.network.category.fourg");
	private static final String FIVEG = getTranslation("ucmdb.view.network.category.fiveg");

	private static final String CORE_NETWORK = getTranslation("ucmdb.view.network.category.core.corenetwork");
	private static final String DEMANDS_REPORT = getTranslation("ucmdb.view.demands.report");
	private static final String PACKET_CORE = getTranslation("ucmdb.view.network.category.core.pc");
	private static final String CIRCUIT_SWITCHING = getTranslation("ucmdb.view.network.category.core.circuitswitching");
	private static final String TWO_G_THREE_G_PACKET_CORE = getTranslation(
			"ucmdb.view.network.category.core.twogthreegpc");
	private static final String FOUR_G_FIVE_G_PACKET_CORE = getTranslation(
			"ucmdb.view.network.category.core.fourgfivegpc");
	private static final String SUBSCRIBER_DATA = getTranslation("ucmdb.view.network.category.core.subdata");
	private static final String OTHER_CORE_ELEMENTS = getTranslation("ucmdb.view.network.category.core.other");

	private static final String MICROWAVE = getTranslation("ucmdb.view.network.category.micro");
	private static final String TRANSPORTNETWORK = getTranslation("ucmdb.view.network.category.transportnetwork");
	private static final String EQUIPMENT = getTranslation("ucmdb.view.network.category.equipment");
	private static final String INTERFACES = getTranslation("ucmdb.view.network.category.interfaces");
	private static final String IPMANAGMENET = getTranslation("ucmdb.view.menu.staticelement.ipmanagement.report");
	private static final String ROUTING = getTranslation("ucmdb.view.network.category.routing");
	private static final String OPTICAL_TRANSPORT = getTranslation("ucmdb.view.menu.opticaltransport");
	private static final String VIRTUAL_NETWORKS = getTranslation("ucmdb.view.network.category.virtualnetworks");
	private static final String TDM = getTranslation("ucmdb.view.network.category.tdm");
	private static final String DIGITAL_CROSS_CONNECT = getTranslation(
			"ucmdb.view.network.category.digitalcrossconnect");
	private static final String PACKET_TRANSPORT = getTranslation("ucmdb.view.packet-transport");
	private static final String TRANSMISSION_EQUIPMENT = getTranslation("ucmdb.view.transmission-equipment");
	private static final String TRLINKS_CIRCUITS = getTranslation("ucmdb.view.trlinks.circuits");
	private static final String ACCESS_EQUIPMENT = getTranslation("ucmdb.view.access-equipment");
	private static final String CUSTOMER_EQUIPMENT = getTranslation("ucmdb.view.customer-equipment");
	private static final String FIXED_NETWORK = getTranslation("ucmdb.view.fixed-network");

	private static final String SDH = getTranslation("ucmdb.view.netwrok.category.sdh");
	private static final String ZONE = getTranslation("ucmdb.view.netwrok.zone.report");
	private static final String ADDITIONAL_INFORMATION = getTranslation(
			"ucmdb.view.netwrok.additional-information.report");
	private static final String INVENTORY = getTranslation("ucmdb.view.netwrok.physical.config.inventory");

	private static final String CABINET = getTranslation("ucmdb.view.menu.cabinet.report");
	private static final String SHELF = getTranslation("ucmdb.view.menu.shelf.report");
	private static final String BOARD = getTranslation("ucmdb.view.menu.board.report");
	private static final String PORT = getTranslation("ucmdb.view.menu.port.report");
	private static final String INTERFACE = getTranslation("ucmdb.view.menu.interface.report");
	private static final String BOARD_OCCUPANCY = getTranslation("ucmdb.view.menu.board-occupancy.report");
	private static final String VPN = getTranslation("ucmdb.view.vpn.report");
	private static final String SUB_INTERFACE = getTranslation("ucmdb.view.menu.sub-interface.report");
	private static final String IP_DATA = getTranslation("ucmdb.view.menu.ip-data.report");
	private static final String IP_DATA_V6 = getTranslation("ucmdb.view.menu.ip-data-v6.report");
	private static final String IP_VRF_RECORDS = getTranslation("ucmdb.view.menu.ip-vrf-records.report");
	private static final String VLAN = getTranslation("ucmdb.view.menu.vlan.report");
	private static final String IP_RANGE = getTranslation("ucmdb.view.menu.ip-range.report");
	private static final String SERVICE_INSTANCE_INTERFACE = getTranslation(
			"ucmdb.view.menu.service-instance-interface.report");
	private static final String GNODEB = getTranslation("ucmdb.view.menu.gnodeb.report");
	private static final String TWO_G_LAC = getTranslation("ucmdb.view.menu.twoglac.report");
	private static final String THREE_G_LAC = getTranslation("ucmdb.view.menu.threeglac.report");
	private static final String TWO_G_RAC = getTranslation("ucmdb.view.menu.twograc.report");
	private static final String THREE_G_RAC = getTranslation("ucmdb.view.menu.threegrac.report");
	private static final String CIRCUIT_TRAFFIC_MENU = getTranslation("ucmdb.view.menu.circuit-traffic-menu.report");
	private static final String LAMBDA_ROUTE = getTranslation("ucmdb.view.menu.lambda-route.report");
	private static final String LAMBDA_SERVICE = getTranslation("ucmdb.view.menu.lambda-service.report");
	private static final String OSPF = getTranslation("ucmdb.view.menu.ip-interface-protocol.ospf.report");
	private static final String VRF = getTranslation("ucmdb.view.menu.ip-interface-protocol.vrf.report");
	private static final String ISIS = getTranslation("ucmdb.view.menu.ip-interface-protocol.isis.report");
	private static final String COSTUMERS = getTranslation("ucmdb.view.menu.staticelement.costumers.report");
	private static final String CUSTOMVLANMANAGEMENT = getTranslation(
			"ucmdb.view.menu.staticelement.customvlanmanagement.report");
	private static final String PASSIVENODE = getTranslation("ucmdb.view.menu.staticelement.passivenode.report");
	private static final String PASSIVECATALOG = getTranslation("ucmdb.view.menu.staticelement.passivecatalog.report");
	private static final String IPADDRESSMANAGMENET = getTranslation(
			"ucmdb.view.menu.staticelement.ipaddressmanagement.report");
	private static final String CR_LOG = getTranslation("ucmdb.view.crLog");
	private static final String TRACKING_AREA = getTranslation("ucmdb.view.tracking.area.report");
	private static final String SERVICE_ACCOUNT_NO = getTranslation(
			"ucmdb.view.menu.staticelement.serviceaccountno.report");
	private static final String SITE_MILESTONES = getTranslation("ucmdb.view.network.site.milestones");

	private static final String FIBER_DISTRIBUTION_FRAME_PORT = getTranslation("ucmdb.view.odf.port");
	private static final String COPPER_DISTRIBUTION_FRAME_PORT = getTranslation("ucmdb.view.mdf.port");
	private static final String COPPER_DISTRIBUTION_FRAME_ASSET_HISTORY = getTranslation(
			"ucmdb.view.cdf.asset.history");
	private static final String STATUS = getTranslation("ucmdb.view.passive-category.status");
	private static final String CATALOG_REPORT = getTranslation("ucmdb.view.passive-category.catalog.report");
	private static final String NODE_REPORT = getTranslation("ucmdb.view.passive-category.node.report");

	private static final String PASSIVE_ELEMENTS = getTranslation("ucmdb.main.menu-bar.passive-elements");
	private static final String EQUIPMENTS_PREFERENCES = getTranslation("ucmdb.main.menu-bar.equipment-preferences");
	private static final String NAMING_RULES = getTranslation("ucmdb.page.naming.rules");
	private static final String CUSTOMIZED_CONFIGURATION_TEMPLATES = getTranslation(
			"ucmdb.page.customized.configuration.templates");
	private static final String TEMPLATES = getTranslation("ucmdb.page.templates");
	private static final String SYSTEM_PREFERENCES = getTranslation("ucmdb.page.system.preferences");
	private static final String PORT_CONNECTION = getTranslation("ucmdb.view.port.connection");

	private static final String COPPER_DISTRIBUTION_FRAME = getTranslation(
			"ucmdb.view.copper.dirstribution.frame.report");
	private static final String FIBER_DISTRIBUTION_FRAME = getTranslation(
			"ucmdb.view.fiber.dirstribution.frame.report");
	private static final String FIBER_DISTRIBUTION_FRAME_REPORT = getTranslation(
			"ucmdb.view.fiber.dirstribution.frame");
	private static final String DISTRIBUTION_FRAME = getTranslation("ucmdb.view.distribution.frame");
	private static final String OUTSIDE_PLANT = getTranslation("ucmdb.view.outside.plant");
	private static final String CABLES_AND_PATHWAYS = getTranslation("ucmdb.view.cables-and-pathways");
	private static final String PASSIVE_EQUIPMENTS = getTranslation("ucmdb.view.passive-equipments");
	private static final String REPORTING_AND_INSIGHTS = getTranslation("ucmdb.view.reporting-and-insights");
	private static final String SHARED_RESOURCES = getTranslation("ucmdb.view.shared-resources");
	private static final String TRANSCEIVER_DETAILS = getTranslation("ucmdb.view.transceiver-details");
	private static final String POWER_BUDGETING = getTranslation("ucmdb.view.power-budgeting");
	private static final String ASSET_TRACKING = getTranslation("ucmdb.view.asset-tracking");
	private static final String CUSTOM_NE = getTranslation("ucmdb.view.custom-ne");
	private static final String HISTORY = getTranslation("ucmdb.view.history");
	private static final String LINK_HISTORY = getTranslation("ucmdb.view.menu.history.link-history");
	private static final String E_LINE_HISTORY = getTranslation("ucmdb.view.menu.history.e-line-history");
	private static final String RSVP = getTranslation("ucmdb.view.rsvp");
	private static final String HSRP = getTranslation("ucmdb.view.hsrp");
	private static final String NODES_ROUTES_REPORT = getTranslation("ucmdb.view.menu.noderoutes");
	private static final String NODE_TRAFFIC_REPORT = getTranslation("ucmdb.view.menu.nodetraffic");
	private static final String TRAFFIC_REPORT = getTranslation("ucmdb.view.menu.traffic");

	private static final String TRLINK_ROUTES_REPORT = getTranslation("ucmdb.view.menu.noderoutes");

	private static final String IP_ROUTING_PROTOCOL_RECORD = getTranslation("ucmdb.view.ip.routing.protocol.record");
	private static final String CAPACITY_PLANNING_INFO = getTranslation("ucmdb.view.capacity.planning.info");
	private static final String BTS_DEMANDS_REPORT = getTranslation("ucmdb.view.bts.demands.report");
	private static final String BTS_Aggregated_DEMANDS_REPORT = getTranslation(
			"ucmdb.view.bts.Aggregated.demands.report");
	private static final String SITE_OVERLAPPING_EPORT = getTranslation("ucmdb.view.site.overlapping.report");
	private static final String MULTIPLEXING_RADIO_REPORT = getTranslation("ucmdb.view.multiplexing.radio.report");
	private static final String ROUTE_HOPS_CHECK_REPORT = getTranslation("ucmdb.view.route.hops.check.report");
	private static final String NON_ROUTED_SITE_REPORT = getTranslation("ucmdb.view.non.routed.site.report");
	private static final String SITE_HISTORY = getTranslation("ucmdb.view.site.history");

	private static final String OPERATOR = getTranslation("ucmdb.view.operator");
	private static final String AUTO_IMPORTER_REPORTS = getTranslation("ucmdb.view.autoImporterReports");
	private static final String VERSION_MANAGEMENT = getTranslation("ucmdb.view.version.management");
	private H3 viewTitle;
	private List<Version> versions;
	private Class clazz;
	private VerticalLayout mainLayout;
	private FlexLayout logoLayout;
	private FlexLayout logo;
	private Component nuivaBrand;

	public VerticalLayout getMainLayout() {
		return mainLayout;
	}

	public Component getNuivaBrand() {
		return nuivaBrand;
	}

	public H3 getViewTitle() {
		return viewTitle;
	}

	public FlexLayout getLogoLayout() {
		return logoLayout;
	}

	public FlexLayout getLogo() {
		return logo;
	}

	public SideBarComponent(Class<?> clazz) {
		this.viewTitle = new H3();
		this.clazz = clazz;
		this.mainLayout = new VerticalLayout();
		this.mainLayout.setSizeFull();
		add(mainLayout);
		mainLayout.setHeightFull();
		versions = UcmdbServices.getInstance().getVersionService().findAll();
		getStyle().set("padding-left", "0px");
		getStyle().set("padding-right", "0px");
		getStyle().set("height", "100%");
		VerticalLayout tabsComponent = createMenu();
		tabsComponent.setId("tabs_component_layout");
		mainLayout.add(tabsComponent);
	}

	public void applyTheme(boolean isDarkMode) {
		if (isDarkMode) {
			UI.getCurrent().getElement().setAttribute("theme", Lumo.DARK);
		} else {
			UI.getCurrent().getElement().setAttribute("theme", Lumo.LIGHT);
		}
	}

	private VerticalLayout createMenu() {
		VerticalLayout menuLayout = new VerticalLayout();
		menuLayout.getElement().getStyle().set("overflow", "auto");
		menuLayout.setFlexGrow(0, mainLayout);

		// filter
		TextField filterField = new TextField();
		filterField.setPlaceholder("Search");
		filterField.setWidthFull();
		filterField.setValueChangeMode(ValueChangeMode.EAGER);
		filterField.getStyle().set("margin-bottom", "	1rem");
		filterField.setClearButtonVisible(true);
		menuLayout.add(filterField);

		if (clazz == InventoryLayout.class)
			menuLayout.add(createMenuItems());
		else if (clazz == StaticElementLayout.class)
			menuLayout.add(createStaticElementMenuItems());

		else if (clazz == SettingsLayout.class) {
			menuLayout.add(createMenuPreferences());
		}
		filterField.addValueChangeListener(event -> {
			String searchTerm = event.getValue().toLowerCase();
			filterComponents(menuLayout.getChildren(), searchTerm);
		});

		return menuLayout;
	}

	private Component createMenuPreferences() {
		Component preferencesElement = buildPreferencesElement();
		return preferencesElement;
	}

	private Component buildPreferencesElement() {
		Button passiveCategoryStatusConfigurationReport = createButtonWithIcon(STATUS, "",
				DefaultViewManager::showPassiveCategoryStatusConfigurationReport,
				UcmdbActionConst.STATUS_CONFIGURATION_SHOW_REPORT);
		passiveCategoryStatusConfigurationReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button passiveCategoryCatalogReport = createButtonWithIcon(CATALOG_REPORT, "",
				DefaultViewManager::showPassiveCategoryCatalogReport, UcmdbActionConst.CATALOG_SHOW_REPORT);
		passiveCategoryCatalogReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button passiveCategoryNodeReport = createButtonWithIcon(NODE_REPORT, "",
				DefaultViewManager::showPassiveCategoryNodeReport, UcmdbActionConst.NODE_SHOW_REPORT);
		passiveCategoryNodeReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Component passiveElementsPreferences = createAccordionPanel(PASSIVE_ELEMENTS,
				new Image("svg/custom_vlan_management_svg.svg", "PASSIVE_ELEMENTS_PREFERENCES"),
				passiveCategoryCatalogReport, passiveCategoryNodeReport);

		Button namingRule = createButtonWithIcon(NAMING_RULES, "", DefaultViewManager::showNamingRulesReport,
				UcmdbActionConst.NAMING_RULES);
		namingRule.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Component equipmentsPreferences = createAccordionPanel(EQUIPMENTS_PREFERENCES,
				new Image("svg/custom_vlan_management_svg.svg", "EQUIPMENTS_PREFERENCES"), namingRule);

		Button customizedConfigurationTemplate = createButtonWithIcon(CUSTOMIZED_CONFIGURATION_TEMPLATES, "",
				DefaultViewManager::customizedConfigurationTemplatesReport,
				UcmdbActionConst.CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT);
		customizedConfigurationTemplate.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Component templates = createAccordionPanel(TEMPLATES,
				new Image("svg/custom_vlan_management_svg.svg", "TEMPLATE"), customizedConfigurationTemplate);

		Button systemPreferencesBtn = createButtonWithIcon(SYSTEM_PREFERENCES, "",
				DefaultViewManager::systemPreferencesReport, UcmdbActionConst.SYSTEM_PREFERENCES);
		systemPreferencesBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Component systemPreferences = createAccordionPanel(SYSTEM_PREFERENCES,
				new Image("svg/custom_vlan_management_svg.svg", "SYSTEM PREFERENCES"), systemPreferencesBtn);

		Component elementStatusPreferences = createMenuStatusElements();

		Button versionManagement = createButtonWithIcon(VERSION_MANAGEMENT, "",
				DefaultViewManager::showVersionManagement, UcmdbActionConst.VERSION_MANAGEMENT);
		versionManagement.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

//		Component versionManagementComponent = createAccordionPanel(VERSION_MANAGEMENT,
//				new Image("svg/custom_vlan_management_svg.svg", "VERSION_MANAGEMENT"), versionManagement);

		VerticalLayout layout = new VerticalLayout(passiveElementsPreferences, equipmentsPreferences, templates,
				systemPreferences, elementStatusPreferences, versionManagement);
		return layout;
	}

	// creating the menu of the status attribute
	private Component createMenuStatusElements() {
		Component statusAttributeElement = buildMenuStatusElementsItems();
		return statusAttributeElement;
	}

	private Component buildMenuStatusElementsItems() {
		// status config button
		Button statusConfigBtn = createButtonWithIcon("Status Configuration", "",
				DefaultViewManager::showNetStatusConfigurationReport, "please");
		statusConfigBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		// status elements button
		Button statusElementsBtn = createButtonWithIcon("Status Elements", "",
				DefaultViewManager::showStatusElementsConfigurationReport, "please");
		statusElementsBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		// element status accordion to pull all the btns in it
		Component elementsStatussAccordion = createAccordionPanel("Elements Status",
				new Image("svg/custom_vlan_management_svg.svg", "NET_STATUS_ATTRIBUTES"), statusConfigBtn,
				statusElementsBtn);
		return elementsStatussAccordion;
	}

	private Component[] createStaticElementMenuItems() {
		Button passiveCatalog = createButtonWithIcon(PASSIVECATALOG, "", DefaultViewManager::showPassiveCatalogReport,
				UcmdbActionConst.PASSIVE_CATALOG_SHOW_REPORT);
		passiveCatalog.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		List<Component> comps = new ArrayList<>();
		comps.add(createTab(HasViewManager.EXPLORER_VIEW, HasViewManager.EXPLORER_VIEW,
				new Image("images/dashboard.png", EXPLORER), DefaultViewManager::showExplorerPage));

		comps.add(createTab(CUSTOMVLANMANAGEMENT, CUSTOMVLANMANAGEMENT,
				new Image("svg/custom_vlan_management_svg.svg", EXPLORER), DefaultViewManager::showDot1QVlanReport,
				UcmdbActionConst.DOT1Q_VLAN_SHOW_REPORT));

		comps.add(createTab(COSTUMERS, COSTUMERS, new Image("svg/customer_service_svg.svg", EXPLORER),
				DefaultViewManager::showCostumerReport, UcmdbActionConst.CUSTOMER_MANAGEMENT_SHOW_REPORT));

		comps.add(createTab(IPADDRESSMANAGMENET, IPADDRESSMANAGMENET, new Image("svg/ipaddress_svg.svg", EXPLORER),
				DefaultViewManager::showIPv4Edit, UcmdbActionConst.IP_ADDRESS_MANAGEMENT_SHOW_REPORT));

		comps.add(createTab(CR_LOG, CR_LOG, new Image("svg/crlogs_svg.svg", EXPLORER),
				DefaultViewManager::showCrLogEdit, UcmdbActionConst.CR_LOG_SHOW_REPORT));

		comps.add(createTab(SERVICE_ACCOUNT_NO, SERVICE_ACCOUNT_NO, new Image("svg/service_svg.svg", EXPLORER),
				DefaultViewManager::showServiceAccountNoReport, UcmdbActionConst.SERVICE_ACCOUNT_NO_SHOW_REPORT));
		// service and resource activator

		comps.add(createTab("Service Catalog", "Service Catalog", new Image("svg/customer_service_svg.svg", EXPLORER),
				() -> UcmdbUIUtils.navigate(ServiceTypeConfigurationView.class)));

		// service workorder
		comps.add(createTab("Hq Ce Relation", "Hq Ce Relation", new Image("svg/hqce_svg.svg", EXPLORER),
				() -> UcmdbUIUtils.navigate(HqCeRelationViewContainer.class),
				UcmdbActionConst.HQ_CE_RELATION_SHOW_REPORT));
		comps.add(createTab("Customer Service", "Customer Service", new Image("svg/customer_service_svg.svg", EXPLORER),
				() -> UcmdbUIUtils.navigate(CustomerServiceViewContainer.class),
				UcmdbActionConst.CUSTOMER_SERVICE_SHOW_REPORT));
		comps.add(createTab("Network Service Provisionning", "Network Service Provisionning",
				new Image("svg/network_service_svg.svg", EXPLORER),
				DefaultViewManager::showNetworkServiceProvisioningReport,
				UcmdbActionConst.NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT));
		comps.add(createTab("kQI Tickets Management", "kQI Tickets Management", new Image("svg/kqi_svg.svg", EXPLORER),
				() -> UcmdbUIUtils.navigate(KqiTicketManagementViewContainer.class),
				UcmdbActionConst.KQI_TICKET_MANAGEMENT_SHOW_REPORT));

		comps.add(createTab("Cr Logs and Tickets Management", "Cr Logs and Tickets Management",
				new Image("svg/neticket_svg.svg", EXPLORER),
				() -> UcmdbUIUtils.navigate(NeTicketHistoryView.class)));

		// service provisioning

		// KQI ticket

		// CR ogs & tickets
		return comps.toArray(new Component[comps.size()]);
	}

	private Component[] createMenuItems() {
		List<Component> comps = new ArrayList<>();

		Component PhysicalInfrastructureReportElement = buildPhysicalInfrastructureReportElement();
		Component radioAccessNetworkReportElement = buildRanReportElement();
		Component coreNetworkReportElement = buildCoreNetworkReportElement();
		Component transportNetworkReportElement = buildTransportNetworkReportElement();
		Component fixedNetwork = buildFixedNetworkMenu();
		Component outsidePlant = buildOspMenu();
		Component demands = buildDemandsMenu();
		Component history = buildHistoryMenu();
		Component networkReports = buildAutoImporterReportMenu();

		comps.add(PhysicalInfrastructureReportElement);
		comps.add(radioAccessNetworkReportElement);
		comps.add(coreNetworkReportElement);
		comps.add(transportNetworkReportElement);
		comps.add(fixedNetwork);
		comps.add(outsidePlant);
		comps.add(demands);
		comps.add(history);
		comps.add(networkReports);

		comps.stream().forEach(el -> {
			el.getElement().getStyle().set("margin-bottom", "0px");
			el.getElement().getStyle().set("margin-top", "0px");
			el.getElement().getStyle().set("width", "100%");
		});
		return comps.toArray(new Component[comps.size()]);
	}

	private Component buildPhysicalInfrastructureReportElement() {
		Button siteReports = createButtonWithIcon(SITE_REPORT, "fa-map-marker", DefaultViewManager::showSiteReport,
				UcmdbActionConst.SITE_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(InvSiteViewContainer.class, PHYSICALINFRASTRUCTURE, LOCATION,
				SITE_REPORT);

		Button siteOverlappingReports = createButtonWithIcon(SITE_OVERLAPPING_EPORT, "fa-map-marker",
				DefaultViewManager::showSiteOverlappingReport, UcmdbActionConst.SITE_OVERLAPPING_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(InvSiteOverlappingViewContainer.class, PHYSICALINFRASTRUCTURE,
				LOCATION, SITE_OVERLAPPING_EPORT);

		Button siteMilestonesReports = createButtonWithIcon(SITE_MILESTONES, "fa-flag",
				DefaultViewManager::showSiteMilestonesReport, UcmdbActionConst.SITE_MILESTONES_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(SiteMilestoneView.class, PHYSICALINFRASTRUCTURE, LOCATION,
				SITE_MILESTONES);

		Button siteComponentReports = createButtonWithIcon(SITE_COMPONENT, "fa-puzzle-piece",
				DefaultViewManager::showSiteComponentReport, UcmdbActionConst.SITE_COMPONENT_REPORT);

		BreadcrumbRegistry.getInstance().register(SiteComponentPage.class, PHYSICALINFRASTRUCTURE, LOCATION,
				SITE_COMPONENT);

		Button zoneReports = createButtonWithIcon(ZONE, "fa-th-large", DefaultViewManager::showZoneReport,
				UcmdbActionConst.ZONE_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(InvZoneViewContainer.class, PHYSICALINFRASTRUCTURE, LOCATION, ZONE);

		Button siteHistory = createButtonWithIcon(SITE_HISTORY, "fa-map-marker", DefaultViewManager::showSiteHistory,
				UcmdbActionConst.SITE_HISTORY_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(InvSiteOverlappingViewContainer.class, PHYSICALINFRASTRUCTURE,
				LOCATION, SITE_HISTORY);

		Component siteReportElement = createAccordionPanel(LOCATION, "fa-map-marker-alt", false, siteReports,
				siteOverlappingReports, siteComponentReports, zoneReports, siteMilestonesReports, siteHistory);
		Component physicalInfrastructureReportlement = createAccordionPanel(PHYSICALINFRASTRUCTURE, "fa-building", true,
				siteReportElement, buildPhysicalConfigMenu());
		return physicalInfrastructureReportlement;

	}

	private Component buildRanReportElement() {
		// ran
		Button ranbsReport = createButtonWithIcon(RAN_BS, "fa-broadcast-tower", DefaultViewManager::showRanBsNodeReport,
				UcmdbActionConst.RAN_BS_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(RanBsVNodeViewContainer.class, RAN, MTR, RAN_BS);

		Button sranControllerReport = createButtonWithIcon(SRAN_CONTROLLER, "fa-tasks",
				DefaultViewManager::showSranControllerReport, UcmdbActionConst.RAN_CONTROLLER_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvRanControllerViewContainer.class, RAN, MTR, SRAN_CONTROLLER);

		// 2G
		Button btsReport = createButtonWithIcon(BTS_REPORT, "fa-broadcast-tower", DefaultViewManager::showBtsReport,
				UcmdbActionConst.BTS_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvBtsViewContainer.class, RAN, TWOG, BTS_REPORT);

		Button bscReport = createButtonWithIcon(BSC_REPORT, "fa-server", DefaultViewManager::showBscReport,
				UcmdbActionConst.BSC_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvBscViewContainer.class, RAN, TWOG, BSC_REPORT);

		Button twoGRacReport = createButtonWithIcon(TWO_G_RAC, "fa-random",
				DefaultViewManager::showTwoGRoutingAreaReport, UcmdbActionConst.TWOG_RAC_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvTwoGRacViewContainer.class, RAN, TWOG, TWO_G_RAC);

		Button twoGLacReport = createButtonWithIcon(TWO_G_LAC, "fa-map", DefaultViewManager::showTwoGLocationAreaReport,
				UcmdbActionConst.TWOG_LAC_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvTwoGLacViewContainer.class, RAN, TWOG, TWO_G_LAC);

		// 3G
		Button nodeBReport = createButtonWithIcon(NODEB_REPORT, "fa-broadcast-tower",
				DefaultViewManager::showNodeBReport, UcmdbActionConst.NODEB_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvNodeBViewContainer.class, RAN, THREEG, NODEB_REPORT);

		Button rncReport = createButtonWithIcon(RNC_REPORT, "fa-server", DefaultViewManager::showRncReport,
				UcmdbActionConst.RNC_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvRncViewContainer.class, RAN, THREEG, RNC_REPORT);

		Button threeGLacReport = createButtonWithIcon(THREE_G_LAC, "fa-map",
				DefaultViewManager::showThreeGLocationAreaReport, UcmdbActionConst.THREEG_LAC_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvThreeGLacViewContainer.class, RAN, THREEG, THREE_G_LAC);

		Button threeGRacReport = createButtonWithIcon(THREE_G_RAC, "fa-random",
				DefaultViewManager::showThreeGRoutingAreaReport, UcmdbActionConst.THREEG_RAC_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvThreeGRacViewContainer.class, RAN, THREEG, THREE_G_RAC);

		// 4G
		Button enodebReport = createButtonWithIcon(ENODEB_REPORT, "fa-broadcast-tower",
				DefaultViewManager::showENodeBReport, UcmdbActionConst.ENODEB_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvENodeBViewContainer.class, RAN, FOURG, ENODEB_REPORT);

		Button tacReport = createButtonWithIcon(TRACKING_AREA, "fa-map", DefaultViewManager::showTrackingAreaReport,
				UcmdbActionConst.TRACKING_AREA_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvTacViewContainer.class, RAN, FOURG, TRACKING_AREA);

		// 5G
		Button gnodeBReports = createButtonWithIcon(GNODEB, "fa-broadcast-tower", DefaultViewManager::showGnodeBsReport,
				UcmdbActionConst.GNODEB_SHOW_REPORT);
		BreadcrumbRegistry.getInstance().register(InvGNodeBViewContainer.class, RAN, FIVEG, GNODEB);
		gnodeBReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		// Accordion panels
		Component mtrReportElement = createAccordionPanel(MTR, "fa-sitemap", false, ranbsReport, sranControllerReport);
		Component twogReportElement = createAccordionPanel(TWOG, "fa-signal", false, btsReport, bscReport,
				twoGLacReport, twoGRacReport);
		Component threegReportElement = createAccordionPanel(THREEG, "fa-signal", false, nodeBReport, rncReport,
				threeGLacReport, threeGRacReport);
		Component fourgReportElement = createAccordionPanel(FOURG, "fa-signal", false, enodebReport, tacReport);
		Component fivegReportElement = createAccordionPanel(FIVEG, "fa-signal", false, gnodeBReports);

		Component ranReportElement = createAccordionPanel(RAN, "fa-broadcast-tower", true, mtrReportElement,
				twogReportElement, threegReportElement, fourgReportElement, fivegReportElement);
		return ranReportElement;
	}

	private Component buildCoreNetworkReportElement() {

		Button mscReport = createButtonWithIcon(MSC, "fa-server", DefaultViewManager::showMscReport,
				UcmdbActionConst.MSC_SHOW_REPORT);
		mscReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMscViewContainer.class, CORE_NETWORK, CIRCUIT_SWITCHING, MSC);

		Button mssReport = createButtonWithIcon(MSS_REPORT, "fa-server", DefaultViewManager::showMssReport,
				UcmdbActionConst.MSS_SHOW_REPORT);
		mssReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMssViewContainer.class, CORE_NETWORK, CIRCUIT_SWITCHING,
				MSS_REPORT);

		Button mgwReport = createButtonWithIcon(MGW, "fa-server", DefaultViewManager::showMgwReport,
				UcmdbActionConst.MGW_SHOW_REPORT);
		mgwReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMgwViewContainer.class, CORE_NETWORK, CIRCUIT_SWITCHING, MGW);

		Button sgsnReport = createButtonWithIcon(SGSN, "fa-server", DefaultViewManager::showSgsnReport,
				UcmdbActionConst.SGSN_SHOW_REPORT);
		sgsnReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvSgsnViewContainer.class, CORE_NETWORK, PACKET_CORE,
				TWO_G_THREE_G_PACKET_CORE, SGSN);

		Button ggsnReport = createButtonWithIcon(GGSN, "fa-server", DefaultViewManager::showGgsnReport,
				UcmdbActionConst.GGSN_SHOW_REPORT);
		ggsnReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvGgsnViewContainer.class, CORE_NETWORK, PACKET_CORE,
				TWO_G_THREE_G_PACKET_CORE, GGSN);

		Button sgwReport = createButtonWithIcon(SGW, "fa-server", DefaultViewManager::showSgwReport,
				UcmdbActionConst.SGW_SHOW_REPORT);
		sgwReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvSgwViewContainer.class, CORE_NETWORK, PACKET_CORE,
				FOUR_G_FIVE_G_PACKET_CORE, SGW);

		Button pgwReport = createButtonWithIcon(PGW, "fa-server", DefaultViewManager::showPgwReport,
				UcmdbActionConst.PGW_SHOW_REPORT);
		pgwReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvPgwViewContainer.class, CORE_NETWORK, PACKET_CORE,
				FOUR_G_FIVE_G_PACKET_CORE, PGW);

		Button mmeReport = createButtonWithIcon(MME, "fa-server", DefaultViewManager::showMmeReport,
				UcmdbActionConst.MME_SHOW_REPORT);
		mmeReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMmeViewContainer.class, CORE_NETWORK, PACKET_CORE,
				FOUR_G_FIVE_G_PACKET_CORE, MME);

		Button hssReport = createButtonWithIcon(HSS, "fa-database", DefaultViewManager::showHssReport,
				UcmdbActionConst.HSS_SHOW_REPORT);
		hssReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvHssViewContainer.class, CORE_NETWORK, SUBSCRIBER_DATA, HSS);

		Button hlrReport = createButtonWithIcon(HLR, "fa-database", DefaultViewManager::showHlrReport,
				UcmdbActionConst.HLR_SHOW_REPORT);
		hlrReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvHlrViewContainer.class, CORE_NETWORK, SUBSCRIBER_DATA, HLR);

		// others
		Button coreElementReport = createButtonWithIcon(CORE_ELEMENT_REPORT, "fa-cube",
				DefaultViewManager::showCoreElementReport, UcmdbActionConst.CORE_ELEMENT_SHOW_REPORT);
		coreElementReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvCoreElementViewContainer.class, CORE_NETWORK, OTHER_CORE_ELEMENTS,
				CORE_ELEMENT_REPORT);

		Button mfsReport = createButtonWithIcon(MFS, "fa-server", DefaultViewManager::showMfsReport,
				UcmdbActionConst.MFS_SHOW_REPORT);
		mfsReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMfsViewContainer.class, CORE_NETWORK, OTHER_CORE_ELEMENTS, MFS);

		Button trauReport = createButtonWithIcon(TRAU_REPORT, "fa-server", DefaultViewManager::showTrauReport,
				UcmdbActionConst.TRAU_SHOW_REPORT);
		trauReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvTrauViewContainer.class, CORE_NETWORK, OTHER_CORE_ELEMENTS,
				TRAU_REPORT);

		Button trauBoardReport = createButtonWithIcon(TRAU_BOARD, "fa-microchip",
				DefaultViewManager::showTrauBoardReport, UcmdbActionConst.TRAU_BOARD_SHOW_REPORT);
		trauBoardReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvTrauBoardViewContainer.class, CORE_NETWORK, OTHER_CORE_ELEMENTS,
				TRAU_BOARD);

		Button ipclkReport = createButtonWithIcon(IP_CLOCKS, "fa-clock", DefaultViewManager::showIpclkReport,
				UcmdbActionConst.IPCLK_SHOW_REPORT);
		ipclkReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvIpclkViewContainer.class, CORE_NETWORK, OTHER_CORE_ELEMENTS,
				IP_CLOCKS);

		// Accordion panels
		Component circuitSwitching = createAccordionPanel(CIRCUIT_SWITCHING, "fa-exchange-alt", false, mscReport,
				mssReport, mgwReport);

		Component twoGThreeGPacketCore = createAccordionPanel(TWO_G_THREE_G_PACKET_CORE, "fa-network-wired", false,
				sgsnReport, ggsnReport);

		Component fourGFiveGPacketCore = createAccordionPanel(FOUR_G_FIVE_G_PACKET_CORE, "fa-network-wired", false,
				sgwReport, pgwReport, mmeReport);

		Component packetCore = createAccordionPanel(PACKET_CORE, "fa-network-wired", false, twoGThreeGPacketCore,
				fourGFiveGPacketCore);

		Component subData = createAccordionPanel(SUBSCRIBER_DATA, "fa-id-card", false, hssReport, hlrReport);

		Component otherCoreElement = createAccordionPanel(OTHER_CORE_ELEMENTS, "fa-cogs", false, coreElementReport,
				mfsReport, trauReport, trauBoardReport, ipclkReport);

		Component coreNetwork = createAccordionPanel(CORE_NETWORK, "fa-project-diagram", true, circuitSwitching,
				packetCore, subData, otherCoreElement);

		return coreNetwork;
	}

	private Component buildTransportNetworkReportElement() {
		Component microwave = buildMicrowaveSection();
		Component ipMpls = buildIpMplsSection();
		Component opticalTransport = buildOpticalTransportSection();
		Component tdmTransport = buildTdmTransportSection();
		Component packetTransport = buildPacketTransportSection();
		Component transmissionEquipment = buildTransmissionEquipmentSection();
		Component transportLinkandCircuit = buildtransportLinkandCircuitSection();

		return createAccordionPanel(TRANSPORTNETWORK, "fa-route", true, microwave, ipMpls, opticalTransport,
				tdmTransport, packetTransport, transmissionEquipment, transportLinkandCircuit);
	}

	private Component buildMicrowaveSection() {
		BreadcrumbRegistry.getInstance().register(InvIduViewContainer.class, TRANSPORTNETWORK, MICROWAVE, IDU);

		Button mwIdusReport = createButtonWithIcon(getTranslation("ucmdb.page.tab.mw-idu"), "fa-microchip",
				() -> navigateToIduWithCategory(IduTypeCategory.MW_IDU), UcmdbActionConst.IDU_SHOW_REPORT);
		mwIdusReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button vsatIdusReport = createButtonWithIcon(getTranslation("ucmdb.page.tab.vsat-idu"), "fa-microchip",
				() -> navigateToIduWithCategory(IduTypeCategory.VSAT_IDU), UcmdbActionConst.IDU_SHOW_REPORT);
		vsatIdusReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button repeaterReport = createButtonWithIcon(getTranslation("ucmdb.page.tab.repeater"), "fa-microchip",
				() -> navigateToIduWithCategory(IduTypeCategory.REPEATER), UcmdbActionConst.IDU_SHOW_REPORT);
		repeaterReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		return createAccordionPanel("IDUs", "fa-wifi", false, mwIdusReport, vsatIdusReport, repeaterReport);
	}

	private Component buildEquipmentSection() {

		Button routerReports = createButtonWithIcon(ROUTER + "s", "fa-server", () -> navigateToRouterWithCategory(RouterTypeCategory.ROUTER),
				UcmdbActionConst.ROUTER_SHOW_REPORT);
		routerReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvRouterViewContainer.class, TRANSPORTNETWORK, IP_MPLS, EQUIPMENT,
				ROUTER);

		Button firewallReports = createButtonWithIcon(getTranslation("ucmdb.page.tab.firewall"), "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.FIREWALL), UcmdbActionConst.ROUTER_SHOW_REPORT);
		firewallReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button nasReports = createButtonWithIcon(getTranslation("ucmdb.page.tab.nas"), "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.NAS), UcmdbActionConst.ROUTER_SHOW_REPORT);
		nasReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		Button imsReports = createButtonWithIcon(getTranslation("ucmdb.page.tab.ims"), "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.IMS), UcmdbActionConst.ROUTER_SHOW_REPORT);
		nasReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button loadBalancerReports = createButtonWithIcon(getTranslation("ucmdb.page.tab.load-balancer"), "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.LOAD_BALANCER),
				UcmdbActionConst.ROUTER_SHOW_REPORT);
		loadBalancerReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button brasBngReports = createButtonWithIcon(getTranslation("ucmdb.page.tab.bras-bng"), "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.BRAS_BNG), UcmdbActionConst.ROUTER_SHOW_REPORT);
		brasBngReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button psSwitchReports = createButtonWithIcon(getTranslation("ucmdb.page.tab.ps-switch"), "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.PS_SWITCH), UcmdbActionConst.ROUTER_SHOW_REPORT);
		psSwitchReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		Button ethernetSwitchReports = createButtonWithIcon(ETHERNET_SWITCHES, "fa-server",
				DefaultViewManager::showEthernetSwitchReport, UcmdbActionConst.ETHERNET_SWITCH_SHOW_REPORT);
		ethernetSwitchReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(InvEthernetSwitchViewContainer.class, TRANSPORTNETWORK, IP_MPLS,
				EQUIPMENT, ETHERNET_SWITCHES);
		Button bladServerReports = createButtonWithIcon(BLAD_SERVERS, "fa-server",
				() -> navigateToRouterWithCategory(RouterTypeCategory.BLADE_SERVER), UcmdbActionConst.ROUTER_SHOW_REPORT);
		bladServerReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		
		return createAccordionPanel(EQUIPMENT, "fa-server", false, routerReports, firewallReports, nasReports,
				imsReports, loadBalancerReports, brasBngReports, psSwitchReports, ethernetSwitchReports,bladServerReports);
	}

	private Component buildInterfacesSection() {
		Button subInterface = createButtonWithIcon(SUB_INTERFACE, "fa-code-branch",
				() -> UcmdbUIUtils.navigate(SubInterfaceView.class), UcmdbActionConst.SUB_INTERFACE_SHOW_REPORT);
		subInterface.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(SubInterfaceView.class, TRANSPORTNETWORK, IP_MPLS, INTERFACES,
				SUB_INTERFACE);

		Button serviceInstanceInterfaceReport = createButtonWithIcon(SERVICE_INSTANCE_INTERFACE, "fa-project-diagram",
				() -> UcmdbUIUtils.navigate(ServiceInstanceInterfaceView.class),
				UcmdbActionConst.SERVICE_INSTANCE_INTERFACE_SHOW_REPORT);
		serviceInstanceInterfaceReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(ServiceInstanceInterfaceView.class, TRANSPORTNETWORK, IP_MPLS,
				INTERFACES, SUB_INTERFACE);

		Button logicalInterfaceMenu = createButtonWithIcon("Logical Interfaces", "fa-random",
				() -> UcmdbUIUtils.navigate(LoopbackViewContainer.class),
				UcmdbActionConst.LOGICAL_INTERFACE_SHOW_REPORT);
		logicalInterfaceMenu.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(LoopbackViewContainer.class, TRANSPORTNETWORK, IP_MPLS, INTERFACES,
				"Logical Interfaces");

		Button neighborReport = createButtonWithIcon("Neighbor", "fa-random",
				() -> UcmdbUIUtils.navigate(NeighbordRecordView.class),
				UcmdbActionConst.LOGICAL_INTERFACE_SHOW_REPORT);
		logicalInterfaceMenu.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(LoopbackViewContainer.class, TRANSPORTNETWORK, IP_MPLS, INTERFACES,
				"Neighbor Report");

		return createAccordionPanel(INTERFACES, "fa-network-wired", false, subInterface, serviceInstanceInterfaceReport,
				logicalInterfaceMenu, neighborReport);
	}

	private Component buildRoutingSection() {
		Button ospfReport = createButtonWithIcon(OSPF, "fa-sitemap", () -> UcmdbUIUtils.navigate(InvOSPFView.class));
		ospfReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvOSPFView.class, TRANSPORTNETWORK, IP_MPLS, ROUTING, OSPF);

		Button isisReport = createButtonWithIcon(ISIS, "fa-sitemap", () -> UcmdbUIUtils.navigate(ISISView.class));
		isisReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(ISISView.class, TRANSPORTNETWORK, IP_MPLS, ROUTING, ISIS);

		Button bgpRouteReflectors = createButtonWithIcon("BGP Route Reflectors", "fa-sitemap",
				() -> UcmdbUIUtils.navigate(BgpRouteReflectorsRecordView.class),
				UcmdbActionConst.BGP_ROUTER_REFLECTOR_SHOW_REPORT);
		bgpRouteReflectors.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(BgpRouteReflectorsRecordView.class, TRANSPORTNETWORK, IP_MPLS,
				ROUTING, "BGP Route Reflectors");

		Button redundancy = createButtonWithIcon("Redundancy", "fa-redo",
				() -> UcmdbUIUtils.navigate(RedundancyView.class), UcmdbActionConst.REDUNDANCY_SHOW_REPORT);
		redundancy.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(RedundancyView.class, TRANSPORTNETWORK, IP_MPLS, ROUTING,
				"Redundancy");

		return createAccordionPanel(ROUTING, "fa-route", false, ospfReport, isisReport, bgpRouteReflectors, redundancy);
	}

	private Component buildVirtualNetworksSection() {
		Button vpn = createButtonWithIcon(VPN, "fa-lock", DefaultViewManager::showVPNReport,
				UcmdbActionConst.VPN_SHOW_REPORT);
		vpn.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvVpnViewContainer.class, TRANSPORTNETWORK, IP_MPLS,
				VIRTUAL_NETWORKS, VPN);

		Button vlan = createButtonWithIcon(VLAN, "fa-stream", () -> UcmdbUIUtils.navigate(VlanView.class),
				UcmdbActionConst.SHOW_VLAN_REPORT);
		vlan.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(VlanView.class, TRANSPORTNETWORK, IP_MPLS, VIRTUAL_NETWORKS, VLAN);

		Button reservedVlan = createButtonWithIcon("Reserved Vlan", "fa-ban",
				() -> UcmdbUIUtils.navigate(ReservedVlanView.class));
		reservedVlan.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(ReservedVlanView.class, TRANSPORTNETWORK, IP_MPLS, VIRTUAL_NETWORKS,
				"Reserved Vlan");

		Button vrfReport = createButtonWithIcon(VRF, "fa-layer-group",
				() -> UcmdbUIUtils.navigate(InvVrfView.class));
		vrfReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvVrfView.class, TRANSPORTNETWORK, IP_MPLS, VIRTUAL_NETWORKS, VRF);

		return createAccordionPanel(VIRTUAL_NETWORKS, "fa-layer-group", false, vpn, vlan, reservedVlan, vrfReport);
	}

	private Component buildIpManagementSection() {
		Button ipData = createButtonWithIcon(IP_DATA, "fa-database", () -> UcmdbUIUtils.navigate(IPDataView.class),
				UcmdbActionConst.IP_DATA_SHOW_REPORT);
		ipData.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(IPDataView.class, TRANSPORTNETWORK, IP_MPLS, IPMANAGMENET, IP_DATA);

		Button ipDataV6 = createButtonWithIcon(IP_DATA_V6, "fa-database",
				() -> UcmdbUIUtils.navigate(IPDataV6View.class));
		ipDataV6.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(IPDataV6View.class, TRANSPORTNETWORK, IP_MPLS, IPMANAGMENET,
				IP_DATA_V6);

		Button ipVRFRecords = createButtonWithIcon(IP_VRF_RECORDS, "fa-database",
				() -> UcmdbUIUtils.navigate(IPVRFRecordsView.class), UcmdbActionConst.IP_VRF_RECORDS_SHOW_REPORT);
		ipVRFRecords.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(IPVRFRecordsView.class, TRANSPORTNETWORK, IP_MPLS, IPMANAGMENET,
				IP_VRF_RECORDS);

		Button ipRangeReport = createButtonWithIcon(IP_RANGE, "fa-sort-numeric-up",
				() -> UcmdbUIUtils.navigate(IPRangeView.class), UcmdbActionConst.IP_RANGE_SHOW_REPORT);
		ipRangeReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(IPRangeView.class, TRANSPORTNETWORK, IP_MPLS, IPMANAGMENET, IP_RANGE);
		Button deviceManagement = createButtonWithIcon("Device Management Interfaces", "fa-cogs",
				() -> UcmdbUIUtils.navigate(DeviceIpManagementViewContainer.class),
				UcmdbActionConst.DEVICE_MANAGEMENT_SHOW_REPORT);
		deviceManagement.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(DeviceIpManagementViewContainer.class, TRANSPORTNETWORK, IP_MPLS,
				IPMANAGMENET, "Device Management Interfaces");

		return createAccordionPanel(IPMANAGMENET, "fa-network-wired", false, ipData, ipDataV6, ipVRFRecords,
				ipRangeReport, deviceManagement);
	}

	private Component buildIpMplsSection() {
		Component equipment = buildEquipmentSection();
		Component interfaces = buildInterfacesSection();
		Component routing = buildRoutingSection();
		Component virtualNetworks = buildVirtualNetworksSection();
		Component ipManagement = buildIpManagementSection();

		return createAccordionPanel(IP_MPLS, "fa-network-wired", false, equipment, interfaces, routing, virtualNetworks,
				ipManagement);
	}

	private Component buildOpticalTransportSection() {
		Button wdmReports = createButtonWithIcon(WDM_EQUIPMENT, "fa-server", DefaultViewManager::showWdmReport,
				UcmdbActionConst.WDM_SHOW_REPORT);
		wdmReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvWdmViewContainer.class, TRANSPORTNETWORK, OPTICAL_TRANSPORT, WDM,
				WDM_EQUIPMENT);

		Button lambdaReport = createButtonWithIcon(LAMBDA_ROUTE, "fa-bolt", DefaultViewManager::showLambdaReport,
				UcmdbActionConst.LAMBDA_SHOW_REPORT);
		lambdaReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvLambdaViewContainer.class, TRANSPORTNETWORK, OPTICAL_TRANSPORT,
				WDM, LAMBDA_ROUTE);

		Button lambdaServiceReport = createButtonWithIcon(LAMBDA_SERVICE, "fa-random",
				DefaultViewManager::showLambdaSReport, UcmdbActionConst.LAMBDA_SERVICE_SHOW_REPORT);
		lambdaServiceReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(LambdaServiceViewContainer.class, TRANSPORTNETWORK, OPTICAL_TRANSPORT,
				WDM, LAMBDA_SERVICE);

		Button signalflow = createButtonWithIcon("Signal Flow", "fa-exchange-alt",
				() -> UcmdbUIUtils.navigate(SignalFlowView.class), UcmdbActionConst.SIGNAL_FLOW_SHOW_REPORT);
		signalflow.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(SignalFlowView.class, TRANSPORTNETWORK, OPTICAL_TRANSPORT, WDM,
				"Signal Flow");

		Component wdm = createAccordionPanel(WDM, "fa-sun", false, wdmReports, lambdaReport, lambdaServiceReport,
				signalflow);
		return createAccordionPanel("Optical Transport", "fa-lightbulb", false, wdm);
	}

	private Component buildTdmTransportSection() {
		Button admReports = createButtonWithIcon(ADM, "fa-building", DefaultViewManager::showAdmReport,
				UcmdbActionConst.ADM_SHOW_REPORT);
		admReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvAdmViewContainer.class, TRANSPORTNETWORK, TDM, SDH, ADM);

		Button dxxReports = createButtonWithIcon(DXX, "fa-random", DefaultViewManager::showDxxReport,
				UcmdbActionConst.DXX_SHOW_REPORT);
		dxxReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvDxxViewContainer.class, TRANSPORTNETWORK, TDM,
				DIGITAL_CROSS_CONNECT, DXX);

		Button dxxConfigurationReports = createButtonWithIcon(DXX_CONFIGURATION, "fa-cogs",
				DefaultViewManager::showDxxConfigurationReport);
		dxxConfigurationReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(DxxConfigurationView.class, TRANSPORTNETWORK, TDM,
				DIGITAL_CROSS_CONNECT, DXX_CONFIGURATION);

		Component sdh = createAccordionPanel(SDH, "fa-project-diagram", false, admReports);
		Component digitalCrossConnect = createAccordionPanel(DIGITAL_CROSS_CONNECT, "fa-exchange-alt", false,
				dxxReports, dxxConfigurationReports);

		return createAccordionPanel(TDM, "fa-random", false, sdh, digitalCrossConnect);
	}

	private Component buildPacketTransportSection() {
		Button atmSwitchReports = createButtonWithIcon(ATM_SWITCH, "fa-server", DefaultViewManager::showAtmSwitchReport,
				UcmdbActionConst.ATM_SWITCH_SHOW_REPORT);
		atmSwitchReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvAtmSwitchViewContainer.class, TRANSPORTNETWORK, PACKET_TRANSPORT,
				ATM_SWITCH);

		return createAccordionPanel(PACKET_TRANSPORT, "fa-hdd", false, atmSwitchReports);
	}

	private Component buildTransmissionEquipmentSection() {
		Button ddfConnectivityReports = createButtonWithIcon(DDF_CONNECTIVITY, "fa-link",
				DefaultViewManager::showDdfConnectivityReport, UcmdbActionConst.DDF_CONNECTIVITY_SHOW_REPORT);
		ddfConnectivityReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(DdfConnectivityView.class, TRANSPORTNETWORK, TRANSMISSION_EQUIPMENT,
				DDF, DDF_CONNECTIVITY);

		Button ddfConfigurationReports = createButtonWithIcon(DDF_CONFIGURATION, "fa-cogs",
				DefaultViewManager::showDdfConfigurationReport, UcmdbActionConst.DDF_CONFIGURATION_SHOW_REPORT);
		ddfConfigurationReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(DdfConfigurationView.class, TRANSPORTNETWORK, TRANSMISSION_EQUIPMENT,
				DDF, DDF_CONFIGURATION);

		Button smartExtensionReports = createButtonWithIcon(SMART_EXTENSION, "fa-expand-arrows-alt",
				DefaultViewManager::showSmartExtensionReport, UcmdbActionConst.SMART_EXTENSION_SHOW_REPORT);
		smartExtensionReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvSmartExtensionViewContainer.class, TRANSPORTNETWORK,
				TRANSMISSION_EQUIPMENT, SMART_EXTENSION);

		Button repeater = createButtonWithIcon(REPEATER_MENU, "fa-broadcast-tower",
				DefaultViewManager::showRepeaterReport, UcmdbActionConst.REPEATER_SHOW_REPORT);
		repeater.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvRepeaterViewContainer.class, TRANSPORTNETWORK,
				TRANSMISSION_EQUIPMENT, REPEATER_MENU);

		Button vsatReports = createButtonWithIcon(VSAT, "fa-satellite-dish", DefaultViewManager::showVsatReport,
				UcmdbActionConst.SHOW_VSAT_REPORT);
		vsatReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(VsatView.class, TRANSPORTNETWORK, TRANSMISSION_EQUIPMENT, VSAT);

		Component ddf = createAccordionPanel(DDF, "fa-th", false, ddfConnectivityReports, ddfConfigurationReports);

		return createAccordionPanel(TRANSMISSION_EQUIPMENT, "fa-cogs", false, ddf, smartExtensionReports, vsatReports,
				repeater);
	}

	private Component buildtransportLinkandCircuitSection() {
		Button circuitTraffic = createButtonWithIcon(CIRCUIT_TRAFFIC_MENU, "fa-random",
				DefaultViewManager::showCircuitTrafficReport, UcmdbActionConst.CIRCUIT_TRAFFIC_SHOW_REPORT);
		circuitTraffic.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CircuitTrafficViewContainer.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				CIRCUIT_TRAFFIC_MENU);

		Button trReport = createButtonWithIcon(TR, "fa-link", DefaultViewManager::showTRReport,
				UcmdbActionConst.TRANSMISSION_LINK_SHOW_REPORT);
		trReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvTrLinkContainer.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS, TR);

		Button internallinksReport = createButtonWithIcon(Internal_Links, "fa-link",
				DefaultViewManager::showInternalLinksReport, UcmdbActionConst.INTERNAL_LINK_SHOW_REPORT);
		internallinksReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvInternalLinkViewContainer.class, TRANSPORTNETWORK,
				TRLINKS_CIRCUITS, Internal_Links);

		Button e1status = createButtonWithIcon(E1STATUS, "fa-tachometer-alt",
				DefaultViewManager::showTrLinkE1StatusReport, UcmdbActionConst.E1_STATUS_SHOW_REPORT);
		e1status.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(TrLinkE1StatusView.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				E1STATUS);

		Button vcstatus = createButtonWithIcon(VCSTATUS, "fa-tachometer-alt",
				DefaultViewManager::showTrLinkVCStatusReport, UcmdbActionConst.VC_STATUS_SHOW_REPORT);
		vcstatus.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(TrLinkVCStatusView.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				VCSTATUS);

		Button ccInformationReports = createButtonWithIcon(CC_INFORMATION, "fa-random",
				DefaultViewManager::showCCInformationReport, UcmdbActionConst.CC_INFORMATION_SHOW_REPORT);
		ccInformationReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvCCInformationViewContainer.class, TRANSPORTNETWORK,
				TRLINKS_CIRCUITS, CC_INFORMATION);

		Button configuredRingReports = createButtonWithIcon(CONFIGURED_RING, "fa-circle-notch",
				DefaultViewManager::showConfiguredRingReport, UcmdbActionConst.CONFIGURED_RING_SHOW_REPORT);
		configuredRingReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvConfiguredRingViewContainer.class, TRANSPORTNETWORK,
				TRLINKS_CIRCUITS, CONFIGURED_RING);

		Button autoDeducedRingReports = createButtonWithIcon(AUTO_DEDUCED_RING, "fa-circle-notch",
				DefaultViewManager::showAutoDeducedRingReport);
		autoDeducedRingReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(AutoDeducedRingView.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				AUTO_DEDUCED_RING);

		Button autoDeducedConfiguredRingReports = createButtonWithIcon(AUTO_DEDUCED_CONFIGURED_RING, "fa-circle-notch",
				DefaultViewManager::showAutoDeducedConfiguredRingReport,
				UcmdbActionConst.AUTO_DEDUCED_CONFIGURED_RING_SHOW_REPORT);
		autoDeducedConfiguredRingReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(AutoDeducedConfiguredRingView.class, TRANSPORTNETWORK,
				TRLINKS_CIRCUITS, AUTO_DEDUCED_CONFIGURED_RING);

		Button nodesroutesReport = createButtonWithIcon(NODES_ROUTES_REPORT, "fa-sliders-h",
				DefaultViewManager::showNodesRoutesReport, UcmdbActionConst.NODES_ROUTES_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(NodeRoutesReportContainer.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				NODES_ROUTES_REPORT);

		Button tributariesConfigurationReports = createButtonWithIcon(TRIBUTARIES_CONFIGURATION, "fa-sliders-h",
				DefaultViewManager::showTributariesConfigurationReport,
				UcmdbActionConst.TRIBUTARIES_CONFIGURATION_SHOW_REPORT);
		tributariesConfigurationReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(TributariesConfigurationView.class, TRANSPORTNETWORK,
				TRLINKS_CIRCUITS, TRIBUTARIES_CONFIGURATION);

		Button nodeTrafficReport = createButtonWithIcon(NODE_TRAFFIC_REPORT, "fa-sliders-h",
				DefaultViewManager::showNodeTrafficReport, UcmdbActionConst.NODE_TRAFFIC_REPORT);

		BreadcrumbRegistry.getInstance().register(NodeTrafficContainer.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				NODE_TRAFFIC_REPORT);

		Button trafficReport = createButtonWithIcon(TRAFFIC_REPORT, "fa-sliders-h",
				DefaultViewManager::showTrafficReport, UcmdbActionConst.TRAFFIC_REPORT);

		BreadcrumbRegistry.getInstance().register(TrafficReportContainer.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				TRAFFIC_REPORT);

		Button trLinksroutesReport = createButtonWithIcon(TRLINK_ROUTES_REPORT, "fa-sliders-h",
				DefaultViewManager::showTrLinkRoutesReport, UcmdbActionConst.TRLINK_ROUTES_SHOW_REPORT);

		BreadcrumbRegistry.getInstance().register(TrLinkRoutesReportContainer.class, TRANSPORTNETWORK, TRLINKS_CIRCUITS,
				TRLINK_ROUTES_REPORT);

		return createAccordionPanel(TRLINKS_CIRCUITS, "fa-random", false, circuitTraffic, trReport, internallinksReport,
				e1status, vcstatus, ccInformationReports, configuredRingReports, autoDeducedRingReports,
				autoDeducedConfiguredRingReports, tributariesConfigurationReports, nodesroutesReport, nodeTrafficReport,
				trafficReport, trLinksroutesReport);
	}

	private Component buildFixedNetworkMenu() {
		// access eq
		Button mtaReports = createButtonWithIcon("Multitechnology Access (OLT, MSAN)", "fa-network-wired",
				DefaultViewManager::showMtaReport, UcmdbActionConst.MTA_SHOW_REPORT);
		mtaReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMtaViewContainer.class, FIXED_NETWORK, ACCESS_EQUIPMENT,
				"Multitechnology Access (OLT, MSAN)");

		Button mduReports = createButtonWithIcon(MDU, "fa-building", DefaultViewManager::showMduReport,
				UcmdbActionConst.MDU_SHOW_REPORT);
		mduReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMduViewContainer.class, FIXED_NETWORK, ACCESS_EQUIPMENT, MDU);

		Button oLTSubscriberReports = createButtonWithIcon(OLT_SUBSCRIBER, "fa-users",
				DefaultViewManager::showOLTSubscriberReport, UcmdbActionConst.OLT_SUBSCRIBER_SHOW_REPORT);
		oLTSubscriberReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(OLTSubscriberView.class, FIXED_NETWORK, ACCESS_EQUIPMENT,
				OLT_SUBSCRIBER);

		// customer eq
		Button ontReports = createButtonWithIcon(ONT, "fa-tv", DefaultViewManager::showOntReport,
				UcmdbActionConst.ONT_SHOW_REPORT);
		ontReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvOntViewContainer.class, FIXED_NETWORK, CUSTOMER_EQUIPMENT, ONT);

		Component accessComponent = createAccordionPanel(ACCESS_EQUIPMENT, "fa-network-wired", false, mtaReports,
				mduReports, oLTSubscriberReports);

		Component customerComponent = createAccordionPanel(CUSTOMER_EQUIPMENT, "fa-tv", false, ontReports);

		Component reportsMainMenu = createAccordionPanel(FIXED_NETWORK, "fa-home", true, accessComponent,
				customerComponent);

		return reportsMainMenu;
	}

	private Component buildOspMenu() {
		// copper
		Button copperDistributionFrameReports = createButtonWithIcon(COPPER_DISTRIBUTION_FRAME, "fa-th-list",
				DefaultViewManager::showCopperDistributionFrameReport,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_SHOW_REPORT);
		copperDistributionFrameReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvCopperDistributionFrameViewContainer.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_FRAME);

		Button copperDistributionFrameMagazineReports = createButtonWithIcon(COPPER_DISTRIBUTION_MAGAZINE, "fa-th-list",
				DefaultViewManager::showCopperDistributionFrameMagazineReport,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT);
		copperDistributionFrameMagazineReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CopperDistributionFrameMagazineView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_MAGAZINE);

		Button copperDistributionFrameCabinetReports = createButtonWithIcon(COPPER_DISTRIBUTION_CABINET, "fa-archive",
				DefaultViewManager::showCopperDistributionFrameCabinetReport,
				UcmdbActionConst.COPPER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT);
		copperDistributionFrameCabinetReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CopperDistributionFrameCabinetView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_CABINET);

		Button mdfPortReports = createButtonWithIcon(COPPER_DISTRIBUTION_FRAME_PORT, "fa-plug",
				DefaultViewManager::showCopperDistributionFrameAssetHistory);
		mdfPortReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CopperDistributionFramePortView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_FRAME_PORT);

		// fiber

		Button fiberDistributionFrameReports = createButtonWithIcon(FIBER_DISTRIBUTION_FRAME, "fa-th-list",
				DefaultViewManager::showFiberDistributionFrameReport,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_SHOW_REPORT);

		fiberDistributionFrameReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvFiberDistributionFrameViewContainer.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_FRAME);

		Button fiberDistributionFrameMagazineReports = createButtonWithIcon(FIBER_DISTRIBUTION_MAGAZINE, "fa-th-list",
				DefaultViewManager::showFiberDistributionFrameMagazineReport,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT);
		fiberDistributionFrameMagazineReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(FiberDistributionFrameMagazineView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_MAGAZINE);

		Button fiberDistributionFrameCabinetReports = createButtonWithIcon(FIBER_DISTRIBUTION_CABINET, "fa-archive",
				DefaultViewManager::showFiberDistributionFrameCabinetReport,
				UcmdbActionConst.FIBER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT);
		fiberDistributionFrameCabinetReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(FiberDistributionFrameCabinetView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_CABINET);

		Button odfPortReports = createButtonWithIcon(FIBER_DISTRIBUTION_FRAME_PORT, "fa-plug",
				DefaultViewManager::showOdfPortReport);
		odfPortReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(FiberDistributionFramePortView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_FRAME, FIBER_DISTRIBUTION_FRAME_PORT);

		Button exportOdfConfigurationReports = createButtonWithIcon(ODF_CONFIGURATION, "fa-cogs",
				DefaultViewManager::showOdfConfigurationReport, UcmdbActionConst.ODF_CONFIGURATION_SHOW_REPORT);
		exportOdfConfigurationReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(OdfConfigurationView.class, OUTSIDE_PLANT, DISTRIBUTION_FRAME,
				FIBER_DISTRIBUTION_FRAME, ODF_CONFIGURATION);

		Button distributionFrameConnectivityReports = createButtonWithIcon(DISTRIBUTION_CONNECTIVITY, "fa-link",
				DefaultViewManager::showDistributionFrameConnectivityReport,
				UcmdbActionConst.DISTRIBUTION_FRAME_CONNECTIVITY_SHOW_REPORT);
		distributionFrameConnectivityReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(DistributionFrameConnectivityView.class, OUTSIDE_PLANT,
				DISTRIBUTION_FRAME, DISTRIBUTION_CONNECTIVITY);

		Component copperDistributionFrame = createAccordionPanel(COPPER_DISTRIBUTION_FRAME, "fa-cube", false,
				copperDistributionFrameReports, copperDistributionFrameCabinetReports,
				copperDistributionFrameMagazineReports, mdfPortReports);

		Component fiberDistributionFrame = createAccordionPanel(FIBER_DISTRIBUTION_FRAME, "fa-cube", false,
				fiberDistributionFrameReports, fiberDistributionFrameCabinetReports,
				fiberDistributionFrameMagazineReports, odfPortReports, exportOdfConfigurationReports);

		Component distributionFrames = createAccordionPanel(DISTRIBUTION_FRAME, "fa-project-diagram", false,
				copperDistributionFrame, fiberDistributionFrame, distributionFrameConnectivityReports);

		Component cablesAndPathways = buildCablesAndPathwaysSection();
		Component passiveEquipment = buildPassiveEquipmentMenu();
		Component sharedResource = buildSharedResourceMenu();
		Component reportingInsights = buildReportingInsightsMenu();

		Component reportsMainMenu = createAccordionPanel(OUTSIDE_PLANT, "fa-tree", true, distributionFrames,
				cablesAndPathways, passiveEquipment, sharedResource, reportingInsights);

		return reportsMainMenu;
	}

	private Component buildCablesAndPathwaysSection() {
		Button ospPathwayReports = createButtonWithIcon(OSP_PATHWAY, "fa-project-diagram",
				DefaultViewManager::showOspPathwayReport, UcmdbActionConst.OSP_PATHWAY_SHOW_REPORT);
		ospPathwayReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(OspPathwaysViewContainer.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				OSP_PATHWAY);

		Button fOCableReports = createButtonWithIcon(FO_CABLE, "fa-minus", DefaultViewManager::showFOCableReport,
				UcmdbActionConst.FO_CABLE_SHOW_REPORT);
		fOCableReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(FoCableViewContainer.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				FO_CABLE);

		Button fOCableDetailsReports = createButtonWithIcon(FO_CABLE_DETAILS, "fa-info-circle",
				DefaultViewManager::showFOCableDetailsReport);
		fOCableDetailsReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(FOCableDetailsView.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				FO_CABLE_DETAILS);

		Button copperPperCableReports = createButtonWithIcon(COPPER_CABLE, "fa-ellipsis-h",
				DefaultViewManager::showCopperCableReport, UcmdbActionConst.COPPER_CABLE_SHOW_REPORT);
		copperPperCableReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CopperCableViewContainer.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				COPPER_CABLE);

		Button copperCablesDetailsReports = createButtonWithIcon(COPPER_CABLE_DETAIL, "fa-info-circle",
				DefaultViewManager::showCopperCablesDetailsReport);
		copperCablesDetailsReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CopperCablesDetailsView.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				COPPER_CABLE_DETAIL);

		Button coaxCableReports = createButtonWithIcon(COAX_CABLE, "fa-grip-lines",
				DefaultViewManager::showCoaxCableReport);
		coaxCableReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CoaxCableViewContainer.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				COAX_CABLE);

		Button coaxCableDetailsReports = createButtonWithIcon(COAX_CABLE_DETAILS, "fa-info-circle",
				DefaultViewManager::showCoaxCableDetailsReport);
		coaxCableDetailsReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CoaxCableDetailsView.class, OUTSIDE_PLANT, CABLES_AND_PATHWAYS,
				COAX_CABLE_DETAILS);

		Component cablesAndPathways = createAccordionPanel(CABLES_AND_PATHWAYS, "fa-random", false, ospPathwayReports,
				fOCableReports, fOCableDetailsReports, copperPperCableReports, copperCablesDetailsReports,
				coaxCableReports, coaxCableDetailsReports);

		return cablesAndPathways;
	}

	private Component buildPassiveEquipmentMenu() {
		Button opticalSplitterReports = createButtonWithIcon(OPTICAL_SPLITTER, "fa-code-branch",
				DefaultViewManager::showOpticalSplitterReport, UcmdbActionConst.OPTICAL_SPLITTER_SHOW_REPORT);
		opticalSplitterReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvOpticalSplitterViewContainer.class, OUTSIDE_PLANT,
				PASSIVE_EQUIPMENTS, OPTICAL_SPLITTER);

		Button xDSLBoxReports = createButtonWithIcon(XDSL_BOX, "fa-box", DefaultViewManager::showXDSLBoxReport,
				UcmdbActionConst.XDSL_BOX_SHOW_REPORT);
		xDSLBoxReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvXDSLBoxViewContainer.class, OUTSIDE_PLANT, PASSIVE_EQUIPMENTS,
				XDSL_BOX);

		Button xDSLSplitterReports = createButtonWithIcon(XDSL_SPLITTER, "fa-code-branch",
				DefaultViewManager::showXDSLSplitterReport, UcmdbActionConst.XDSL_SPLITTER_SHOW_REPORT);
		xDSLSplitterReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvXDSLSplitterViewContainer.class, OUTSIDE_PLANT, PASSIVE_EQUIPMENTS,
				XDSL_SPLITTER);

		Button spliceModulesReports = createButtonWithIcon(SPLICE_MODULES, "fa-th",
				DefaultViewManager::showSpliceModulesReport, UcmdbActionConst.SPLICE_MODULE_SHOW_REPORT);
		spliceModulesReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvSpliceModulesViewContainer.class, OUTSIDE_PLANT,
				PASSIVE_EQUIPMENTS, SPLICE_MODULES);

		Button masksReports = createButtonWithIcon(MASKS, "fa-clone", DefaultViewManager::showMasksReport,
				UcmdbActionConst.MASK_SHOW_REPORT);
		masksReports.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvMasksViewContainer.class, OUTSIDE_PLANT, PASSIVE_EQUIPMENTS,
				MASKS);

		Component passiveEquipment = createAccordionPanel(PASSIVE_EQUIPMENTS, "fa-box-open", false,
				opticalSplitterReports, xDSLBoxReports, xDSLSplitterReports, spliceModulesReports, masksReports);

		return passiveEquipment;
	}

	private Component buildReportingInsightsMenu() {
		Button addInfoMenu = createButtonWithIcon(ADDITIONAL_INFORMATION, "fa-info-circle",
				DefaultViewManager::showAdditionalInformationReport,
				UcmdbActionConst.ADDITIONAL_INFORMATION_SHOW_REPORT);
		addInfoMenu.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(ElementAdditionalInformationPage.class, OUTSIDE_PLANT,
				REPORTING_AND_INSIGHTS, ADDITIONAL_INFORMATION);

		Button customNeMenu = createButtonWithIcon(CUSTOM_NE, "fa-cube",
				() -> UcmdbUIUtils.navigate(CustomNeView.class), UcmdbActionConst.CUSTOM_NE_SHOW_REPORT);
		customNeMenu.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CustomNeView.class, OUTSIDE_PLANT, REPORTING_AND_INSIGHTS, CUSTOM_NE);

		Button assetTracking = createButtonWithIcon(ASSET_TRACKING, "fa-barcode",
				() -> UcmdbUIUtils.navigate(AssetTrackingView.class), UcmdbActionConst.ASSET_TRACKING_SHOW_REPORT);
		assetTracking.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(AssetTrackingView.class, OUTSIDE_PLANT, REPORTING_AND_INSIGHTS,
				ASSET_TRACKING);

		Button powerBudgeting = createButtonWithIcon(POWER_BUDGETING, "fa-bolt",
				() -> UcmdbUIUtils.navigate(PowerBudgetingViewContainer.class),
				UcmdbActionConst.POWER_BUDGETING_SHOW_REPORT);
		powerBudgeting.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(PowerBudgetingViewContainer.class, OUTSIDE_PLANT,
				REPORTING_AND_INSIGHTS, POWER_BUDGETING);

		Component reportingComponent = createAccordionPanel(REPORTING_AND_INSIGHTS, "fa-chart-bar", false, addInfoMenu,
				customNeMenu, assetTracking, powerBudgeting);

		return reportingComponent;
	}

	private Component buildSharedResourceMenu() {
		Button passiveNode = createButtonWithIcon(PASSIVENODE, "fa-box",
				() -> UcmdbUIUtils.navigate(PassiveNodeViewContainer.class),
				UcmdbActionConst.PASSIVE_NODE_SHOW_REPORT);
		passiveNode.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(PassiveNodeViewContainer.class, OUTSIDE_PLANT, SHARED_RESOURCES,
				PASSIVENODE);

		Button passiveCatalog = createButtonWithIcon(PASSIVECATALOG, "fa-boxes",
				() -> UcmdbUIUtils.navigate(InvPassiveCatalogViewContainer.class),
				UcmdbActionConst.PASSIVE_CATALOG_SHOW_REPORT);
		passiveCatalog.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvPassiveCatalogViewContainer.class, OUTSIDE_PLANT, SHARED_RESOURCES,
				PASSIVECATALOG);

		Component passiveAssetComponent = createAccordionPanel(SHARED_RESOURCES, "fa-cubes", false, passiveNode,
				passiveCatalog);

		return passiveAssetComponent;
	}

	private Component buildPhysicalConfigMenu() {

		Button physicalConf = createButtonWithIcon(INVENTORY, "fa-box",
				() -> UcmdbUIUtils.navigate(PhysicalConfigurationView.class),
				UcmdbActionConst.INVENTORY_SHOW_REPORT);
		physicalConf.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(PhysicalConfigurationView.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, INVENTORY);

		Button cabinet = createButtonWithIcon(CABINET, "fa-warehouse",
				() -> UcmdbUIUtils.navigate(NodeCabinetView.class), UcmdbActionConst.CABINET_SHOW_REPORT);
		cabinet.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(NodeCabinetView.class, PHYSICALINFRASTRUCTURE, PHYSICALCONFIGURATION,
				CABINET);

		Button shelf = createButtonWithIcon(SHELF, "fa-layer-group",
				() -> UcmdbUIUtils.navigate(NodeShelfView.class), UcmdbActionConst.SHELF_SHOW_REPORT);
		shelf.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(NodeShelfView.class, PHYSICALINFRASTRUCTURE, PHYSICALCONFIGURATION,
				SHELF);

		Button board = createButtonWithIcon(BOARD, "fa-microchip", () -> UcmdbUIUtils.navigate(BoardView.class),
				UcmdbActionConst.BOARD_SHOW_REPORT);
		board.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(BoardView.class, PHYSICALINFRASTRUCTURE, PHYSICALCONFIGURATION,
				BOARD);

		Button port = createButtonWithIcon(PORT, "fa-plug", () -> UcmdbUIUtils.navigate(NodeInterfaceView.class),
				UcmdbActionConst.PORT_SHOW_REPORT);
		port.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(NodeInterfaceView.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, PORT);

		Button bInterface = createButtonWithIcon(INTERFACE, "fa-network-wired",
				() -> UcmdbUIUtils.navigate(InterfaceView.class));
		bInterface.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InterfaceView.class, PHYSICALINFRASTRUCTURE, PHYSICALCONFIGURATION,
				INTERFACE);

		Button boardOccupancy = createButtonWithIcon(BOARD_OCCUPANCY, "fa-border-all",
				() -> UcmdbUIUtils.navigate(BoardOccupancyView.class));
		boardOccupancy.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(BoardOccupancyView.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, BOARD_OCCUPANCY);

		Button portConnection = createButtonWithIcon(PORT_CONNECTION, "fa-link",
				() -> UcmdbUIUtils.navigate(PortConnectionViewContainer.class), UcmdbActionConst.PORT_SHOW_REPORT);
		portConnection.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(PortConnectionViewContainer.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, PORT_CONNECTION);

		Button transceiverDetails = createButtonWithIcon(TRANSCEIVER_DETAILS, "fa-exchange-alt",
				() -> UcmdbUIUtils.navigate(TransceiverView.class),
				UcmdbActionConst.TRANSCEIVER_DETAILS_SHOW_REPORT);
		transceiverDetails.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(TransceiverView.class, PHYSICALINFRASTRUCTURE, PHYSICALCONFIGURATION,
				TRANSCEIVER_DETAILS);

		Button rsvp = createButtonWithIcon(RSVP, "fa-rsvp", () -> UcmdbUIUtils.navigate(RsvpViewContainer.class),
				UcmdbActionConst.RSVP_SHOW_REPORT);
		rsvp.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(RsvpViewContainer.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, RSVP);

		Button hsrp = createButtonWithIcon(HSRP, "fa-hsrp", () -> UcmdbUIUtils.navigate(HsrpViewContainer.class),
				UcmdbActionConst.HSRP_SHOW_REPORT);
		hsrp.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(HsrpViewContainer.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, HSRP);

		Button ipRoutingTable = createButtonWithIcon(IP_ROUTING_PROTOCOL_RECORD, "fa-hsrp",
				() -> UcmdbUIUtils.navigate(RoutingTableRecordViewContainer.class),
				UcmdbActionConst.HSRP_SHOW_REPORT);
		ipRoutingTable.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(RoutingTableRecordViewContainer.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, IP_ROUTING_PROTOCOL_RECORD);

		Button capacityPlanningInfo = createButtonWithIcon(CAPACITY_PLANNING_INFO, "fa-hsrp",
				() -> UcmdbUIUtils.navigate(CapacityPlanningInfoViewContainer.class),
				UcmdbActionConst.CAPACITY_PLANNING_INFO_SHOW_REPORT);
		capacityPlanningInfo.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(CapacityPlanningInfoViewContainer.class, PHYSICALINFRASTRUCTURE,
				PHYSICALCONFIGURATION, CAPACITY_PLANNING_INFO);

		Button operator = createButtonWithIcon(OPERATOR, "fa-microchip",
				() -> UcmdbUIUtils.navigate(OperatorView.class), UcmdbActionConst.OPERATOR_SHOW_REPORT);
		board.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(OperatorView.class, PHYSICALINFRASTRUCTURE, PHYSICALCONFIGURATION,
				OPERATOR);

		Component physicalConfiguration = createAccordionPanel(PHYSICALCONFIGURATION, "fa-server", false, physicalConf,
				cabinet, shelf, board, port, bInterface, boardOccupancy, transceiverDetails, rsvp, hsrp, ipRoutingTable,
				capacityPlanningInfo, operator);

		return physicalConfiguration;
	}

	private Component buildHistoryMenu() {
		Button linkHistoryReport = createButtonWithIcon("Link History", "fa-link",
				() -> UcmdbUIUtils.navigate(InvTrLinkView.class), UcmdbActionConst.LINK_HISTORY_SHOW_REPORT);
		linkHistoryReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvTrLinkView.class, HISTORY, LINK_HISTORY, "Link History");

		Button eLineHistoryReport = createButtonWithIcon("E-Line History", "fa-plug",
				() -> UcmdbUIUtils.navigate(InvELineHistoryView.class), UcmdbActionConst.E_LINE_HISTORY_SHOW_REPORT);
		eLineHistoryReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(InvELineHistoryView.class, HISTORY, E_LINE_HISTORY, "E-Line History");

		// hisotry

		Button historyReport = createButtonWithIcon("History", "fa-link",
				() -> UcmdbUIUtils.navigate(AceHistoryView.class), UcmdbActionConst.LINK_HISTORY_SHOW_REPORT);
		historyReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(AceHistoryView.class, HISTORY, "History");
		
		Button configuredRingHistory = createButtonWithIcon("Configured Ring History", "fa-history",
				() -> UcmdbUIUtils.navigate(ConfiguredRingHistoryView.class), UcmdbActionConst.CONFIGURED_RING_SHOW_HISTORY);
		configuredRingHistory.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(ConfiguredRingHistoryView.class, HISTORY, "Configured Ring History");
		
		Button networkElementsHistory = createButtonWithIcon("Network Elements History", "fa-network-wired",
				() -> UcmdbUIUtils.navigate(NetworkElementsHistoryView.class), UcmdbActionConst.NETWORK_ELEMENTS_SHOW_HISTORY);
		configuredRingHistory.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(NetworkElementsHistoryView.class, HISTORY, "Network Elements History");

		Component reportsMainMenu = createAccordionPanel(HISTORY, "fa-home", true, linkHistoryReport,
				eLineHistoryReport, historyReport, configuredRingHistory, networkElementsHistory );
		return reportsMainMenu;
	}

	private Component buildDemandsMenu() {
		// access eq
		Button linkBtsDemandsReport = createButtonWithIcon("Bts Demands", "fa-broadcast-tower",
				() -> UcmdbUIUtils.navigate(BtsDemandsView.class), UcmdbActionConst.DEMANDS_REPORT);
		linkBtsDemandsReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(BtsDemandsView.class, DEMANDS_REPORT, BTS_DEMANDS_REPORT,
				"Bts Demands Report");
		Button linkBtsAggregatedDemandsReport = createButtonWithIcon("Bts Aggregated Demands", "fa-broadcast-tower",
				() -> UcmdbUIUtils.navigate(BtsAggregatedDemandsView.class),
				UcmdbActionConst.DEMANDS_AGGREGATED_REPORT);
		linkBtsAggregatedDemandsReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(BtsAggregatedDemandsView.class, DEMANDS_REPORT,
				BTS_Aggregated_DEMANDS_REPORT, "Bts Aggregated Demands Report");

//		Component reportsMainMenu = createAccordionPanel(DEMANDS_REPORT, "fa-home", true, linkBtsDemandsReport,
//				linkBtsAggregatedDemandsReport);

		Button linkMultiplexingRadioReport = createButtonWithIcon("Multiplexing Radio", "fa-broadcast-tower",
				() -> UcmdbUIUtils.navigate(MultiplexingRatioViewContainer.class),
				UcmdbActionConst.MULTIPLEXING_RADIO_REPORT);
		linkMultiplexingRadioReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(MultiplexingRatioView.class, DEMANDS_REPORT,
				MULTIPLEXING_RADIO_REPORT, "Multiplexing Radio");

		Button routeHopsCheckReport = createButtonWithIcon("Route Hops Check", "fa-broadcast-tower",
				() -> UcmdbUIUtils.navigate(RouteHopsCheckView.class), UcmdbActionConst.ROUTE_HOPS_CHECK_REPORT);
		routeHopsCheckReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(RouteHopsCheckView.class, DEMANDS_REPORT, ROUTE_HOPS_CHECK_REPORT,
				"Route Hops Check");

		Button nonRoutedSitesReport = createButtonWithIcon("Non Routed Sites", "fa-broadcast-tower",
				() -> UcmdbUIUtils.navigate(NonRoutedSiteView.class), UcmdbActionConst.NON_ROUTED_SITE_REPORT);
		nonRoutedSitesReport.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
		BreadcrumbRegistry.getInstance().register(NonRoutedSiteView.class, DEMANDS_REPORT, NON_ROUTED_SITE_REPORT,
				"Non Routed Sites");

		Component reportsMainMenu = createAccordionPanel(DEMANDS_REPORT, "fa-home", true, linkBtsDemandsReport,
				linkBtsAggregatedDemandsReport, linkMultiplexingRadioReport, routeHopsCheckReport,
				nonRoutedSitesReport);
		return reportsMainMenu;
	}

	private Component buildAutoImporterReportMenu() {

		Button autoImporterReportsButton = createButtonWithIcon(AUTO_IMPORTER_REPORTS, "fa-table",
				() -> UcmdbUIUtils.navigate(AutoImporterReportView.class), UcmdbActionConst.AUTO_IMPORTER_REPORTS);
		autoImporterReportsButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		BreadcrumbRegistry.getInstance().register(AutoImporterReportView.class, AUTO_IMPORTER_REPORTS);

		Component reportsMainMenu = createAccordionPanel(AUTO_IMPORTER_REPORTS, "fa-table", true,
				autoImporterReportsButton);

		return reportsMainMenu;
	}

	private static Tab createTab(String navType, String text, Image icon, Runnable runnable) {
		Tab tab = createTab(text, icon, runnable);
		ComponentUtil.setData(tab, TAB_NAVIGATION_KEY, navType);
		ComponentUtil.setData(tab, navType, runnable);
		return tab;
	}

	private static Tab createTab(String text, Image icon, Runnable runnable) {
		Tab tab = new AnchorTab(text, icon, e -> {
			runnable.run();
		});
		ComponentUtil.setData(tab, TAB_TEXT_KEY, text);
		return tab;
	}

	private static Tab createTab(String navType, String text, Image icon, Runnable runnable, String permission_name) {
		Tab tab = createTab(text, icon, runnable);
		ComponentUtil.setData(tab, TAB_NAVIGATION_KEY, navType);
		ComponentUtil.setData(tab, navType, runnable);

		if (!SecurityUtils.isAccessGranted(permission_name))
			tab.setEnabled(false);

		return tab;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private AccordionPanel createAccordionPanel(String title, Image panelIcon, Component... buttons) {
		VerticalLayout layout = new VerticalLayout();
		layout.add(buttons);
		layout.setPadding(false);
		layout.setSpacing(false);
		layout.getStyle().set("padding-left", "30px");
		HorizontalLayout titleLayout = new HorizontalLayout(panelIcon, new Label(title));
		titleLayout.setSpacing(true);
		titleLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		return new AccordionPanel(titleLayout, layout);
	}

	private AccordionPanel createAccordionPanel(String title, String faIconClass, boolean isBlue,
			Component... buttons) {
		VerticalLayout layout = new VerticalLayout();
		layout.add(buttons);
		layout.setPadding(false);
		layout.setSpacing(false);
		layout.getStyle().set("padding-left", "30px");

		Span icon = new Span();
		icon.addClassNames("fas", faIconClass, "accordion-icon");
		if (isBlue) {
			icon.addClassName("blue");
		} else {
			icon.addClassName("grey");
		}

		Label titleLabel = new Label(title);

		HorizontalLayout titleLayout = new HorizontalLayout(icon, titleLabel);
		titleLayout.setSpacing(true);
		titleLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

		return new AccordionPanel(titleLayout, layout);
	}

	private Button createButtonWithIcon(String buttonText, String faIconClass, Runnable action) {
		Button button = new Button(buttonText, clickEvent -> action.run());

		if (faIconClass != null && !faIconClass.isEmpty()) {
			Span icon = new Span();
			icon.addClassNames("fas", faIconClass, "button-icon");
			button.setIcon(icon);
		}
		button.addThemeVariants(ButtonVariant.LUMO_SMALL);
		button.getStyle().set("color", "var(--lumo-contrast-70pct)");
		button.setIconAfterText(false);
		button.addThemeVariants(ButtonVariant.LUMO_SMALL);

		return button;
	}

	private Button createButtonWithIcon(String buttonText, String faIconClass, Runnable action,
			String permission_name) {
		Button button = new Button(buttonText, clickEvent -> action.run());

		if (faIconClass != null && !faIconClass.isEmpty()) {
			Span icon = new Span();
			icon.addClassNames("fas", faIconClass, "button-icon");
			button.setIcon(icon);
		}

		if (!SecurityUtils.isAccessGranted(permission_name))
			button.setEnabled(false);
		button.setIconAfterText(false);
		button.addThemeVariants(ButtonVariant.LUMO_SMALL);
		button.getStyle().set("color", "var(--lumo-contrast-70pct)");
		button.getElement().getThemeList().add("tertiary-inline");
		return button;
	}

	public void updateMenu() {
		this.removeAll();
		this.viewTitle = new H3();
		getStyle().set("padding-left", "0px");
		getStyle().set("padding-right", "0px");
		VerticalLayout menuLayout = createMenu();
		menuLayout.setId("menu-layout");
		add(menuLayout);
	}

	public void setClassLayout(Class<?> clazz) {
		if (this.clazz != null && this.clazz.equals(clazz)) {
			return;
		}
		this.clazz = clazz;
		updateMenu();
	}

	private boolean filterAccordionPanel(AccordionPanel panel, String searchTerm) {
		boolean anyChildVisible = false;

		for (Component child : panel.getContent().toArray(Component[]::new)) {
			boolean visible = false;
			if (child instanceof VerticalLayout) {
				child = (VerticalLayout) child;
				for (Component grandchild : child.getChildren().toArray(Component[]::new)) {
					if (grandchild instanceof Button) {
						Button button = (Button) grandchild;
						visible = button.getText().toLowerCase().contains(searchTerm.toLowerCase());
						button.setVisible(visible);
					} else if (grandchild instanceof AccordionPanel) {
						visible = filterAccordionPanel((AccordionPanel) grandchild, searchTerm);
						grandchild.setVisible(visible);
					}

					if (visible) {
						anyChildVisible = true;
					}
				}
			}

		}

		panel.setVisible(anyChildVisible || searchTerm.isEmpty());
		return anyChildVisible;
	}

	private boolean filterComponents(Stream<Component> components, String searchTerm) {
		boolean anyChildVisible = false;

		for (Component component : components.toArray(Component[]::new)) {
			boolean visible = false;

			if (component instanceof Button) {
				Button button = (Button) component;
				visible = button.getText().toLowerCase().contains(searchTerm);
				button.setVisible(visible);
			} else if (component instanceof AccordionPanel) {
				AccordionPanel panel = (AccordionPanel) component;
				visible = filterComponents(panel.getContent(), searchTerm);
				panel.setVisible(visible || searchTerm.isEmpty());
				if (!searchTerm.isEmpty()) {
					panel.setOpened(visible);
				} else {
					panel.setOpened(false);
				}
			} else if (component instanceof VerticalLayout) {
				visible = filterComponents(((VerticalLayout) component).getChildren(), searchTerm);
				component.setVisible(visible || searchTerm.isEmpty());
			} else if (component instanceof Tab) {
				Tab tab = (Tab) component;
				String text = (String) ComponentUtil.getData(tab, TAB_TEXT_KEY);
				if (text != null) {
					visible = text.toLowerCase().contains(searchTerm);
				}
				tab.setVisible(visible || searchTerm.isEmpty());
			}

			if (visible) {
				anyChildVisible = true;
			}
		}

		return anyChildVisible || searchTerm.isEmpty();
	}

	private void navigateToIduWithCategory(IduTypeCategory category) {
		Map<String, List<String>> params = new HashMap<>();
		if (category != null) {
			params.put(AppConst.TYPE_CATEGORY,
					Arrays.asList(UcmdbUIUtils.urlEncode(category.toString(), AppConst.TYPE_CATEGORY)));
		}
		QueryParameters queryParams = new QueryParameters(params);
		UcmdbUIUtils.navigate("inv/idu", queryParams);
	}

	private void navigateToRouterWithCategory(RouterTypeCategory category) {
		Map<String, List<String>> params = new HashMap<>();
		if (category != null) {
			params.put(AppConst.TYPE_CATEGORY,
					Arrays.asList(UcmdbUIUtils.urlEncode(category.toString(), AppConst.TYPE_CATEGORY)));
		}
		QueryParameters queryParams = new QueryParameters(params);
		UcmdbUIUtils.navigate("inv/router", queryParams);
	}

}
