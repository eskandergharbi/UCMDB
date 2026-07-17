package com.nettom.ace.ucmdb.ui.menu;

import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.HasViewManager;

public interface AppRouteConstant {

	public static final String INV = HasViewManager.MAIN_NAVIGATION_INVENTORY + "/";
	public static final String STATIC_ELEMENT = HasViewManager.MAIN_NAVIGATION_STATIC_ELEMENT + "/";
	public static final String SETTINGS = HasViewManager.SETTINGS_ROUTE + "/";
	public static final String GIS = HasViewManager.MAIN_NAVIGATION_GIS + "/";
	// adm
	public static final String ADM_PAGE = "adm_page";
	public static final String ADM_CUSTOMIZABLE_CONFIGURATION = "adm_page/customizable_configuration";
	public static final String ADM_GENERAL = "adm_page/general";
	public static final String ADM_INVENTORY = "adm_page/inventory";
	public static final String ADM_IP_CONFIGURATION = "adm_page/ip_configuration";
	public static final String ADM_VLAN = "adm_page/vlan";
	public static final String ADM_RAN_INTERFACES = "adm_page/ran_interfaces";
	public static final String ADM_CONNECTIONS = "adm_page/connections";
	public static final String ADM_NE_ASSCIATIONS = "adm_page/ne_assciations";
	public static final String ADM_RAN_INTERFACES_GENERAL = "adm_page/ran_interface/general";
	public static final String INV_ADM = INV + ADM_PAGE + "/";
	public static final String INV_ADM_GENERAL = INV + ADM_GENERAL;
	public static final String ADM_DOCUMENTS = "adm_page/documents";

	// bts
	public static final String BTS_PAGE = "bts_page";
	public static final String BTS_ADD = "bts_page/general";
	public static final String BTS_CUSTOMIZABLE_CONFIGURATION = "bts_page/customizable_configuration";
	public static final String BTS_GENERAL = "bts_page/general";
	public static final String INV_BTS_GENERAL = INV + BTS_GENERAL;
	public static final String BTS_INVENTORY = "bts_page/inventory";
	public static final String BTS_IP_CONFIGURATION = "bts_page/ip_configuration";
	public static final String BTS_VLAN = "bts_page/vlan";
	public static final String BTS_RAN_INTERFACES = "bts_page/ran_interfaces";
	public static final String BTS_CONNECTIONS = "bts_page/connections";
	public static final String BTS_NETWORKING = "bts_page/networking";
	public static final String BTS_DIMENSIONING = "bts_page/dimensioning";
	public static final String BTS_RAN_INTERFACES_GENERAL = "bts_page/ran_interface/general";
	public static final String BTS_GSM_CELL_EDIT = "bts_page/cells/general";
	public static final String BTS_GSM_CELL_LIST = "bts_page/cells";
	public static final String BTS_DOCUMENTS = "bts_page/documents";
	public static final String BTS_ASSIGNEE_CIRCUITS = "bts/assignee-circuits";
	public static final String SERVICE_INSTANCE_INTERFACE_PAGE = "service_instance_interface_page/";
	public static final String SUB_INTERFACE_PAGE = "sub_interface_page/";
	public static final String ELEMENT_ADDITIONAL_INFORMATION_PAGE = "element_additional_information_page/";
	public static final String REGION_PAGE = "region_page/";
	public static final String BTS_ASSET_TRACKING_AREA = "bts_page/asset_tracking_area";
	public static final String BSC_ASSET_TRACKING_AREA = "bsc_page/asset_tracking_area";
	public static final String BSC_PCU_CARD = "bsc_page/pcu_card";
	public static final String BSC_ASSIGNED_CIRCUITS = "bsc/assigned-circuits";
	public static final String ENODEB_ASSIGNED_CIRCUITS = "enodeb/assigned-circuits";
	public static final String GNODEB_ASSIGNED_CIRCUITS = "gnodeb/assigned-circuits";
	public static final String SRAN_CONTROLLER_ASSIGNED_CIRCUITS = "ran-controller/assigned-circuits";
	public static final String RANBS_ASSIGNED_CIRCUITS = "ranbs/assigned-circuits";
	public static final String RNC_ASSIGNED_CIRCUITS = "rnc/assigned-circuits";
	public static final String ADM_ASSET_TRACKING_AREA = "adm_page/asset_tracking_area";
	public static final String GGSN_ASSET_TRACKING_AREA = "ggsn_page/asset_tracking_area";
	public static final String ENODEB_ASSET_TRACKING_AREA = "eNodeB_page/asset_tracking_area";
	public static final String GNODEB_ASSET_TRACKING_AREA = "gNodeB_page/asset_tracking_area";
	public static final String HLR_ASSET_TRACKING_AREA = "hlr_page/asset_tracking_area";
	public static final String HSS_ASSET_TRACKING_AREA = "hss_page/asset_tracking_area";
	public static final String IDU_ASSET_TRACKING_AREA = "idu_page/asset_tracking_area";
	public static final String MDU_ASSET_TRACKING_AREA = "mdu_page/asset_tracking_area";
	public static final String MFS_ASSET_TRACKING_AREA = "mfs_page/asset_tracking_area";
	public static final String MGW_ASSET_TRACKING_AREA = "mgw_page/asset_tracking_area";
	public static final String MME_ASSET_TRACKING_AREA = "mme_page/asset_tracking_area";
	public static final String MSC_ASSET_TRACKING_AREA = "msc_page/asset_tracking_area";
	public static final String MSS_ASSET_TRACKING_AREA = "mss_page/asset_tracking_area";
	public static final String NODEB_ASSET_TRACKING_AREA = "nodeB_page/asset_tracking_area";
	public static final String ONT_ASSET_TRACKING_AREA = "ont_page/asset_tracking_area";
	public static final String PGW_ASSET_TRACKING_AREA = "pgw_page/asset_tracking_area";
	public static final String SGSN_ASSET_TRACKING_AREA = "sgsn_page/asset_tracking_area";
	public static final String SGW_ASSET_TRACKING_AREA = "sgw_page/asset_tracking_area";
	public static final String WDM_ASSET_TRACKING_AREA = "wdm_page/asset_tracking_area";
	public static final String XDSL_BOX_ASSET_TRACKING_AREA = "xdsl_box_page/asset_tracking_area";
	public static final String XDSL_SPLITTER_ASSET_TRACKING_AREA = "xdsl_splitter_page/asset_tracking_area";
	public static final String SPLICE_MODULE_ASSET_TRACKING_AREA = "splice_module_page/asset_tracking_area";

	public static final String BTS_PAGE_IMPORT = "bts_page/csvimport";
	public static final String VLAN_PAGE_IMPORT = "vlan_page/csvimport";
	public static final String RESERVED_VLAN_PAGE_IMPORT = "reserved_vlan_page/csvimport";
	public static final String SERVICE_INSTANCE_INTERFACE_PAGE_IMPORT = "service_instance_interface_page/csvimport";
	public static final String SUB_INTERFACE_PAGE_IMPORT = "sub_interface_page/csvimport";
	public static final String ELEMENT_ADDITIONAL_INFO_PAGE_IMPORT = "element_additional_info_page/csvimport";
	public static final String REGION_PAGE_IMPORT = "region_page/csvimport";
	// customer
	public static final String CUSTOMER_PAGE = "customer_page";
	public static final String CUSTOMER_GENERAL = "customer_page/" + AppConst.GENERAL;

	// NodeB
	public static final String NODEB_THREEG_CELL_EDIT = "nodeb/cells/" + AppConst.GENERAL;

	// OSP
	public static final String OSP_PATHWAY_IMPORT = "osp-pathway/csvimport";

	// Optical Splitter
	public static final String OPTICAL_SPLITTER_IMPORT = "optical-splitter/csvimport";

	// Coax Cable
	public static final String COAX_CABLE_IMPORT = "coax-cable/csvimport";

	// FO Cable
	public static final String FO_CABLE_IMPORT = "fo-cable/csvimport";

	// XDSL Splitter
	public static final String XDSL_SPLITTER_IMPORT = "xdsl-splitter/csvimport";

	// XDSL Box
	public static final String XDSL_BOX_IMPORT = "xdsl-box/csvimport";
	public static final String CSV_IMPORT = "csvimport";
	public static final String L2_CSV_IMPORT = "l2csvimport";
	public static final String L3_CSV_IMPORT = "l3csvimport";
	// Fiber Distribution Frame
	public static final String FIBER_DISTRIBUTION_FRAME_IMPORT = "fiber_distribution_frame/csvimport";

	// Coax Cable
	public static final String COPPER_CABLE_IMPORT = "copper-cable/csvimport";

	// ONT
	public static final String ONT_IMPORT = "ont-page/csvimport";
	public static final String ONT_IMPORT_LOGICAL_CONFIGURATION = "ont-logical-configuration-page/csvimport";
	// Mdu
	public static final String MDU_IMPORT = "mdu/csvimport";
	public static final String MDU_IMPORT_LOGICAL_CONFIGURATION = "mdu-logical-configuration-page/csvimport";

	// Copper Distribution Frame
	public static final String COPPER_DISTRIBUTION_FRAME_IMPORT = "copper-distribution-frame/csvimport";

	// Multi Technology Access
	public static final String MTA_IMPORT = "mta/csvimport";
	public static final String MTA_IMPORT_LOGICAL_CONFIGURATION = "mta-logical-configuration-page/csvimport";

	public static final String COPPER_DISTRIBUTION_FRAME_CABINET_IMPORT = "copper-distribution-cabinet/csvimport";

	public static final String COPPER_DISTRIBUTION_FRAME_MAGAZINE_IMPORT = "copper-distribution-magazine/csvimport";

	public static final String FIBER_DISTRIBUTION_FRAME_CABINET_IMPORT = "fiber-distribution-cabinet/csvimport";

	public static final String FIBER_DISTRIBUTION_FRAME_MAGAZINE_IMPORT = "fiber-distribution-magazine/csvimport";

	// Site
	public static final String SITE_IMPORT = "site/csvimport";

	public static final String SITE_PAGE = INV + "site/";

	public static final String SITE_GENERAL = "site/general";

	public static final String GENERAL_SITE_HISTORY = "site/history";

	public static final String SITE_ASSET_HISTORY = "site/asset-history";

	// Idu
	public static final String IDU_IMPORT = "idu/csvimport";

	public static final String BSC_IMPORT = "bsc_page/csvimport";

	public static final String ADM_IMPORT = "adm_page/csvimport";

	public static final String SMART_EXTENSION_IMPORT = "smart-extension/csvimport";

	public static final String WDM_IMPORT = "wdm/csvimport";

	public static final String ETHERNET_SWITCH_IMPORT = "ethernet-switch/csvimport";

	public static final String ROUTER_IMPORT = "router/csvimport";
	public static final String ROUTER_IMPORT_LOGICAL_CONFIGURATION = "router-logical-configuration-page/csvimport";

	public static final String ATM_SWITCH_IMPORT = "atm-switch/csvimport";

	public static final String DXX_IMPORT = "dxx/csvimport";

	public static final String MISC_TRAFFIC_IMPORT = "misc-traffic/csvimport";

	public static final String TRIBUTARIES_CONFIGURATION_IMPORT = "tributaries-configuration/csvimport";

	public static final String ZONES_IMPORT = "zone/csvimport";

	public static final String EXCHANGE_IMPORT = "exchange/csvimport";

	public static final String RNC_IMPORT = "rnc/csvimport";

	public static final String MDF_PORT_IMPORT = "copper-distribution-port/csvimport";
	public static final String ODF_PORT_IMPORT = "fiber-distribution-port/csvimport";

	public static final String ENODEB_IMPORT = "enodeb/csvimport";
	public static final String CORE_ELEMENT_IMPORT = "core-element/csvimport";

	public static final String MSC_IMPORT = "msc/csvimport";

	public static final String PGW_IMPORT = "pgw/csvimport";

	// IPCLK
	public static final String IP_CLOCK_IMPORT = "ip-clocks/csvimport";

	// HSS
	public static final String HSS_IMPORT = "hss-page/csvimport";

	// SGSN
	public static final String SGSN_IMPORT = "sgsn/csvimport";

	// GGSN
	public static final String GGSN_IMPORT = "ggsn/csvimport";

	// SGW
	public static final String SGW_IMPORT = "sgw/csvimport";
	// MGW
	public static final String MGW_IMPORT = "mgw/csvimport";
	// MFS
	public static final String MFS_IMPORT = "mfs/csvimport";
	// MSS
	public static final String MSS_IMPORT = "mss/csvimport";
	// HLR
	public static final String HLR_IMPORT = "hlr-page/csvimport";
	// RANBS
	public static final String RANBS_IMPORT = "ranbs-page/csvimport";
	// ROLE2G
	public static final String ROLE2G_IMPORT = "role2g/csvimport";
	// ROLE3G
	public static final String ROLE3G_IMPORT = "role3g/csvimport";
	// ROLE4G
	public static final String ROLE4G_IMPORT = "role4g/csvimport";
	// NODEB
	public static final String NODEB_IMPORT = "nodeb/csvimport";
	// MME
	public static final String MME_IMPORT = "mme/csvimport";
	// TRAU
	public static final String TRAU_IMPORT = "trau/csvimport";
	// Sran Controller
	public static final String SRAN_CONTROLLER_IMPORT = "sran-controller/csvimport";
	// IP DATA
	public static final String IP_DATA_IMPORT = "ip-data/csvimport";
	// IP_DATA_V6
	public static final String IP_DATA_V6_IMPORT = "ip-data-v6/csvimport";
	// TRAU_BOARD
	public static final String TRAU_BOARD_IMPORT = "trau-board/csvimport";
	// BOARD
	public static final String BOARD_IMPORT = "board/csvimport";
	// CABINET
	public static final String CABINET_IMPORT = "cabinet/csvimport";
	// SHELF
	public static final String SHELF_IMPORT = "shelf/csvimport";
	// PORT
	public static final String PORT_IMPORT = "port/csvimport";
	// IP_RANGE
	public static final String IP_RANGE_IMPORT = "ip-range/csvimport";
	// PASSIVE_NODE
	public static final String PASSIVE_NODE_IMPORT = "passive-node/csvimport";
	// PASSIVE_CATALOG
	public static final String PASSIVE_CATALOG_IMPORT = "passive-catalog/csvimport";

	// Zone Geographical coordinates
	public static final String ZONE_GEOGRAPHICAL_COORDINATES_IMPORT = "zone-geographical-coordinate/csvimport";
	// CC Information
	public static final String CC_INFORMATION_IMPORT = "cc-information/csvimport";
	// Configured Ring
	public static final String CONFIGURED_RING_IMPORT = "configured_ring/csvimport";
	// Namimg Rules
	public static final String NAMING_RULES_IMPORT = "naming_rules/csvimport";
	// Port Connection
	public static final String PORT_CONNECTIONS_IMPORT = "port_connections/csvimport";
	// Sran Controller
	public static final String RAN_RAN_CONTROLLER_IMPORT = "ran-controller/csvimport";

	public static final String DASHBOARD = "Dashboard";
	public static final String CELLS = "cells";
	public static final String CR_LOGS_TICKETS = "cr_logs_tickets";
	public static final String CR_LOGS = "cr_logs";
	public static final String CR_LOG = "crLog";
	public static final String TICKETS_HISTORY = "tickets_history";
	public static final String ACCESS_LIST_STANDARD = "access-list-standard";
	public static final String ASSET_TRACKING = "asset_tracking";
	public static final String AUTO_DEDUCED_CONFIGURED_RING = "auto-deduced-configured-ring";
	public static final String AUTO_DEDUCED_RING = "auto-deduced-ring";
	public static final String BGP_ROUTE_REFLECTO_RECORD = "bgpRouteReflectoRecord";
	public static final String CAPACITY_PLANNING_INFO = "capacity-planning-info";
	public static final String CIRCUIT_DETAILS = "circuit-details";
	public static final String CISCO_CLASS_MAP = "cisco-class-map";
	public static final String CISCO_POLICY = "cisco-policy";
	public static final String COAX_CABLE_DETAILS = "coax-cable-details";
	public static final String COPPER_CABLES_DETAILS = "copper-cables-details";
	public static final String COPPER_DISTRIBUTION_CABINET = "copper-distribution-cabinet";
	public static final String COPPER_DISTRIBUTION_MAGAZINE = "copper-distribution-magazine";
	public static final String COPPER_DISTRIBUTION_PORT = "copper-distribution-port";
	public static final String CR_LOGS_ = "cr_logs_";
	public static final String DDF_CONFIGURATION = "ddf-configuration";
	public static final String DDF_CONNECTIVITY = "ddf-connectivity";
	public static final String DDF = "ddf";
	public static final String DEVICE_IPMANAGEMENT = "deviceIpManagement";
	public static final String DISTRIBUTION_FRAME_CONNECTIVITY = " distribution-frame-connectivity";
	public static final String DXX_CONFIGURATION = "dxx-configuration";
	public static final String FIBER_DISTRIBUTION_CABINET = "fiber-distribution-cabinet";
	public static final String FIBER_DISTRIBUTION_MAGAZINE = "fiber-distribution-magazine";
	public static final String FIBER_DISTRIBUTION_PORT = "fiber-distribution-port";
	public static final String FO_CABLE_DETAILS = "fo-cable-details";
	public static final String HUAWEI_BEHAVIOR = "huawei-behavior";
	public static final String HUAWEI_CLASSIFIER = "huawei-classifier";
	public static final String HUAWEI_POLICY = "huawei-policy";
	public static final String HUB_SITE = "hub-site";
	public static final String OSPF = "ospf";
	public static final String SERVICE_ACCOUNT = "serviceaccount";
	public static final String VRF = "vrf";
	public static final String IP_DATA = "ip-data";
	public static final String IP_PREFIX = "ip-prefix";
	public static final String IP_VRF_RECORDS = "ip-vrf-records";
	public static final String INV_LAMBDA_ROUTE = "inv/lambda-route/";
	public static final String INV_LAMBDA_ROUTE_GENERAL = INV_LAMBDA_ROUTE + AppConst.GENERAL;
	public static final String INV_LAMBDA = "inv/lambda/";
	public static final String INV_LAMBDA_GENERAL = INV_LAMBDA + AppConst.GENERAL;
	public static final String LAMBDA_DETAILS = "lambda/details";
	public static final String INV_LAMBDA_DETAILS = INV_LAMBDA + "details";
	public static final String LAMBDA_ROUTE_HOP_GENERAL = "inv/lambda-route/hop";
	public static final String PHYSICAL_CONFIG = "physical_config";
	public static final String MATRIX_RESOURCE_USAGE = "matrix-resource-usage";
	public static final String NEIGHBOR = "neighbor";
	public static final String EXPORT_ODF_CONFIGURATION = "export-odf-configuration";
	public static final String OLT_SUBSCRIBER = "olt-subscriber";
	public static final String PORT_CHANNEL = "portchannel";
	public static final String ROUTE_POLICY = "route-policy";
	public static final String SERVICE_BANDWIDTH = "servicebandwidth";
	public static final String SERVICE_INSTANCE_INTERFACE = "service-instance-interface";
	public static final String SERVICE_TYPE_CONFIGURATION = "servicetypeconfiguration";
	public static final String SUB_INTERFACE = "sub-interface";
	public static final String TRIBUTARIES_CONFIGURATION = "tributaries-configuration";
	public static final String E1STATUS = "E1Status";
	public static final String TR_LINK_VC_STATUS = "trLinkVCStatus";
	public static final String VLAN = "vlan";
	public static final String VRF_ROUTING_TABLE = "vrf-routing-table";
	public static final String VSAT_SERVICE = "vsat-service";
	public static final String OSP_CONNECTIONS = "ospconnections";
	public static final String CUSTOM_NE = "custom_ne";
	public static final String HSRP_REDUCTION = "hsrpReduction";
	public static final String RESERVED_VLAN = "reserved_vlan";
	public static final String ASSIGNEE_CIRCUITS = "assignee-circuits";
	public static final String SIGNAL_FLOW = "signal_flow";
	public static final String TRANSCEIVER = "transceiver";
	public static final String NOT_FOUND = "notfound";

	public static final String ATM_SWITCH = "atm-switch";
	public static final String ATM_SWITCH_DOCUMENTS = "atm-switch/documents";
	public static final String ATM_SWITCH_ADD_INFO = "atm-switch/addInfo";
	public static final String INV_ATM_SWITCH = INV + "atm-switch/";
	public static final String BRIDGE_DOMAIN_INTERFACE = "bridgedomaininterface";
	public static final String BRIDGE_DOMAIN_INTERFACE_CSV_IMPORT = "bridgedomaininterface/csvimport";
	public static final String BSC_PAGE = "bsc_page";
	public static final String INV_BSC_PAGE = INV + "bsc_page/";
	public static final String INV_BTS_PAGE = INV + BTS_PAGE + "/";
	public static final String CC_INFORMATION = "cc-information";
	public static final String CIRCUIT_TRAFFIC = "circuit-traffic";
	public static final String MULTI_VALUE_FIELD = "multi-value-field";
	public static final String RAN_INTERFACE_GENERAL = "ran_interface/general";
	public static final String DOCUMENTS = "documents/";
	public static final String INV_CIRCUIT_TRAFFIC = INV + "circuit-traffic/";
	public static final String INV_CORE_ELEMENT = INV + "core-element/";
	public static final String INV_IPCLK = INV + "ipclk/";
	public static final String INV_MFS = INV + "mfs/";
	public static final String INV_RANBS_PAGE = INV + "ranbs_page/";
	public static final String INV_MDU = INV + "mdu/";
	public static final String INV_ONT = INV + "ont/";
	public static final String INV_OPTICAL_SPLITTER = INV + "optical-splitter/";
	public static final String INV_COPPER_DISTRIBUTION_FRAME = INV + "copper-distribution-frame/";
	public static final String INV_ODF = INV + "odf/";
	public static final String INV_XDSL_BOX = INV + "xdsl-box/";
	public static final String INV_XDSL_SPLITTER = INV + "xdsl-splitter/";
	public static final String INV_DXX = INV + "dxx/";
	public static final String INV_IDU = INV + "idu/";
	public static final String INV_ETHERNET_SWITCH = INV + "ethernet-switch/";
	public static final String INV_SMART_EXTENSION = INV + "smart-extension/";
	// ENodeB
	public static final String ENODEB_FourG_CELL_EDIT = "enodeb/cells/" + AppConst.GENERAL;
	public static final String INV_ENODEB = INV + "enodeb/";
	public static final String INV_COAX_CABLE = INV + "coax-cable/";
	public static final String ATM_SWITCH_GENERAL = "atm-switch/" + AppConst.GENERAL;
	public static final String ATM_SWITCH_TRLINK = "atm-switch/trLink";
	public static final String ATM_SWITCH_IP_CONFIGURATION = "atm-switch/ipConfiguration";
	public static final String ATM_SWITCH_PHYSICAL = "atm-switch/physical";
	public static final String ATM_SWITCH_VLAN = "atm-switch/vlan";
	public static final String STATIC_ELEMENT_BRIDGE_DOMAIN_INTERFACE_GENERAL = "static_element/bridgedomaininterface/"
			+ AppConst.GENERAL;
	public static final String BSC_PAGE_GENERAL = "bsc_page/" + AppConst.GENERAL;
	public static final String BSC_PAGE_DOCUMENTS = "bsc_page/documents";
	public static final String BSC_PAGE_DIMENSIONING = "bsc_page/dimensioning";
	public static final String BSC_PAGE_ADD_INFO = "bsc_page/addInfo";
	public static final String INV_BSC_PAGE_GENERAL = INV + "bsc_page/" + AppConst.GENERAL;
	public static final String BSC_PAGE_TRLINK = "bsc_page/trLink";
	public static final String BSC_PAGE_IP_CONFIGURATION = "bsc_page/ipConfiguration";
	public static final String BSC_PAGE_NETWORKING = "bsc_page/networking";
	public static final String BSC_PAGE_PHYSICAL = "bsc_page/physical";
	public static final String BSC_PAGE_RAN_INTERFACE = "bsc_page/ran_interface";
	public static final String BSC_PAGE_RAN_INTERFACE_GENERAL = "bsc_page/ran_interface/" + AppConst.GENERAL;
	public static final String BSC_PAGE_VLAN = "bsc_page/vlan";
	public static final String BTS_PAGE_CELLS_DOCUMENTS = "bts_page/cells/documents";
	public static final String CIRCUIT_TRAFFIC_GENERAL = "circuit-traffic/" + AppConst.GENERAL;
	public static final String CIRCUIT_TRAFFIC_DOCUMENTS = "circuit-traffic/documents";
	public static final String CIRCUIT_TRAFFIC_CIRCUIT_DETAILS = "circuit-traffic/circuit-details";
	public static final String CIRCUIT_TRAFFIC_ADD_INFO = "circuit-traffic/addInfo";
	public static final String COAX_CABLE_GENERAL = "coax-cable/" + AppConst.GENERAL;
	public static final String COAX_CABLE = "coax-cable";
	public static final String INV_COAX_CABLE_GENERAL = INV_COAX_CABLE + AppConst.GENERAL;
	public static final String COAX_CABLE_ADD_INFO = "coax-cable/addInfo";
	public static final String COAX_CABLE_DOCUMENTS = "coax-cable/documents";
	public static final String CONFIGURED_RING = "configured-ring";
	public static final String COPPER_CABLE_GENERAL = "copper-cable/" + AppConst.GENERAL;
	public static final String INV_COPPER_CABLE = INV + "copper-cable/";
	public static final String COPPER_CABLE = "copper-cable";
	public static final String INV_COPPER_CABLE_GENERAL = INV + "copper-cable/" + AppConst.GENERAL;
	public static final String COPPER_CABLE_ADD_INFO = "copper-cable/addInfo";
	public static final String COPPER_CABLE_DOCUMENTS = "copper-cable/documents";
	public static final String COPPER_DISTRIBUTION_PAGE_DOCUMENTS = "copper-distribution-page/documents";
	public static final String INV_COPPER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL = INV
			+ "copper-distribution-page/ospconnection/" + AppConst.GENERAL;
	public static final String INV_COPPER_DISTRIBUTION_PAGE = INV + "copper-distribution-page/";
	public static final String INV_FIBER_DISTRIBUTION_PAGE = INV + "fiber-distribution-page/";
	public static final String INV_FIBER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL = INV
			+ "fiber-distribution-page/ospconnection/" + AppConst.GENERAL;
	public static final String COPPER_DISTRIBUTION_PAGE_OSPCONNECTION_GENERAL = "copper-distribution-page/ospconnection/"
			+ AppConst.GENERAL;
	public static final String COPPER_DISTRIBUTION_PAGE_OSPCONNECTION = "copper-distribution-page/ospconnection";
	public static final String COPPER_DISTRIBUTION_PAGE_ADD_INFO = "copper-distribution-page/addInfo";
	public static final String COPPER_DISTRIBUTION_PAGE_CONFIGURE_MDF_CABINET = "copper-distribution-page/configure-mdf-cabinet";
	public static final String COPPER_DISTRIBUTION_PAGE_CONFIGURE_MDF_MAGAZINE = "copper-distribution-page/configure-mdf-magazine";
	public static final String COPPER_DISTRIBUTION_PAGE_CONFIGURE_MDF_PORT = "copper-distribution-page/configure-mdf-port";
	public static final String COPPER_DISTRIBUTION_GENERAL = "copper-distribution/" + AppConst.GENERAL;
	public static final String INV_COPPER_DISTRIBUTION = INV + "copper-distribution/";
	public static final String COPPER_DISTRIBUTION = "copper-distribution";
	public static final String INV_COPPER_DISTRIBUTION_GENERAL = INV + "copper-distribution/" + AppConst.GENERAL;
	public static final String COPPER_DISTRIBUTION_PAGE_TRLINK = "copper-distribution-page/trLink";
	public static final String COPPER_DISTRIBUTION_PAGE_PHYSICAL = "copper-distribution-page/physical";
	public static final String COPPER_DISTRIBUTION_PAGE_VLAN = "copper-distribution-page/vlan";
	public static final String CORE_ELEMENT_DOCUMENTS = "core-element/documents";
	public static final String CUSTOMER_GENERALL = "customer/" + AppConst.GENERAL;
	public static final String STATIC_ELEMENT_CUSTOMER = STATIC_ELEMENT + "customer/";
	public static final String CORE_ELEMENT_ADD_INFO = "core-element/addInfo";
	public static final String CORE_ELEMENT_GENERAL = "core-element/" + AppConst.GENERAL;
	public static final String CORE_ELEMENT = "core-element";
	public static final String INV_CORE_ELEMENT_GENERAL = INV + "core-element/" + AppConst.GENERAL;
	public static final String CORE_ELEMENT_TRLINK = "core-element/trLink";
	public static final String CORE_ELEMENT_IP_CONFIGURATION = "core-element/ipConfiguration";
	public static final String CORE_ELEMENT_PHYSICAL = "core-element/physical";
	public static final String CORE_ELEMENT_RAN_INTERFACE = "core-element/ran_interface";
	public static final String CORE_ELEMENT_RAN_INTERFACE_GENERAL = "core-element/ran_interface/general";
	public static final String CORE_ELEMENT_VLAN = "core-element/vlan";
	public static final String CPOSTRUNK = "cpostrunk";
	public static final String STATIC_ELEMENT_CPOSTRUNK_GENERAL = STATIC_ELEMENT + "/cpostrunk/" + AppConst.GENERAL;
	public static final String CRLOG_GENERAL = "crLog/general";
	public static final String CUSTOMER = "customer";
	public static final String STATIC_ELEMENT_CUSTOMER_GENERAL = STATIC_ELEMENT + "customer/general";
	public static final String CUSTOMIZED_CONFIGURATION_TEMPLATES_GENERAL = "customized-configuration-templates/general";
	public static final String SETTINGS_TEMPLATES_CUSTOMIZED_CONFIGURATION = "settings/templates/customized-configuration-templates/";
	public static final String CUSTOMIZED_CONFIGURATION_TEMPLATES = "customized-configuration-templates";
	public static final String SETTINGS_TEMPLATES_CUSTOMIZED_CONFIGURATION_GENERAL = "settings/templates/customized-configuration-templates/general";
	public static final String DOT1Q_VLAN = "dot1QVlan";
	public static final String QINQ_MPLS_VLAN = "qinqmplsvlan";
	public static final String INV_QINQ_P2P_ILL_VLAN = "invQinQP2PIllVlan";
	public static final String DXX_PAGE_ADD_INFO = "dxx-page/addInfo";
	public static final String DXX_PAGE_GENERAL = "dxx-page/" + AppConst.GENERAL;
	public static final String INV_DXX_PAGE = INV + "dxx-page/";
	public static final String INV_DXX_PAGE_GENERAL = INV + "dxx-page/" + AppConst.GENERAL;
	public static final String DXX_PAGE_DOCUMENTS = "dxx-page/documents";
	public static final String DXX = "dxx";
	public static final String DXX_PAGE_TRLINK = "dxx-page/trLink";
	public static final String DXX_PAGE_IP_CONFIGURATION = "dxx-page/ipConfiguration";
	public static final String DXX_PAGE_PHYSICAL = "dxx-page/physical";
	public static final String DXX_PAGE_VLAN = "dxx-page/vlan";
	public static final String STATUS_ELEMENTS = "status-elements";
	public static final String NET_STATUS = "net-status";
	public static final String ENODEB_DIMENSIONING = "enodeb/dimensioning";
	public static final String ENODEB_DOCUMENTS = "enodeb/documents";
	public static final String ENODEB_CELLS = "enodeb/cells";
	public static final String ENODEB_CELLS_DOCUMENTS = "enodeb/cells/documents";
	public static final String ENODEB_ADD_INFO = "enodeb/addInfo";
	public static final String ENODEB_GENERAL = "enodeb/" + AppConst.GENERAL;
	public static final String ENODEB = "enodeb";
	public static final String INV_ENODEB_GENERAL = "inv/enodeb/" + AppConst.GENERAL;
	public static final String ENODEB_TRLINK = "enodeb/trLink";
	public static final String ENODEB_IP_CONFIGURATION = "enodeb/ipConfiguration";
	public static final String ENODEB_NETWORKING = "enodeb/networking";
	public static final String ENODEB_PHYSICAL = "enodeb/physical";
	public static final String ENODEB_RAN_INTERFACE_GENERAL = "enodeb/ran_interface/" + AppConst.GENERAL;
	public static final String ENODEB_RAN_INTERFACE = "enodeb/ran_interface";
	public static final String ENODEB_VLAN = "enodeb/vlan";
	public static final String ETHERNET_SWITCH_PAGE_DOCUMENTS = "ethernet-switch-page/documents";
	public static final String ETHERNET_SWITCH_PAGE_ADD_INFO = "ethernet-switch-page/addInfo";
	public static final String ETHERNET_SWITCH_PAGE_GENERAL = "ethernet-switch-page/" + AppConst.GENERAL;
	public static final String INV_ETHERNET_SWITCH_PAGE = INV + "ethernet-switch-page/";
	public static final String INV_ETHERNET_SWITCH_PAGE_GENERAL = INV + "ethernet-switch-page/" + AppConst.GENERAL;
	public static final String ETHERNET_SWITCH = "ethernet-switch";
	public static final String ETHERNET_SWITCH_PAGE_RESERVED_VLAN = "ethernet-switch-page/reservedvlan";
	public static final String ETHERNET_SWITCH_PAGE_TRLINK = "ethernet-switch-page/trLink";
	public static final String ETHERNET_SWITCH_PAGE_USED_VLAN = "ethernet-switch-page/usedvlan";
	public static final String ETHERNET_SWITCH_PAGE_IP_CONFIGURATION = "ethernet-switch-page/ipConfiguration";
	public static final String ETHERNET_SWITCH_PAGE_PHYSICAL = "ethernet-switch-page/physical";
	public static final String ETHERNET_SWITCH_PAGE_VLAN = "ethernet-switch-page/vlan";
	public static final String ETHERNET_TRUNK = "ethernetTrunk";
	public static final String FIBER_DISTRIBUTION_PAGE_OSP_CONNECTION = "fiber-distribution-page/ospconnection";
	public static final String FIBER_DISTRIBUTION_PAGE_OSP_CONNECTION_GENERAL = "fiber-distribution-page/ospconnection/general";
	public static final String ODF_PAGE_ADD_INFO = "odf-page/addInfo";
	public static final String FIBER_DISTRIBUTION_CABINET_CONFIGURE_ODF_CABINET = "fiber-distribution-cabinet/configure-odf-cabinet";
	public static final String FIBER_DISTRIBUTION_MAGAZINE_CONFIGURE_ODF_MAGAZINE = "fiber-distribution-magazine/configure-odf-magazine";
	public static final String FIBER_DISTRIBUTION_PAGE_CONFIGURE_ODF_PORT = "fiber-distribution-page/configure-odf-port";
	public static final String FIBER_DISTRIBUTION_FRAME_GENERAL = "fiber-distribution-frame/" + AppConst.GENERAL;
	public static final String INV_FIBER_DISTRIBUTION_FRAME = INV + "fiber-distribution-frame/";
	public static final String ODF_PAGE_DOCUMENTS = "odf-page/documents";
	public static final String FIBER_DISTRIBUTION_FRAME = "fiber-distribution-frame";
	public static final String INV_FIBER_DISTRIBUTION_FRAME_GENERAL = INV + "fiber-distribution-frame/"
			+ AppConst.GENERAL;
	public static final String ODF_PAGE_TRLINK = "odf-page/trLink";
	public static final String ODF_PAGE_PHYSICAL = "odf-page/physical";
	public static final String ODF_PAGE_VLAN = "odf-page/vlan";

	// FO Cable
	public static final String FO_CABLE_GENERAL = "fo-cable/" + AppConst.GENERAL;
	public static final String INV_FO_CABLE = INV + "fo-cable/";
	public static final String FO_CABLE = "fo-cable";
	public static final String INV_FO_CABLE_GENERAL = INV + "fo-cable/" + AppConst.GENERAL;

	// GGSN
	public static final String GGSN_DIMENSIONING = "ggsn/dimensioning";
	public static final String GGSN_ADD_INFO = "ggsn/addInfo";
	public static final String GGSN_GENERAL = "ggsn/" + AppConst.GENERAL;
	public static final String INV_GGSN = INV + "ggsn/";
	public static final String INV_GGSN_GENERAL = INV + "ggsn/" + AppConst.GENERAL;
	public static final String GGSN_DOCUMENTS = "ggsn/documents";
	public static final String GGSN = "ggsn";
	public static final String GGSN_TRLINK = "ggsn/trLink";
	public static final String GGSN_IP_CONFIGURATION = "ggsn/ipConfiguration";
	public static final String GGSN_NETWORKING = "ggsn/networking";
	public static final String GGSN_PHYSICAL = "ggsn/physical";
	public static final String GGSN_RAN_INTERFACE_GENERAL = "ggsn/ran_interface/" + AppConst.GENERAL;
	public static final String GGSN_RAN_INTERFACE = "ggsn/ran_interface";
	public static final String GGSN_VLAN = "ggsn/vlan";

	// global MP Group
	public static final String GLOBAL_MP_GROUP = "globalmpgroup";
	public static final String STATIC_ELEMENT_GLOBAL_MP_GROUP_GENERAL = STATIC_ELEMENT + "globalmpgroup/"
			+ AppConst.GENERAL;
	public static final String CPOS_TRUNK = "cpostrunk";
	// GNodeB
	public static final String GNODEB_DIMENSIONING = "gnodeb/dimensioning";
	public static final String GNODEB_ADD_INFO = "gnodeb/addInfo";
	public static final String GNODEB_GENERAL = "gnodeb/" + AppConst.GENERAL;
	public static final String GNODEB_DOCUMENTS = "gnodeb/documents";
	public static final String GNODEB = "gnodeb";
	public static final String INV_GNODEB = INV + "gnodeb/";
	public static final String INV_GNODEB_GENERAL = INV + "gnodeb/" + AppConst.GENERAL;
	public static final String GNODEB_TRLINK = "gnodeb/trLink";
	public static final String GNODEB_IP_CONFIGURATION = "gnodeb/ipConfiguration";
	public static final String GNODEB_NETWORKING = "gnodeb/networking";
	public static final String GNODEB_PHYSICAL = "gnodeb/physical";
	public static final String GNODEB_RAN_INTERFACE_GENERAL = "gnodeb/ran_interface/" + AppConst.GENERAL;
	public static final String GNODEB_RAN_INTERFACE = "gnodeb/ran_interface";
	public static final String GNODEB_VLAN = "gnodeb/vlan";

	// HLR
	public static final String HLR_DIMENSIONING = "hlr/dimensioning";
	public static final String HLR_DOCUMENTS = "hlr/documents";
	public static final String HLR_ADD_INFO = "hlr/addInfo";
	public static final String HLR_GENERAL = "hlr/" + AppConst.GENERAL;
	public static final String HLR = "hlr";
	public static final String INV_HLR = INV + "hlr/";
	public static final String INV_HLR_GENERAL = INV + "hlr/" + AppConst.GENERAL;
	public static final String HLR_TRLINK = "hlr/trLink";
	public static final String HLR_IP_CONFIGURATION = "hlr/ipConfiguration";
	public static final String HLR_PHYSICAL = "hlr/physical";
	public static final String HLR_RAN_INTERFACE_GENERAL = "hlr/ran_interface/" + AppConst.GENERAL;
	public static final String HLR_RAN_INTERFACE = "hlr/ran_interface";
	public static final String HLR_VLAN = "hlr/vlan";
	public static final String HLR_NETWORKING = "hlr/networking";

	// HQCERelation
	public static final String EDIT = "edit";
	public static final String HQCERELATION = "hqcerelation";
	public static final String HQCERELATION_EDIT = HQCERELATION + "/" + EDIT;
	public static final String STATIC_ELEMENT_HQCERELATION_EDIT = STATIC_ELEMENT + HQCERELATION_EDIT;

	// HSS
	public static final String HSS_PAGE_DIMENSIONING = "hss-page/dimensioning";
	public static final String HSS_PAGE_DOCUMENTS = "hss-page/documents";
	public static final String HSS_PAGE_ADD_INFO = "hss-page/addInfo";
	public static final String HSS_PAGE_GENERAL = "hss-page/" + AppConst.GENERAL;
	public static final String HSS_PAGE = "hss-page";
	public static final String INV_HSS_PAGE = INV + "hss-page/";
	public static final String INV_HSS_PAGE_GENERAL = INV + "hss-page/" + AppConst.GENERAL;
	public static final String HSS_PAGE_TRLINK = "hss-page/trLink";
	public static final String HSS_PAGE_IP_CONFIGURATION = "hss-page/ipConfiguration";
	public static final String HSS_PAGE_PHYSICAL = "hss-page/physical";
	public static final String HSS_PAGE_VLAN = "hss-page/vlan";
	public static final String HSS_PAGE_NETWORKING = "hss-page/networking";
	public static final String HSS = "hss";
	public static final String INV_HSS = INV + "hss";

	// Idu
	public static final String IDU_PAGE_DOCUMENTS = "idu-page/documents";
	public static final String IDU_PAGE_ADD_INFO = "idu-page/addInfo";
	public static final String IDU_PAGE_GENERAL = "idu-page/" + AppConst.GENERAL;
	public static final String IDU_PAGE = "idu-page";
	public static final String INV_IDU_PAGE = INV + "idu-page/";
	public static final String INV_IDU_PAGE_GENERAL = INV + "idu-page/" + AppConst.GENERAL;
	public static final String IDU_PAGE_TRLINK = "idu-page/trLink";
	public static final String IDU_PAGE_IP_CONFIGURATION = "idu-page/ipConfiguration";
	public static final String IDU_PAGE_PHYSICAL = "idu-page/physical";
	public static final String IDU_PAGE_RAN_INTERFACE_GENERAL = "idu-page/ran_interface/" + AppConst.GENERAL;
	public static final String IDU_PAGE_RAN_INTERFACE = "idu-page/ran_interface";
	public static final String IDU_PAGE_VLAN = "idu-page/vlan";
	public static final String IDU_PAGE_NETWORKING = "idu-page/networking";
	public static final String IDU = "idu";
	public static final String IDU_PAGE_NE_ASSOCIATION = "idu-page/ne-association";

	// internal link
	public static final String INTERNAL_LINK_ADD_INFO = "internal-link/addInfo";
	public static final String INTERNAL_LINK_GENERAL = "internal-link/" + AppConst.GENERAL;
	public static final String INTERNAL_LINK = "internal-link";
	public static final String INTERNAL_LINK_DOCUMENTS = "internal-link/documents";
	public static final String INTERNAL_LINK_PORT = "internal-link/port";
	public static final String INV_INTERNAL_LINK = INV + "internal-link/";

	// ip clocks
	public static final String IP_CLOCKS_ADD_INFO = "ip-clocks/addInfo";
	public static final String IP_CLOCKS_GENERAL = "ip-clocks/" + AppConst.GENERAL;
	public static final String INV_IP_CLOCKS = INV + "ip-clocks/";
	public static final String IP_CLOCKS_DOCUMENTS = "ip-clocks/documents";
	public static final String IPCLK = "ipclk";
	public static final String INV_IP_CLOCKS_GENERAL = INV + "ip-clocks/" + AppConst.GENERAL;
	public static final String IP_CLOCKS_TRLINK = "ip-clocks/trLink";
	public static final String IP_CLOCKS_IP_CONFIGURATION = "ip-clocks/ipConfiguration";
	public static final String IP_CLOCKS_PHYSICAL = "ip-clocks/physical";
	public static final String IP_CLOCKS_VLAN = "ip-clocks/vlan";

	// ip trunk
	public static final String IP_TRUNK = "iptrunk";
	public static final String STATIC_ELEMENT_IP_TRUNK_GENERAL = STATIC_ELEMENT + "iptrunk/" + AppConst.GENERAL;

	// lag
	public static final String LAG = "lag";
	public static final String STATIC_ELEMENT_LAG_GENERAL = STATIC_ELEMENT + "lag/" + AppConst.GENERAL;

	// lambda
	public static final String LAMBDA = "lambda";
	public static final String LAMBDA_GENERAL = "lambda/" + AppConst.GENERAL;

	// lambda route
	public static final String LAMBDA_ROUTE = "lambda-route";
	public static final String LAMBDA_ROUTE_GENERAL = "lambda-route/" + AppConst.GENERAL;
	public static final String LAMBDA_MAP = "lambda-route/map";

	// lambda service
	public static final String LAMBDA_SERVICE = "lambda-service";
	public static final String INV_LAMBDA_SERVICE = INV + "lambda-service/";
	public static final String LAMBDA_SERVICE_GENERAL = "lambda-service/" + AppConst.GENERAL;
	public static final String INV_LAMBDA_SERVICE_GENERAL = INV_LAMBDA_SERVICE + AppConst.GENERAL;

	// loop back
	public static final String LOOPBACK = "loopback";
	public static final String STATIC_ELEMENT_LOOPBACK_GENERAL = STATIC_ELEMENT + "loopback/" + AppConst.GENERAL;

	// mask
	public static final String MASKS_PAGE_ADD_INFO = "masks-page/addInfo";
	public static final String MASKS_PAGE_GENERAL = "masks-page/" + AppConst.GENERAL;
	public static final String INV_MASKS_PAGE = INV + "masks-page/";
	public static final String MASKS_PAGE_DOCUMENTS = "masks-page/documents";
	public static final String MASKS = "masks";
	public static final String INV_MASKS_PAGE_GENERAL = INV + "masks-page/" + AppConst.GENERAL;

	// mdu
	public static final String MDU_PAGE_LOGICAL_CONFIGURATION_COMAMND = "mdu-page/logical-configuration/command";
	public static final String MDU_PAGE_LOGICAL_CONFIGURATION = "mdu-page/logical-configuration";
	public static final String LOGICAL_CONFIGURATION_COMMAND = "logical-configuration/command";
	public static final String MDU_PAGE_ADD_INFO = "mdu-page/addInfo";
	public static final String MDU_PAGE_GENERAL = "mdu-page/" + AppConst.GENERAL;
	public static final String INV_MDU_PAGE = INV + "mdu-page/";
	public static final String MDU_PAGE_DOCUMENTS = "mdu-page/documents";
	public static final String MDU = "mdu";
	public static final String INV_MDU_PAGE_GENERAL = INV + "mdu-page/" + AppConst.GENERAL;
	public static final String MDU_PAGE_TRLINK = "mdu-page/trLink";
	public static final String MDU_PAGE_IP_CONFIGURATION = "mdu-page/ipConfiguration";
	public static final String MDU_PAGE_LOGICAL_CONFIGURATION_COMMAND = "mdu-page/logical-configuration/command";
	public static final String MDU_PAGE_NE_ASSOCIATION = "mdu-page/ne-association";
	public static final String MDU_PAGE_PHYSICAL = "mdu-page/physical";
	public static final String MDU_PAGE_VLAN = "mdu-page/vlan";

	// mfs
	public static final String MFS_PAGE_ADD_INFO = "mfs-page/addInfo";
	public static final String MFS_PAGE_GENERAL = "mfs-page/" + AppConst.GENERAL;
	public static final String INV_MFS_PAGE = INV + "mfs-page/";
	public static final String MFS_PAGE_DOCUMENTS = "mfs-page/documents";
	public static final String MFS = "mfs";
	public static final String INV_MFS_PAGE_GENERAL = INV + "mfs-page/" + AppConst.GENERAL;
	public static final String MFS_PAGE_TRLINK = "mfs-page/trLink";
	public static final String MFS_PAGE_IP_CONFIGURATION = "mfs-page/ipConfiguration";
	public static final String MFS_PAGE_PHYSICAL = "mfs-page/physical";
	public static final String MFS_PAGE_VLAN = "mfs/vlan";

	// mgw
	public static final String MGW_DIMENSIONING = "mgw/dimensioning";
	public static final String MGW_ADD_INFO = "mgw/addInfo";
	public static final String MGW_GENERAL = "mgw/" + AppConst.GENERAL;
	public static final String MGW_DOCUMENTS = "mgw/documents";
	public static final String MGW = "mgw";
	public static final String INV_MGW = INV + "mgw/";
	public static final String INV_MGW_GENERAL = INV + "mgw/" + AppConst.GENERAL;
	public static final String MGW_TRLINK = "mgw/trLink";
	public static final String MGW_IP_CONFIGURATION = "mgw/ipConfiguration";
	public static final String MGW_NETWORKING = "mgw/networking";
	public static final String MGW_PHYSICAL = "mgw/physical";
	public static final String MGW_RAN_INTERFACE_GENERAL = "mgw/ran_interface/" + AppConst.GENERAL;
	public static final String MGW_RAN_INTERFACE = "mgw/ran_interface";
	public static final String MGW_VLAN = "mgw/vlan";

	// misc traffic
	public static final String MISC_TRAFFIC_ADD_INFO = "misc-traffic/addInfo";
	public static final String MISC_TRAFFIC_GENERAL = "misc-traffic/" + AppConst.GENERAL;
	public static final String INV_MISC_TRAFFIC = INV + "misc-traffic/";
	public static final String MISC_TRAFFIC_DOCUMENTS = "misc-traffic/documents";
	public static final String MISC_TRAFFIC = "misc-traffic";
	public static final String INV_MISC_TRAFFIC_GENERAL = INV + "misc-traffic/" + AppConst.GENERAL;
	public static final String MISC_TRAFFIC_TRLINK = "misc-traffic/trLink";
	public static final String MISC_TRAFFIC_IP_CONFIGURATION = "misc-traffic/ipConfiguration";
	public static final String MISC_TRAFFIC_PHYSICAL = "misc-traffic/physical";
	public static final String MISC_TRAFFIC_ASSIGNEE_CIRCUITS = "misc-traffic/assignee-circuits";
	public static final String MISC_TRAFFIC_VLAN = "misc-traffic/vlan";

	// mme
	public static final String MME_ADD_INFO = "mme/addInfo";
	public static final String MME_GENERAL = "mme/" + AppConst.GENERAL;
	public static final String INV_MME = INV + "mme/";
	public static final String MME_DOCUMENTS = "mme/documents";
	public static final String MME = "mme";
	public static final String INV_MME_GENERAL = INV + "mme/" + AppConst.GENERAL;
	public static final String MME_TRLINK = "mme/trLink";
	public static final String MME_IP_CONFIGURATION = "mme/ipConfiguration";
	public static final String MME_NETWORKING = "mme/networking";
	public static final String MME_PHYSICAL = "mme/physical";
	public static final String MME_VLAN = "mme/vlan";

	// mp group
	public static final String MPGROUP = "mpgroup";
	public static final String STATIC_ELEMENT_MPGROUP_GENERAL = STATIC_ELEMENT + "mpgroup/" + AppConst.GENERAL;

	// msc
	public static final String MSC_DIMENSIONING = "msc/dimensioning";
	public static final String MSC_ADD_INFO = "msc/addInfo";
	public static final String MSC_GENERAL = "msc/" + AppConst.GENERAL;
	public static final String MSC_DOCUMENTS = "msc/documents";
	public static final String MSC = "msc";
	public static final String INV_MSC = INV + "msc/";
	public static final String INV_MSC_GENERAL = INV + "msc/" + AppConst.GENERAL;
	public static final String MSC_TRLINK = "msc/trLink";
	public static final String MSC_IP_CONFIGURATION = "msc/ipConfiguration";
	public static final String MSC_NETWORKING = "msc/networking";
	public static final String MSC_PHYSICAL = "msc/physical";
	public static final String MSC_RAN_INTERFACE_GENERAL = "msc/ran_interface/" + AppConst.GENERAL;
	public static final String MSC_RAN_INTERFACE = "msc/ran_interface";
	public static final String MSC_VLAN = "msc/vlan";

	// mss
	public static final String MSS_DIMENSIONING = "mss/dimensioning";
	public static final String MSS_ADD_INFO = "mss/addInfo";
	public static final String MSS_GENERAL = "mss/" + AppConst.GENERAL;
	public static final String INV_MSS = INV + "mss/";
	public static final String MSS_DOCUMENTS = "mss/documents";
	public static final String MSS = "mss";
	public static final String INV_MSS_GENERAL = INV + "mss/" + AppConst.GENERAL;
	public static final String MSS_TRLINK = "mss/trLink";
	public static final String MSS_IP_CONFIGURATION = "mss/ipConfiguration";
	public static final String MSS_MISCELLANEOUS = "mss/miscellaneous";
	public static final String MSS_NETWORKING = "mss/networking";
	public static final String MSS_PHYSICAL = "mss/physical";
	public static final String MSS_RAN_INTERFACE_GENERAL = "mss/ran_interface/" + AppConst.GENERAL;
	public static final String MSS_RAN_INTERFACE = "mss/ran_interface";
	public static final String MSS_VLAN = "mss/vlan";

	// mta
	public static final String MTA_ADD_INFO = "multi-technology-access-page/addInfo";
	public static final String MTA_GENERAL = "multi-technology-access-page/" + AppConst.GENERAL;
	public static final String INV_MTA = INV + "multi-technology-access-page/";
	public static final String MTA_DOCUMENTS = "multi-technology-access-page/documents";
	public static final String MTA = "mta";
	public static final String INV_MTA_GENERAL = INV + "multi-technology-access-page/" + AppConst.GENERAL;
	public static final String MTA_TRLINK = "multi-technology-access-page/trLink";
	public static final String MTA_IP_CONFIGURATION = "multi-technology-access-page/ipConfiguration";
	public static final String MTA_LOGICAL_CONFIGURATION = "multi-technology-access-page/logical-configuration";
	public static final String MTA_ROUTING = "multi-technology-access-page/routing";
	public static final String MTA_NE_ASSOCIATION = "multi-technology-access-page/ne-association";
	public static final String MTA_PHYSICAL = "multi-technology-access-page/physical";
	public static final String MTA_VLAN = "multi-technology-access-page/vlan";
	public static final String MTA_PAGE_LOGICAL_CONFIGURATION_COMMAND = "multi-technology-access-page/logical-configuration/command";

	public static final String EQUIPMENT_PREFERENCES = "equipment-preferences";
	public static final String NAMING_RULES = "naming-rules";
	public static final String VERSION_MANAGEMENT = "Version Management";

	// NodeB
	public static final String NODEB_DIMENSIONING = "nodeb/dimensioning";
	public static final String NODEB_ADD_INFO = "nodeb/addInfo";
	public static final String NODEB = "nodeb";
	public static final String INV_NODEB_GENERAL = INV + "nodeb/" + AppConst.GENERAL;
	public static final String INV_NODEB = INV + "nodeb/";
	public static final String NODEB_TRLINK = "nodeb/trLink";
	public static final String NODEB_IP_CONFIGURATION = "nodeb/ipConfiguration";
	public static final String NODEB_NETWORKING = "nodeb/networking";
	public static final String NODEB_GENERAL = "nodeb/" + AppConst.GENERAL;
	public static final String NODEB_DOCUMENTS = "nodeb/documents";
	public static final String NODEB_PHYSICAL = "nodeb/physical";
	public static final String NODEB_RAN_INTERFACE_GENERAL = "nodeb/ran_interface/" + AppConst.GENERAL;
	public static final String NODEB_RAN_INTERFACE = "nodeb/ran_interface";
	public static final String NODEB_ASSIGNEE_CIRCUITS = "nodeb/assignee-circuits";
	public static final String NODEB_CELLS_DOCUMENTS = "nodeb/cells/documents";
	public static final String NODEB_CELLS = "nodeb/cells";
	public static final String CELLS_GENERAL = "cells/" + AppConst.GENERAL;
	public static final String NODEB_VLAN = "nodeb/vlan";

	// Ont
	public static final String ONT_PAGE_LOGICAL_CONFIGURATION_COMMAND = "ont-page/logical-configuration/command";
	public static final String ONT_PAGE_LOGICAL_CONFIGURATION = "ont-page/logical-configuration";
	public static final String ONT_PAGE_ADD_INFO = "ont-page/addInfo";
	public static final String ONT_PAGE_GENERAL = "ont-page/" + AppConst.GENERAL;
	public static final String INV_ONT_PAGE = INV + "ont-page/";
	public static final String ONT_PAGE = "ont-page";
	public static final String INV_ONT_PAGE_GENERAL = INV + "ont-page/" + AppConst.GENERAL;
	public static final String ONT_PAGE_TRLINK = "ont-page/trLink";
	public static final String ONT_PAGE_IP_CONFIGURATION = "ont-page/ipConfiguration";
	public static final String ONT_PAGE_DOCUMENTS = "ont-page/documents";
	public static final String ONT_PAGE_PHYSICAL = "ont-page/physical";
	public static final String ONT_PAGE_VLAN = "ont-page/vlan";

	// optical splitter
	public static final String OPTICAL_SPLITTER_PAGE_ADD_INFO = "optical-splitter-page/addInfo";
	public static final String OPTICAL_SPLITTER_PAGE_GENERAL = "optical-splitter-page/" + AppConst.GENERAL;
	public static final String INV_OPTICAL_SPLITTER_PAGE = INV + "optical-splitter-page/";
	public static final String OPTICAL_SPLITTER_DOCUMENTS = "optical-splitter/documents";
	public static final String OPTICAL_SPLITTER = "optical-splitter";
	public static final String OPTICAL_SPLITTER_PAGE = "optical-splitter-page";
	public static final String INV_OPTICAL_SPLITTER_PAGE_GENERAL = INV + "optical-splitter-page/" + AppConst.GENERAL;
	public static final String OPTICAL_SPLITTER_PAGE_TRLINK = "optical-splitter-page/trLink";
	public static final String OPTICAL_SPLITTER_PAGE_IP_CONFIGURATION = "optical-splitter-page/ipConfiguration";
	public static final String OPTICAL_SPLITTER_PAGE_PHYSICAL = "optical-splitter-page/physical";
	public static final String OPTICAL_SPLITTER_PAGE_VLAN = "optical-splitter-page/vlan";

	// osp pathway
	public static final String OSP_PATHWAY_PAGE_ADD_INFO = "osp-pathway/addInfo";
	public static final String OSP_PATHWAY_PAGE_DOCUMENTS = "osp-pathway/documents";
	public static final String OSP_PATHWAY_PAGE_GENERAL = "osp-pathway/" + AppConst.GENERAL;
	public static final String INV_OSP_PATHWAY = INV + "osp-pathway/";
	public static final String OSP_PATHWAY = "osp-pathway";
	public static final String INV_OSP_PATHWAY_GENERAL = INV + "osp-pathway/" + AppConst.GENERAL;

	// Passive Category
	public static final String PASSIVE_CATEGORY = SETTINGS + "passive_category/";

	public static final String CATALOG_GENERAL = "catalog/" + AppConst.GENERAL;
	public static final String SETTINGS_PASSIVE_CATALOG = PASSIVE_CATEGORY + "catalog/";
	public static final String CATALOG = "catalog";
	public static final String SETTINGS_PASSIVE_CATALOG_GENERAL = PASSIVE_CATEGORY + "catalog/" + AppConst.GENERAL;

	public static final String NODE_GENERAL = "node/" + AppConst.GENERAL;
	public static final String SETTINGS_PASSIVE_NODE = PASSIVE_CATEGORY + "node/";
	public static final String NODE = "node";
	public static final String SETTINGS_PASSIVE_NODE_GENERAL = PASSIVE_CATEGORY + "node/" + AppConst.GENERAL;

	public static final String STATUS_CONFIGURATION_GENERAL = "status-configuration/" + AppConst.GENERAL;
	public static final String SETTINGS_PASSIVE_STATUS_CONFIGURATION = PASSIVE_CATEGORY + "status-configuration/";
	public static final String STATUS_CONFIGURATION = "status-configuration";
	public static final String SETTINGS_PASSIVE_STATUS_CONFIGURATION_GENERAL = PASSIVE_CATEGORY
			+ "status-configuration/" + AppConst.GENERAL;

	// Passive Catalog and Node
	public static final String PASSIVE_CATALOG_ADD_INFO = "passivecatalog/addInfo";
	public static final String PASSIVE_NODE_ADD_INFO = "passivenode/addInfo";

	public static final String PASSIVE_CATALOG = "passivecatalog";
	public static final String PASSIVE_NODE = "passivenode";

	public static final String INV_PASSIVE_CATALOG = INV + "passivecatalog/";
	public static final String INV_PASSIVE_NODE = INV + "passivenode/";

	public static final String INV_PASSIVE_CATALOG_GENERAL = INV + "passivecatalog/" + AppConst.GENERAL;
	public static final String INV_PASSIVE_NODE_GENERAL = INV + "passivenode/" + AppConst.GENERAL;

	public static final String INV_PASSIVE_CATALOG_CSV_IMPORT = INV + "passive-catalog/csvimport";
	public static final String INV_PASSIVE_NODE_CSV_IMPORT = INV + "passive-node/csvimport";

	public static final String PASSIVE_CATALOG_GENERAL = "passivecatalog/" + AppConst.GENERAL;
	public static final String PASSIVE_CATALOG_DOCUMENTS = "passivecatalog/documents";

	public static final String PASSIVE_NODE_ATTRIBUTES = "passivenode/attributes";
	public static final String STATIC_ELEMENT_PASSIVE_NODE = STATIC_ELEMENT + "passivenode/";
	public static final String PASSIVE_NODE_GENERAL = "passivenode/" + AppConst.GENERAL;
	public static final String PASSIVE_NODE_DOCUMENTS = "passivenode/documents";
	public static final String STATIC_ELEMENT_PASSIVE_NODE_ATTRIBUTES = STATIC_ELEMENT + "passivenode/attributes";

	// pgw
	public static final String PGW_DIMENSIONING = "pgw/dimensioning";
	public static final String PGW_ADD_INFO = "pgw/addInfo";
	public static final String PGW_GENERAL = "pgw/" + AppConst.GENERAL;
	public static final String PGW_DOCUMENTS = "pgw/documents";
	public static final String PGW = "pgw";
	public static final String INV_PGW = INV + "pgw/";
	public static final String INV_PGW_GENERAL = INV + "pgw/" + AppConst.GENERAL;
	public static final String PGW_TRLINK = "pgw/trLink";
	public static final String PGW_IP_CONFIGURATION = "pgw/ipConfiguration";
	public static final String PGW_NETWORKING = "pgw/networking";
	public static final String PGW_PHYSICAL = "pgw/physical";
	public static final String PGW_RAN_INTERFACE_GENERAL = "pgw/ran_interface/" + AppConst.GENERAL;
	public static final String PGW_RAN_INTERFACE = "pgw/ran_interface";
	public static final String PGW_VLAN = "pgw/vlan";

	// power budgeting
	public static final String POWER_BUDGETING = "powerBudgeting";
	public static final String STATIC_ELEMENT_POWER_BUDGETING_GENERAL = STATIC_ELEMENT + "powerBudgeting/"
			+ AppConst.GENERAL;

	// repeater
	public static final String REPEATER_PAGE_ADD_INFO = "repeater/addInfo";
	public static final String REPEATER = "repeater";
	public static final String INV_REPEATER = INV + "repeater/";
	public static final String INV_REPEATER_GENERAL = INV + "repeater/" + AppConst.GENERAL;
	public static final String REPEATER_PAGE_GENERAL = "repeater/" + AppConst.GENERAL;

	// ranbs
	public static final String RANBS_PAGE_DIMENSIONING = "ranbs_page/dimensioning";
	public static final String RANBS_PAGE_ADD_INFO = "ranbs_page/addInfo";
	public static final String RANBS_PAGE = "ranbs_page";
	public static final String RANBS_TRLINK = "ranbs_page/trLink";
	public static final String RANBS_IP_CONFIGURATION = "ranbs_page/ipconfiguration";
	public static final String INV_RANBS_GENERAL = INV + "ranbs_page/general";
	public static final String INV_RANBS = INV + "ranbs_page/";
	public static final String RANBS_NETWORKING = "ranbs_page/networking";
	public static final String RANBS_INVENTORY = "ranbs_page/inventory";
	public static final String RANBS_DOCUMENTS = "ranbs_page/documents";
	public static final String RANBS_GENERAL = "ranbs_page/" + AppConst.GENERAL;
	public static final String RANBS_RAN_INTERFACE_GENERAL = "ranbs_page/ran_interface/" + AppConst.GENERAL;
	public static final String RANBS_RAN_INTERFACE = "ranbs_page/ran_interface";
	public static final String RANBS_VLAN = "ranbs_page/vlan";

	// ran controller
	public static final String RANCONTROLLER_DIMENSIONING = "rancontroller/dimensioning";
	public static final String RANCONTROLLER_ADD_INFO = "rancontroller/addInfo";
	public static final String RANCONTROLLER = "rancontroller";
	public static final String RANCONTROLLER_TRLINK = "rancontroller/trLink";
	public static final String RANCONTROLLER_IP_CONFIGURATION = "rancontroller/ipconfiguration";
	public static final String INV_RANCONTROLLER_GENERAL = INV + "rancontroller/general";
	public static final String INV_RANCONTROLLER = INV + "rancontroller/";
	public static final String RANCONTROLLER_NETWORKING = "rancontroller/networking";
	public static final String RANCONTROLLER_PHYSICAL = "rancontroller/physical";
	public static final String RANCONTROLLER_DOCUMENTS = "rancontroller/documents";
	public static final String RANCONTROLLER_GENERAL = "rancontroller/" + AppConst.GENERAL;
	public static final String RANCONTROLLER_RAN_INTERFACE_GENERAL = "rancontroller/ran_interface/" + AppConst.GENERAL;
	public static final String RANCONTROLLER_RAN_INTERFACE = "rancontroller/ran_interface";
	public static final String RANCONTROLLER_VLAN = "rancontroller/vlan";

	// reserved vlan
	public static final String RESERVED_VLAN_INTERFACE = "reservedVlanInterface";

	// ring
	public static final String RING = "ring";
	public static final String STATIC_ELEMENT_RING_GENERAL = STATIC_ELEMENT + "ring/" + AppConst.GENERAL;

	// rnc
	public static final String RNC_DIMENSIONING = "rnc/dimensioning";
	public static final String RNC_ADD_INFO = "rnc/addInfo";
	public static final String RNC = "rnc";
	public static final String INV_RNC_GENERAL = INV + "rnc/general";
	public static final String INV_RNC = INV + "rnc/";
	public static final String RNC_TRLINK = "rnc/trLink";
	public static final String RNC_IP_CONFIGURATION = "rnc/ipConfiguration";
	public static final String RNC_NETWORKING = "rnc/networking";
	public static final String RNC_PHYSICAL = "rnc/physical";
	public static final String RNC_RAN_INTERFACE_GENERAL = "rnc/ran_interface/" + AppConst.GENERAL;
	public static final String RNC_RAN_INTERFACE = "rnc/ran_interface";
	public static final String RNC_GENERAL = "rnc/" + AppConst.GENERAL;
	public static final String RNC_DOCUMENTS = "rnc/documents";
	public static final String RNC_VLAN = "rnc/vlan";

	// router
	public static final String ROUTER_ADD_INFO = "router/addInfo";
	public static final String ROUTER_RESERVED_VLAN = "router/reservedvlan";
	public static final String ROUTER_GENERAL = "router/" + AppConst.GENERAL;
	public static final String INV_ROUTER = INV + "router/";
	public static final String ROUTER_DOCUMENTS = "router/documents";
	public static final String ROUTER = "router";
	public static final String INV_ROUTER_GENERAL = INV + "router/" + AppConst.GENERAL;
	public static final String ROUTER_TRLINK = "router/trLink";
	public static final String ROUTER_USED_VLAN = "router/usedvlan";
	public static final String ROUTER_IP_CONFIGURATION = "router/ipConfiguration";
	public static final String ROUTER_NE_ASSOCIATION = "router/ne-association";
	public static final String ROUTER_PHYSICAL = "router/physical";
	public static final String ROUTER_QOS = "router/qos";
	public static final String ROUTER_PAGE_LOGICAL_CONFIGURATION_COMMAND = "router-page/logical-configuration/command";
	public static final String ROUTER_PAGE_LOGICAL_CONFIGURATION = "router-page/logical-configuration";
	public static final String ROUTER_ROUTING = "router/routing";
	public static final String ROUTER_VLAN = "router/vlan";
	public static final String ROUTER_VPN = "router/vpn";
	public static final String ROUTER_L2_VPN = "l2-vpn";
	public static final String ROUTER_L3_VPN = "l3-vpn";

	// service interface
	public static final String SERVICE = "service";
	public static final String STATIC_ELEMENT_SERVICE_GENERAL = STATIC_ELEMENT + "service/" + AppConst.GENERAL;

	// service profile
	public static final String SERVICE_PROFILE = "serviceprofile";

	// sgsn
	public static final String SGSN_DIMENSIONING = "sgsn/dimensioning";
	public static final String SGSN_ADD_INFO = "sgsn/addInfo";
	public static final String SGSN_GENERAL = "sgsn/" + AppConst.GENERAL;
	public static final String INV_SGSN = INV + "sgsn/";
	public static final String SGSN_DOCUMENTS = "sgsn/documents";
	public static final String SGSN = "sgsn";
	public static final String INV_SGSN_GENERAL = INV + "sgsn/" + AppConst.GENERAL;
	public static final String SGSN_TRLINK = "sgsn/trLink";
	public static final String SGSN_IP_CONFIGURATION = "sgsn/ipConfiguration";
	public static final String SGSN_NETWORKING = "sgsn/networking";
	public static final String SGSN_PHYSICAL = "sgsn/physical";
	public static final String SGSN_RAN_INTERFACE_GENERAL = "sgsn/ran_interface/" + AppConst.GENERAL;
	public static final String SGSN_RAN_INTERFACE = "sgsn/ran_interface";
	public static final String SGSN_VLAN = "sgsn/vlan";

	// sgw
	public static final String SGW_DIMENSIONING = "sgw/dimensioning";
	public static final String SGW_ADD_INFO = "sgw/addInfo";
	public static final String SGW_DOCUMENTS = "sgw/documents";
	public static final String SGW = "sgw";
	public static final String INV_SGW = INV + "sgw/";
	public static final String INV_SGW_GENERAL = INV + "sgw/" + AppConst.GENERAL;
	public static final String SGW_GENERAL = "sgw/" + AppConst.GENERAL;
	public static final String SGW_TRLINK = "sgw/trLink";
	public static final String SGW_IP_CONFIGURATION = "sgw/ipConfiguration";
	public static final String SGW_NETWORKING = "sgw/networking";
	public static final String SGW_PHYSICAL = "sgw/physical";
	public static final String SGW_RAN_INTERFACE_GENERAL = "sgw/ran_interface/" + AppConst.GENERAL;
	public static final String SGW_RAN_INTERFACE = "sgw/ran_interface";
	public static final String SGW_VLAN = "sgw/vlan";

	// site history
	public static final String SITE_HISTORY = "site-history";

	// Smart Extension
	public static final String INV_SMART_EXTENSION_PAGE = INV + "smart-extension-page/";
	public static final String INV_SMART_EXTENSION_PAGE_GENERAL = INV + "smart-extension-page/" + AppConst.GENERAL;
	public static final String SMART_EXTENSION_PAGE_ADD_INFO = "smart-extension-page/addInfo";
	public static final String SMART_EXTENSION_PAGE_GENERAL = "smart-extension-page/" + AppConst.GENERAL;
	public static final String SMART_EXTENSION_PAGE_DOCUMENTS = "smart-extension-page/documents";
	public static final String SMART_EXTENSION = "smart-extension";
	public static final String SMART_EXTENSION_PAGE_TRLINK = "smart-extension-page/trLink";
	public static final String SMART_EXTENSION_PAGE_IP_CONFIGURATION = "smart-extension-page/ipConfiguration";
	public static final String SMART_EXTENSION_PAGE_PHYSICAL = "smart-extension-page/physical";
	public static final String SMART_EXTENSION_PAGE_VLAN = "smart-extension-page/vlan";

	// splice modules
	public static final String SPLICE_MODULES = "splice-modules";
	public static final String INV_SPLICE_MODULES_PAGE = INV + "splice-modules-page/";
	public static final String INV_SPLICE_MODULES_PAGE_GENERAL = INV + "splice-modules-page/" + AppConst.GENERAL;
	public static final String SPLICE_MODULES_PAGE_ADD_INFO = "splice-modules-page/addInfo";
	public static final String SPLICE_MODULES_PAGE_DOCUMENTS = "splice-modules-page/documents";
	public static final String SPLICE_MODULES_PAGE_GENERAL = "splice-modules-page/" + AppConst.GENERAL;

	// static element
	// kqi Ticket Management
	public static final String KQI_TICKET_MANAGEMENT_GENERAL = "kqiTicketManagement/" + AppConst.GENERAL;
	public static final String KQI_TICKET_MANAGEMENT = "kqiTicketManagement";
	public static final String STATIC_ELEMENT_KQI_TICKET_MANAGEMENT_GENERAL = STATIC_ELEMENT + "kqiTicketManagement/"
			+ AppConst.GENERAL;
	// adsl
	public static final String ADSL = "adsl";
	// customer service
	public static final String CUSTOMER_SERVICE = "customerservice";
	public static final String STATIC_ELEMENT_CUSTOMER_SERVICE_GENERAL = STATIC_ELEMENT + "customerservice/"
			+ AppConst.GENERAL;
	public static final String CUSTOMER_SERVICE_GENERAL = "customerservice/" + AppConst.GENERAL;
	// dhcpip
	public static final String DHCP_IP = "dhcpip";
	public static final String ILL = "ill";
	// network service provisioning
	public static final String NETWORK_SERVICE_PROVISIONING_GENERAL = "networkserviceprovisioning/" + AppConst.GENERAL;
	public static final String NETWORK_SERVICE_PROVISIONING = "networkserviceprovisioning";
	public static final String STATIC_ELEMENT_NETWORK_SERVICE_PROVISIONING_GENERAL = STATIC_ELEMENT
			+ "networkserviceprovisioning/" + AppConst.GENERAL;
	public static final String STATIC_ELEMENT_NETWORK_SERVICE_PROVISIONING = STATIC_ELEMENT
			+ "networkserviceprovisioning/";
	// ip data
	public static final String IP_DATA_SEARCH = "ip-data-search";
	public static final String IP_DATA_V6_SEARCH = "ip-data-v6-search";
	public static final String IP_DATA_V6 = "ip-data-v6";
	public static final String IP_DATA_V4 = "ip-data-v4";
	// ip pool
	public static final String IP_POOL = "ip-pool";
	// ip range
	public static final String IP_RANGE = "ip-range";
	// ngooss
	public static final String NGOOSS = "ngooss";
	// public ip prefix
	public static final String PUBLIC_IP_PREFIX = "public-ip-prefix";

	// system
	public static final String SYSTEM = "system";
	public static final String STATIC_ELEMENT_SYSTEM_GENERAL = STATIC_ELEMENT + "system/" + AppConst.GENERAL;

	// system preferences
	public static final String SYSTEM_PREFERENCES_GENERAL = "system-preferences/" + AppConst.GENERAL;

	// tracking info
	public static final String TRACKING_INFO_ADD_INFO = "tracking-info/addInfo";
	public static final String TRACKING_INFO = "tracking-info";
	public static final String TRACKING_INFO_GENERAL = "tracking-info/" + AppConst.GENERAL;
	public static final String INV_TRACKING_INFO_GENERAL = INV + "tracking-info/" + AppConst.GENERAL;
	public static final String INV_TRACKING_INFO = INV + "tracking-info/";
	public static final String TRACKING_INFO_GENERAL_STATIC = "tracking-info/general";

	// 3G LAC
	public static final String THREEGLAC_ADD_INFO = "threeglac/addInfo";
	public static final String THREEGLAC_GENERAL = "threeglac/" + AppConst.GENERAL;
	public static final String INV_THREEGLAC = INV + "threeglac/";
	public static final String THREEGLAC = "threeglac";
	public static final String INV_THREEGLAC_GENERAL = INV + "threeglac/" + AppConst.GENERAL;
	public static final String THREEGLAC_THREEG_CELL = "threeglac/threegcell";
	public static final String THREEGLAC_SAC = "threeglac/sac";

	// 3G RAC
	public static final String THREEGRAC_ADD_INFO = "threegrac/addInfo";
	public static final String THREEGRAC_GENERAL = "threegrac/" + AppConst.GENERAL;
	public static final String INV_THREEGRAC = INV + "threegrac/";
	public static final String THREEGRAC = "threegrac";
	public static final String INV_THREEGRAC_GENERAL = INV + "threegrac/" + AppConst.GENERAL;
	public static final String THREEGRAC_THREEG_CELL = "threegrac/threegcell";
	public static final String THREEGRAC_SAC = "threegrac/sac";

	// transmission link
	public static final String INV_TRANSMISSION_LINK = INV + "tr-link/";
	public static final String INV_TRANSMISSION_LINK_GENERAL = INV + "tr-link/" + AppConst.GENERAL;
	public static final String TR_LINK_ADD_INFO = "tr-link/addInfo";
	public static final String TR_LINK_DOCUMENTS = "tr-link/documents";
	public static final String TR_LINK_IMPORTS = "tr-link/csvimport";
	public static final String TR_LINK = "trLink";
	public static final String TR_LINK_PORT = "tr-Link/port";
	public static final String TR_LINK_GENERAL = "tr-link/" + AppConst.GENERAL;

	// trau
	public static final String INV_TRAU = INV + "trau/";
	public static final String TRAU_PAGE_ADD_INFO = "trau-page/addInfo";
	public static final String TRAU_PAGE_GENERAL = "trau-page/" + AppConst.GENERAL;
	public static final String INV_TRAU_PAGE = INV + "trau-page/";
	public static final String TRAU_PAGE_DOCUMENTS = "trau-page/documents";
	public static final String TRAU_PAGE = "trau-page";
	public static final String INV_TRAU_PAGE_GENERAL = INV + "trau-page/" + AppConst.GENERAL;
	public static final String TRAU_PAGE_TRLINK = "trau-page/trLink";
	public static final String TRAU_PAGE_IP_CONFIGURATION = "trau-page/ipConfiguration";
	public static final String TRAU_PAGE_PHYSICAL = "trau-page/physical";
	public static final String TRAU_PAGE_VLAN = "trau-page/vlan";

	// trau board
	public static final String TRAU_BOARD_PAGE_ADD_INFO = "trau-board-page/addInfo";
	public static final String TRAU_BOARD_PAGE_GENERAL = "trau-board-page/" + AppConst.GENERAL;
	public static final String INV_TRAU_BOARD_PAGE = INV + "trau-board-page/";
	public static final String TRAU_BOARD_PAGE_DOCUMENTS = "trau-board-page/documents";
	public static final String TRAU_BOARD = "trau-board";
	public static final String INV_TRAU_BOARD_PAGE_GENERAL = INV + "trau-board-page/" + AppConst.GENERAL;
	public static final String TRAU_BOARD_PAGE_TRLINK = "trau-board-page/trLink";
	public static final String TRAU_BOARD_PAGE_IP_CONFIGURATION = "trau-board-page/ipConfiguration";
	public static final String TRAU_BOARD_PAGE_PHYSICAL = "trau-board-page/physical";
	public static final String TRAU_BOARD_PAGE_VLAN = "trau-board-page/vlan";
	public static final String INV_TRAU_BOARD = INV + "trau-board/";

	// tunnel
	public static final String TUNNEL = "tunnel";
	public static final String STATIC_ELEMENT_TUNNEL_GENERAL = STATIC_ELEMENT + "tunnel/" + AppConst.GENERAL;

	// 2G LAC
	public static final String TWOGLAC_GSM_CELL = "twoglac/gsmcell";
	public static final String TWOGLAC_ADD_INFO = "twoglac/addInfo";
	public static final String TWOGLAC_GENERAL = "twoglac/" + AppConst.GENERAL;
	public static final String INV_TWOGLAC = INV + "twoglac/";
	public static final String TWOGLAC = "twoglac";
	public static final String INV_TWOGLAC_GENERAL = INV + "twoglac/" + AppConst.GENERAL;

	// 2G RAC
	public static final String TWOGRAC_GSM_CELL = "twograc/gsmcell";
	public static final String TWOGRAC_ADD_INFO = "twograc/addInfo";
	public static final String TWOGRAC_GENERAL = "twograc/" + AppConst.GENERAL;
	public static final String INV_TWOGRAC = INV + "twograc/";
	public static final String TWOGRAC = "twograc";
	public static final String INV_TWOGRAC_GENERAL = INV + "twograc/" + AppConst.GENERAL;

	// virutal ethernet
	public static final String VIRTUAL_ETHERNET = "virtualEthernet";
	public static final String STATIC_ELEMENT_VIRTUAL_ETHERNET_GENERAL = STATIC_ELEMENT + "virtualEthernet/"
			+ AppConst.GENERAL;

	// vlan
	public static final String VLAN_INTERFACE = "vlanInterface";
	public static final String VI_VLAN_INTERFACE = "vi_vlanInterface";
	public static final String STATIC_ELEMENT_VLAN_INTERFACE_GENERAL = STATIC_ELEMENT + "vlanInterface/"
			+ AppConst.GENERAL;
	// vpn
	public static final String VPN_ADD_INFO = "vpn/addInfo";
	public static final String VPN_GENERAL = "vpn/" + AppConst.GENERAL;
	public static final String VPN_SITE = "vpn/site";
	public static final String VPN = "vpn";
	public static final String INV_VPN_SITE = INV + "vpn/site";
	public static final String INV_VPN_GENERAL = INV + "vpn/" + AppConst.GENERAL;
	public static final String INV_VPN = INV + "vpn/";

	// wdm
	public static final String INV_WDM = INV + "wdm/";
	public static final String WDM_PAGE_ADD_INFO = "wdm-page/addInfo";
	public static final String WDM_PAGE_TRLINK = "wdm-page/trLink";
	public static final String WDM_PAGE_GENERAL = "wdm-page/" + AppConst.GENERAL;
	public static final String INV_WDM_PAGE = INV + "wdm-page/";
	public static final String WDM_PAGE_DOCUMENTS = "wdm-page/documents";
	public static final String WDM = "wdm";
	public static final String INV_WDM_PAGE_GENERAL = INV + "wdm-page/" + AppConst.GENERAL;
	public static final String WDM_PAGE_IP_CONFIGURATION = "wdm-page/ipConfiguration";
	public static final String WDM_PAGE_NE_ASSOCIATION = "wdm-page/ne-association";
	public static final String WDM_PAGE_PHYSICAL = "wdm-page/physical";
	public static final String WDM_PAGE_VLAN = "wdm-page/vlan";
	public static final String WDM_PAGE_LAMBDA_ROUTES = "wdm-page/lambdaRoutes";
	public static final String WDM_PAGE_ADD_LAMBDA_SERVICE = "wdm-page/addLambdaService";


	// Location
	public static final String SITE = "site";
	public static final String SITE_MISCELLANEOUS = SITE + "/miscellaneous";
	public static final String EXCHANGE = "exchange";
	public static final String SITE_MILESTONES = "siteMilestone";
	public static final String SITE_COMPONENT = "site-component";
	public static final String SITE_POWER_COOLING = "site-power-cooling";
	public static final String SITE_TRLINK = "site/trLink";
	public static final String SITE_SITE_COMPONENT = "site/siteComponent";
	public static final String SITE_PHYSICAL = "site/physical";
	public static final String SITE_ADDINFO = "site/addInfo";
	public static final String SITE_DOCUMENTS = "site/documents";
	public static final String SITE_OVERLAPPING = "site/overlapping";

	// zone
	public static final String ZONE = "zone";
	public static final String INV_ZONE = INV + ZONE + "/";
	public static final String INV_ZONE_GENERAL = INV_ZONE + AppConst.GENERAL;
	public static final String ZONE_GENERAL = ZONE + "/" + AppConst.GENERAL;
	public static final String ZONE_ADD_INFO = ZONE + "/addInfo";
	// ethernet trunk
	public static final String STATIC_ELEMENT_ETHERNET_TRUNK_GENERAL = STATIC_ELEMENT + "ethernetTrunk/"
			+ AppConst.GENERAL;

	// XDSL Box
	public static final String XDSL_BOX_PAGE_ADD_INFO = "xdsl-box-page/addInfo";
	public static final String XDSL_BOX_PAGE_TRLINK = "xdsl-box-page/trLink";
	public static final String XDSL_BOX_PAGE_GENERAL = "xdsl-box-page/" + AppConst.GENERAL;
	public static final String INV_XDSL_BOX_PAGE = INV + "xdsl-box-page/";
	public static final String XDSL_BOX_PAGE_DOCUMENTS = "xdsl-box-page/documents";
	public static final String XDSL_BOX = "xdsl-box";
	public static final String XDSL_BOX_PAGE = "xdsl-box-page";
	public static final String INV_XDSL_BOX_PAGE_GENERAL = INV + "xdsl-box-page/" + AppConst.GENERAL;
	public static final String XDSL_BOX_PAGE_IP_CONFIGURATION = "xdsl-box-page/ipConfiguration";
	public static final String XDSL_BOX_PAGE_PHYSICAL = "xdsl-box-page/physical";
	public static final String XDSL_BOX_PAGE_VLAN = "xdsl-box-page/vlan";

	// XDSL Splitter
	public static final String XDSL_SPLITTER_PAGE_ADD_INFO = "xdsl-splitter/addInfo";
	public static final String XDSL_SPLITTER_PAGE_TRLINK = "xdsl-splitter/trLink";
	public static final String XDSL_SPLITTER_PAGE_GENERAL = "xdsl-splitter/" + AppConst.GENERAL;
	public static final String INV_XDSL_SPLITTER_PAGE = INV + "xdsl-splitter/";
	public static final String XDSL_SPLITTER_PAGE_DOCUMENTS = "xdsl-splitter/documents";
	public static final String XDSL_SPLITTER = "xdsl-splitter";
	public static final String INV_XDSL_SPLITTER_PAGE_GENERAL = INV + "xdsl-splitter/" + AppConst.GENERAL;
	public static final String XDSL_SPLITTER_PAGE_IP_CONFIGURATION = "xdsl-splitter/ipConfiguration";
	public static final String XDSL_SPLITTER_PAGE_PHYSICAL = "xdsl-splitter/physical";
	public static final String XDSL_SPLITTER_PAGE_VLAN = "xdsl-splitter/vlan";

	// Physical Configuration
	public static final String PHYSICAL_CONFIGURATION = "physical_configuration";
	public static final String CABINET = "cabinet";
	public static final String SHELF = "shelf";
	public static final String BOARD = "board";
	public static final String PORT = "port";
	public static final String INTERFACE = "interface";
	public static final String BOARD_OCCUPANCY = "board-occupancy";
	public static final String PORT_CONNECTIONS = "port_connections";

	// Reporting
	public static final String ELEMENT_ADDITIONAL_INFORMATION = "additional-information";

	// ISIS report
	public static final String ISIS_REPORT = "isis-report";

	// access list ip extended
	public static final String ACCESS_LIST_IP_EXTENDED = "access-list-ip-extended";

	public static final String STATUS_CONFIG = "status_config";
	public static final String NEP_STATUS_ATTRIBUTE_CONFIG = "nep-status-attribute-config";
	public static final String TEMPLATES = "templates";
	public static final String ELEMENT_STATUS = "element_status";
	public static final String PASSIVECATEGORY = "passive_category";
	public static final String ELEMENTS_STATUS = "elements-status";

	public static final String DEVICE_MANAGEMENT_IMPORT = DEVICE_IPMANAGEMENT + "/csvimport";

	// PcuCard
	public static final String PCU_CARD = "pcu_card";

	// GNODEB
	public static final String GNODEB_IMPORT = "gnodeb/csvimport";
	// TrLink
	public static final String TR_LINK_HISTORY = "tr-link-history-report";
	// Configured Ring
	public static final String CONFIGURED_RING_HISTORY = "configured-ring-history-report";
	// network elements
	public static final String NETWORK_ELEMENTS_HISTORY = "network-elements-history-report";
	// bts demands
	public static final String BTS_DEMANDS_REPORT = "bts-demands-report";
	public static final String BTS_AGGREGATED_DEMANDS_REPORT = "bts-aggregated-demands-report";
	public static final String MULTI_PLEXING_RADIO_REPORT = "muxRadio";
	public static final String MULTI_PLEXING_RADIO_IMPORT = "muxRadio/csvimport";
	public static final String ROUTE_HOPS_CHECK_REPORT = "route-hops-check-report";
	public static final String NON_ROUTED_SITE_REPORT = "non-routed-site-report";
	public static final String NODESROUTES = "nodesRoutes";
	// ELineHistory
	public static final String E_LINE_HISTORY = "e-line-history-report";
	// SiteComponent
	public static final String SITE_COMPONENT_PAGE_IMPORT = "site_component_page/csvimport";
	public static final String SITE_COMPONENT_PAGE = "site_component_page";
	// vlan import
	public static final String L2_VLAN_INTERFACE_IMPORT = "vi_vlanInterface/l2csvimport";
	public static final String L3_VLAN_INTERFACE_IMPORT = "vi_vlanInterface/l3csvimport";

	// Rsvp
	public static final String RSVP_IMPORT = "rsvp/csvimport";
	public static final String VI_SERVICE_IMPORT = "service/csvimport";
	public static final String VI_ETHERNET_TRUNK_IMPORT = "ethernet-trunk/csvimport";
	public static final String VI_IP_TRUNK_IMPORT = "iptrunk/csvimport";
	public static final String VI_LAG_IMPORT = "lag/csvimport";
	public static final String VI_MGGROUP_IMPORT = "mggroup/csvimport";
	public static final String VI_GLOBALMGGROUP_IMPORT = "globalmpgroup/csvimport";
	public static final String VI_CPOS_TRUNK_IMPORT = "cpostrunk/csvimport";
	public static final String VI_PORT_CHANEL_IMPORT = "portchannel/csvimport";
	public static final String RING_INTERFACE_IMPORT = "ringInterface/csvimport";
	public static final String VI_TUNNEL_IMPORT = "tunnel/csvimport";
	public static final String RSVP = "rsvp";
	public static final String VI_LOOPBACK_IMPORT = "loopback/csvimport";
	public static final String VI_VIRTUAL_ETHERNET_IMPORT = "virtualEthernet/csvimport";
	// Hsrp
	public static final String HSRP_IMPORT = "hsrp/csvimport";
	public static final String HSRP = "hsrp";
	public static final String NODE_TRAFFIC = "nodeTraffic";

	public static final String TRLINKROUTES = "trlinkroutes";

	// failure impact analysis
	public static final String FAILURE_IMPACT_ANALYSIS = "/failure-impact-analysis";
	public static final String IDU_FAILURE_IMPACT_ANALYSIS = IDU_PAGE + FAILURE_IMPACT_ANALYSIS;
	public static final String ADM_FAILURE_IMPACT_ANALYSIS = ADM_PAGE + FAILURE_IMPACT_ANALYSIS;
	public static final String ONT_FAILURE_IMPACT_ANALYSIS = ONT_PAGE + FAILURE_IMPACT_ANALYSIS;
	public static final String MTA_FAILURE_IMPACT_ANALYSIS = MTA + FAILURE_IMPACT_ANALYSIS;
	public static final String ROUTER_NE_FAILURE_IMPACT_ANALYSIS = ROUTER + FAILURE_IMPACT_ANALYSIS;
	public static final String CORE_ELEMENT_NE_FAILURE_IMPACT_ANALYSIS = CORE_ELEMENT + FAILURE_IMPACT_ANALYSIS;
	public static final String GGSN_NE_FAILURE_IMPACT_ANALYSIS = GGSN + FAILURE_IMPACT_ANALYSIS;
	public static final String MGW_NE_FAILURE_IMPACT_ANALYSIS = MGW + FAILURE_IMPACT_ANALYSIS;
	public static final String MME_NE_FAILURE_IMPACT_ANALYSIS = MME + FAILURE_IMPACT_ANALYSIS;
	public static final String MSS_NE_FAILURE_IMPACT_ANALYSIS = MSS + FAILURE_IMPACT_ANALYSIS;
	public static final String OPTICAL_SPLITTER_NE_FAILURE_IMPACT_ANALYSIS = OPTICAL_SPLITTER_PAGE
			+ FAILURE_IMPACT_ANALYSIS;
	public static final String RNC_NE_FAILURE_IMPACT_ANALYSIS = RNC + FAILURE_IMPACT_ANALYSIS;
	public static final String SGSN_NE_FAILURE_IMPACT_ANALYSIS = SGSN + FAILURE_IMPACT_ANALYSIS;
	public static final String SGW_NE_FAILURE_IMPACT_ANALYSIS = SGW + FAILURE_IMPACT_ANALYSIS;
	public static final String SRAN_CONTROLLER_NE_FAILURE_IMPACT_ANALYSIS = RANCONTROLLER + FAILURE_IMPACT_ANALYSIS;
	public static final String XDSL_BOX_NE_FAILURE_IMPACT_ANALYSIS = XDSL_BOX_PAGE + FAILURE_IMPACT_ANALYSIS;
	public static final String XDSL_SPLITTER_NE_FAILURE_IMPACT_ANALYSIS = XDSL_SPLITTER + FAILURE_IMPACT_ANALYSIS;
	public static final String SITE_FAILURE_IMPACT_ANALYSIS = SITE + FAILURE_IMPACT_ANALYSIS;
	public static final String TR_LINK_FAILURE_IMPACT_ANALYSIS = "tr-link" + FAILURE_IMPACT_ANALYSIS;

	// Neighbor Record
	public static final String NEIGHBOR_RECOED_IMPORT = "neighbor-record/csvimport";
	public static final String NEIGHBOR_RECORD = "neighbor-record";

	public static final String TRAFFIC_REPORT = "tunnel-traffic";

	public static final String TUNNEL_WO_PHYSICAL = "tunnel-without-physical";

	// IP Routing Table Record
	public static final String IP_ROUTING_TABLE_RECORD_IMPORT = "ip-routing-table-record/csvimport";
	public static final String IP_ROUTING_TABLE_RECORD = "ip-routing-table-record";
	public static final String ROUTING_TABLE_PROTOCOL = "routing-table-protocol";

	// Capacity Planning Info
	public static final String CAPACITY_PLANNING_INFO_IMPORT = "capacity-planning-info/csvimport";
	public static final String CPACITY_PLANINNG_INFO_CONTAINER = "capacity-planning-info-container";
	public static final String CPACITY_PLANINNG_INFO = "capacity-planning-info";
	public static final String CPACITY_PLANINNG_INFO_CONTAINER_GENERAL = "capacity-planning-info-container/general";
	public static final String INV_CPACITY_PLANINNG_INFO_CONTAINER = INV + CPACITY_PLANINNG_INFO_CONTAINER;
	public static final String INV_CPACITY_PLANINNG_INFO_CONTAINER_GENERAL = INV + CPACITY_PLANINNG_INFO_CONTAINER_GENERAL;

	// Capacity Planning Info
	public static final String PROBE_IMPORT = "probe/csvimport";
	public static final String PROBE_CONTAINER = "probe-container";
	public static final String PROBE = "probe";

	// Ericsson Terminal Far End ID
	public static final String ERICCSON_TERMINAL_IMPORT = "ericsson-terminal/csvimport";
	public static final String ERICCSON_TERMINAL_CONTAINER = "ericsson-terminal-container";
	public static final String ERICCSON_TERMINAL = "ericsson-terminal";

	// Interface Configuration
	public static final String INTERFACE_CONFIGURATION_IMPORT = "interface-configuration/csvimport";
	public static final String INTERFACE_CONFIGURATION_CONTAINER = "interface-configuration-container";
	public static final String INTERFACE_CONFIGURATION = "interface-configuration";

	// Site Warehouse Association
	public static final String SITE_WAREHOUSE_ASSOCIATION_IMPORT = "site-warehouse-association/csvimport";
	public static final String SITE_WAREHOUSE_ASSOCIATION_CONTAINER = "site-warehouse-association-container";
	public static final String SITE_WAREHOUSE_ASSOCIATION = "site-warehouse-association";

	// Custom NE Association
	public static final String CUSTOM_NE_ASSOCIATION_IMPORT = "custom-ne-association/csvimport";
	public static final String CUSTOM_NE_ASSOCIATION_CONTAINER = "custom-ne-association-container";
	public static final String CUSTOM_NE_ASSOCIATION = "custom-ne-association";

	// PHYSICAL CONFIGURATION
	public static final String PHYSICAL_CONFIGURATION_IMPORT = "physical-configuration/csvimport";

	// Passive Element Group
	public static final String GROUP_IMPORT = "group/csvimport";
	public static final String GROUP_CONTAINER = "group-container";
	public static final String GROUP = "group";

	// Category
	public static final String CATEGORY_PAGE_IMPORT = "category_page/csvimport";

	// Operator
	public static final String OPERATOR_IMPORT = "operator/csvimport";

	// AUTO IMPORTER REPORTS
	public static final String AUTO_IMPORTER_REPORTS = "auto_importer_reports";
	public static final String AUTO_IMPORTER_REPORT_PAGE = "auto_importer_reports/general";
	// Version
	public static final String INV_VERSION = INV + "version/";
	public static final String INV_VERSION_GENERAL = INV + "version/" + AppConst.GENERAL;
	public static final String FIBER_DISTRIBUTION_MATRIX_CONNECTION_CONFIGURE_ODF = "inv/fiber-distribution-frame/matrix-connection/configure-odf";
	public static final String COPPER_DISTRIBUTION_MATRIX_CONNECTION_CONFIGURE_MDF ="inv/copper-distribution-frame/matrix-connection/configure-mdf";
}
