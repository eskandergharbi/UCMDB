package com.nettom.ace.ucmdb.ui;

import java.util.HashMap;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class UcmdbActionConst {
	public static final String FIBER_DISTRIBUTION_FRAME_MATRIX_CONNECTION =  "fiber_distribution_frame_matrix_connection";
	public static final String DELETE = "delete";
	public static final String UPDATE = "update";
	public static final String CREATE = "create";
	public static final String REPORT = "report";
	public static final String EXPORT = "export";
	public static final String PHYSICAL_CONFIGURATION = "physical_configuration";

	// In the Manage Document
	public static final String CREATE_FOLDER = "createFolder";
	public static final String ADD = "add";
	public static final String VIEW = "view";
	public static final String DOWNLOAD = "download";
	public static final String IMPORT = "import";

	public static final String SITE_SHOW_REPORT = "SITE_SHOW_REPORT";
	public static final String CREATE_SITE = "CREATE_SITE";
	public static final String EDIT_SITE = "EDIT_SITE";
	public static final String DELETE_SITE = "DELETE_SITE";
	public static final String EXPORT_SITE = "EXPORT_SITE";
	public static final String ZONE_SHOW_REPORT = "ZONE_SHOW_REPORT";
	public static final String CREATE_ZONE = "CREATE_ZONE";
	public static final String EDIT_ZONE = "EDIT_ZONE";
	public static final String DELETE_ZONE = "DELETE_ZONE";
	public static final String EXPORT_ZONE = "EXPORT_ZONE";
	public static final String BTS_SHOW_REPORT = "BTS_SHOW_REPORT";
	public static final String CREATE_BTS = "CREATE_BTS";
	public static final String EDIT_BTS = "EDIT_BTS";
	public static final String DELETE_BTS = "DELETE_BTS";
	public static final String EXPORT_BTS = "EXPORT_BTS";
	public static final String SHOW_PHYSICAL_CONFIGURATION_BTS = "SHOW_PHYSICAL_CONFIGURATION_BTS";
	public static final String NODEB_SHOW_REPORT = "NODEB_SHOW_REPORT";
	public static final String CREATE_NODEB = "CREATE_NODEB";
	public static final String EDIT_NODEB = "EDIT_NODEB";
	public static final String DELETE_NODEB = "DELETE_NODEB";
	public static final String EXPORT_NODEB = "EXPORT_NODEB";
	public static final String SHOW_PHYSICAL_CONFIGURATION_NODEB = "SHOW_PHYSICAL_CONFIGURATION_NODEB";
	public static final String ENODEB_SHOW_REPORT = "ENODEB_SHOW_REPORT";
	public static final String CREATE_ENODEB = "CREATE_ENODEB";
	public static final String EDIT_ENODEB = "EDIT_ENODEB";
	public static final String DELETE_ENODEB = "DELETE_ENODEB";
	public static final String EXPORT_ENODEB = "EXPORT_ENODEB";
	public static final String SHOW_PHYSICAL_CONFIGURATION_ENODEB = "SHOW_PHYSICAL_CONFIGURATION_ENODEB";
	public static final String BSC_SHOW_REPORT = "BSC_SHOW_REPORT";
	public static final String CREATE_BSC = "CREATE_BSC";
	public static final String EDIT_BSC = "EDIT_BSC";
	public static final String DELETE_BSC = "DELETE_BSC";
	public static final String EXPORT_BSC = "EXPORT_BSC";
	public static final String SHOW_PHYSICAL_CONFIGURATION_BSC = "SHOW_PHYSICAL_CONFIGURATION_BSC";
	public static final String RAN_BS_SHOW_REPORT = "RAN_BS_SHOW_REPORT";
	public static final String CREATE_RAN_BS = "CREATE_RAN_BS";
	public static final String EDIT_RAN_BS = "EDIT_RAN_BS";
	public static final String DELETE_RAN_BS = "DELETE_RAN_BS";
	public static final String EXPORT_RAN_BS = "EXPORT_RAN_BS";
	public static final String SHOW_PHYSICAL_CONFIGURATION_RAN_BS = "SHOW_PHYSICAL_CONFIGURATION_RAN_BS";
	public static final String RNC_SHOW_REPORT = "RNC_SHOW_REPORT";
	public static final String CREATE_RNC = "CREATE_RNC";
	public static final String EDIT_RNC = "EDIT_RNC";
	public static final String DELETE_RNC = "DELETE_RNC";
	public static final String EXPORT_RNC = "EXPORT_RNC";
	public static final String SHOW_PHYSICAL_CONFIGURATION_RNC = "SHOW_PHYSICAL_CONFIGURATION_RNC";
	public static final String RAN_CONTROLLER_SHOW_REPORT = "RAN_CONTROLLER_SHOW_REPORT";
	public static final String CREATE_RAN_CONTROLLER = "CREATE_RAN_CONTROLLER";
	public static final String EDIT_RAN_CONTROLLER = "EDIT_RAN_CONTROLLER";
	public static final String DELETE_RAN_CONTROLLER = "DELETE_RAN_CONTROLLER";
	public static final String EXPORT_RAN_CONTROLLER = "EXPORT_RAN_CONTROLLER";
	public static final String SHOW_PHYSICAL_CONFIGURATION_RAN_CONTROLLER = "SHOW_PHYSICAL_CONFIGURATION_RAN_CONTROLLER";
	public static final String GNODEB_SHOW_REPORT = "GNODEB_SHOW_REPORT";
	public static final String CREATE_GNODEB = "CREATE_GNODEB";
	public static final String EDIT_GNODEB = "EDIT_GNODEB";
	public static final String DELETE_GNODEB = "DELETE_GNODEB";
	public static final String EXPORT_GNODEB = "EXPORT_GNODEB";
	public static final String SHOW_PHYSICAL_CONFIGURATION_GNODEB = "SHOW_PHYSICAL_CONFIGURATION_GNODEB";
	public static final String TWOG_LAC_SHOW_REPORT = "TWOG_LAC_SHOW_REPORT";
	public static final String CREATE_TWOG_LAC = "CREATE_TWOG_LAC";
	public static final String EDIT_TWOG_LAC = "EDIT_TWOG_LAC";
	public static final String DELETE_TWOG_LAC = "DELETE_TWOG_LAC";
	public static final String EXPORT_TWOG_LAC = "EXPORT_TWOG_LAC";
	public static final String THREEG_LAC_SHOW_REPORT = "THREEG_LAC_SHOW_REPORT";
	public static final String CREATE_THREEG_LAC = "CREATE_THREEG_LAC";
	public static final String EDIT_THREEG_LAC = "EDIT_THREEG_LAC";
	public static final String DELETE_THREEG_LAC = "DELETE_THREEG_LAC";
	public static final String EXPORT_THREEG_LAC = "EXPORT_THREEG_LAC";
	public static final String TWOG_RAC_SHOW_REPORT = "TWOG_RAC_SHOW_REPORT";
	public static final String CREATE_TWOG_RAC = "CREATE_TWOG_RAC";
	public static final String EDIT_TWOG_RAC = "EDIT_TWOG_RAC";
	public static final String DELETE_TWOG_RAC = "DELETE_TWOG_RAC";
	public static final String EXPORT_TWOG_RAC = "EXPORT_TWOG_RAC";
	public static final String THREEG_RAC_SHOW_REPORT = "THREEG_RAC_SHOW_REPORT";
	public static final String CREATE_THREEG_RAC = "CREATE_THREEG_RAC";
	public static final String EDIT_THREEG_RAC = "EDIT_THREEG_RAC";
	public static final String DELETE_THREEG_RAC = "DELETE_THREEG_RAC";
	public static final String EXPORT_THREEG_RAC = "EXPORT_THREEG_RAC";
	public static final String TRACKING_AREA_SHOW_REPORT = "TRACKING_AREA_SHOW_REPORT";
	public static final String CREATE_TRACKING_AREA = "CREATE_TRACKING_AREA";
	public static final String EDIT_TRACKING_AREA = "EDIT_TRACKING_AREA";
	public static final String DELETE_TRACKING_AREA = "DELETE_TRACKING_AREA";
	public static final String EXPORT_TRACKING_AREA = "EXPORT_TRACKING_AREA";
	public static final String SHOW_PHYSICAL_CONFIGURATION_TRACKING_AREA = "SHOW_PHYSICAL_CONFIGURATION_TRACKING_AREA";
	public static final String IDU_SHOW_REPORT = "IDU_SHOW_REPORT";
	public static final String CREATE_IDU = "CREATE_IDU";
	public static final String EDIT_IDU = "EDIT_IDU";
	public static final String DELETE_IDU = "DELETE_IDU";
	public static final String EXPORT_IDU = "EXPORT_IDU";
	public static final String SHOW_PHYSICAL_CONFIGURATION_IDU = "SHOW_PHYSICAL_CONFIGURATION_IDU";
	public static final String ADM_SHOW_REPORT = "ADM_SHOW_REPORT";
	public static final String CREATE_ADM = "CREATE_ADM";
	public static final String EDIT_ADM = "EDIT_ADM";
	public static final String DELETE_ADM = "DELETE_ADM";
	public static final String EXPORT_ADM = "EXPORT_ADM";
	public static final String SHOW_PHYSICAL_CONFIGURATION_ADM = "SHOW_PHYSICAL_CONFIGURATION_ADM";
	public static final String ROUTER_SHOW_REPORT = "ROUTER_SHOW_REPORT";
	public static final String CREATE_ROUTER = "CREATE_ROUTER";
	public static final String EDIT_ROUTER = "EDIT_ROUTER";
	public static final String DELETE_ROUTER = "DELETE_ROUTER";
	public static final String EXPORT_ROUTER = "EXPORT_ROUTER";
	public static final String SHOW_PHYSICAL_CONFIGURATION_ROUTER = "SHOW_PHYSICAL_CONFIGURATION_ROUTER";
	public static final String ETHERNET_SWITCH_SHOW_REPORT = "ETHERNET_SWITCH_SHOW_REPORT";
	public static final String CREATE_ETHERNET_SWITCH = "CREATE_ETHERNET_SWITCH";
	public static final String EDIT_ETHERNET_SWITCH = "EDIT_ETHERNET_SWITCH";
	public static final String DELETE_ETHERNET_SWITCH = "DELETE_ETHERNET_SWITCH";
	public static final String EXPORT_ETHERNET_SWITCH = "EXPORT_ETHERNET_SWITCH";
	public static final String SHOW_PHYSICAL_CONFIGURATION_ETHERNET_SWITCH = "SHOW_PHYSICAL_CONFIGURATION_ETHERNET_SWITCH";
	public static final String VPN_SHOW_REPORT = "VPN_SHOW_REPORT";
	public static final String CREATE_VPN = "CREATE_VPN";
	public static final String EDIT_VPN = "EDIT_VPN";
	public static final String DELETE_VPN = "DELETE_VPN";
	public static final String EXPORT_VPN = "EXPORT_VPN";
	public static final String CORE_ELEMENT_SHOW_REPORT = "CORE_ELEMENT_SHOW_REPORT";
	public static final String CREATE_CORE_ELEMENT = "CREATE_CORE_ELEMENT";
	public static final String EDIT_CORE_ELEMENT = "EDIT_CORE_ELEMENT";
	public static final String DELETE_CORE_ELEMENT = "DELETE_CORE_ELEMENT";
	public static final String EXPORT_CORE_ELEMENT = "EXPORT_CORE_ELEMENT";
	public static final String SHOW_PHYSICAL_CONFIGURATION_CORE_ELEMENT = "SHOW_PHYSICAL_CONFIGURATION_CORE_ELEMENT";
	public static final String SGSN_SHOW_REPORT = "SGSN_SHOW_REPORT";
	public static final String CREATE_SGSN = "CREATE_SGSN";
	public static final String EDIT_SGSN = "EDIT_SGSN";
	public static final String DELETE_SGSN = "DELETE_SGSN";
	public static final String EXPORT_SGSN = "EXPORT_SGSN";
	public static final String SHOW_PHYSICAL_CONFIGURATION_SGSN = "SHOW_PHYSICAL_CONFIGURATION_SGSN";
	public static final String MSS_SHOW_REPORT = "MSS_SHOW_REPORT";
	public static final String CREATE_MSS = "CREATE_MSS";
	public static final String EDIT_MSS = "EDIT_MSS";
	public static final String DELETE_MSS = "DELETE_MSS";
	public static final String EXPORT_MSS = "EXPORT_MSS";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MSS = "SHOW_PHYSICAL_CONFIGURATION_MSS";
	public static final String GGSN_SHOW_REPORT = "GGSN_SHOW_REPORT";
	public static final String CREATE_GGSN = "CREATE_GGSN";
	public static final String EDIT_GGSN = "EDIT_GGSN";
	public static final String DELETE_GGSN = "DELETE_GGSN";
	public static final String EXPORT_GGSN = "EXPORT_GGSN";
	public static final String SHOW_PHYSICAL_CONFIGURATION_GGSN = "SHOW_PHYSICAL_CONFIGURATION_GGSN";
	public static final String SGW_SHOW_REPORT = "SGW_SHOW_REPORT";
	public static final String CREATE_SGW = "CREATE_SGW";
	public static final String EDIT_SGW = "EDIT_SGW";
	public static final String DELETE_SGW = "DELETE_SGW";
	public static final String EXPORT_SGW = "EXPORT_SGW";
	public static final String SHOW_PHYSICAL_CONFIGURATION_SGW = "SHOW_PHYSICAL_CONFIGURATION_SGW";
	public static final String HSS_SHOW_REPORT = "HSS_SHOW_REPORT";
	public static final String CREATE_HSS = "CREATE_HSS";
	public static final String EDIT_HSS = "EDIT_HSS";
	public static final String DELETE_HSS = "DELETE_HSS";
	public static final String EXPORT_HSS = "EXPORT_HSS";
	public static final String SHOW_PHYSICAL_CONFIGURATION_HSS = "SHOW_PHYSICAL_CONFIGURATION_HSS";
	public static final String HLR_SHOW_REPORT = "HLR_SHOW_REPORT";
	public static final String CREATE_HLR = "CREATE_HLR";
	public static final String EDIT_HLR = "EDIT_HLR";
	public static final String DELETE_HLR = "DELETE_HLR";
	public static final String EXPORT_HLR = "EXPORT_HLR";
	public static final String SHOW_PHYSICAL_CONFIGURATION_HLR = "SHOW_PHYSICAL_CONFIGURATION_HLR";
	public static final String PGW_SHOW_REPORT = "PGW_SHOW_REPORT";
	public static final String CREATE_PGW = "CREATE_PGW";
	public static final String EDIT_PGW = "EDIT_PGW";
	public static final String DELETE_PGW = "DELETE_PGW";
	public static final String EXPORT_PGW = "EXPORT_PGW";
	public static final String SHOW_PHYSICAL_CONFIGURATION_PGW = "SHOW_PHYSICAL_CONFIGURATION_PGW";
	public static final String MSC_SHOW_REPORT = "MSC_SHOW_REPORT";
	public static final String CREATE_MSC = "CREATE_MSC";
	public static final String EDIT_MSC = "EDIT_MSC";
	public static final String DELETE_MSC = "DELETE_MSC";
	public static final String EXPORT_MSC = "EXPORT_MSC";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MSC = "SHOW_PHYSICAL_CONFIGURATION_MSC";
	public static final String MGW_SHOW_REPORT = "MGW_SHOW_REPORT";
	public static final String CREATE_MGW = "CREATE_MGW";
	public static final String EDIT_MGW = "EDIT_MGW";
	public static final String DELETE_MGW = "DELETE_MGW";
	public static final String EXPORT_MGW = "EXPORT_MGW";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MGW = "SHOW_PHYSICAL_CONFIGURATION_MGW";
	public static final String MME_SHOW_REPORT = "MME_SHOW_REPORT";
	public static final String CREATE_MME = "CREATE_MME";
	public static final String EDIT_MME = "EDIT_MME";
	public static final String DELETE_MME = "DELETE_MME";
	public static final String EXPORT_MME = "EXPORT_MME";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MME = "SHOW_PHYSICAL_CONFIGURATION_MME";
	public static final String MFS_SHOW_REPORT = "MFS_SHOW_REPORT";
	public static final String CREATE_MFS = "CREATE_MFS";
	public static final String EDIT_MFS = "EDIT_MFS";
	public static final String DELETE_MFS = "DELETE_MFS";
	public static final String EXPORT_MFS = "EXPORT_MFS";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MFS = "SHOW_PHYSICAL_CONFIGURATION_MFS";
	public static final String TRAU_SHOW_REPORT = "TRAU_SHOW_REPORT";
	public static final String CREATE_TRAU = "CREATE_TRAU";
	public static final String EDIT_TRAU = "EDIT_TRAU";
	public static final String DELETE_TRAU = "DELETE_TRAU";
	public static final String EXPORT_TRAU = "EXPORT_TRAU";
	public static final String SHOW_PHYSICAL_CONFIGURATION_TRAU = "SHOW_PHYSICAL_CONFIGURATION_TRAU";
	public static final String IPCLK_SHOW_REPORT = "IPCLK_SHOW_REPORT";
	public static final String CREATE_IPCLK = "CREATE_IPCLK";
	public static final String EDIT_IPCLK = "EDIT_IPCLK";
	public static final String DELETE_IPCLK = "DELETE_IPCLK";
	public static final String EXPORT_IPCLK = "EXPORT_IPCLK";
	public static final String SHOW_PHYSICAL_CONFIGURATION_IPCLK = "SHOW_PHYSICAL_CONFIGURATION_IPCLK";
	public static final String MTA_SHOW_REPORT = "MTA_SHOW_REPORT";
	public static final String CREATE_MTA = "CREATE_MTA";
	public static final String EDIT_MTA = "EDIT_MTA";
	public static final String DELETE_MTA = "DELETE_MTA";
	public static final String EXPORT_MTA = "EXPORT_MTA";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MTA = "SHOW_PHYSICAL_CONFIGURATION_MTA";
	public static final String MDU_SHOW_REPORT = "MDU_SHOW_REPORT";
	public static final String CREATE_MDU = "CREATE_MDU";
	public static final String EDIT_MDU = "EDIT_MDU";
	public static final String DELETE_MDU = "DELETE_MDU";
	public static final String EXPORT_MDU = "EXPORT_MDU";
	public static final String SHOW_PHYSICAL_CONFIGURATION_MDU = "SHOW_PHYSICAL_CONFIGURATION_MDU";
	public static final String WDM_SHOW_REPORT = "WDM_SHOW_REPORT";
	public static final String CREATE_WDM = "CREATE_WDM";
	public static final String EDIT_WDM = "EDIT_WDM";
	public static final String DELETE_WDM = "DELETE_WDM";
	public static final String EXPORT_WDM = "EXPORT_WDM";
	public static final String SHOW_PHYSICAL_CONFIGURATION_WDM = "SHOW_PHYSICAL_CONFIGURATION_WDM";
	public static final String PASSIVE_NODE_SHOW_REPORT = "PASSIVE_NODE_SHOW_REPORT";
	public static final String CREATE_PASSIVE_NODE = "CREATE_PASSIVE_NODE";
	public static final String EDIT_PASSIVE_NODE = "EDIT_PASSIVE_NODE";
	public static final String DELETE_PASSIVE_NODE = "DELETE_PASSIVE_NODE";
	public static final String EXPORT_PASSIVE_NODE = "EXPORT_PASSIVE_NODE";
	public static final String PASSIVE_CATALOG_SHOW_REPORT = "PASSIVE_CATALOG_SHOW_REPORT";
	public static final String CREATE_PASSIVE_CATALOG = "CREATE_PASSIVE_CATALOG";
	public static final String EDIT_PASSIVE_CATALOG = "EDIT_PASSIVE_CATALOG";
	public static final String DELETE_PASSIVE_CATALOG = "DELETE_PASSIVE_CATALOG";
	public static final String EXPORT_PASSIVE_CATALOG = "EXPORT_PASSIVE_CATALOG";
	public static final String ONT_SHOW_REPORT = "ONT_SHOW_REPORT";
	public static final String CREATE_ONT = "CREATE_ONT";
	public static final String EDIT_ONT = "EDIT_ONT";
	public static final String DELETE_ONT = "DELETE_ONT";
	public static final String EXPORT_ONT = "EXPORT_ONT";
	public static final String SHOW_PHYSICAL_CONFIGURATION_ONT = "SHOW_PHYSICAL_CONFIGURATION_ONT";
	public static final String FIBER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT = "FIBER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT";
	public static final String EXPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE = "EXPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String DELETE_FIBER_DISTRIBUTION_FRAME_MAGAZINE = "DELETE_FIBER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String FIBER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT = "FIBER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT";
	public static final String EXPORT_FIBER_DISTRIBUTION_FRAME_CABINET = "EXPORT_FIBER_DISTRIBUTION_FRAME_CABINET";
	public static final String DELETE_FIBER_DISTRIBUTION_FRAME_CATALOG = "DELETE_FIBER_DISTRIBUTION_FRAME_CATALOG";
	public static final String OPTICAL_SPLITTER_SHOW_REPORT = "OPTICAL_SPLITTER_SHOW_REPORT";
	public static final String CREATE_OPTICAL_SPLITTER = "CREATE_OPTICAL_SPLITTER";
	public static final String EDIT_OPTICAL_SPLITTER = "EDIT_OPTICAL_SPLITTER";
	public static final String DELETE_OPTICAL_SPLITTER = "DELETE_OPTICAL_SPLITTER";
	public static final String EXPORT_OPTICAL_SPLITTER = "EXPORT_OPTICAL_SPLITTER";
	public static final String SHOW_PHYSICAL_CONFIGURATION_OPTICAL_SPLITTER = "SHOW_PHYSICAL_CONFIGURATION_OPTICAL_SPLITTER";
	public static final String COPPER_DISTRIBUTION_FRAME_SHOW_REPORT = "COPPER_DISTRIBUTION_FRAME_SHOW_REPORT";
	public static final String CREATE_COPPER_DISTRIBUTION_FRAME = "CREATE_COPPER_DISTRIBUTION_FRAME";
	public static final String EDIT_COPPER_DISTRIBUTION_FRAME = "EDIT_COPPER_DISTRIBUTION_FRAME";
	public static final String DELETE_COPPER_DISTRIBUTION_FRAME = "DELETE_COPPER_DISTRIBUTION_FRAME";
	public static final String EXPORT_COPPER_DISTRIBUTION_FRAME = "EXPORT_COPPER_DISTRIBUTION_FRAME";
	public static final String FIBER_DISTRIBUTION_FRAME_SHOW_REPORT = "FIBER_DISTRIBUTION_FRAME_SHOW_REPORT";
	public static final String CREATE_FIBER_DISTRIBUTION_FRAME = "CREATE_FIBER_DISTRIBUTION_FRAME";
	public static final String EDIT_FIBER_DISTRIBUTION_FRAME = "EDIT_FIBER_DISTRIBUTION_FRAME";
	public static final String DELETE_FIBER_DISTRIBUTION_FRAME = "DELETE_FIBER_DISTRIBUTION_FRAME";
	public static final String EXPORT_FIBER_DISTRIBUTION_FRAME = "EXPORT_FIBER_DISTRIBUTION_FRAME";
	public static final String XDSL_BOX_SHOW_REPORT = "XDSL_BOX_SHOW_REPORT";
	public static final String CREATE_XDSL_BOX = "CREATE_XDSL_BOX";
	public static final String EDIT_XDSL_BOX = "EDIT_XDSL_BOX";
	public static final String DELETE_XDSL_BOX = "DELETE_XDSL_BOX";
	public static final String EXPORT_XDSL_BOX = "EXPORT_XDSL_BOX";
	public static final String SHOW_PHYSICAL_CONFIGURATION_XDSL_BOX = "SHOW_PHYSICAL_CONFIGURATION_XDSL_BOX";
	public static final String XDSL_SPLITTER_SHOW_REPORT = "XDSL_SPLITTER_SHOW_REPORT";
	public static final String CREATE_XDSL_SPLITTER = "CREATE_XDSL_SPLITTER";
	public static final String EDIT_XDSL_SPLITTER = "EDIT_XDSL_SPLITTER";
	public static final String DELETE_XDSL_SPLITTER = "DELETE_XDSL_SPLITTER";
	public static final String EXPORT_XDSL_SPLITTER = "EXPORT_XDSL_SPLITTER";
	public static final String SHOW_PHYSICAL_CONFIGURATION_XDSL_SPLITTER = "SHOW_PHYSICAL_CONFIGURATION_XDSL_SPLITTER";
	public static final String ATM_SWITCH_SHOW_REPORT = "ATM_SWITCH_SHOW_REPORT";
	public static final String CREATE_ATM_SWITCH = "CREATE_ATM_SWITCH";
	public static final String EDIT_ATM_SWITCH = "EDIT_ATM_SWITCH";
	public static final String DELETE_ATM_SWITCH = "DELETE_ATM_SWITCH";
	public static final String EXPORT_ATM_SWITCH = "EXPORT_ATM_SWITCH";
	public static final String SHOW_PHYSICAL_CONFIGURATION_ATM_SWITCH = "SHOW_PHYSICAL_CONFIGURATION_ATM_SWITCH";
	public static final String SMART_EXTENSION_SHOW_REPORT = "SMART_EXTENSION_SHOW_REPORT";
	public static final String CREATE_SMART_EXTENSION = "CREATE_SMART_EXTENSION";
	public static final String EDIT_SMART_EXTENSION = "EDIT_SMART_EXTENSION";
	public static final String DELETE_SMART_EXTENSION = "DELETE_SMART_EXTENSION";
	public static final String EXPORT_SMART_EXTENSION = "EXPORT_SMART_EXTENSION";
	public static final String SHOW_PHYSICAL_CONFIGURATION_SMART_EXTENSION = "SHOW_PHYSICAL_CONFIGURATION_SMART_EXTENSION";
	public static final String DXX_SHOW_REPORT = "DXX_SHOW_REPORT";
	public static final String CREATE_DXX = "CREATE_DXX";
	public static final String EDIT_DXX = "EDIT_DXX";
	public static final String DELETE_DXX = "DELETE_DXX";
	public static final String EXPORT_DXX = "EXPORT_DXX";
	public static final String SHOW_PHYSICAL_CONFIGURATION_DXX = "SHOW_PHYSICAL_CONFIGURATION_DXX";
	public static final String IT_MISC_TRAFFIC_SHOW_REPORT = "IT_MISC_TRAFFIC_SHOW_REPORT";
	public static final String CREATE_IT_MISC_TRAFFIC = "CREATE_IT_MISC_TRAFFIC";
	public static final String EDIT_IT_MISC_TRAFFIC = "EDIT_IT_MISC_TRAFFIC";
	public static final String DELETE_IT_MISC_TRAFFIC = "DELETE_IT_MISC_TRAFFIC";
	public static final String EXPORT_IT_MISC_TRAFFIC = "EXPORT_IT_MISC_TRAFFIC";
	public static final String TRANSMISSION_LINK_SHOW_REPORT = "TRANSMISSION_LINK_SHOW_REPORT";
	public static final String CREATE_TRANSMISSION_LINK = "CREATE_TRANSMISSION_LINK";
	public static final String EDIT_TRANSMISSION_LINK = "EDIT_TRANSMISSION_LINK";
	public static final String DELETE_TRANSMISSION_LINK = "DELETE_TRANSMISSION_LINK";
	public static final String EXPORT_TRANSMISSION_LINK = "EXPORT_TRANSMISSION_LINK";
	public static final String INTERNAL_LINK_SHOW_REPORT = "INTERNAL_LINK_SHOW_REPORT";
	public static final String CREATE_INTERNAL_LINK = "CREATE_INTERNAL_LINK";
	public static final String EDIT_INTERNAL_LINK = "EDIT_INTERNAL_LINK";
	public static final String DELETE_INTERNAL_LINK = "DELETE_INTERNAL_LINK";
	public static final String EXPORT_INTERNAL_LINK = "EXPORT_INTERNAL_LINK";
	public static final String CIRCUIT_TRAFFIC_SHOW_REPORT = "CIRCUIT_TRAFFIC_SHOW_REPORT";
	public static final String CREATE_CIRCUIT_TRAFFIC = "CREATE_CIRCUIT_TRAFFIC";
	public static final String EDIT_CIRCUIT_TRAFFIC = "EDIT_CIRCUIT_TRAFFIC";
	public static final String DELETE_CIRCUIT_TRAFFIC = "DELETE_CIRCUIT_TRAFFIC";
	public static final String EXPORT_CIRCUIT_TRAFFIC = "EXPORT_CIRCUIT_TRAFFIC";
	public static final String REPEATER_SHOW_REPORT = "REPEATER_SHOW_REPORT";
	public static final String CREATE_REPEATER = "CREATE_REPEATER";
	public static final String EDIT_REPEATER = "EDIT_REPEATER";
	public static final String DELETE_REPEATER = "DELETE_REPEATER";
	public static final String EXPORT_REPEATER = "EXPORT_REPEATER";
	public static final String ADDITIONAL_INFORMATION_SHOW_REPORT = "ADDITIONAL_INFORMATION_SHOW_REPORT";
	public static final String CREATE_ADDITIONAL_INFORMATION = "CREATE_ADDITIONAL_INFORMATION";
	public static final String EDIT_ADDITIONAL_INFORMATION = "EDIT_ADDITIONAL_INFORMATION";
	public static final String EXPORT_ADDITIONAL_INFORMATION = "EXPORT_ADDITIONAL_INFORMATION";
	public static final String CUSTOMER_MANAGEMENT_SHOW_REPORT = "CUSTOMER_MANAGEMENT_SHOW_REPORT";
	public static final String CREATE_CUSTOMER_MANAGEMENT = "CREATE_CUSTOMER_MANAGEMENT";
	public static final String EDIT_CUSTOMER_MANAGEMENT = "EDIT_CUSTOMER_MANAGEMENT";
	public static final String EXPORT_CUSTOMER_MANAGEMENT = "EXPORT_CUSTOMER_MANAGEMENT";
	public static final String ACTIVE_DEACTIVE_CUSTOMER_MANAGEMENT = "ACTIVE_DEACTIVE_CUSTOMER_MANAGEMENT";
	public static final String SERVICE_ACCOUNT_NO_SHOW_REPORT = "SERVICE_ACCOUNT_NO_SHOW_REPORT";
	public static final String CREATE_SERVICE_ACCOUNT_NO = "CREATE_SERVICE_ACCOUNT_NO";
	public static final String EDIT_SERVICE_ACCOUNT_NO = "EDIT_SERVICE_ACCOUNT_NO";
	public static final String EXPORT_SERVICE_ACCOUNT_NO = "EXPORT_SERVICE_ACCOUNT_NO";
	public static final String ACTIVE_DEACTIVE_SERVICE_ACCOUNT_NO = "ACTIVE_DEACTIVE_SERVICE_ACCOUNT_NO";
	public static final String HQ_CE_RELATION_SHOW_REPORT = "HQ_CE_RELATION_SHOW_REPORT";
	public static final String CREATE_HQ_CE_RELATION = "CREATE_HQ_CE_RELATION";
	public static final String EDIT_HQ_CE_RELATION = "EDIT_HQ_CE_RELATION";
	public static final String DELETE_HQ_CE_RELATION = "DELETE_HQ_CE_RELATION";
	public static final String EXPORT_HQ_CE_RELATION = "EXPORT_HQ_CE_RELATION";
	public static final String NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT = "NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT";
	public static final String CREATE_NETWORK_SERIVCE_PROVISIONNING = "CREATE_NETWORK_SERIVCE_PROVISIONNING";
	public static final String EDIT_NETWORK_SERIVCE_PROVISIONNING = "EDIT_NETWORK_SERIVCE_PROVISIONNING";
	public static final String DELETE_NETWORK_SERIVCE_PROVISIONNING = "DELETE_NETWORK_SERIVCE_PROVISIONNING";
	public static final String EXPORT_NETWORK_SERIVCE_PROVISIONNING = "EXPORT_NETWORK_SERIVCE_PROVISIONNING";
	public static final String GENERATE_WO_NETWORK_SERIVCE_PROVISIONNING = "GENERATE_WO_NETWORK_SERIVCE_PROVISIONNING";
	public static final String IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String CREATE_IP_ADDRESS_MANAGEMENT = "CREATE_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_IP_ADDRESS_MANAGEMENT = "EDIT_IP_ADDRESS_MANAGEMENT";
	public static final String EXPORT_IP_ADDRESS_MANAGEMENT = "EXPORT_IP_ADDRESS_MANAGEMENT";
	public static final String TRAU_BOARD_SHOW_REPORT = "TRAU_BOARD_SHOW_REPORT";
	public static final String CREATE_TRAU_BOARD = "CREATE_TRAU_BOARD";
	public static final String EDIT_TRAU_BOARD = "EDIT_TRAU_BOARD";
	public static final String DELETE_TRAU_BOARD = "DELETE_TRAU_BOARD";
	public static final String EXPORT_TRAU_BOARD = "EXPORT_TRAU_BOARD";
	public static final String COPPER_CABLE_SHOW_REPORT = "COPPER_CABLE_SHOW_REPORT";
	public static final String CREATE_COPPER_CABLE = "CREATE_COPPER_CABLE";
	public static final String EDIT_COPPER_CABLE = "EDIT_COPPER_CABLE";
	public static final String DELETE_COPPER_CABLE = "DELETE_COPPER_CABLE";
	public static final String EXPORT_COPPER_CABLE = "EXPORT_COPPER_CABLE";
	public static final String SPLICE_MODULE_SHOW_REPORT = "SPLICE_MODULE_SHOW_REPORT";
	public static final String CREATE_SPLICE_MODULE = "CREATE_SPLICE_MODULE";
	public static final String EDIT_SPLICE_MODULE = "EDIT_SPLICE_MODULE";
	public static final String DELETE_SPLICE_MODULE = "DELETE_SPLICE_MODULE";
	public static final String EXPORT_SPLICE_MODULE = "EXPORT_SPLICE_MODULE";
	public static final String MASK_SHOW_REPORT = "MASK_SHOW_REPORT";
	public static final String CREATE_MASK = "CREATE_MASK";
	public static final String EDIT_MASK = "EDIT_MASK";
	public static final String DELETE_MASK = "DELETE_MASK";
	public static final String EXPORT_MASK = "EXPORT_MASK";
	public static final String LAMBDA_SHOW_REPORT = "LAMBDA_SHOW_REPORT";
	public static final String CREATE_LAMBDA = "CREATE_LAMBDA";
	public static final String EDIT_LAMBDA = "EDIT_LAMBDA";
	public static final String DELETE_LAMBDA = "DELETE_LAMBDA";
	public static final String EXPORT_LAMBDA = "EXPORT_LAMBDA";
	public static final String LAMBDA_ROUTE_SHOW_REPORT = "LAMBDA_ROUTE_SHOW_REPORT";
	public static final String CREATE_LAMBDA_ROUTE = "CREATE_LAMBDA_ROUTE";
	public static final String EDIT_LAMBDA_ROUTE = "EDIT_LAMBDA_ROUTE";
	public static final String DELETE_LAMBDA_ROUTE = "DELETE_LAMBDA_ROUTE";
	public static final String EXPORT_LAMBDA_ROUTE = "EXPORT_LAMBDA_ROUTE";
	public static final String LAMBDA_ROUTES_ON_WDM = "LAMBDA_ROUTES_ON_WDM";
	public static final String ADD_LAMBDA_SERVICE_ON_WDM = "ADD_LAMBDA_SERVICE_ON_WDM";
	public static final String LAMBDA_SERVICE_SHOW_REPORT = "LAMBDA_SERVICE_SHOW_REPORT";
	public static final String CREATE_LAMBDA_SERVICE = "CREATE_LAMBDA_SERVICE";
	public static final String EDIT_LAMBDA_SERVICE = "EDIT_LAMBDA_SERVICE";
	public static final String DELETE_LAMBDA_SERVICE = "DELETE_LAMBDA_SERVICE";
	public static final String EXPORT_LAMBDA_SERVICE = "EXPORT_LAMBDA_SERVICE";
	public static final String OSP_PATHWAY_SHOW_REPORT = "OSP_PATHWAY_SHOW_REPORT";
	public static final String CREATE_OSP_PATHWAY = "CREATE_OSP_PATHWAY";
	public static final String EDIT_OSP_PATHWAY = "EDIT_OSP_PATHWAY";
	public static final String DELETE_OSP_PATHWAY = "DELETE_OSP_PATHWAY";
	public static final String EXPORT_OSP_PATHWAY = "EXPORT_OSP_PATHWAY";
	public static final String FO_CABLE_SHOW_REPORT = "FO_CABLE_SHOW_REPORT";
	public static final String CREATE_FO_CABLE = "CREATE_FO_CABLE";
	public static final String EDIT_FO_CABLE = "EDIT_FO_CABLE";
	public static final String DELETE_FO_CABLE = "DELETE_FO_CABLE";
	public static final String EXPORT_FO_CABLE = "EXPORT_FO_CABLE";
	public static final String COAX_CABLE_SHOW_REPORT = "COAX_CABLE_SHOW_REPORT";
	public static final String CREATE_COAX_CABLE = "CREATE_COAX_CABLE";
	public static final String EDIT_COAX_CABLE = "EDIT_COAX_CABLE";
	public static final String DELETE_COAX_CABLE = "DELETE_COAX_CABLE";
	public static final String EXPORT_COAX_CABLE = "EXPORT_COAX_CABLE";
	public static final String RSVP_SHOW_REPORT = "RSVP_SHOW_REPORT";
	public static final String CREATE_RSVP = "CREATE_RSVP";
	public static final String EDIT_RSVP = "EDIT_RSVP";
	public static final String DELETE_RSVP = "DELETE_RSVP";
	public static final String EXPORT_RSVP = "EXPORT_RSVP";
	public static final String HSRP_SHOW_REPORT = "HSRP_SHOW_REPORT";
	public static final String CREATE_HSRP = "CREATE_HSRP";
	public static final String EDIT_HSRP = "EDIT_HSRP";
	public static final String DELETE_HSRP = "DELETE_HSRP";
	public static final String EXPORT_HSRP = "EXPORT_HSRP";
	public static final String VERSION_SHOW_REPORT = "VERSION_SHOW_REPORT";
	public static final String CREATE_VERSION = "CREATE_VERSION";
	public static final String EDIT_VERSION = "EDIT_VERSION";
	public static final String DELETE_VERSION = "DELETE_VERSION";
	public static final String EXPORT_VERSION = "EXPORT_VERSION";
	public static final String EMPTY_BACKUP_VERSION = "EMPTY_BACKUP_VERSION";
	public static final String CLEAR_VERSION = "CLEAR_VERSION";

	// Service Type under Service Catalog
	public static final String SERVICE_TYPE_SHOW_REPORT = "SERVICE_TYPE_SHOW_REPORT";
	public static final String CREATE_SERVICE_TYPE = "CREATE_SERVICE_TYPE";
	public static final String EDIT_SERVICE_TYPE = "EDIT_SERVICE_TYPE";
	public static final String EXPORT_SERVICE_TYPE = "EXPORT_SERVICE_TYPE";
	public static final String DELETE_InvServiceTypeConfiguration = "DELETE_InvServiceTypeConfiguration";

	// Service Bandwidth under Service Catalog
	public static final String SERVICE_BANDWIDTH_SHOW_REPORT = "SERVICE_BANDWIDTH_SHOW_REPORT";
	public static final String CREATE_SERVICE_BANDWIDTH = "CREATE_SERVICE_BANDWIDTH";
	public static final String EDIT_SERVICE_BANDWIDTH = "EDIT_SERVICE_BANDWIDTH";
	public static final String EXPORT_SERVICE_BANDWIDTH = "EXPORT_SERVICE_BANDWIDTH";
	public static final String DELETE_InvServiceBandwidth = "DELETE_InvServiceBandwidth";

	// Service Profile under Service Catalog
	public static final String SERVICE_PROFILE_SHOW_REPORT = "SERVICE_PROFILE_SHOW_REPORT";
	public static final String CREATE_SERVICE_PROFILE = "CREATE_SERVICE_PROFILE";
	public static final String EDIT_SERVICE_PROFILE = "EDIT_SERVICE_PROFILE";
	public static final String EXPORT_SERVICE_PROFILE = "EXPORT_SERVICE_PROFILE";
	public static final String ACTIVE_DEACTIVE_SERVICE_PROFILE = "ACTIVE_DEACTIVE_SERVICE_PROFILE";
	public static final String DELETE_FixedLineDataServiceProfile = "DELETE_FixedLineDataServiceProfile";

	// Dot1Q Vlan Management under Custom Vlan Management
	public static final String DOT1Q_VLAN_SHOW_REPORT = "DOT1Q_VLAN_SHOW_REPORT";
	public static final String CREATE_DOT1Q_VLAN = "CREATE_DOT1Q_VLAN";
	public static final String EDIT_DOT1Q_VLAN = "EDIT_DOT1Q_VLAN";
	public static final String EXPORT_DOT1Q_VLAN = "EXPORT_DOT1Q_VLAN";
	public static final String ACTIVE_DEACTIVE_DOT1Q_VLAN = "ACTIVE_DEACTIVE_DOT1Q_VLAN";
	public static final String DELETE_InvDot1QVlan = "DELETE_InvDot1QVlan";

	// QinQ Vlan P2P / ILL Service under Custom Vlan Management
	public static final String QINQ_P2P_OUTER_VLAN_SHOW_REPORT = "QINQ_P2P_OUTER_VLAN_SHOW_REPORT";
	public static final String CREATE_QINQ_P2P_OUTER_VLAN = "CREATE_QINQ_P2P_OUTER_VLAN";
	public static final String EDIT_QINQ_P2P_OUTER_VLAN = "EDIT_QINQ_P2P_OUTER_VLAN";
	public static final String EXPORT_QINQ_P2P_OUTER_VLAN = "EXPORT_QINQ_P2P_OUTER_VLAN";
	public static final String ACTIVE_DEACTIVE_QINQ_P2P_OUTER_VLAN = "ACTIVE_DEACTIVE_QINQ_P2P_OUTER_VLAN";
	public static final String DELETE_InvQinQP2PIllVlan = "DELETE_InvQinQP2PIllVlan";

	// QinQ Vlan MPLS Service under Custom Vlan Management
	public static final String QINQ_MPLS_VLAN_SHOW_REPORT = "QINQ_MPLS_VLAN_SHOW_REPORT";
	public static final String CREATE_QINQ_MPLS_VLAN = "CREATE_QINQ_MPLS_VLAN";
	public static final String EDIT_QINQ_MPLS_VLAN = "EDIT_QINQ_MPLS_VLAN";
	public static final String EXPORT_QINQ_MPLS_VLAN = "EXPORT_QINQ_MPLS_VLAN";
	public static final String ACTIVE_DEACTIVE_QINQ_MPLS_VLAN = "ACTIVE_DEACTIVE_QINQ_MPLS_VLAN";
	public static final String DELETE_InvQinQMplsVlan = "DELETE_InvQinQMplsVlan";

	// Added to Site
	public static final String SITE_ELEMENT = "SITE_ELEMENT";
	public static final String SITE_MISCELLANEOUS = "SITE_MISCELLANEOUS";
	public static final String SITE_CONNECTED_TRANSMISSION_LINK = "SITE_CONNECTED_TRANSMISSION_LINK";
	public static final String SITE_CONNECTED_TRANSMISSION_LINK_REPORT = "SITE_CONNECTED_TRANSMISSION_LINK_REPORT";
	public static final String EXPORT_SITE_CONNECTED_TRANSMISSION_LINK = "EXPORT_SITE_CONNECTED_TRANSMISSION_LINK";
	public static final String SITE_COMPONENT = "SITE_COMPONENT";
	public static final String SITE_COMPONENT_REPORT = "SITE_COMPONENT_REPORT";
	public static final String EXPORT_SITE_COMPONENT = "EXPORT_SITE_COMPONENT";
	public static final String SITE_INVENTORY = "SITE_INVENTORY";
	public static final String SITE_INVENTORY_REPORT = "SITE_INVENTORY_REPORT";
	public static final String EXPORT_SITE_INVENTORY = "EXPORT_SITE_INVENTORY";
	public static final String SITE_CUSTOMIZABLE_CONFIGURATION = "SITE_CUSTOMIZABLE_CONFIGURATION";
	public static final String SITE_CUSTOMIZABLE_CONFIGURATION_REPORT = "SITE_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_SITE_CUSTOMIZABLE_CONFIGURATION = "EXPORT_SITE_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_SITE_CUSTOMIZABLE_CONFIGURATION = "CREATE_SITE_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_SITE_CUSTOMIZABLE_CONFIGURATION = "EDIT_SITE_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_SITE_CUSTOMIZABLE_CONFIGURATION = "DELETE_SITE_CUSTOMIZABLE_CONFIGURATION";
	public static final String MANAGE_DOCUMENTS_ON_SITE = "MANAGE_DOCUMENTS_ON_SITE";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_SITE = "MANAGE_DOCUMENTS_REPORT_ON_SITE";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SITE = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SITE";
	public static final String ADD_MANAGE_DOCUMENTS_ON_SITE = "ADD_MANAGE_DOCUMENTS_ON_SITE";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_SITE = "DELETE_MANAGE_DOCUMENTS_ON_SITE";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_SITE = "VIEW_MANAGE_DOCUMENTS_ON_SITE";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_SITE = "DOWNLOAD_MANAGE_DOCUMENTS_ON_SITE";

	// Added to Zone
	public static final String ZONE_ELEMENT = "ZONE_ELEMENT";
	public static final String ZONE_CUSTOMIZABLE_CONFIGURATION = "ZONE_CUSTOMIZABLE_CONFIGURATION";
	public static final String ZONE_CUSTOMIZABLE_CONFIGURATION_REPORT = "ZONE_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ZONE_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ZONE_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ZONE_CUSTOMIZABLE_CONFIGURATION = "CREATE_ZONE_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ZONE_CUSTOMIZABLE_CONFIGURATION = "EDIT_ZONE_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ZONE_CUSTOMIZABLE_CONFIGURATION = "DELETE_ZONE_CUSTOMIZABLE_CONFIGURATION";

	// Added to Passive Node
	public static final String PASSIVE_NODE_ELEMENT = "PASSIVE_NODE_ELEMENT";
	public static final String PASSIVE_NODE_ATTRIBUTE = "PASSIVE_NODE_ATTRIBUTE";
	public static final String PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION = "PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION";
	public static final String PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_REPORT = "PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION = "EXPORT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION = "CREATE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION = "EDIT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION = "DELETE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION";
	public static final String MANAGE_DOCUMENTS_ON_PASSIVE_NODE = "MANAGE_DOCUMENTS_ON_PASSIVE_NODE";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_NODE = "MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_NODE";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_NODE = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_NODE";
	public static final String ADD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE = "ADD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_NODE = "DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_NODE";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_NODE = "VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_NODE";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE = "DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE";

	// Added to Passive Catalog
	public static final String PASSIVE_CATALOG_ELEMENT = "PASSIVE_CATALOG_ELEMENT";
	public static final String PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION = "PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION";
	public static final String PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_REPORT = "PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION = "EXPORT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION = "CREATE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION = "EDIT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION = "DELETE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION";
	public static final String MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG = "MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_CATALOG = "MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_CATALOG";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG";
	public static final String ADD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG = "ADD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG = "DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG = "VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG = "DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG";

	// Added to ONT
	public static final String ONT_ELEMENT = "ONT_ELEMENT";
	public static final String ONT_CUSTOMIZABLE_CONFIGURATION = "ONT_CUSTOMIZABLE_CONFIGURATION";
	public static final String ONT_CUSTOMIZABLE_CONFIGURATION_REPORT = "ONT_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ONT_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ONT_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ONT_CUSTOMIZABLE_CONFIGURATION = "CREATE_ONT_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ONT_CUSTOMIZABLE_CONFIGURATION = "EDIT_ONT_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ONT_CUSTOMIZABLE_CONFIGURATION = "DELETE_ONT_CUSTOMIZABLE_CONFIGURATION";
	public static final String ONT_CONNECTION = "ONT_CONNECTION";
	public static final String ONT_CONNECTION_REPORT = "ONT_CONNECTION_REPORT";
	public static final String EXPORT_ONT_CONNECTION = "EXPORT_ONT_CONNECTION";
	public static final String ONT_INVENTORY = "ONT_INVENTORY";
	public static final String ONT_INVENTORY_REPORT = "ONT_INVENTORY_REPORT";
	public static final String EXPORT_ONT_INVENTORY = "EXPORT_ONT_INVENTORY";
	public static final String ONT_IP_CONFIGURATION = "ONT_IP_CONFIGURATION";
	public static final String ONT_IP_CONFIGURATION_V4_REPORT = "ONT_IP_CONFIGURATION_V4_REPORT";
	public static final String EXPORT_ONT_IP_CONFIGURATION_V4 = "EXPORT_ONT_IP_CONFIGURATION_V4";
	public static final String ONT_IP_CONFIGURATION_V6_REPORT = "ONT_IP_CONFIGURATION_V6_REPORT";
	public static final String EXPORT_ONT_IP_CONFIGURATION_V6 = "EXPORT_ONT_IP_CONFIGURATION_V6";
	public static final String ONT_VLAN = "ONT_VLAN";
	public static final String ONT_VLAN_REPORT = "ONT_VLAN_REPORT";
	public static final String EXPORT_ONT_VLAN = "EXPORT_ONT_VLAN";
	public static final String MANAGE_DOCUMENTS_ON_ONT = "MANAGE_DOCUMENTS_ON_ONT";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_ONT = "MANAGE_DOCUMENTS_REPORT_ON_ONT";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ONT = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ONT";
	public static final String ADD_MANAGE_DOCUMENTS_ON_ONT = "ADD_MANAGE_DOCUMENTS_ON_ONT";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_ONT = "DELETE_MANAGE_DOCUMENTS_ON_ONT";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_ONT = "VIEW_MANAGE_DOCUMENTS_ON_ONT";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_ONT = "DOWNLOAD_MANAGE_DOCUMENTS_ON_ONT";

	// Added to Optical Splitter
	public static final String OPTICAL_SPLITTER_ELEMENT = "OPTICAL_SPLITTER_ELEMENT";
	public static final String OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT = "OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "EXPORT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "CREATE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "EDIT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "DELETE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String OPTICAL_SPLITTER_CONNECTION = "OPTICAL_SPLITTER_CONNECTION";
	public static final String OPTICAL_SPLITTER_CONNECTION_REPORT = "OPTICAL_SPLITTER_CONNECTION_REPORT";
	public static final String EXPORT_OPTICAL_SPLITTER_CONNECTION = "EXPORT_OPTICAL_SPLITTER_CONNECTION";
	public static final String OPTICAL_SPLITTER_INVENTORY = "OPTICAL_SPLITTER_INVENTORY";
	public static final String OPTICAL_SPLITTER_INVENTORY_REPORT = "OPTICAL_SPLITTER_INVENTORY_REPORT";
	public static final String EXPORT_OPTICAL_SPLITTER_INVENTORY = "EXPORT_OPTICAL_SPLITTER_INVENTORY";
	public static final String OPTICAL_SPLITTER_IP_CONFIGURATION = "OPTICAL_SPLITTER_IP_CONFIGURATION";
	public static final String OPTICAL_SPLITTER_IP_CONFIGURATION_V4_REPORT = "OPTICAL_SPLITTER_IP_CONFIGURATION_V4_REPORT";
	public static final String EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V4 = "EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V4";
	public static final String OPTICAL_SPLITTER_IP_CONFIGURATION_V6_REPORT = "OPTICAL_SPLITTER_IP_CONFIGURATION_V6_REPORT";
	public static final String EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V6 = "EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V6";
	public static final String OPTICAL_SPLITTER_VLAN = "OPTICAL_SPLITTER_VLAN";
	public static final String OPTICAL_SPLITTER_VLAN_REPORT = "OPTICAL_SPLITTER_VLAN_REPORT";
	public static final String EXPORT_OPTICAL_SPLITTER_VLAN = "EXPORT_OPTICAL_SPLITTER_VLAN";
	public static final String MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER = "MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_OPTICAL_SPLITTER = "MANAGE_DOCUMENTS_REPORT_ON_OPTICAL_SPLITTER";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER";
	public static final String ADD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER = "ADD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER = "DELETE_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER = "VIEW_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER = "DOWNLOAD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER";

	// Added to Copper Distribution Frame
	public static final String COPPER_DISTRIBUTION_FRAME_ELEMENT = "COPPER_DISTRIBUTION_FRAME_ELEMENT";
	public static final String COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT = "COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "EXPORT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "CREATE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "EDIT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "DELETE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String COPPER_DISTRIBUTION_FRAME_CABINET = "COPPER_DISTRIBUTION_FRAME_CABINET";
	public static final String COPPER_DISTRIBUTION_FRAME_CABINET_REPORT = "COPPER_DISTRIBUTION_FRAME_CABINET_REPORT";
	public static final String EXPORT_CABINET_ON_COPPER_DISTRIBUTION_FRAME = "EXPORT_CABINET_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String CREATE_COPPER_DISTRIBUTION_FRAME_CABINET = "CREATE_COPPER_DISTRIBUTION_FRAME_CABINET";
	public static final String EDIT_COPPER_DISTRIBUTION_FRAME_CABINET = "EDIT_COPPER_DISTRIBUTION_FRAME_CABINET";
	public static final String DELETE_COPPER_DISTRIBUTION_FRAME_CABINET = "DELETE_COPPER_DISTRIBUTION_FRAME_CABINET";
	public static final String COPPER_DISTRIBUTION_FRAME_MAGAZINE_REPORT = "COPPER_DISTRIBUTION_FRAME_MAGAZINE_REPORT";
	public static final String EXPORT_MAGAZINE_ON_COPPER_DISTRIBUTION_FRAME = "EXPORT_MAGAZINE_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String CREATE_COPPER_DISTRIBUTION_FRAME_MAGAZINE = "CREATE_COPPER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String EDIT_COPPER_DISTRIBUTION_FRAME_MAGAZINE = "EDIT_COPPER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String DELETE_COPPER_DISTRIBUTION_FRAME_MAGAZINE = "DELETE_COPPER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String COPPER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS = "COPPER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_COPPER_DISTRIBUTION_FRAME = "MANAGE_DOCUMENTS_REPORT_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String ADD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME = "ADD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME = "DELETE_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME = "VIEW_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME = "DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME";
	public static final String COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION = "COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT = "COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT";
	public static final String EXPORT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION = "EXPORT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String CREATE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION = "CREATE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String EDIT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION = "EDIT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String DELETE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION = "DELETE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION";

	// Added to Fiber Distribution Frame
	public static final String FIBER_DISTRIBUTION_FRAME_ELEMENT = "FIBER_DISTRIBUTION_FRAME_ELEMENT";
	public static final String FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT = "FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "EXPORT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "CREATE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "EDIT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION = "DELETE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION";
	public static final String FIBER_DISTRIBUTION_FRAME_CABINET = "FIBER_DISTRIBUTION_FRAME_CABINET";
	public static final String FIBER_DISTRIBUTION_FRAME_CABINET_REPORT = "FIBER_DISTRIBUTION_FRAME_CABINET_REPORT";
	public static final String EXPORT_FIBER_DISTRIBUTION_FRAME_ON_CABINET = "EXPORT_FIBER_DISTRIBUTION_FRAME_ON_CABINET";
	public static final String CREATE_FIBER_DISTRIBUTION_FRAME_CABINET = "CREATE_FIBER_DISTRIBUTION_FRAME_CABINET";
	public static final String EDIT_FIBER_DISTRIBUTION_FRAME_CABINET = "EDIT_FIBER_DISTRIBUTION_FRAME_CABINET";
	public static final String DELETE_FIBER_DISTRIBUTION_FRAME_CABINET = "DELETE_FIBER_DISTRIBUTION_FRAME_CABINET";
	public static final String FIBER_DISTRIBUTION_FRAME_MAGAZINE_REPORT = "FIBER_DISTRIBUTION_FRAME_MAGAZINE_REPORT";
	public static final String EXPORT_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAME = "EXPORT_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String CREATE_FIBER_DISTRIBUTION_FRAME_MAGAZINE = "CREATE_FIBER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String EDIT_FIBER_DISTRIBUTION_FRAME_MAGAZINE = "EDIT_FIBER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String DELETE_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAME = "DELETE_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String FIBER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS = "FIBER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_FIBER_DISTRIBUTION_FRAME = "MANAGE_DOCUMENTS_REPORT_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String ADD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME = "ADD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME = "DELETE_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME = "VIEW_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME = "DOWNLOAD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME";
	public static final String FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION = "FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT = "FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT";
	public static final String EXPORT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION = "EXPORT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String CREATE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION = "CREATE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String EDIT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION = "EDIT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION";
	public static final String DELETE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION = "DELETE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION";

	// Added to XDSL Splitter
	public static final String XDSL_SPLITTER_ELEMENT = "XDSL_SPLITTER_ELEMENT";
	public static final String XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT = "XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "EXPORT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "CREATE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "EDIT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION = "DELETE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_XDSL_SPLITTER = "CONNECTION_ON_XDSL_SPLITTER";
	public static final String CONNECTION_ON_XDSL_SPLITTER_REPORT = "CONNECTION_ON_XDSL_SPLITTER_REPORT";
	public static final String EXPORT_CONNECTION_ON_XDSL_SPLITTER = "EXPORT_CONNECTION_ON_XDSL_SPLITTER";
	public static final String INVENTORY_ON_XDSL_SPLITTER = "INVENTORY_ON_XDSL_SPLITTER";
	public static final String INVENTORY_ON_XDSL_SPLITTER_REPORT = "INVENTORY_ON_XDSL_SPLITTER_REPORT";
	public static final String EXPORT_INVENTORY_ON_XDSL_SPLITTER = "EXPORT_INVENTORY_ON_XDSL_SPLITTER";
	public static final String IP_CONFIGURATION_ON_XDSL_SPLITTER = "IP_CONFIGURATION_ON_XDSL_SPLITTER";
	public static final String IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_REPORT = "IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_XDSL_SPLITTER = "EXPORT_IP_CONFIGURATION_V4_ON_XDSL_SPLITTER";
	public static final String IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_REPORT = "IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_XDSL_SPLITTER = "EXPORT_IP_CONFIGURATION_V6_ON_XDSL_SPLITTER";
	public static final String VLAN_ON_XDSL_SPLITTER = "VLAN_ON_XDSL_SPLITTER";
	public static final String VLAN_ON_XDSL_SPLITTER_REPORT = "VLAN_ON_XDSL_SPLITTER_REPORT";
	public static final String EXPORT_VLAN_ON_XDSL_SPLITTER = "EXPORT_VLAN_ON_XDSL_SPLITTER";
	public static final String MANAGE_DOCUMENTS_ON_XDSL_SPLITTER = "MANAGE_DOCUMENTS_ON_XDSL_SPLITTER";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_XDSL_SPLITTER = "MANAGE_DOCUMENTS_REPORT_ON_XDSL_SPLITTER";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER";
	public static final String ADD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER = "ADD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER = "DELETE_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER = "VIEW_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER = "DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER";

	// Added to XDSL Box
	public static final String XDSL_BOX_ELEMENT = "XDSL_BOX_ELEMENT";
	public static final String XDSL_BOX_CUSTOMIZABLE_CONFIGURATION = "XDSL_BOX_CUSTOMIZABLE_CONFIGURATION";
	public static final String XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_REPORT = "XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION = "EXPORT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION = "CREATE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION = "EDIT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION = "DELETE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_XDSL_BOX = "CONNECTION_ON_XDSL_BOX";
	public static final String CONNECTION_ON_XDSL_BOX_REPORT = "CONNECTION_ON_XDSL_BOX_REPORT";
	public static final String EXPORT_CONNECTION_ON_XDSL_BOX = "EXPORT_CONNECTION_ON_XDSL_BOX";
	public static final String INVENTORY_ON_XDSL_BOX = "INVENTORY_ON_XDSL_BOX";
	public static final String INVENTORY_ON_XDSL_BOX_REPORT = "INVENTORY_ON_XDSL_BOX_REPORT";
	public static final String EXPORT_INVENTORY_ON_XDSL_BOX = "EXPORT_INVENTORY_ON_XDSL_BOX";
	public static final String IP_CONFIGURATION_ON_XDSL_BOX = "IP_CONFIGURATION_ON_XDSL_BOX";
	public static final String IP_CONFIGURATION_V4_ON_XDSL_BOX_REPORT = "IP_CONFIGURATION_V4_ON_XDSL_BOX_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_XDSL_BOX = "EXPORT_IP_CONFIGURATION_V4_ON_XDSL_BOX";
	public static final String IP_CONFIGURATION_V6_ON_XDSL_BOX_REPORT = "IP_CONFIGURATION_V6_ON_XDSL_BOX_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_XDSL_BOX = "EXPORT_IP_CONFIGURATION_V6_ON_XDSL_BOX";
	public static final String VLAN_ON_XDSL_BOX = "VLAN_ON_XDSL_BOX";
	public static final String VLAN_ON_XDSL_BOX_REPORT = "VLAN_ON_XDSL_BOX_REPORT";
	public static final String EXPORT_VLAN_ON_XDSL_BOX = "EXPORT_VLAN_ON_XDSL_BOX";
	public static final String MANAGE_DOCUMENTS_ON_XDSL_BOX = "MANAGE_DOCUMENTS_ON_XDSL_BOX";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_XDSL_BOX = "MANAGE_DOCUMENTS_REPORT_ON_XDSL_BOX";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_BOX = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_BOX";
	public static final String ADD_MANAGE_DOCUMENTS_ON_XDSL_BOX = "ADD_MANAGE_DOCUMENTS_ON_XDSL_BOX";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_XDSL_BOX = "DELETE_MANAGE_DOCUMENTS_ON_XDSL_BOX";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_XDSL_BOX = "VIEW_MANAGE_DOCUMENTS_ON_XDSL_BOX";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_BOX = "DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_BOX";

	// Added to ATM Switch
	public static final String ATM_SWITCH_ELEMENT = "ATM_SWITCH_ELEMENT";
	public static final String ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION = "ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT = "ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION = "CREATE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION = "EDIT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION = "DELETE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_ATM_SWITCH = "CONNECTION_ON_ATM_SWITCH";
	public static final String CONNECTION_ON_ATM_SWITCH_REPORT = "CONNECTION_ON_ATM_SWITCH_REPORT";
	public static final String EXPORT_CONNECTION_ON_ATM_SWITCH = "EXPORT_CONNECTION_ON_ATM_SWITCH";
	public static final String INVENTORY_ON_ATM_SWITCH = "INVENTORY_ON_ATM_SWITCH";
	public static final String INVENTORY_ON_ATM_SWITCH_REPORT = "INVENTORY_ON_ATM_SWITCH_REPORT";
	public static final String EXPORT_INVENTORY_ON_ATM_SWITCH = "EXPORT_INVENTORY_ON_ATM_SWITCH";
	public static final String IP_CONFIGURATION_ON_ATM_SWITCH = "IP_CONFIGURATION_ON_ATM_SWITCH";
	public static final String IP_CONFIGURATION_V4_ON_ATM_SWITCH_REPORT = "IP_CONFIGURATION_V4_ON_ATM_SWITCH_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_ATM_SWITCH = "EXPORT_IP_CONFIGURATION_V4_ON_ATM_SWITCH";
	public static final String IP_CONFIGURATION_V6_ON_ATM_SWITCH_REPORT = "IP_CONFIGURATION_V6_ON_ATM_SWITCH_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_ATM_SWITCH = "EXPORT_IP_CONFIGURATION_V6_ON_ATM_SWITCH";
	public static final String VLAN_ON_ATM_SWITCH = "VLAN_ON_ATM_SWITCH";
	public static final String VLAN_ON_ATM_SWITCH_REPORT = "VLAN_ON_ATM_SWITCH_REPORT";
	public static final String EXPORT_VLAN_ON_ATM_SWITCH = "EXPORT_VLAN_ON_ATM_SWITCH";
	public static final String MANAGE_DOCUMENTS_ON_ATM_SWITCH = "MANAGE_DOCUMENTS_ON_ATM_SWITCH";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_ATM_SWITCH = "MANAGE_DOCUMENTS_REPORT_ON_ATM_SWITCH";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ATM_SWITCH = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ATM_SWITCH";
	public static final String ADD_MANAGE_DOCUMENTS_ON_ATM_SWITCH = "ADD_MANAGE_DOCUMENTS_ON_ATM_SWITCH";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_ATM_SWITCH = "DELETE_MANAGE_DOCUMENTS_ON_ATM_SWITCH";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_ATM_SWITCH = "VIEW_MANAGE_DOCUMENTS_ON_ATM_SWITCH";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_ATM_SWITCH = "DOWNLOAD_MANAGE_DOCUMENTS_ON_ATM_SWITCH";

	// Added to Smart Extension
	public static final String SMART_EXTENSION_ELEMENT = "SMART_EXTENSION_ELEMENT";
	public static final String SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION = "SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION";
	public static final String SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_REPORT = "SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION = "EXPORT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION = "CREATE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION = "EDIT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION = "DELETE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_SMART_EXTENSION = "CONNECTION_ON_SMART_EXTENSION";
	public static final String CONNECTION_ON_SMART_EXTENSION_REPORT = "CONNECTION_ON_SMART_EXTENSION_REPORT";
	public static final String EXPORT_CONNECTION_ON_SMART_EXTENSION = "EXPORT_CONNECTION_ON_SMART_EXTENSION";
	public static final String INVENTORY_ON_SMART_EXTENSION = "INVENTORY_ON_SMART_EXTENSION";
	public static final String INVENTORY_ON_SMART_EXTENSION_REPORT = "INVENTORY_ON_SMART_EXTENSION_REPORT";
	public static final String EXPORT_INVENTORY_ON_SMART_EXTENSION = "EXPORT_INVENTORY_ON_SMART_EXTENSION";
	public static final String IP_CONFIGURATION_ON_SMART_EXTENSION = "IP_CONFIGURATION_ON_SMART_EXTENSION";
	public static final String IP_CONFIGURATION_V4_ON_SMART_EXTENSION_REPORT = "IP_CONFIGURATION_V4_ON_SMART_EXTENSION_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_SMART_EXTENSION = "EXPORT_IP_CONFIGURATION_V4_ON_SMART_EXTENSION";
	public static final String IP_CONFIGURATION_V6_ON_SMART_EXTENSION_REPORT = "IP_CONFIGURATION_V6_ON_SMART_EXTENSION_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_SMART_EXTENSION = "EXPORT_IP_CONFIGURATION_V6_ON_SMART_EXTENSION";
	public static final String VLAN_ON_SMART_EXTENSION = "VLAN_ON_SMART_EXTENSION";
	public static final String VLAN_ON_SMART_EXTENSION_REPORT = "VLAN_ON_SMART_EXTENSION_REPORT";
	public static final String EXPORT_VLAN_ON_SMART_EXTENSION = "EXPORT_VLAN_ON_SMART_EXTENSION";
	public static final String MANAGE_DOCUMENTS_ON_SMART_EXTENSION = "MANAGE_DOCUMENTS_ON_SMART_EXTENSION";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_SMART_EXTENSION = "MANAGE_DOCUMENTS_REPORT_ON_SMART_EXTENSION";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SMART_EXTENSION = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SMART_EXTENSION";
	public static final String ADD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION = "ADD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_SMART_EXTENSION = "DELETE_MANAGE_DOCUMENTS_ON_SMART_EXTENSION";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_SMART_EXTENSION = "VIEW_MANAGE_DOCUMENTS_ON_SMART_EXTENSION";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION = "DOWNLOAD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION";

	// Added to DXX
	public static final String DXX_ELEMENT = "DXX_ELEMENT";
	public static final String DXX_CUSTOMIZABLE_CONFIGURATION = "DXX_CUSTOMIZABLE_CONFIGURATION";
	public static final String DXX_CUSTOMIZABLE_CONFIGURATION_REPORT = "DXX_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_DXX_CUSTOMIZABLE_CONFIGURATION = "EXPORT_DXX_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_DXX_CUSTOMIZABLE_CONFIGURATION = "CREATE_DXX_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_DXX_CUSTOMIZABLE_CONFIGURATION = "EDIT_DXX_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_DXX_CUSTOMIZABLE_CONFIGURATION = "DELETE_DXX_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_DXX = "CONNECTION_ON_DXX";
	public static final String CONNECTION_ON_DXX_REPORT = "CONNECTION_ON_DXX_REPORT";
	public static final String EXPORT_CONNECTION_ON_DXX = "EXPORT_CONNECTION_ON_DXX";
	public static final String INVENTORY_ON_DXX = "INVENTORY_ON_DXX";
	public static final String INVENTORY_ON_DXX_REPORT = "INVENTORY_ON_DXX_REPORT";
	public static final String EXPORT_INVENTORY_ON_DXX = "EXPORT_INVENTORY_ON_DXX";
	public static final String IP_CONFIGURATION_ON_DXX = "IP_CONFIGURATION_ON_DXX";
	public static final String IP_CONFIGURATION_V4_ON_DXX_REPORT = "IP_CONFIGURATION_V4_ON_DXX_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_DXX = "EXPORT_IP_CONFIGURATION_V4_ON_DXX";
	public static final String IP_CONFIGURATION_V6_ON_DXX_REPORT = "IP_CONFIGURATION_V6_ON_DXX_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_DXX = "EXPORT_IP_CONFIGURATION_V6_ON_DXX";
	public static final String VLAN_ON_DXX = "VLAN_ON_DXX";
	public static final String VLAN_ON_DXX_REPORT = "VLAN_ON_DXX_REPORT";
	public static final String EXPORT_VLAN_ON_DXX = "EXPORT_VLAN_ON_DXX";
	public static final String MANAGE_DOCUMENTS_ON_DXX = "MANAGE_DOCUMENTS_ON_DXX";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_DXX = "MANAGE_DOCUMENTS_REPORT_ON_DXX";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_DXX = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_DXX";
	public static final String ADD_MANAGE_DOCUMENTS_ON_DXX = "ADD_MANAGE_DOCUMENTS_ON_DXX";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_DXX = "DELETE_MANAGE_DOCUMENTS_ON_DXX";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_DXX = "VIEW_MANAGE_DOCUMENTS_ON_DXX";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_DXX = "DOWNLOAD_MANAGE_DOCUMENTS_ON_DXX";

	// Added to IT/MISC TRAFFIC
	public static final String IP_MISC_TRAFFIC_ELEMENT = "IP_MISC_TRAFFIC_ELEMENT";
	public static final String IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT = "IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "CREATE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "EDIT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "DELETE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_IP_MISC_TRAFFIC = "CONNECTION_ON_IP_MISC_TRAFFIC";
	public static final String CONNECTION_ON_IP_MISC_TRAFFIC_REPORT = "CONNECTION_ON_IP_MISC_TRAFFIC_REPORT";
	public static final String EXPORT_CONNECTION_ON_IP_MISC_TRAFFIC = "EXPORT_CONNECTION_ON_IP_MISC_TRAFFIC";
	public static final String INVENTORY_ON_IP_MISC_TRAFFIC = "INVENTORY_ON_IP_MISC_TRAFFIC";
	public static final String INVENTORY_ON_IP_MISC_TRAFFIC_REPORT = "INVENTORY_ON_IP_MISC_TRAFFIC_REPORT";
	public static final String EXPORT_INVENTORY_ON_IP_MISC_TRAFFIC = "EXPORT_INVENTORY_ON_IP_MISC_TRAFFIC";
	public static final String IP_CONFIGURATION_ON_IP_MISC_TRAFFIC = "IP_CONFIGURATION_ON_IP_MISC_TRAFFIC";
	public static final String IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_REPORT = "IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC = "EXPORT_IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC";
	public static final String IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_REPORT = "IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC = "EXPORT_IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC";
	public static final String VLAN_ON_IP_MISC_TRAFFIC = "VLAN_ON_IP_MISC_TRAFFIC";
	public static final String VLAN_ON_IP_MISC_TRAFFIC_REPORT = "VLAN_ON_IP_MISC_TRAFFIC_REPORT";
	public static final String EXPORT_VLAN_ON_IP_MISC_TRAFFIC = "EXPORT_VLAN_ON_IP_MISC_TRAFFIC";
	public static final String MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC = "MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_IP_MISC_TRAFFIC = "MANAGE_DOCUMENTS_REPORT_ON_IP_MISC_TRAFFIC";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC";
	public static final String ADD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC = "ADD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC = "DELETE_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC = "VIEW_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC = "DOWNLOAD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC";

	// Added to Repeater
	public static final String REPEATER_ELEMENT = "REPEATER_ELEMENT";
	public static final String REPEATER_CUSTOMIZABLE_CONFIGURATION = "REPEATER_CUSTOMIZABLE_CONFIGURATION";
	public static final String REPEATER_CUSTOMIZABLE_CONFIGURATION_REPORT = "REPEATER_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_REPEATER_CUSTOMIZABLE_CONFIGURATION = "EXPORT_REPEATER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_REPEATER_CUSTOMIZABLE_CONFIGURATION = "CREATE_REPEATER_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_REPEATER_CUSTOMIZABLE_CONFIGURATION = "EDIT_REPEATER_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_REPEATER_CUSTOMIZABLE_CONFIGURATION = "DELETE_REPEATER_CUSTOMIZABLE_CONFIGURATION";

	// Added to Logical Interface
	public static final String LOOPBACK_LOGICAL_INTERFACE = "LOOPBACK_LOGICAL_INTERFACE";
	public static final String LOOPBACK_LOGICAL_INTERFACE_REPORT = "LOOPBACK_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_LOOPBACK_LOGICAL_INTERFACE = "EXPORT_LOOPBACK_LOGICAL_INTERFACE";
	public static final String ETHERNET_TRUNK_LOGICAL_INTERFACE = "ETHERNET_TRUNK_LOGICAL_INTERFACE";
	public static final String ETHERNET_TRUNK_LOGICAL_INTERFACE_REPORT = "ETHERNET_TRUNK_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_ETHERNET_TRUNK_LOGICAL_INTERFACE = "EXPORT_ETHERNET_TRUNK_LOGICAL_INTERFACE";
	public static final String VIRTUAL_ETHERNET_LOGICAL_INTERFACE = "VIRTUAL_ETHERNET_LOGICAL_INTERFACE";
	public static final String VIRTUAL_ETHERNET_LOGICAL_INTERFACE_REPORT = "VIRTUAL_ETHERNET_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_VIRTUAL_ETHERNET_LOGICAL_INTERFACE = "EXPORT_VIRTUAL_ETHERNET_LOGICAL_INTERFACE";
	public static final String TUNNEL_LOGICAL_INTERFACE = "TUNNEL_LOGICAL_INTERFACE";
	public static final String TUNNEL_LOGICAL_INTERFACE_REPORT = "TUNNEL_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_TUNNEL_LOGICAL_INTERFACE = "EXPORT_TUNNEL_LOGICAL_INTERFACE";
	public static final String LAG_LOGICAL_INTERFACE = "LAG_LOGICAL_INTERFACE";
	public static final String LAG_LOGICAL_INTERFACE_REPORT = "LAG_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_LAG_LOGICAL_INTERFACE = "EXPORT_LAG_LOGICAL_INTERFACE";
	public static final String SERVICE_LOGICAL_INTERFACE = "SERVICE_LOGICAL_INTERFACE";
	public static final String SERVICE_LOGICAL_INTERFACE_REPORT = "SERVICE_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_SERVICE_LOGICAL_INTERFACE = "EXPORT_SERVICE_LOGICAL_INTERFACE";
	public static final String VLAN_LOGICAL_INTERFACE = "VLAN_LOGICAL_INTERFACE";
	public static final String VLAN_LOGICAL_INTERFACE_REPORT = "VLAN_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_VLAN_LOGICAL_INTERFACE = "EXPORT_VLAN_LOGICAL_INTERFACE";
	public static final String IP_TRUNK_LOGICAL_INTERFACE = "IP_TRUNK_LOGICAL_INTERFACE";
	public static final String IP_TRUNK_LOGICAL_INTERFACE_REPORT = "IP_TRUNK_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_IP_TRUNK_LOGICAL_INTERFACE = "EXPORT_IP_TRUNK_LOGICAL_INTERFACE";
	public static final String MP_GROUP_LOGICAL_INTERFACE = "MP_GROUP_LOGICAL_INTERFACE";
	public static final String MP_GROUP_LOGICAL_INTERFACE_REPORT = "MP_GROUP_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_MP_GROUP_LOGICAL_INTERFACE = "EXPORT_MP_GROUP_LOGICAL_INTERFACE";
	public static final String RING_LOGICAL_INTERFACE = "RING_LOGICAL_INTERFACE";
	public static final String RING_LOGICAL_INTERFACE_REPORT = "RING_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_RING_LOGICAL_INTERFACE = "EXPORT_RING_LOGICAL_INTERFACE";
	public static final String SYSTEM_LOGICAL_INTERFACE = "SYSTEM_LOGICAL_INTERFACE";
	public static final String SYSTEM_LOGICAL_INTERFACE_REPORT = "SYSTEM_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_SYSTEM_LOGICAL_INTERFACE = "EXPORT_SYSTEM_LOGICAL_INTERFACE";
	public static final String BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE = "BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE";
	public static final String BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_REPORT = "BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE = "EXPORT_BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE";
	public static final String GLOBAL_MP_GROUP_LOGICAL_INTERFACE = "GLOBAL_MP_GROUP_LOGICAL_INTERFACE";
	public static final String GLOBAL_MP_GROUP_LOGICAL_INTERFACE_REPORT = "GLOBAL_MP_GROUP_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_GLOBAL_MP_GROUP_LOGICAL_INTERFACE = "EXPORT_GLOBAL_MP_GROUP_LOGICAL_INTERFACE";
	public static final String CPOS_TRUNK_LOGICAL_INTERFACE = "CPOS_TRUNK_LOGICAL_INTERFACE";
	public static final String CPOS_TRUNK_LOGICAL_INTERFACE_REPORT = "CPOS_TRUNK_LOGICAL_INTERFACE_REPORT";
	public static final String EXPORT_CPOS_TRUNK_LOGICAL_INTERFACE = "EXPORT_CPOS_TRUNK_LOGICAL_INTERFACE";
	public static final String VIRTUAL_INTERFACE_SERVICE = "VIRTUAL_INTERFACE_SERVICE";
	public static final String GLOBAL_MP_GROUP_REPORT = "GLOBAL_MP_GROUP_REPORT";
	public static final String PORT_CHANNEL_LOGICAL_INTERFACE = "PORT_CHANNEL_LOGICAL_INTERFACE";
	// Added to Customers Management
	public static final String CUSTOMERS_MANAGEMENT_ELEMENT = "CUSTOMERS_MANAGEMENT_ELEMENT";

	// Added to IP Address Management
	public static final String IP_SEARCH_V4_ON_IP_ADDRESS_MANAGEMENT = "IP_SEARCH_V4_ON_IP_ADDRESS_MANAGEMENT";
	public static final String IP_SEARCH_V6_ON_IP_ADDRESS_MANAGEMENT = "IP_SEARCH_V6_ON_IP_ADDRESS_MANAGEMENT";
	public static final String IP_DATA_ON_IP_ADDRESS_MANAGEMENT = "IP_DATA_ON_IP_ADDRESS_MANAGEMENT";
	public static final String IP_DATA_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "IP_DATA_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_IP_DATA_ON_IP_ADDRESS_MANAGEMENT = "CREATE_IP_DATA_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT = "EDIT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvIPData = "DELETE_InvIPData";
	public static final String IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT = "IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT";
	public static final String IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT = "CREATE_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT = "EDIT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvIPDataV6 = "DELETE_InvIPDataV6";
	public static final String IP_RANGE_ON_IP_ADDRESS_MANAGEMENT = "IP_RANGE_ON_IP_ADDRESS_MANAGEMENT";
	public static final String IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT = "CREATE_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT = "EDIT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvIPRange = "DELETE_InvIPRange";
	public static final String NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT = "NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT";
	public static final String NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT = "CREATE_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT = "EDIT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvNgooss = "DELETE_InvNgooss";
	public static final String ADSL_ON_IP_ADDRESS_MANAGEMENT = "ADSL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String ADSL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "ADSL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_ADSL_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_ADSL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_ADSL_ON_IP_ADDRESS_MANAGEMENT = "CREATE_ADSL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_ADSL_ON_IP_ADDRESS_MANAGEMENT = "EDIT_ADSL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvAdsl = "DELETE_InvAdsl";
	public static final String ILL_ON_IP_ADDRESS_MANAGEMENT = "ILL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String ILL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "ILL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_ILL_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_ILL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_ILL_ON_IP_ADDRESS_MANAGEMENT = "CREATE_ILL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_ILL_ON_IP_ADDRESS_MANAGEMENT = "EDIT_ILL_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvIll = "DELETE_InvIll";
	public static final String PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT = "PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT";
	public static final String PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT = "CREATE_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT = "EDIT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvIpPrefix = "DELETE_InvIpPrefix";
	public static final String DHCP_IP_ON_IP_ADDRESS_MANAGEMENT = "DHCP_IP_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT = "DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT = "EXPORT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT";
	public static final String CREATE_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT = "CREATE_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT";
	public static final String EDIT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT = "EDIT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT";
	public static final String DELETE_InvDhcpIp = "DELETE_InvDhcpIp";

//	Added to Internal Link
	public static final String INTERNAL_LINK_ELEMENT = "INTERNAL_LINK_ELEMENT";
	public static final String INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION = "INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT = "INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION = "EXPORT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION = "CREATE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION = "EDIT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION = "DELETE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String INTERNAL_LINK_PORT_ASSOCIATIONS = "INTERNAL_LINK_PORT_ASSOCIATIONS";
	public static final String MANAGE_DOCUMENTS_ON_INTERNAL_LINK = "MANAGE_DOCUMENTS_ON_INTERNAL_LINK";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_INTERNAL_LINK = "MANAGE_DOCUMENTS_REPORT_ON_INTERNAL_LINK";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_INTERNAL_LINK = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_INTERNAL_LINK";
	public static final String ADD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK = "ADD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_INTERNAL_LINK = "DELETE_MANAGE_DOCUMENTS_ON_INTERNAL_LINK";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_INTERNAL_LINK = "VIEW_MANAGE_DOCUMENTS_ON_INTERNAL_LINK";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK = "DOWNLOAD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK";

	// Added to BTS
	public static final String BTS_ELEMENT = "BTS_ELEMENT";
	public static final String BTS_CUSTOMIZABLE_CONFIGURATION = "BTS_CUSTOMIZABLE_CONFIGURATION";
	public static final String BTS_CUSTOMIZABLE_CONFIGURATION_REPORT = "BTS_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_BTS_CUSTOMIZABLE_CONFIGURATION = "EXPORT_BTS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_BTS_CUSTOMIZABLE_CONFIGURATION = "CREATE_BTS_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_BTS_CUSTOMIZABLE_CONFIGURATION = "EDIT_BTS_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_BTS_CUSTOMIZABLE_CONFIGURATION = "DELETE_BTS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_BTS = "CONNECTION_ON_BTS";
	public static final String CONNECTION_ON_BTS_REPORT = "CONNECTION_ON_BTS_REPORT";
	public static final String EXPORT_CONNECTION_ON_BTS = "EXPORT_CONNECTION_ON_BTS";
	public static final String INVENTORY_ON_BTS = "INVENTORY_ON_BTS";
	public static final String INVENTORY_ON_BTS_REPORT = "INVENTORY_ON_BTS_REPORT";
	public static final String EXPORT_INVENTORY_ON_BTS = "EXPORT_INVENTORY_ON_BTS";
	public static final String IP_CONFIGURATION_ON_BTS = "IP_CONFIGURATION_ON_BTS";
	public static final String IP_CONFIGURATION_V4_ON_BTS_REPORT = "IP_CONFIGURATION_V4_ON_BTS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_BTS = "EXPORT_IP_CONFIGURATION_V4_ON_BTS";
	public static final String IP_CONFIGURATION_V6_ON_BTS_REPORT = "IP_CONFIGURATION_V6_ON_BTS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_BTS = "EXPORT_IP_CONFIGURATION_V6_ON_BTS";
	public static final String VLAN_ON_BTS = "VLAN_ON_BTS";
	public static final String VLAN_ON_BTS_REPORT = "VLAN_ON_BTS_REPORT";
	public static final String EXPORT_VLAN_ON_BTS = "EXPORT_VLAN_ON_BTS";
	public static final String BTS_NETWORKING = "BTS_NETWORKING";
	public static final String BTS_DIMENSIONING = "BTS_DIMENSIONING";
	public static final String BTS_INTERFACES = "BTS_INTERFACES";
	public static final String BTS_INTERFACES_REPORT = "BTS_INTERFACES_REPORT";
	public static final String EXPORT_BTS_INTERFACES = "EXPORT_BTS_INTERFACES";
	public static final String CREATE_BTS_INTERFACES = "CREATE_BTS_INTERFACES";
	public static final String EDIT_BTS_INTERFACES = "EDIT_BTS_INTERFACES";
	public static final String DELETE_BTS_INTERFACES = "DELETE_BTS_INTERFACES";
	public static final String BTS_2G_CELL = "BTS_2G_CELL";
	public static final String BTS_2G_CELL_REPORT = "BTS_2G_CELL_REPORT";
	public static final String EXPORT_BTS_2G_CELL = "EXPORT_BTS_2G_CELL";
	public static final String CREATE_BTS_2G_CELL = "CREATE_BTS_2G_CELL";
	public static final String EDIT_BTS_2G_CELL = "EDIT_BTS_2G_CELL";
	public static final String DELETE_BTS_2G_CELL = "DELETE_BTS_2G_CELL";
	public static final String BTS_MANAGE_DOCUMENTS = "BTS_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_BTS = "MANAGE_DOCUMENTS_REPORT_ON_BTS";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BTS = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BTS";
	public static final String ADD_MANAGE_DOCUMENTS_ON_BTS = "ADD_MANAGE_DOCUMENTS_ON_BTS";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_BTS = "DELETE_MANAGE_DOCUMENTS_ON_BTS";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_BTS = "VIEW_MANAGE_DOCUMENTS_ON_BTS";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_BTS = "DOWNLOAD_MANAGE_DOCUMENTS_ON_BTS";
	public static final String ASSET_TRACKING_AREA_BTS_REPORT = "ASSET_TRACKING_BTS_REPORT";
	public static final String ASSET_TRACKING_AREA_BTS_EXPORT = "ASSET_TRACKING_AREA_BTS_EXPORT";

	public static final String ASSET_TRACKING_AREA_BSC_REPORT = "ASSET_TRACKING_AREA_BSC_REPORT";
	public static final String CREATE_PCU_CARD_REPORT = "CREATE_PCU_CARD_REPORT";
	public static final String ASSET_TRACKING_AREA_BSC_EXPORT = "ASSET_TRACKING_AREA_BSC_EXPORT";
	public static final String ASSET_TRACKING_AREA_ADM_REPORT = "ASSET_TRACKING_AREA_ADM_REPORT";
	public static final String ASSET_TRACKING_AREA_ADM_EXPORT = "ASSET_TRACKING_AREA_ADM_EXPORT";
	public static final String ASSET_TRACKING_AREA_GGSN_REPORT = "ASSET_TRACKING_AREA_GGSN_REPORT";
	public static final String ASSET_TRACKING_AREA_GGSN_EXPORT = "ASSET_TRACKING_AREA_GGSN_EXPORT";
	public static final String ASSET_TRACKING_AREA_ENODEB_REPORT = "ASSET_TRACKING_AREA_ENODEB_REPORT";
	public static final String ASSET_TRACKING_AREA_ENODEB_EXPORT = "ASSET_TRACKING_AREA_ENODEB_EXPORT";
	public static final String ASSET_TRACKING_AREA_GNODEB_REPORT = "ASSET_TRACKING_AREA_GNODEB_REPORT";
	public static final String ASSET_TRACKING_AREA_GNODEB_EXPORT = "ASSET_TRACKING_AREA_GNODEB_EXPORT";
	public static final String ASSET_TRACKING_AREA_HLR_REPORT = "ASSET_TRACKING_AREA_HLR_REPORT";
	public static final String ASSET_TRACKING_AREA_HLR_EXPORT = "ASSET_TRACKING_AREA_HLR_EXPORT";
	public static final String ASSET_TRACKING_AREA_HSS_REPORT = "ASSET_TRACKING_AREA_HSS_REPORT";
	public static final String ASSET_TRACKING_AREA_HSS_EXPORT = "ASSET_TRACKING_AREA_HSS_EXPORT";
	public static final String ASSET_TRACKING_AREA_IDU_REPORT = "ASSET_TRACKING_AREA_IDU_REPORT";
	public static final String ASSET_TRACKING_AREA_IDU_EXPORT = "ASSET_TRACKING_AREA_IDU_EXPORT";
	public static final String ASSET_TRACKING_AREA_MDU_REPORT = "ASSET_TRACKING_AREA_MDU_REPORT";
	public static final String ASSET_TRACKING_AREA_MDU_EXPORT = "ASSET_TRACKING_AREA_MDU_EXPORT";
	public static final String ASSET_TRACKING_AREA_MFS_REPORT = "ASSET_TRACKING_AREA_MFS_REPORT";
	public static final String ASSET_TRACKING_AREA_MFS_EXPORT = "ASSET_TRACKING_AREA_MFS_EXPORT";
	public static final String ASSET_TRACKING_AREA_MGW_REPORT = "ASSET_TRACKING_AREA_MGW_REPORT";
	public static final String ASSET_TRACKING_AREA_MGW_EXPORT = "ASSET_TRACKING_AREA_MGW_EXPORT";
	public static final String ASSET_TRACKING_AREA_MME_REPORT = "ASSET_TRACKING_AREA_MME_REPORT";
	public static final String ASSET_TRACKING_AREA_MME_EXPORT = "ASSET_TRACKING_AREA_MME_EXPORT";
	public static final String ASSET_TRACKING_AREA_MSC_REPORT = "ASSET_TRACKING_AREA_MSC_REPORT";
	public static final String ASSET_TRACKING_AREA_MSC_EXPORT = "ASSET_TRACKING_AREA_MSC_EXPORT";
	public static final String ASSET_TRACKING_AREA_MSS_REPORT = "ASSET_TRACKING_AREA_MSS_REPORT";
	public static final String ASSET_TRACKING_AREA_MSS_EXPORT = "ASSET_TRACKING_AREA_MSS_EXPORT";
	public static final String ASSET_TRACKING_AREA_NODEB_REPORT = "ASSET_TRACKING_AREA_NODEB_REPORT";
	public static final String ASSET_TRACKING_AREA_NODEB_EXPORT = "ASSET_TRACKING_AREA_NODEB_EXPORT";
	public static final String ASSET_TRACKING_AREA_ONT_REPORT = "ASSET_TRACKING_AREA_ONT_REPORT";
	public static final String ASSET_TRACKING_AREA_ONT_EXPORT = "ASSET_TRACKING_AREA_ONT_EXPORT";
	public static final String ASSET_TRACKING_AREA_PGW_REPORT = "ASSET_TRACKING_AREA_PGW_REPORT";
	public static final String ASSET_TRACKING_AREA_PGW_EXPORT = "ASSET_TRACKING_AREA_PGW_EXPORT";
	public static final String ASSET_TRACKING_AREA_SGSN_REPORT = "ASSET_TRACKING_AREA_SGSN_REPORT";
	public static final String ASSET_TRACKING_AREA_SGSN_EXPORT = "ASSET_TRACKING_AREA_SGSN_EXPORT";
	public static final String ASSET_TRACKING_AREA_SGW_REPORT = "ASSET_TRACKING_AREA_SGW_REPORT";
	public static final String ASSET_TRACKING_AREA_SGW_EXPORT = "ASSET_TRACKING_AREA_SGW_EXPORT";
	public static final String ASSET_TRACKING_AREA_WDM_REPORT = "ASSET_TRACKING_AREA_WDM_REPORT";
	public static final String ASSET_TRACKING_AREA_WDM_EXPORT = "ASSET_TRACKING_AREA_WDM_EXPORT";
	public static final String ASSET_TRACKING_AREA_XDSL_BOX_REPORT = "ASSET_TRACKING_AREA_XDSL_BOX_REPORT";
	public static final String ASSET_TRACKING_AREA_XDSL_BOX_EXPORT = "ASSET_TRACKING_AREA_XDSL_BOX_EXPORT";
	public static final String ASSET_TRACKING_AREA_XDSL_SPLITTER_REPORT = "ASSET_TRACKING_AREA_XDSL_SPLITTER_REPORT";
	public static final String ASSET_TRACKING_AREA_XDSL_SPLITTER_EXPORT = "ASSET_TRACKING_AREA_XDSL_SPLITTER_EXPORT";
	public static final String ASSET_TRACKING_AREA_SPLICE_MODULE_REPORT = "ASSET_TRACKING_AREA_SPLICE_MODULE_REPORT";
	public static final String ASSET_TRACKING_AREA_SPLICE_MODULE_EXPORT = "ASSET_TRACKING_AREA_SPLICE_MODULE_EXPORT";

	// Added to NodeB
	public static final String NODE_B_ELEMENT = "NODE_B_ELEMENT";
	public static final String NODE_B_CUSTOMIZABLE_CONFIGURATION = "NODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String NODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT = "NODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_NODE_B_CUSTOMIZABLE_CONFIGURATION = "EXPORT_NODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_NODE_B_CUSTOMIZABLE_CONFIGURATION = "CREATE_NODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_NODE_B_CUSTOMIZABLE_CONFIGURATION = "EDIT_NODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_NODE_B_CUSTOMIZABLE_CONFIGURATION = "DELETE_NODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_NODE_B = "CONNECTION_ON_NODE_B";
	public static final String CONNECTION_ON_NODE_B_REPORT = "CONNECTION_ON_NODE_B_REPORT";
	public static final String EXPORT_CONNECTION_ON_NODE_B = "EXPORT_CONNECTION_ON_NODE_B";
	public static final String INVENTORY_ON_NODE_B = "INVENTORY_ON_NODE_B";
	public static final String INVENTORY_ON_NODE_B_REPORT = "INVENTORY_ON_NODE_B_REPORT";
	public static final String EXPORT_INVENTORY_ON_NODE_B = "EXPORT_INVENTORY_ON_NODE_B";
	public static final String IP_CONFIGURATION_ON_NODE_B = "IP_CONFIGURATION_ON_NODE_B";
	public static final String IP_CONFIGURATION_V4_ON_NODE_B_REPORT = "IP_CONFIGURATION_V4_ON_NODE_B_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_NODE_B = "EXPORT_IP_CONFIGURATION_V4_ON_NODE_B";
	public static final String IP_CONFIGURATION_V6_ON_NODE_B_REPORT = "IP_CONFIGURATION_V6_ON_NODE_B_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_NODE_B = "EXPORT_IP_CONFIGURATION_V6_ON_NODE_B";
	public static final String VLAN_ON_NODE_B = "VLAN_ON_NODE_B";
	public static final String VLAN_ON_NODE_B_REPORT = "VLAN_ON_NODE_B_REPORT";
	public static final String EXPORT_VLAN_ON_NODE_B = "EXPORT_VLAN_ON_NODE_B";
	public static final String NODE_B_NETWORKING = "NODE_B_NETWORKING";
	public static final String NODE_B_DIMENSIONING = "NODE_B_DIMENSIONING";
	public static final String NODE_B_INTERFACES = "NODE_B_INTERFACES";
	public static final String NODE_B_INTERFACES_REPORT = "NODE_B_INTERFACES_REPORT";
	public static final String EXPORT_NODE_B_INTERFACES = "EXPORT_NODE_B_INTERFACES";
	public static final String CREATE_NODE_B_INTERFACES = "CREATE_NODE_B_INTERFACES";
	public static final String EDIT_NODE_B_INTERFACES = "EDIT_NODE_B_INTERFACES";
	public static final String DELETE_NODE_B_INTERFACES = "DELETE_NODE_B_INTERFACES";
	public static final String NODE_B_3G_CELL = "NODE_B_3G_CELL";
	public static final String NODE_B_3G_CELL_REPORT = "NODE_B_3G_CELL_REPORT";
	public static final String EXPORT_NODE_B_3G_CELL = "EXPORT_NODE_B_3G_CELL";
	public static final String CREATE_NODE_B_3G_CELL = "CREATE_NODE_B_3G_CELL";
	public static final String EDIT_NODE_B_3G_CELL = "EDIT_NODE_B_3G_CELL";
	public static final String DELETE_NODE_B_3G_CELL = "DELETE_NODE_B_3G_CELL";
	public static final String NODE_B_MANAGE_DOCUMENTS = "NODE_B_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_NODE_B = "MANAGE_DOCUMENTS_REPORT_ON_NODE_B";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_NODE_B = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_NODE_B";
	public static final String ADD_MANAGE_DOCUMENTS_ON_NODE_B = "ADD_MANAGE_DOCUMENTS_ON_NODE_B";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_NODE_B = "DELETE_MANAGE_DOCUMENTS_ON_NODE_B";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_NODE_B = "VIEW_MANAGE_DOCUMENTS_ON_NODE_B";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_NODE_B = "DOWNLOAD_MANAGE_DOCUMENTS_ON_NODE_B";

	// Added to ENodeB
	public static final String ENODE_B_ELEMENT = "ENODE_B_ELEMENT";
	public static final String ENODE_B_CUSTOMIZABLE_CONFIGURATION = "ENODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String ENODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT = "ENODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ENODE_B_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ENODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ENODE_B_CUSTOMIZABLE_CONFIGURATION = "CREATE_ENODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ENODE_B_CUSTOMIZABLE_CONFIGURATION = "EDIT_ENODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ENODE_B_CUSTOMIZABLE_CONFIGURATION = "DELETE_ENODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_ENODE_B = "CONNECTION_ON_ENODE_B";
	public static final String CONNECTION_ON_ENODE_B_REPORT = "CONNECTION_ON_ENODE_B_REPORT";
	public static final String EXPORT_CONNECTION_ON_ENODE_B = "EXPORT_CONNECTION_ON_ENODE_B";
	public static final String INVENTORY_ON_ENODE_B = "INVENTORY_ON_ENODE_B";
	public static final String INVENTORY_ON_ENODE_B_REPORT = "INVENTORY_ON_ENODE_B_REPORT";
	public static final String EXPORT_INVENTORY_ON_ENODE_B = "EXPORT_INVENTORY_ON_ENODE_B";
	public static final String IP_CONFIGURATION_ON_ENODE_B = "IP_CONFIGURATION_ON_ENODE_B";
	public static final String IP_CONFIGURATION_V4_ON_ENODE_B_REPORT = "IP_CONFIGURATION_V4_ON_ENODE_B_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_ENODE_B = "EXPORT_IP_CONFIGURATION_V4_ON_ENODE_B";
	public static final String IP_CONFIGURATION_V6_ON_ENODE_B_REPORT = "IP_CONFIGURATION_V6_ON_ENODE_B_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_ENODE_B = "EXPORT_IP_CONFIGURATION_V6_ON_ENODE_B";
	public static final String VLAN_ON_ENODE_B = "VLAN_ON_ENODE_B";
	public static final String VLAN_ON_ENODE_B_REPORT = "VLAN_ON_ENODE_B_REPORT";
	public static final String EXPORT_VLAN_ON_ENODE_B = "EXPORT_VLAN_ON_ENODE_B";
	public static final String ENODE_B_NETWORKING = "ENODE_B_NETWORKING";
	public static final String ENODE_B_DIMENSIONING = "ENODE_B_DIMENSIONING";
	public static final String ENODE_B_INTERFACES = "ENODE_B_INTERFACES";
	public static final String ENODE_B_INTERFACES_REPORT = "ENODE_B_INTERFACES_REPORT";
	public static final String EXPORT_ENODE_B_INTERFACES = "EXPORT_ENODE_B_INTERFACES";
	public static final String CREATE_ENODE_B_INTERFACES = "CREATE_ENODE_B_INTERFACES";
	public static final String EDIT_ENODE_B_INTERFACES = "EDIT_ENODE_B_INTERFACES";
	public static final String DELETE_ENODE_B_INTERFACES = "DELETE_ENODE_B_INTERFACES";
	public static final String ENODE_B_4G_CELL = "ENODE_B_4G_CELL";
	public static final String ENODE_B_4G_CELL_REPORT = "ENODE_B_4G_CELL_REPORT";
	public static final String EXPORT_ENODE_B_4G_CELL = "EXPORT_ENODE_B_4G_CELL";
	public static final String CREATE_ENODE_B_4G_CELL = "CREATE_ENODE_B_4G_CELL";
	public static final String EDIT_ENODE_B_4G_CELL = "EDIT_ENODE_B_4G_CELL";
	public static final String DELETE_ENODE_B_4G_CELL = "DELETE_ENODE_B_4G_CELL";
	public static final String ENODE_B_MANAGE_DOCUMENTS = "ENODE_B_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_ENODE_B = "MANAGE_DOCUMENTS_REPORT_ON_ENODE_B";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ENODE_B = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ENODE_B";
	public static final String ADD_MANAGE_DOCUMENTS_ON_ENODE_B = "ADD_MANAGE_DOCUMENTS_ON_ENODE_B";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_ENODE_B = "DELETE_MANAGE_DOCUMENTS_ON_ENODE_B";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_ENODE_B = "VIEW_MANAGE_DOCUMENTS_ON_ENODE_B";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_ENODE_B = "DOWNLOAD_MANAGE_DOCUMENTS_ON_ENODE_B";

	// Added to Bsc
	public static final String BSC_ELEMENT = "BSC_ELEMENT";
	public static final String BSC_CUSTOMIZABLE_CONFIGURATION = "BSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String BSC_CUSTOMIZABLE_CONFIGURATION_REPORT = "BSC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_BSC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_BSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_BSC_CUSTOMIZABLE_CONFIGURATION = "CREATE_BSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_BSC_CUSTOMIZABLE_CONFIGURATION = "EDIT_BSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_BSC_CUSTOMIZABLE_CONFIGURATION = "DELETE_BSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_BSC = "CONNECTION_ON_BSC";
	public static final String CONNECTION_ON_BSC_REPORT = "CONNECTION_ON_BSC_REPORT";
	public static final String EXPORT_CONNECTION_ON_BSC = "EXPORT_CONNECTION_ON_BSC";
	public static final String INVENTORY_ON_BSC = "INVENTORY_ON_BSC";
	public static final String INVENTORY_ON_BSC_REPORT = "INVENTORY_ON_BSC_REPORT";
	public static final String EXPORT_INVENTORY_ON_BSC = "EXPORT_INVENTORY_ON_BSC";
	public static final String IP_CONFIGURATION_ON_BSC = "IP_CONFIGURATION_ON_BSC";
	public static final String IP_CONFIGURATION_V4_ON_BSC_REPORT = "IP_CONFIGURATION_V4_ON_BSC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_BSC = "EXPORT_IP_CONFIGURATION_V4_ON_BSC";
	public static final String IP_CONFIGURATION_V6_ON_BSC_REPORT = "IP_CONFIGURATION_V6_ON_BSC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_BSC = "EXPORT_IP_CONFIGURATION_V6_ON_BSC";
	public static final String VLAN_ON_BSC = "VLAN_ON_BSC";
	public static final String VLAN_ON_BSC_REPORT = "VLAN_ON_BSC_REPORT";
	public static final String EXPORT_VLAN_ON_BSC = "EXPORT_VLAN_ON_BSC";
	public static final String BSC_NETWORKING = "BSC_NETWORKING";
	public static final String BSC_DIMENSIONING = "BSC_DIMENSIONING";
	public static final String BSC_INTERFACES = "BSC_INTERFACES";
	public static final String BSC_INTERFACES_REPORT = "BSC_INTERFACES_REPORT";
	public static final String EXPORT_BSC_INTERFACES = "EXPORT_BSC_INTERFACES";
	public static final String CREATE_BSC_INTERFACES = "CREATE_BSC_INTERFACES";
	public static final String EDIT_BSC_INTERFACES = "EDIT_BSC_INTERFACES";
	public static final String DELETE_BSC_INTERFACES = "DELETE_BSC_INTERFACES";
	public static final String BSC_MANAGE_DOCUMENTS = "BSC_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_BSC = "MANAGE_DOCUMENTS_REPORT_ON_BSC";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BSC = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BSC";
	public static final String ADD_MANAGE_DOCUMENTS_ON_BSC = "ADD_MANAGE_DOCUMENTS_ON_BSC";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_BSC = "DELETE_MANAGE_DOCUMENTS_ON_BSC";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_BSC = "VIEW_MANAGE_DOCUMENTS_ON_BSC";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_BSC = "DOWNLOAD_MANAGE_DOCUMENTS_ON_BSC";

	// Added to Ran_Bs
	public static final String RAN_BS_ELEMENT = "RAN_BS_ELEMENT";
	public static final String RAN_BS_CUSTOMIZABLE_CONFIGURATION = "RAN_BS_CUSTOMIZABLE_CONFIGURATION";
	public static final String RAN_BS_CUSTOMIZABLE_CONFIGURATION_REPORT = "RAN_BS_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_RAN_BS_CUSTOMIZABLE_CONFIGURATION = "EXPORT_RAN_BS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_RAN_BS_CUSTOMIZABLE_CONFIGURATION = "CREATE_RAN_BS_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_RAN_BS_CUSTOMIZABLE_CONFIGURATION = "EDIT_RAN_BS_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_RAN_BS_CUSTOMIZABLE_CONFIGURATION = "DELETE_RAN_BS_CUSTOMIZABLE_CONFIGURATION";
	public static final String VLAN_ON_RAN_BS = "VLAN_ON_RAN_BS";
	public static final String VLAN_ON_RAN_BS_REPORT = "VLAN_ON_RAN_BS_REPORT";
	public static final String EXPORT_VLAN_ON_RAN_BS = "EXPORT_VLAN_ON_RAN_BS";
	public static final String IP_CONFIGURATION_ON_RAN_BS = "IP_CONFIGURATION_ON_RAN_BS";
	public static final String IP_CONFIGURATION_V4_ON_RAN_BS_REPORT = "IP_CONFIGURATION_V4_ON_RAN_BS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_RAN_BS = "EXPORT_IP_CONFIGURATION_V4_ON_RAN_BS";
	public static final String IP_CONFIGURATION_V6_ON_RAN_BS_REPORT = "IP_CONFIGURATION_V6_ON_RAN_BS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_RAN_BS = "EXPORT_IP_CONFIGURATION_V6_ON_RAN_BS";
	public static final String INVENTORY_ON_RAN_BS = "INVENTORY_ON_RAN_BS";
	public static final String INVENTORY_ON_RAN_BS_REPORT = "INVENTORY_ON_RAN_BS_REPORT";
	public static final String EXPORT_INVENTORY_ON_RAN_BS = "EXPORT_INVENTORY_ON_RAN_BS";
	public static final String CONNECTION_ON_RAN_BS = "CONNECTION_ON_RAN_BS";
	public static final String CONNECTION_ON_RAN_BS_REPORT = "CONNECTION_ON_RAN_BS_REPORT";
	public static final String EXPORT_CONNECTION_ON_RAN_BS = "EXPORT_CONNECTION_ON_RAN_BS";
	public static final String RAN_BS_NETWORKING = "RAN_BS_NETWORKING";
	public static final String RAN_BS_DIMENSIONING = "RAN_BS_DIMENSIONING";
	public static final String RAN_BS_INTERFACES = "RAN_BS_INTERFACES";
	public static final String RAN_BS_INTERFACES_REPORT = "RAN_BS_INTERFACES_REPORT";
	public static final String EXPORT_RAN_BS_INTERFACES = "EXPORT_RAN_BS_INTERFACES";
	public static final String CREATE_RAN_BS_INTERFACES = "CREATE_RAN_BS_INTERFACES";
	public static final String EDIT_RAN_BS_INTERFACES = "EDIT_RAN_BS_INTERFACES";
	public static final String DELETE_RAN_BS_INTERFACES = "DELETE_RAN_BS_INTERFACES";
	public static final String RAN_BS_MANAGE_DOCUMENTS = "RAN_BS_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_RAN_BS = "MANAGE_DOCUMENTS_REPORT_ON_RAN_BS";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RAN_BS = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RAN_BS";
	public static final String ADD_MANAGE_DOCUMENTS_ON_RAN_BS = "ADD_MANAGE_DOCUMENTS_ON_RAN_BS";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_RAN_BS = "DELETE_MANAGE_DOCUMENTS_ON_RAN_BS";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_RAN_BS = "VIEW_MANAGE_DOCUMENTS_ON_RAN_BS";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_RAN_BS = "DOWNLOAD_MANAGE_DOCUMENTS_ON_RAN_BS";

	// Added to Rnc
	public static final String RNC_ELEMENT = "RNC_ELEMENT";
	public static final String CONNECTION_ON_RNC = "CONNECTION_ON_RNC";
	public static final String CONNECTION_ON_RNC_REPORT = "CONNECTION_ON_RNC_REPORT";
	public static final String EXPORT_CONNECTION_ON_RNC = "EXPORT_CONNECTION_ON_RNC";
	public static final String RNC_CUSTOMIZABLE_CONFIGURATION = "RNC_CUSTOMIZABLE_CONFIGURATION";
	public static final String RNC_CUSTOMIZABLE_CONFIGURATION_REPORT = "RNC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_RNC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_RNC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_RNC_CUSTOMIZABLE_CONFIGURATION = "CREATE_RNC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_RNC_CUSTOMIZABLE_CONFIGURATION = "EDIT_RNC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_RNC_CUSTOMIZABLE_CONFIGURATION = "DELETE_RNC_CUSTOMIZABLE_CONFIGURATION";
	public static final String INVENTORY_ON_RNC = "INVENTORY_ON_RNC";
	public static final String INVENTORY_ON_RNC_REPORT = "INVENTORY_ON_RNC_REPORT";
	public static final String EXPORT_INVENTORY_ON_RNC = "EXPORT_INVENTORY_ON_RNC";
	public static final String IP_CONFIGURATION_ON_RNC = "IP_CONFIGURATION_ON_RNC";
	public static final String IP_CONFIGURATION_V4_ON_RNC_REPORT = "IP_CONFIGURATION_V4_ON_RNC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_RNC = "EXPORT_IP_CONFIGURATION_V4_ON_RNC";
	public static final String IP_CONFIGURATION_V6_ON_RNC_REPORT = "IP_CONFIGURATION_V6_ON_RNC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_RNC = "EXPORT_IP_CONFIGURATION_V6_ON_RNC";
	public static final String VLAN_ON_RNC = "VLAN_ON_RNC";
	public static final String VLAN_ON_RNC_REPORT = "VLAN_ON_RNC_REPORT";
	public static final String EXPORT_VLAN_ON_RNC = "EXPORT_VLAN_ON_RNC";
	public static final String RNC_NETWORKING = "RNC_NETWORKING";
	public static final String RNC_DIMENSIONING = "RNC_DIMENSIONING";
	public static final String RNC_INTERFACES = "RNC_INTERFACES";
	public static final String RNC_INTERFACES_REPORT = "RNC_INTERFACES_REPORT";
	public static final String EXPORT_RNC_INTERFACES = "EXPORT_RNC_INTERFACES";
	public static final String CREATE_RNC_INTERFACES = "CREATE_RNC_INTERFACES";
	public static final String EDIT_RNC_INTERFACES = "EDIT_RNC_INTERFACES";
	public static final String DELETE_RNC_INTERFACES = "DELETE_RNC_INTERFACES";
	public static final String RNC_MANAGE_DOCUMENTS = "RNC_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_RNC = "MANAGE_DOCUMENTS_REPORT_ON_RNC";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RNC = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RNC";
	public static final String ADD_MANAGE_DOCUMENTS_ON_RNC = "ADD_MANAGE_DOCUMENTS_ON_RNC";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_RNC = "DELETE_MANAGE_DOCUMENTS_ON_RNC";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_RNC = "VIEW_MANAGE_DOCUMENTS_ON_RNC";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_RNC = "DOWNLOAD_MANAGE_DOCUMENTS_ON_RNC";

	// Added to SRan Controller
	public static final String SRAN_CONTROLLER_ELEMENT = "SRAN_CONTROLLER_ELEMENT";
	public static final String SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION = "SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION";
	public static final String SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_REPORT = "SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION = "EXPORT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION = "CREATE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION = "EDIT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION = "DELETE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_SRAN_CONTROLLER = "CONNECTION_ON_SRAN_CONTROLLER";
	public static final String CONNECTION_ON_SRAN_CONTROLLER_REPORT = "CONNECTION_ON_SRAN_CONTROLLER_REPORT";
	public static final String EXPORT_CONNECTION_ON_SRAN_CONTROLLER = "EXPORT_CONNECTION_ON_SRAN_CONTROLLER";
	public static final String INVENTORY_ON_SRAN_CONTROLLER = "INVENTORY_ON_SRAN_CONTROLLER";
	public static final String INVENTORY_ON_SRAN_CONTROLLER_REPORT = "INVENTORY_ON_SRAN_CONTROLLER_REPORT";
	public static final String EXPORT_INVENTORY_ON_SRAN_CONTROLLER = "EXPORT_INVENTORY_ON_SRAN_CONTROLLER";
	public static final String IP_CONFIGURATION_ON_SRAN_CONTROLLER = "IP_CONFIGURATION_ON_SRAN_CONTROLLER";
	public static final String IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_REPORT = "IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER = "EXPORT_IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER";
	public static final String IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_REPORT = "IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER = "EXPORT_IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER";
	public static final String VLAN_ON_SRAN_CONTROLLER = "VLAN_ON_SRAN_CONTROLLER";
	public static final String VLAN_ON_SRAN_CONTROLLER_REPORT = "VLAN_ON_SRAN_CONTROLLER_REPORT";
	public static final String EXPORT_VLAN_ON_SRAN_CONTROLLER = "EXPORT_VLAN_ON_SRAN_CONTROLLER";
	public static final String SRAN_CONTROLLER_NETWORKING = "SRAN_CONTROLLER_NETWORKING";
	public static final String SRAN_CONTROLLER_DIMENSIONING = "SRAN_CONTROLLER_DIMENSIONING";
	public static final String SRAN_CONTROLLER_INTERFACES = "SRAN_CONTROLLER_INTERFACES";
	public static final String SRAN_CONTROLLER_INTERFACES_REPORT = "SRAN_CONTROLLER_INTERFACES_REPORT";
	public static final String EXPORT_SRAN_CONTROLLER_INTERFACES = "EXPORT_SRAN_CONTROLLER_INTERFACES";
	public static final String CREATE_SRAN_CONTROLLER_INTERFACES = "CREATE_SRAN_CONTROLLER_INTERFACES";
	public static final String EDIT_SRAN_CONTROLLER_INTERFACES = "EDIT_SRAN_CONTROLLER_INTERFACES";
	public static final String DELETE_SRAN_CONTROLLER_INTERFACES = "DELETE_SRAN_CONTROLLER_INTERFACES";
	public static final String SRAN_CONTROLLER_MANAGE_DOCUMENTS = "SRAN_CONTROLLER_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_SRAN_CONTROLLER = "MANAGE_DOCUMENTS_REPORT_ON_SRAN_CONTROLLER";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER";
	public static final String ADD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER = "ADD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER = "DELETE_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER = "VIEW_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER = "DOWNLOAD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER";

	// Added to GNodeB
	public static final String GNODE_B_ELEMENT = "GNODE_B_ELEMENT";
	public static final String GNODE_B_CUSTOMIZABLE_CONFIGURATION = "GNODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String GNODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT = "GNODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_GNODE_B_CUSTOMIZABLE_CONFIGURATION = "EXPORT_GNODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_GNODE_B_CUSTOMIZABLE_CONFIGURATION = "CREATE_GNODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_GNODE_B_CUSTOMIZABLE_CONFIGURATION = "EDIT_GNODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_GNODE_B_CUSTOMIZABLE_CONFIGURATION = "DELETE_GNODE_B_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_GNODE_B = "CONNECTION_ON_GNODE_B";
	public static final String CONNECTION_ON_GNODE_B_REPORT = "CONNECTION_ON_GNODE_B_REPORT";
	public static final String EXPORT_CONNECTION_ON_GNODE_B = "EXPORT_CONNECTION_ON_GNODE_B";
	public static final String INVENTORY_ON_GNODE_B = "INVENTORY_ON_GNODE_B";
	public static final String INVENTORY_ON_GNODE_B_REPORT = "INVENTORY_ON_GNODE_B_REPORT";
	public static final String EXPORT_INVENTORY_ON_GNODE_B = "EXPORT_INVENTORY_ON_GNODE_B";
	public static final String IP_CONFIGURATION_ON_GNODE_B = "IP_CONFIGURATION_ON_GNODE_B";
	public static final String IP_CONFIGURATION_V4_ON_GNODE_B_REPORT = "IP_CONFIGURATION_V4_ON_GNODE_B_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_GNODE_B = "EXPORT_IP_CONFIGURATION_V4_ON_GNODE_B";
	public static final String IP_CONFIGURATION_V6_ON_GNODE_B_REPORT = "IP_CONFIGURATION_V6_ON_GNODE_B_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_GNODE_B = "EXPORT_IP_CONFIGURATION_V6_ON_GNODE_B";
	public static final String VLAN_ON_GNODE_B = "VLAN_ON_GNODE_B";
	public static final String VLAN_ON_GNODE_B_REPORT = "VLAN_ON_GNODE_B_REPORT";
	public static final String EXPORT_VLAN_ON_GNODE_B = "EXPORT_VLAN_ON_GNODE_B";
	public static final String GNODE_B_NETWORKING = "GNODE_B_NETWORKING";
	public static final String GNODE_B_DIMENSIONING = "GNODE_B_DIMENSIONING";
	public static final String GNODE_B_INTERFACES = "GNODE_B_INTERFACES";
	public static final String GNODE_B_INTERFACES_REPORT = "GNODE_B_INTERFACES_REPORT";
	public static final String EXPORT_GNODE_B_INTERFACES = "EXPORT_GNODE_B_INTERFACES";
	public static final String CREATE_GNODE_B_INTERFACES = "CREATE_GNODE_B_INTERFACES";
	public static final String EDIT_GNODE_B_INTERFACES = "EDIT_GNODE_B_INTERFACES";
	public static final String DELETE_GNODE_B_INTERFACES = "DELETE_GNODE_B_INTERFACES";
	public static final String GNODE_B_MANAGE_DOCUMENTS = "GNODE_B_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_GNODE_B = "MANAGE_DOCUMENTS_REPORT_ON_GNODE_B";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GNODE_B = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GNODE_B";
	public static final String ADD_MANAGE_DOCUMENTS_ON_GNODE_B = "ADD_MANAGE_DOCUMENTS_ON_GNODE_B";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_GNODE_B = "DELETE_MANAGE_DOCUMENTS_ON_GNODE_B";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_GNODE_B = "VIEW_MANAGE_DOCUMENTS_ON_GNODE_B";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_GNODE_B = "DOWNLOAD_MANAGE_DOCUMENTS_ON_GNODE_B";

	// Added to 2G Lac
	public static final String TWOG_LAC_ELEMENT = "TWOG_LAC_ELEMENT";
	public static final String TWOG_LAC_CUSTOMIZABLE_CONFIGURATION = "TWOG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT = "TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION = "CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION = "EDIT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION = "DELETE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String TWOG_LAC_GSM_CELL = "TWOG_LAC_GSM_CELL";
	public static final String TWOG_LAC_GSM_CELL_REPORT = "TWOG_LAC_GSM_CELL_REPORT";
	public static final String EXPORT_TWOG_LAC_GSM_CELL = "EXPORT_TWOG_LAC_GSM_CELL";
	public static final String CREATE_TWOG_LAC_GSM_CELL = "CREATE_TWOG_LAC_GSM_CELL";
	public static final String EDIT_TWOG_LAC_GSM_CELL = "EDIT_TWOG_LAC_GSM_CELL";
	public static final String DELETE_TWOG_LAC_GSM_CELL = "DELETE_TWOG_LAC_GSM_CELL";

	// Added to 3G Lac
	public static final String THREEG_LAC_ELEMENT = "THREEG_LAC_ELEMENT";
	public static final String THREEG_LAC_CUSTOMIZABLE_CONFIGURATION = "THREEG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT = "THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION = "CREATE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION = "EDIT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION = "DELETE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String THREEG_LAC_THREEG_CELL = "THREEG_LAC_THREEG_CELL";
	public static final String THREEG_LAC_THREEG_CELL_REPORT = "THREEG_LAC_THREEG_CELL_REPORT";
	public static final String EXPORT_THREEG_LAC_THREEG_CELL = "EXPORT_THREEG_LAC_THREEG_CELL";
	public static final String CREATE_THREEG_LAC_THREEG_CELL = "CREATE_THREEG_LAC_THREEG_CELL";
	public static final String EDIT_THREEG_LAC_THREEG_CELL = "EDIT_THREEG_LAC_THREEG_CELL";
	public static final String DELETE_THREEG_LAC_THREEG_CELL = "DELETE_THREEG_LAC_THREEG_CELL";
	public static final String THREEG_LAC_SAC = "THREEG_LAC_SAC";
	public static final String THREEG_LAC_SAC_REPORT = "THREEG_LAC_SAC_REPORT";
	public static final String EXPORT_THREEG_LAC_SAC = "EXPORT_THREEG_LAC_SAC";
	public static final String CREATE_THREEG_LAC_SAC = "CREATE_THREEG_LAC_SAC";
	public static final String EDIT_THREEG_LAC_SAC = "EDIT_THREEG_LAC_SAC";
	public static final String DELETE_THREEG_LAC_SAC = "DELETE_THREEG_LAC_SAC";

	// Added to 2G Rac
	public static final String TWOG_RAC_ELEMENT = "TWOG_RAC_ELEMENT";
	public static final String TWOG_RAC_CUSTOMIZABLE_CONFIGURATION = "TWOG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT = "TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION = "CREATE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION = "EDIT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION = "DELETE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String TWOG_RAC_GSM_CELL = "TWOG_RAC_GSM_CELL";
	public static final String TWOG_RAC_GSM_CELL_REPORT = "TWOG_RAC_GSM_CELL_REPORT";
	public static final String EXPORT_TWOG_RAC_GSM_CELL = "EXPORT_TWOG_RAC_GSM_CELL";
	public static final String CREATE_TWOG_RAC_GSM_CELL = "CREATE_TWOG_RAC_GSM_CELL";
	public static final String EDIT_TWOG_RAC_GSM_CELL = "EDIT_TWOG_RAC_GSM_CELL";
	public static final String DELETE_TWOG_RAC_GSM_CELL = "DELETE_TWOG_RAC_GSM_CELL";

	// Added to 3G Rac
	public static final String THREEG_RAC_ELEMENT = "THREEG_RAC_ELEMENT";
	public static final String THREEG_RAC_CUSTOMIZABLE_CONFIGURATION = "THREEG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT = "THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION = "CREATE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION = "EDIT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION = "DELETE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION";
	public static final String THREEG_RAC_THREEG_CELL = "THREEG_RAC_THREEG_CELL";
	public static final String THREEG_RAC_THREEG_CELL_REPORT = "THREEG_RAC_THREEG_CELL_REPORT";
	public static final String EXPORT_THREEG_RAC_THREEG_CELL = "EXPORT_THREEG_RAC_THREEG_CELL";
	public static final String CREATE_THREEG_RAC_THREEG_CELL = "CREATE_THREEG_RAC_THREEG_CELL";
	public static final String EDIT_THREEG_RAC_THREEG_CELL = "EDIT_THREEG_RAC_THREEG_CELL";
	public static final String DELETE_THREEG_RAC_THREEG_CELL = "DELETE_THREEG_RAC_THREEG_CELL";
	public static final String THREEG_RAC_URA = "THREEG_RAC_URA";
	public static final String THREEG_RAC_URA_REPORT = "THREEG_RAC_URA_REPORT";
	public static final String EXPORT_THREEG_RAC_URA = "EXPORT_THREEG_RAC_URA";
	public static final String CREATE_THREEG_RAC_URA = "CREATE_THREEG_RAC_URA";
	public static final String EDIT_THREEG_RAC_URA = "EDIT_THREEG_RAC_URA";
	public static final String DELETE_THREEG_RAC_URA = "DELETE_THREEG_RAC_URA";

	// Added to Tracking Area
	public static final String TRACKING_AREA_ELEMENT = "TRACKING_AREA_ELEMENT";
	public static final String TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION = "TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION";
	public static final String TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_REPORT = "TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION = "EXPORT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION = "CREATE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION = "EDIT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION = "DELETE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION";

	// Added to IDU
	public static final String IDU_ELEMENT = "IDU_ELEMENT";
	public static final String IDU_CUSTOMIZABLE_CONFIGURATION = "IDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String IDU_CUSTOMIZABLE_CONFIGURATION_REPORT = "IDU_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_IDU_CUSTOMIZABLE_CONFIGURATION = "EXPORT_IDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_IDU_CUSTOMIZABLE_CONFIGURATION = "CREATE_IDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_IDU_CUSTOMIZABLE_CONFIGURATION = "EDIT_IDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_IDU_CUSTOMIZABLE_CONFIGURATION = "DELETE_IDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_IDU = "CONNECTION_ON_IDU";
	public static final String CONNECTION_ON_IDU_REPORT = "CONNECTION_ON_IDU_REPORT";
	public static final String EXPORT_CONNECTION_ON_IDU = "EXPORT_CONNECTION_ON_IDU";
	public static final String INVENTORY_ON_IDU = "INVENTORY_ON_IDU";
	public static final String INVENTORY_ON_IDU_REPORT = "INVENTORY_ON_IDU_REPORT";
	public static final String EXPORT_INVENTORY_ON_IDU = "EXPORT_INVENTORY_ON_IDU";
	public static final String IP_CONFIGURATION_ON_IDU = "IP_CONFIGURATION_ON_IDU";
	public static final String IP_CONFIGURATION_V4_ON_IDU_REPORT = "IP_CONFIGURATION_V4_ON_IDU_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_IDU = "EXPORT_IP_CONFIGURATION_V4_ON_IDU";
	public static final String IP_CONFIGURATION_V6_ON_IDU_REPORT = "IP_CONFIGURATION_V6_ON_IDU_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_IDU = "EXPORT_IP_CONFIGURATION_V6_ON_IDU";
	public static final String VLAN_ON_IDU = "VLAN_ON_IDU";
	public static final String VLAN_ON_IDU_REPORT = "VLAN_ON_IDU_REPORT";
	public static final String EXPORT_VLAN_ON_IDU = "EXPORT_VLAN_ON_IDU";
	public static final String IDU_NE_ASSOCIATION = "IDU_NE_ASSOCIATION";
	public static final String IDU_MANAGE_DOCUMENTS = "IDU_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_IDU = "MANAGE_DOCUMENTS_REPORT_ON_IDU";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IDU = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IDU";
	public static final String ADD_MANAGE_DOCUMENTS_ON_IDU = "ADD_MANAGE_DOCUMENTS_ON_IDU";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_IDU = "DELETE_MANAGE_DOCUMENTS_ON_IDU";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_IDU = "VIEW_MANAGE_DOCUMENTS_ON_IDU";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_IDU = "DOWNLOAD_MANAGE_DOCUMENTS_ON_IDU";

	// Added to ADM
	public static final String ADM_ELEMENT = "ADM_ELEMENT";
	public static final String ADM_CUSTOMIZABLE_CONFIGURATION = "ADM_CUSTOMIZABLE_CONFIGURATION";
	public static final String ADM_CUSTOMIZABLE_CONFIGURATION_REPORT = "ADM_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ADM_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ADM_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ADM_CUSTOMIZABLE_CONFIGURATION = "CREATE_ADM_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ADM_CUSTOMIZABLE_CONFIGURATION = "EDIT_ADM_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ADM_CUSTOMIZABLE_CONFIGURATION = "DELETE_ADM_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_ADM = "CONNECTION_ON_ADM";
	public static final String CONNECTION_ON_ADM_REPORT = "CONNECTION_ON_ADM_REPORT";
	public static final String EXPORT_CONNECTION_ON_ADM = "EXPORT_CONNECTION_ON_ADM";
	public static final String INVENTORY_ON_ADM = "INVENTORY_ON_ADM";
	public static final String INVENTORY_ON_ADM_REPORT = "INVENTORY_ON_ADM_REPORT";
	public static final String EXPORT_INVENTORY_ON_ADM = "EXPORT_INVENTORY_ON_ADM";
	public static final String IP_CONFIGURATION_ON_ADM = "IP_CONFIGURATION_ON_ADM";
	public static final String IP_CONFIGURATION_V4_ON_ADM_REPORT = "IP_CONFIGURATION_V4_ON_ADM_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_ADM = "EXPORT_IP_CONFIGURATION_V4_ON_ADM";
	public static final String IP_CONFIGURATION_V6_ON_ADM_REPORT = "IP_CONFIGURATION_V6_ON_ADM_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_ADM = "EXPORT_IP_CONFIGURATION_V6_ON_ADM";
	public static final String VLAN_ON_ADM = "VLAN_ON_ADM";
	public static final String VLAN_ON_ADM_REPORT = "VLAN_ON_ADM_REPORT";
	public static final String EXPORT_VLAN_ON_ADM = "EXPORT_VLAN_ON_ADM";
	public static final String ADM_NE_ASSOCIATION = "ADM_NE_ASSOCIATION";
	public static final String ADM_INTERFACES = "ADM_INTERFACES";
	public static final String ADM_INTERFACES_REPORT = "ADM_INTERFACES_REPORT";
	public static final String EXPORT_ADM_INTERFACES = "EXPORT_ADM_INTERFACES";
	public static final String CREATE_ADM_INTERFACES = "CREATE_ADM_INTERFACES";
	public static final String EDIT_ADM_INTERFACES = "EDIT_ADM_INTERFACES";
	public static final String DELETE_ADM_INTERFACES = "DELETE_ADM_INTERFACES";
	public static final String ADM_MANAGE_DOCUMENTS = "ADM_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_ADM = "MANAGE_DOCUMENTS_REPORT_ON_ADM";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ADM = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ADM";
	public static final String ADD_MANAGE_DOCUMENTS_ON_ADM = "ADD_MANAGE_DOCUMENTS_ON_ADM";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_ADM = "DELETE_MANAGE_DOCUMENTS_ON_ADM";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_ADM = "VIEW_MANAGE_DOCUMENTS_ON_ADM";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_ADM = "DOWNLOAD_MANAGE_DOCUMENTS_ON_ADM";

	// Added to Ethernet Switch
	public static final String ETHERNET_SWITCH_ELEMENT = "ETHERNET_SWITCH_ELEMENT";
	public static final String ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION = "ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT = "ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION = "CREATE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION = "EDIT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION = "DELETE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_ETHERNET_SWITCH = "CONNECTION_ON_ETHERNET_SWITCH";
	public static final String CONNECTION_ON_ETHERNET_SWITCH_REPORT = "CONNECTION_ON_ETHERNET_SWITCH_REPORT";
	public static final String EXPORT_CONNECTION_ON_ETHERNET_SWITCH = "EXPORT_CONNECTION_ON_ETHERNET_SWITCH";
	public static final String INVENTORY_ON_ETHERNET_SWITCH = "INVENTORY_ON_ETHERNET_SWITCH";
	public static final String INVENTORY_ON_ETHERNET_SWITCH_REPORT = "INVENTORY_ON_ETHERNET_SWITCH_REPORT";
	public static final String EXPORT_INVENTORY_ON_ETHERNET_SWITCH = "EXPORT_INVENTORY_ON_ETHERNET_SWITCH";
	public static final String IP_CONFIGURATION_ON_ETHERNET_SWITCH = "IP_CONFIGURATION_ON_ETHERNET_SWITCH";
	public static final String IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_REPORT = "IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH = "EXPORT_IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH";
	public static final String IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_REPORT = "IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH = "EXPORT_IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH";
	public static final String VLAN_ON_ETHERNET_SWITCH = "VLAN_ON_ETHERNET_SWITCH";
	public static final String VLAN_ON_ETHERNET_SWITCH_REPORT = "VLAN_ON_ETHERNET_SWITCH_REPORT";
	public static final String EXPORT_VLAN_ON_ETHERNET_SWITCH = "EXPORT_VLAN_ON_ETHERNET_SWITCH";
	public static final String ETHERNET_SWITCH_MANAGE_DOCUMENTS = "ETHERNET_SWITCH_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_ETHERNET_SWITCH = "MANAGE_DOCUMENTS_REPORT_ON_ETHERNET_SWITCH";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH";
	public static final String ADD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH = "ADD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH = "DELETE_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH = "VIEW_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH = "DOWNLOAD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH";
	public static final String ETHERNET_SWITCH_USED_VALN = "ETHERNET_SWITCH_USED_VALN";
	public static final String ETHERNET_SWITCH_USED_VALN_REPORT = "ETHERNET_SWITCH_USED_VALN_REPORT";
	public static final String EXPORT_ETHERNET_SWITCH_USED_VALN = "EXPORT_ETHERNET_SWITCH_USED_VALN";
	public static final String ETHERNET_SWITCH_RESERVED_VALN = "ETHERNET_SWITCH_RESERVED_VALN";
	public static final String ETHERNET_SWITCH_RESERVED_VALN_REPORT = "ETHERNET_SWITCH_RESERVED_VALN_REPORT";
	public static final String EXPORT_ETHERNET_SWITCH_RESERVED_VALN = "EXPORT_ETHERNET_SWITCH_RESERVED_VALN";

	// Added to VPN
	public static final String VPN_ELEMENT = "VPN_ELEMENT";
	public static final String VPN_SITE_CONFIGURATION = "VPN_SITE_CONFIGURATION";
	public static final String VPN_SITE_CONFIGURATION_REPORT = "VPN_SITE_CONFIGURATION_REPORT";
	public static final String CREATE_VPN_SITE_CONFIGURATION = "CREATE_VPN_SITE_CONFIGURATION";
	public static final String EDIT_VPN_SITE_CONFIGURATION = "EDIT_VPN_SITE_CONFIGURATION";
	public static final String DELETE_VPN_SITE_CONFIGURATION = "DELETE_VPN_SITE_CONFIGURATION";
	public static final String VPN_CUSTOMIZABLE_CONFIGURATION = "VPN_CUSTOMIZABLE_CONFIGURATION";
	public static final String VPN_CUSTOMIZABLE_CONFIGURATION_REPORT = "VPN_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_VPN_CUSTOMIZABLE_CONFIGURATION = "EXPORT_VPN_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_VPN_CUSTOMIZABLE_CONFIGURATION = "CREATE_VPN_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_VPN_CUSTOMIZABLE_CONFIGURATION = "EDIT_VPN_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_VPN_CUSTOMIZABLE_CONFIGURATION = "DELETE_VPN_CUSTOMIZABLE_CONFIGURATION";

	// Added to Core Element
	public static final String CORE_ELEMENT_ELEMENT = "CORE_ELEMENT_ELEMENT";
	public static final String CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION = "CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION";
	public static final String CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_REPORT = "CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION = "EXPORT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION = "CREATE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION = "EDIT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION = "DELETE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_CORE_ELEMENT = "CONNECTION_ON_CORE_ELEMENT";
	public static final String CONNECTION_ON_CORE_ELEMENT_REPORT = "CONNECTION_ON_CORE_ELEMENT_REPORT";
	public static final String EXPORT_CONNECTION_ON_CORE_ELEMENT = "EXPORT_CONNECTION_ON_CORE_ELEMENT";
	public static final String INVENTORY_ON_CORE_ELEMENT = "INVENTORY_ON_CORE_ELEMENT";
	public static final String INVENTORY_ON_CORE_ELEMENT_REPORT = "INVENTORY_ON_CORE_ELEMENT_REPORT";
	public static final String EXPORT_INVENTORY_ON_CORE_ELEMENT = "EXPORT_INVENTORY_ON_CORE_ELEMENT";
	public static final String IP_CONFIGURATION_ON_CORE_ELEMENT = "IP_CONFIGURATION_ON_CORE_ELEMENT";
	public static final String IP_CONFIGURATION_V4_ON_CORE_ELEMENT_REPORT = "IP_CONFIGURATION_V4_ON_CORE_ELEMENT_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_CORE_ELEMENT = "EXPORT_IP_CONFIGURATION_V4_ON_CORE_ELEMENT";
	public static final String IP_CONFIGURATION_V6_ON_CORE_ELEMENT_REPORT = "IP_CONFIGURATION_V6_ON_CORE_ELEMENT_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_CORE_ELEMENT = "EXPORT_IP_CONFIGURATION_V6_ON_CORE_ELEMENT";
	public static final String VLAN_ON_CORE_ELEMENT = "VLAN_ON_CORE_ELEMENT";
	public static final String VLAN_ON_CORE_ELEMENT_REPORT = "VLAN_ON_CORE_ELEMENT_REPORT";
	public static final String EXPORT_VLAN_ON_CORE_ELEMENT = "EXPORT_VLAN_ON_CORE_ELEMENT";
	public static final String CORE_ELEMENT_INTERFACES = "CORE_ELEMENT_INTERFACES";
	public static final String CORE_ELEMENT_INTERFACES_REPORT = "CORE_ELEMENT_INTERFACES_REPORT";
	public static final String EXPORT_CORE_ELEMENT_INTERFACES = "EXPORT_CORE_ELEMENT_INTERFACES";
	public static final String CREATE_CORE_ELEMENT_INTERFACES = "CREATE_CORE_ELEMENT_INTERFACES";
	public static final String EDIT_CORE_ELEMENT_INTERFACES = "EDIT_CORE_ELEMENT_INTERFACES";
	public static final String DELETE_CORE_ELEMENT_INTERFACES = "DELETE_CORE_ELEMENT_INTERFACES";
	public static final String CORE_ELEMENT_MANAGE_DOCUMENTS = "CORE_ELEMENT_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_CORE_ELEMENT = "MANAGE_DOCUMENTS_REPORT_ON_CORE_ELEMENT";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CORE_ELEMENT = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CORE_ELEMENT";
	public static final String ADD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT = "ADD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_CORE_ELEMENT = "DELETE_MANAGE_DOCUMENTS_ON_CORE_ELEMENT";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_CORE_ELEMENT = "VIEW_MANAGE_DOCUMENTS_ON_CORE_ELEMENT";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT = "DOWNLOAD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT";

	// Added to SGSN
	public static final String SGSN_ELEMENT = "SGSN_ELEMENT";
	public static final String SGSN_CUSTOMIZABLE_CONFIGURATION = "SGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String SGSN_CUSTOMIZABLE_CONFIGURATION_REPORT = "SGSN_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_SGSN_CUSTOMIZABLE_CONFIGURATION = "EXPORT_SGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_SGSN_CUSTOMIZABLE_CONFIGURATION = "CREATE_SGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_SGSN_CUSTOMIZABLE_CONFIGURATION = "EDIT_SGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_SGSN_CUSTOMIZABLE_CONFIGURATION = "DELETE_SGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_SGSN = "CONNECTION_ON_SGSN";
	public static final String CONNECTION_ON_SGSN_REPORT = "CONNECTION_ON_SGSN_REPORT";
	public static final String EXPORT_CONNECTION_ON_SGSN = "EXPORT_CONNECTION_ON_SGSN";
	public static final String INVENTORY_ON_SGSN = "INVENTORY_ON_SGSN";
	public static final String INVENTORY_ON_SGSN_REPORT = "INVENTORY_ON_SGSN_REPORT";
	public static final String EXPORT_INVENTORY_ON_SGSN = "EXPORT_INVENTORY_ON_SGSN";
	public static final String IP_CONFIGURATION_ON_SGSN = "IP_CONFIGURATION_ON_SGSN";
	public static final String IP_CONFIGURATION_V4_ON_SGSN_REPORT = "IP_CONFIGURATION_V4_ON_SGSN_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_SGSN = "EXPORT_IP_CONFIGURATION_V4_ON_SGSN";
	public static final String IP_CONFIGURATION_V6_ON_SGSN_REPORT = "IP_CONFIGURATION_V6_ON_SGSN_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_SGSN = "EXPORT_IP_CONFIGURATION_V6_ON_SGSN";
	public static final String VLAN_ON_SGSN = "VLAN_ON_SGSN";
	public static final String VLAN_ON_SGSN_REPORT = "VLAN_ON_SGSN_REPORT";
	public static final String EXPORT_VLAN_ON_SGSN = "EXPORT_VLAN_ON_SGSN";
	public static final String SGSN_NETWORKING = "SGSN_NETWORKING";
	public static final String SGSN_DIMENSIONING = "SGSN_DIMENSIONING";
	public static final String SGSN_INTERFACES = "SGSN_INTERFACES";
	public static final String SGSN_INTERFACES_REPORT = "SGSN_INTERFACES_REPORT";
	public static final String EXPORT_SGSN_INTERFACES = "EXPORT_SGSN_INTERFACES";
	public static final String CREATE_SGSN_INTERFACES = "CREATE_SGSN_INTERFACES";
	public static final String EDIT_SGSN_INTERFACES = "EDIT_SGSN_INTERFACES";
	public static final String DELETE_SGSN_INTERFACES = "DELETE_SGSN_INTERFACES";
	public static final String SGSN_MANAGE_DOCUMENTS = "SGSN_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_SGSN = "MANAGE_DOCUMENTS_REPORT_ON_SGSN";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGSN = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGSN";
	public static final String ADD_MANAGE_DOCUMENTS_ON_SGSN = "ADD_MANAGE_DOCUMENTS_ON_SGSN";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_SGSN = "DELETE_MANAGE_DOCUMENTS_ON_SGSN";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_SGSN = "VIEW_MANAGE_DOCUMENTS_ON_SGSN";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_SGSN = "DOWNLOAD_MANAGE_DOCUMENTS_ON_SGSN";

	// Added to MSS
	public static final String MSS_ELEMENT = "MSS_ELEMENT";
	public static final String MSS_CUSTOMIZABLE_CONFIGURATION = "MSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String MSS_CUSTOMIZABLE_CONFIGURATION_REPORT = "MSS_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MSS_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MSS_CUSTOMIZABLE_CONFIGURATION = "CREATE_MSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MSS_CUSTOMIZABLE_CONFIGURATION = "EDIT_MSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MSS_CUSTOMIZABLE_CONFIGURATION = "DELETE_MSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MSS = "CONNECTION_ON_MSS";
	public static final String CONNECTION_ON_MSS_REPORT = "CONNECTION_ON_MSS_REPORT";
	public static final String EXPORT_CONNECTION_ON_MSS = "EXPORT_CONNECTION_ON_MSS";
	public static final String INVENTORY_ON_MSS = "INVENTORY_ON_MSS";
	public static final String INVENTORY_ON_MSS_REPORT = "INVENTORY_ON_MSS_REPORT";
	public static final String EXPORT_INVENTORY_ON_MSS = "EXPORT_INVENTORY_ON_MSS";
	public static final String IP_CONFIGURATION_ON_MSS = "IP_CONFIGURATION_ON_MSS";
	public static final String IP_CONFIGURATION_V4_ON_MSS_REPORT = "IP_CONFIGURATION_V4_ON_MSS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MSS = "EXPORT_IP_CONFIGURATION_V4_ON_MSS";
	public static final String IP_CONFIGURATION_V6_ON_MSS_REPORT = "IP_CONFIGURATION_V6_ON_MSS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MSS = "EXPORT_IP_CONFIGURATION_V6_ON_MSS";
	public static final String VLAN_ON_MSS = "VLAN_ON_MSS";
	public static final String VLAN_ON_MSS_REPORT = "VLAN_ON_MSS_REPORT";
	public static final String EXPORT_VLAN_ON_MSS = "EXPORT_VLAN_ON_MSS";
	public static final String MSS_NETWORKING = "MSS_NETWORKING";
	public static final String MSS_DIMENSIONING = "MSS_DIMENSIONING";
	public static final String MSS_INTERFACES = "MSS_INTERFACES";
	public static final String MSS_INTERFACES_REPORT = "MSS_INTERFACES_REPORT";
	public static final String EXPORT_MSS_INTERFACES = "EXPORT_MSS_INTERFACES";
	public static final String CREATE_MSS_INTERFACES = "CREATE_MSS_INTERFACES";
	public static final String EDIT_MSS_INTERFACES = "EDIT_MSS_INTERFACES";
	public static final String DELETE_MSS_INTERFACES = "DELETE_MSS_INTERFACES";
	public static final String MSS_MISCELLANEOUS = "MSS_MISCELLANEOUS";
	public static final String MSS_MANAGE_DOCUMENTS = "MSS_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MSS = "MANAGE_DOCUMENTS_REPORT_ON_MSS";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSS = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSS";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MSS = "ADD_MANAGE_DOCUMENTS_ON_MSS";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MSS = "DELETE_MANAGE_DOCUMENTS_ON_MSS";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MSS = "VIEW_MANAGE_DOCUMENTS_ON_MSS";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MSS = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MSS";

	// Added to GGSN
	public static final String GGSN_ELEMENT = "GGSN_ELEMENT";
	public static final String GGSN_CUSTOMIZABLE_CONFIGURATION = "GGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String GGSN_CUSTOMIZABLE_CONFIGURATION_REPORT = "GGSN_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_GGSN_CUSTOMIZABLE_CONFIGURATION = "EXPORT_GGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_GGSN_CUSTOMIZABLE_CONFIGURATION = "CREATE_GGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_GGSN_CUSTOMIZABLE_CONFIGURATION = "EDIT_GGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_GGSN_CUSTOMIZABLE_CONFIGURATION = "DELETE_GGSN_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_GGSN = "CONNECTION_ON_GGSN";
	public static final String CONNECTION_ON_GGSN_REPORT = "CONNECTION_ON_GGSN_REPORT";
	public static final String EXPORT_CONNECTION_ON_GGSN = "EXPORT_CONNECTION_ON_GGSN";
	public static final String INVENTORY_ON_GGSN = "INVENTORY_ON_GGSN";
	public static final String INVENTORY_ON_GGSN_REPORT = "INVENTORY_ON_GGSN_REPORT";
	public static final String EXPORT_INVENTORY_ON_GGSN = "EXPORT_INVENTORY_ON_GGSN";
	public static final String IP_CONFIGURATION_ON_GGSN = "IP_CONFIGURATION_ON_GGSN";
	public static final String IP_CONFIGURATION_V4_ON_GGSN_REPORT = "IP_CONFIGURATION_V4_ON_GGSN_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_GGSN = "EXPORT_IP_CONFIGURATION_V4_ON_GGSN";
	public static final String IP_CONFIGURATION_V6_ON_GGSN_REPORT = "IP_CONFIGURATION_V6_ON_GGSN_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_GGSN = "EXPORT_IP_CONFIGURATION_V6_ON_GGSN";
	public static final String VLAN_ON_GGSN = "VLAN_ON_GGSN";
	public static final String VLAN_ON_GGSN_REPORT = "VLAN_ON_GGSN_REPORT";
	public static final String EXPORT_VLAN_ON_GGSN = "EXPORT_VLAN_ON_GGSN";
	public static final String GGSN_NETWORKING = "GGSN_NETWORKING";
	public static final String GGSN_DIMENSIONING = "GGSN_DIMENSIONING";
	public static final String GGSN_INTERFACES = "GGSN_INTERFACES";
	public static final String GGSN_INTERFACES_REPORT = "GGSN_INTERFACES_REPORT";
	public static final String EXPORT_GGSN_INTERFACES = "EXPORT_GGSN_INTERFACES";
	public static final String CREATE_GGSN_INTERFACES = "CREATE_GGSN_INTERFACES";
	public static final String EDIT_GGSN_INTERFACES = "EDIT_GGSN_INTERFACES";
	public static final String DELETE_GGSN_INTERFACES = "DELETE_GGSN_INTERFACES";
	public static final String GGSN_MANAGE_DOCUMENTS = "GGSN_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_GGSN = "MANAGE_DOCUMENTS_REPORT_ON_GGSN";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GGSN = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GGSN";
	public static final String ADD_MANAGE_DOCUMENTS_ON_GGSN = "ADD_MANAGE_DOCUMENTS_ON_GGSN";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_GGSN = "DELETE_MANAGE_DOCUMENTS_ON_GGSN";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_GGSN = "VIEW_MANAGE_DOCUMENTS_ON_GGSN";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_GGSN = "DOWNLOAD_MANAGE_DOCUMENTS_ON_GGSN";

	// Added to SGW
	public static final String SGW_ELEMENT = "SGW_ELEMENT";
	public static final String SGW_CUSTOMIZABLE_CONFIGURATION = "SGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String SGW_CUSTOMIZABLE_CONFIGURATION_REPORT = "SGW_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_SGW_CUSTOMIZABLE_CONFIGURATION = "EXPORT_SGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_SGW_CUSTOMIZABLE_CONFIGURATION = "CREATE_SGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_SGW_CUSTOMIZABLE_CONFIGURATION = "EDIT_SGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_SGW_CUSTOMIZABLE_CONFIGURATION = "DELETE_SGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String VLAN_ON_SGW = "VLAN_ON_SGW";
	public static final String VLAN_ON_SGW_REPORT = "VLAN_ON_SGW_REPORT";
	public static final String EXPORT_VLAN_ON_SGW = "EXPORT_VLAN_ON_SGW";
	public static final String SGW_INTERFACES = "SGW_INTERFACES";
	public static final String SGW_INTERFACES_REPORT = "SGW_INTERFACES_REPORT";
	public static final String EXPORT_SGW_INTERFACES = "EXPORT_SGW_INTERFACES";
	public static final String CREATE_SGW_INTERFACES = "CREATE_SGW_INTERFACES";
	public static final String EDIT_SGW_INTERFACES = "EDIT_SGW_INTERFACES";
	public static final String DELETE_SGW_INTERFACES = "DELETE_SGW_INTERFACES";
	public static final String IP_CONFIGURATION_ON_SGW = "IP_CONFIGURATION_ON_SGW";
	public static final String IP_CONFIGURATION_V4_ON_SGW_REPORT = "IP_CONFIGURATION_V4_ON_SGW_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_SGW = "EXPORT_IP_CONFIGURATION_V4_ON_SGW";
	public static final String IP_CONFIGURATION_V6_ON_SGW_REPORT = "IP_CONFIGURATION_V6_ON_SGW_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_SGW = "EXPORT_IP_CONFIGURATION_V6_ON_SGW";
	public static final String INVENTORY_ON_SGW = "INVENTORY_ON_SGW";
	public static final String INVENTORY_ON_SGW_REPORT = "INVENTORY_ON_SGW_REPORT";
	public static final String EXPORT_INVENTORY_ON_SGW = "EXPORT_INVENTORY_ON_SGW";
	public static final String SGW_NETWORKING = "SGW_NETWORKING";
	public static final String SGW_DIMENSIONING = "SGW_DIMENSIONING";
	public static final String CONNECTION_ON_SGW = "CONNECTION_ON_SGW";
	public static final String CONNECTION_ON_SGW_REPORT = "CONNECTION_ON_SGW_REPORT";
	public static final String EXPORT_CONNECTION_ON_SGW = "EXPORT_CONNECTION_ON_SGW";
	public static final String SGW_MANAGE_DOCUMENTS = "SGW_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_SGW = "MANAGE_DOCUMENTS_REPORT_ON_SGW";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGW = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGW";
	public static final String ADD_MANAGE_DOCUMENTS_ON_SGW = "ADD_MANAGE_DOCUMENTS_ON_SGW";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_SGW = "DELETE_MANAGE_DOCUMENTS_ON_SGW";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_SGW = "VIEW_MANAGE_DOCUMENTS_ON_SGW";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_SGW = "DOWNLOAD_MANAGE_DOCUMENTS_ON_SGW";

	// Added to HSS
	public static final String HSS_ELEMENT = "HSS_ELEMENT";
	public static final String HSS_CUSTOMIZABLE_CONFIGURATION = "HSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String HSS_CUSTOMIZABLE_CONFIGURATION_REPORT = "HSS_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_HSS_CUSTOMIZABLE_CONFIGURATION = "EXPORT_HSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_HSS_CUSTOMIZABLE_CONFIGURATION = "CREATE_HSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_HSS_CUSTOMIZABLE_CONFIGURATION = "EDIT_HSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_HSS_CUSTOMIZABLE_CONFIGURATION = "DELETE_HSS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_HSS = "CONNECTION_ON_HSS";
	public static final String CONNECTION_ON_HSS_REPORT = "CONNECTION_ON_HSS_REPORT";
	public static final String EXPORT_CONNECTION_ON_HSS = "EXPORT_CONNECTION_ON_HSS";
	public static final String INVENTORY_ON_HSS = "INVENTORY_ON_HSS";
	public static final String INVENTORY_ON_HSS_REPORT = "INVENTORY_ON_HSS_REPORT";
	public static final String EXPORT_INVENTORY_ON_HSS = "EXPORT_INVENTORY_ON_HSS";
	public static final String IP_CONFIGURATION_ON_HSS = "IP_CONFIGURATION_ON_HSS";
	public static final String IP_CONFIGURATION_V4_ON_HSS_REPORT = "IP_CONFIGURATION_V4_ON_HSS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_HSS = "EXPORT_IP_CONFIGURATION_V4_ON_HSS";
	public static final String IP_CONFIGURATION_V6_ON_HSS_REPORT = "IP_CONFIGURATION_V6_ON_HSS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_HSS = "EXPORT_IP_CONFIGURATION_V6_ON_HSS";
	public static final String VLAN_ON_HSS = "VLAN_ON_HSS";
	public static final String VLAN_ON_HSS_REPORT = "VLAN_ON_HSS_REPORT";
	public static final String EXPORT_VLAN_ON_HSS = "EXPORT_VLAN_ON_HSS";
	public static final String HSS_NETWORKING = "HSS_NETWORKING";
	public static final String HSS_DIMENSIONING = "HSS_DIMENSIONING";
	public static final String HSS_MANAGE_DOCUMENTS = "HSS_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_HSS = "MANAGE_DOCUMENTS_REPORT_ON_HSS";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HSS = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HSS";
	public static final String ADD_MANAGE_DOCUMENTS_ON_HSS = "ADD_MANAGE_DOCUMENTS_ON_HSS";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_HSS = "DELETE_MANAGE_DOCUMENTS_ON_HSS";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_HSS = "VIEW_MANAGE_DOCUMENTS_ON_HSS";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_HSS = "DOWNLOAD_MANAGE_DOCUMENTS_ON_HSS";

	// Added to HLR
	public static final String HLR_ELEMENT = "HLR_ELEMENT";
	public static final String HLR_CUSTOMIZABLE_CONFIGURATION = "HLR_CUSTOMIZABLE_CONFIGURATION";
	public static final String HLR_CUSTOMIZABLE_CONFIGURATION_REPORT = "HLR_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_HLR_CUSTOMIZABLE_CONFIGURATION = "EXPORT_HLR_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_HLR_CUSTOMIZABLE_CONFIGURATION = "CREATE_HLR_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_HLR_CUSTOMIZABLE_CONFIGURATION = "EDIT_HLR_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_HLR_CUSTOMIZABLE_CONFIGURATION = "DELETE_HLR_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_HLR = "CONNECTION_ON_HLR";
	public static final String CONNECTION_ON_HLR_REPORT = "CONNECTION_ON_HLR_REPORT";
	public static final String EXPORT_CONNECTION_ON_HLR = "EXPORT_CONNECTION_ON_HLR";
	public static final String INVENTORY_ON_HLR = "INVENTORY_ON_HLR";
	public static final String INVENTORY_ON_HLR_REPORT = "INVENTORY_ON_HLR_REPORT";
	public static final String EXPORT_INVENTORY_ON_HLR = "EXPORT_INVENTORY_ON_HLR";
	public static final String IP_CONFIGURATION_ON_HLR = "IP_CONFIGURATION_ON_HLR";
	public static final String IP_CONFIGURATION_V4_ON_HLR_REPORT = "IP_CONFIGURATION_V4_ON_HLR_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_HLR = "EXPORT_IP_CONFIGURATION_V4_ON_HLR";
	public static final String IP_CONFIGURATION_V6_ON_HLR_REPORT = "IP_CONFIGURATION_V6_ON_HLR_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_HLR = "EXPORT_IP_CONFIGURATION_V6_ON_HLR";
	public static final String VLAN_ON_HLR = "VLAN_ON_HLR";
	public static final String VLAN_ON_HLR_REPORT = "VLAN_ON_HLR_REPORT";
	public static final String EXPORT_VLAN_ON_HLR = "EXPORT_VLAN_ON_HLR";
	public static final String HLR_NETWORKING = "HLR_NETWORKING";
	public static final String HLR_DIMENSIONING = "HLR_DIMENSIONING";
	public static final String HLR_INTERFACES = "HLR_INTERFACES";
	public static final String HLR_INTERFACES_REPORT = "HLR_INTERFACES_REPORT";
	public static final String EXPORT_HLR_INTERFACES = "EXPORT_HLR_INTERFACES";
	public static final String CREATE_HLR_INTERFACES = "CREATE_HLR_INTERFACES";
	public static final String EDIT_HLR_INTERFACES = "EDIT_HLR_INTERFACES";
	public static final String DELETE_HLR_INTERFACES = "DELETE_HLR_INTERFACES";
	public static final String HLR_MANAGE_DOCUMENTS = "HLR_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_HLR = "MANAGE_DOCUMENTS_REPORT_ON_HLR";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HLR = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HLR";
	public static final String ADD_MANAGE_DOCUMENTS_ON_HLR = "ADD_MANAGE_DOCUMENTS_ON_HLR";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_HLR = "DELETE_MANAGE_DOCUMENTS_ON_HLR";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_HLR = "VIEW_MANAGE_DOCUMENTS_ON_HLR";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_HLR = "DOWNLOAD_MANAGE_DOCUMENTS_ON_HLR";

	// Added to Pgw
	public static final String PGW_ELEMENT = "PGW_ELEMENT";
	public static final String PGW_CUSTOMIZABLE_CONFIGURATION = "PGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String PGW_CUSTOMIZABLE_CONFIGURATION_REPORT = "PGW_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_PGW_CUSTOMIZABLE_CONFIGURATION = "EXPORT_PGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_PGW_CUSTOMIZABLE_CONFIGURATION = "CREATE_PGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_PGW_CUSTOMIZABLE_CONFIGURATION = "EDIT_PGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_PGW_CUSTOMIZABLE_CONFIGURATION = "DELETE_PGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_PGW = "CONNECTION_ON_PGW";
	public static final String CONNECTION_ON_PGW_REPORT = "CONNECTION_ON_PGW_REPORT";
	public static final String EXPORT_CONNECTION_ON_PGW = "EXPORT_CONNECTION_ON_PGW";
	public static final String INVENTORY_ON_PGW = "INVENTORY_ON_PGW";
	public static final String INVENTORY_ON_PGW_REPORT = "INVENTORY_ON_PGW_REPORT";
	public static final String EXPORT_INVENTORY_ON_PGW = "EXPORT_INVENTORY_ON_PGW";
	public static final String IP_CONFIGURATION_ON_PGW = "IP_CONFIGURATION_ON_PGW";
	public static final String IP_CONFIGURATION_V4_ON_PGW_REPORT = "IP_CONFIGURATION_V4_ON_PGW_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_PGW = "EXPORT_IP_CONFIGURATION_V4_ON_PGW";
	public static final String IP_CONFIGURATION_V6_ON_PGW_REPORT = "IP_CONFIGURATION_V6_ON_PGW_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_PGW = "EXPORT_IP_CONFIGURATION_V6_ON_PGW";
	public static final String VLAN_ON_PGW = "VLAN_ON_PGW";
	public static final String VLAN_ON_PGW_REPORT = "VLAN_ON_PGW_REPORT";
	public static final String EXPORT_VLAN_ON_PGW = "EXPORT_VLAN_ON_PGW";
	public static final String PGW_NETWORKING = "PGW_NETWORKING";
	public static final String PGW_DIMENSIONING = "PGW_DIMENSIONING";
	public static final String PGW_INTERFACES = "PGW_INTERFACES";
	public static final String PGW_INTERFACES_REPORT = "PGW_INTERFACES_REPORT";
	public static final String EXPORT_PGW_INTERFACES = "EXPORT_PGW_INTERFACES";
	public static final String CREATE_PGW_INTERFACES = "CREATE_PGW_INTERFACES";
	public static final String EDIT_PGW_INTERFACES = "EDIT_PGW_INTERFACES";
	public static final String DELETE_PGW_INTERFACES = "DELETE_PGW_INTERFACES";
	public static final String PGW_MANAGE_DOCUMENTS = "PGW_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_PGW = "MANAGE_DOCUMENTS_REPORT_ON_PGW";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PGW = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PGW";
	public static final String ADD_MANAGE_DOCUMENTS_ON_PGW = "ADD_MANAGE_DOCUMENTS_ON_PGW";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_PGW = "DELETE_MANAGE_DOCUMENTS_ON_PGW";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_PGW = "VIEW_MANAGE_DOCUMENTS_ON_PGW";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_PGW = "DOWNLOAD_MANAGE_DOCUMENTS_ON_PGW";

	// Added to MSC
	public static final String MSC_ELEMENT = "MSC_ELEMENT";
	public static final String MSC_CUSTOMIZABLE_CONFIGURATION = "MSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String MSC_CUSTOMIZABLE_CONFIGURATION_REPORT = "MSC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MSC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MSC_CUSTOMIZABLE_CONFIGURATION = "CREATE_MSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MSC_CUSTOMIZABLE_CONFIGURATION = "EDIT_MSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MSC_CUSTOMIZABLE_CONFIGURATION = "DELETE_MSC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MSC = "CONNECTION_ON_MSC";
	public static final String CONNECTION_ON_MSC_REPORT = "CONNECTION_ON_MSC_REPORT";
	public static final String EXPORT_CONNECTION_ON_MSC = "EXPORT_CONNECTION_ON_MSC";
	public static final String INVENTORY_ON_MSC = "INVENTORY_ON_MSC";
	public static final String INVENTORY_ON_MSC_REPORT = "INVENTORY_ON_MSC_REPORT";
	public static final String EXPORT_INVENTORY_ON_MSC = "EXPORT_INVENTORY_ON_MSC";
	public static final String IP_CONFIGURATION_ON_MSC = "IP_CONFIGURATION_ON_MSC";
	public static final String IP_CONFIGURATION_V4_ON_MSC_REPORT = "IP_CONFIGURATION_V4_ON_MSC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MSC = "EXPORT_IP_CONFIGURATION_V4_ON_MSC";
	public static final String IP_CONFIGURATION_V6_ON_MSC_REPORT = "IP_CONFIGURATION_V6_ON_MSC_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MSC = "EXPORT_IP_CONFIGURATION_V6_ON_MSC";
	public static final String VLAN_ON_MSC = "VLAN_ON_MSC";
	public static final String VLAN_ON_MSC_REPORT = "VLAN_ON_MSC_REPORT";
	public static final String EXPORT_VLAN_ON_MSC = "EXPORT_VLAN_ON_MSC";
	public static final String MSC_NETWORKING = "MSC_NETWORKING";
	public static final String MSC_DIMENSIONING = "MSC_DIMENSIONING";
	public static final String MSC_INTERFACES = "MSC_INTERFACES";
	public static final String MSC_INTERFACES_REPORT = "MSC_INTERFACES_REPORT";
	public static final String EXPORT_MSC_INTERFACES = "EXPORT_MSC_INTERFACES";
	public static final String CREATE_MSC_INTERFACES = "CREATE_MSC_INTERFACES";
	public static final String EDIT_MSC_INTERFACES = "EDIT_MSC_INTERFACES";
	public static final String DELETE_MSC_INTERFACES = "DELETE_MSC_INTERFACES";
	public static final String MSC_MANAGE_DOCUMENTS = "MSC_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MSC = "MANAGE_DOCUMENTS_REPORT_ON_MSC";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSC = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSC";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MSC = "ADD_MANAGE_DOCUMENTS_ON_MSC";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MSC = "DELETE_MANAGE_DOCUMENTS_ON_MSC";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MSC = "VIEW_MANAGE_DOCUMENTS_ON_MSC";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MSC = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MSC";

	// Added to Mgw
	public static final String MGW_ELEMENT = "MGW_ELEMENT";
	public static final String MGW_CUSTOMIZABLE_CONFIGURATION = "MGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String MGW_CUSTOMIZABLE_CONFIGURATION_REPORT = "MGW_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MGW_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MGW_CUSTOMIZABLE_CONFIGURATION = "CREATE_MGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MGW_CUSTOMIZABLE_CONFIGURATION = "EDIT_MGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MGW_CUSTOMIZABLE_CONFIGURATION = "DELETE_MGW_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MGW = "CONNECTION_ON_MGW";
	public static final String CONNECTION_ON_MGW_REPORT = "CONNECTION_ON_MGW_REPORT";
	public static final String EXPORT_CONNECTION_ON_MGW = "EXPORT_CONNECTION_ON_MGW";
	public static final String INVENTORY_ON_MGW = "INVENTORY_ON_MGW";
	public static final String INVENTORY_ON_MGW_REPORT = "INVENTORY_ON_MGW_REPORT";
	public static final String EXPORT_INVENTORY_ON_MGW = "EXPORT_INVENTORY_ON_MGW";
	public static final String IP_CONFIGURATION_ON_MGW = "IP_CONFIGURATION_ON_MGW";
	public static final String IP_CONFIGURATION_V4_ON_MGW_REPORT = "IP_CONFIGURATION_V4_ON_MGW_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MGW = "EXPORT_IP_CONFIGURATION_V4_ON_MGW";
	public static final String IP_CONFIGURATION_V6_ON_MGW_REPORT = "IP_CONFIGURATION_V6_ON_MGW_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MGW = "EXPORT_IP_CONFIGURATION_V6_ON_MGW";
	public static final String VLAN_ON_MGW = "VLAN_ON_MGW";
	public static final String VLAN_ON_MGW_REPORT = "VLAN_ON_MGW_REPORT";
	public static final String EXPORT_VLAN_ON_MGW = "EXPORT_VLAN_ON_MGW";
	public static final String MGW_NETWORKING = "MGW_NETWORKING";
	public static final String MGW_DIMENSIONING = "MGW_DIMENSIONING";
	public static final String MGW_INTERFACES = "MGW_INTERFACES";
	public static final String MGW_INTERFACES_REPORT = "MGW_INTERFACES_REPORT";
	public static final String EXPORT_MGW_INTERFACES = "EXPORT_MGW_INTERFACES";
	public static final String CREATE_MGW_INTERFACES = "CREATE_MGW_INTERFACES";
	public static final String EDIT_MGW_INTERFACES = "EDIT_MGW_INTERFACES";
	public static final String DELETE_MGW_INTERFACES = "DELETE_MGW_INTERFACES";
	public static final String MGW_MANAGE_DOCUMENTS = "MGW_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MGW = "MANAGE_DOCUMENTS_REPORT_ON_MGW";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MGW = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MGW";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MGW = "ADD_MANAGE_DOCUMENTS_ON_MGW";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MGW = "DELETE_MANAGE_DOCUMENTS_ON_MGW";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MGW = "VIEW_MANAGE_DOCUMENTS_ON_MGW";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MGW = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MGW";

	// Added to MME
	public static final String MME_ELEMENT = "MME_ELEMENT";
	public static final String MME_CUSTOMIZABLE_CONFIGURATION = "MME_CUSTOMIZABLE_CONFIGURATION";
	public static final String MME_CUSTOMIZABLE_CONFIGURATION_REPORT = "MME_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MME_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MME_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MME_CUSTOMIZABLE_CONFIGURATION = "CREATE_MME_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MME_CUSTOMIZABLE_CONFIGURATION = "EDIT_MME_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MME_CUSTOMIZABLE_CONFIGURATION = "DELETE_MME_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MME = "CONNECTION_ON_MME";
	public static final String CONNECTION_ON_MME_REPORT = "CONNECTION_ON_MME_REPORT";
	public static final String EXPORT_CONNECTION_ON_MME = "EXPORT_CONNECTION_ON_MME";
	public static final String INVENTORY_ON_MME = "INVENTORY_ON_MME";
	public static final String INVENTORY_ON_MME_REPORT = "INVENTORY_ON_MME_REPORT";
	public static final String EXPORT_INVENTORY_ON_MME = "EXPORT_INVENTORY_ON_MME";
	public static final String IP_CONFIGURATION_ON_MME = "IP_CONFIGURATION_ON_MME";
	public static final String IP_CONFIGURATION_V4_ON_MME_REPORT = "IP_CONFIGURATION_V4_ON_MME_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MME = "EXPORT_IP_CONFIGURATION_V4_ON_MME";
	public static final String IP_CONFIGURATION_V6_ON_MME_REPORT = "IP_CONFIGURATION_V6_ON_MME_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MME = "EXPORT_IP_CONFIGURATION_V6_ON_MME";
	public static final String VLAN_ON_MME = "VLAN_ON_MME";
	public static final String VLAN_ON_MME_REPORT = "VLAN_ON_MME_REPORT";
	public static final String EXPORT_VLAN_ON_MME = "EXPORT_VLAN_ON_MME";
	public static final String MME_NETWORKING = "MME_NETWORKING";
	public static final String MME_MANAGE_DOCUMENTS = "MME_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MME = "MANAGE_DOCUMENTS_REPORT_ON_MME";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MME = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MME";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MME = "ADD_MANAGE_DOCUMENTS_ON_MME";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MME = "DELETE_MANAGE_DOCUMENTS_ON_MME";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MME = "VIEW_MANAGE_DOCUMENTS_ON_MME";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MME = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MME";

	// Added to Mfs
	public static final String MFS_ELEMENT = "MFS_ELEMENT";
	public static final String MFS_CUSTOMIZABLE_CONFIGURATION = "MFS_CUSTOMIZABLE_CONFIGURATION";
	public static final String MFS_CUSTOMIZABLE_CONFIGURATION_REPORT = "MFS_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MFS_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MFS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MFS_CUSTOMIZABLE_CONFIGURATION = "CREATE_MFS_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MFS_CUSTOMIZABLE_CONFIGURATION = "EDIT_MFS_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MFS_CUSTOMIZABLE_CONFIGURATION = "DELETE_MFS_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MFS = "CONNECTION_ON_MFS";
	public static final String CONNECTION_ON_MFS_REPORT = "CONNECTION_ON_MFS_REPORT";
	public static final String EXPORT_CONNECTION_ON_MFS = "EXPORT_CONNECTION_ON_MFS";
	public static final String INVENTORY_ON_MFS = "INVENTORY_ON_MFS";
	public static final String INVENTORY_ON_MFS_REPORT = "INVENTORY_ON_MFS_REPORT";
	public static final String EXPORT_INVENTORY_ON_MFS = "EXPORT_INVENTORY_ON_MFS";
	public static final String IP_CONFIGURATION_ON_MFS = "IP_CONFIGURATION_ON_MFS";
	public static final String IP_CONFIGURATION_V4_ON_MFS_REPORT = "IP_CONFIGURATION_V4_ON_MFS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MFS = "EXPORT_IP_CONFIGURATION_V4_ON_MFS";
	public static final String IP_CONFIGURATION_V6_ON_MFS_REPORT = "IP_CONFIGURATION_V6_ON_MFS_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MFS = "EXPORT_IP_CONFIGURATION_V6_ON_MFS";
	public static final String VLAN_ON_MFS = "VLAN_ON_MFS";
	public static final String VLAN_ON_MFS_REPORT = "VLAN_ON_MFS_REPORT";
	public static final String EXPORT_VLAN_ON_MFS = "EXPORT_VLAN_ON_MFS";
	public static final String MFS_MANAGE_DOCUMENTS = "MFS_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MFS = "MANAGE_DOCUMENTS_REPORT_ON_MFS";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MFS = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MFS";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MFS = "ADD_MANAGE_DOCUMENTS_ON_MFS";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MFS = "DELETE_MANAGE_DOCUMENTS_ON_MFS";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MFS = "VIEW_MANAGE_DOCUMENTS_ON_MFS";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MFS = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MFS";

	// Added to Trau
	public static final String TRAU_ELEMENT = "TRAU_ELEMENT";
	public static final String TRAU_CUSTOMIZABLE_CONFIGURATION = "TRAU_CUSTOMIZABLE_CONFIGURATION";
	public static final String TRAU_CUSTOMIZABLE_CONFIGURATION_REPORT = "TRAU_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_TRAU_CUSTOMIZABLE_CONFIGURATION = "EXPORT_TRAU_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_TRAU_CUSTOMIZABLE_CONFIGURATION = "CREATE_TRAU_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_TRAU_CUSTOMIZABLE_CONFIGURATION = "EDIT_TRAU_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_TRAU_CUSTOMIZABLE_CONFIGURATION = "DELETE_TRAU_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_TRAU = "CONNECTION_ON_TRAU";
	public static final String CONNECTION_ON_TRAU_REPORT = "CONNECTION_ON_TRAU_REPORT";
	public static final String EXPORT_CONNECTION_ON_TRAU = "EXPORT_CONNECTION_ON_TRAU";
	public static final String INVENTORY_ON_TRAU = "INVENTORY_ON_TRAU";
	public static final String INVENTORY_ON_TRAU_REPORT = "INVENTORY_ON_TRAU_REPORT";
	public static final String EXPORT_INVENTORY_ON_TRAU = "EXPORT_INVENTORY_ON_TRAU";
	public static final String IP_CONFIGURATION_ON_TRAU = "IP_CONFIGURATION_ON_TRAU";
	public static final String IP_CONFIGURATION_V4_ON_TRAU_REPORT = "IP_CONFIGURATION_V4_ON_TRAU_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_TRAU = "EXPORT_IP_CONFIGURATION_V4_ON_TRAU";
	public static final String IP_CONFIGURATION_V6_ON_TRAU_REPORT = "IP_CONFIGURATION_V6_ON_TRAU_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_TRAU = "EXPORT_IP_CONFIGURATION_V6_ON_TRAU";
	public static final String VLAN_ON_TRAU = "VLAN_ON_TRAU";
	public static final String VLAN_ON_TRAU_REPORT = "VLAN_ON_TRAU_REPORT";
	public static final String EXPORT_VLAN_ON_TRAU = "EXPORT_VLAN_ON_TRAU";
	public static final String TRAU_MANAGE_DOCUMENTS = "TRAU_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_TRAU = "MANAGE_DOCUMENTS_REPORT_ON_TRAU";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU";
	public static final String ADD_MANAGE_DOCUMENTS_ON_TRAU = "ADD_MANAGE_DOCUMENTS_ON_TRAU";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_TRAU = "DELETE_MANAGE_DOCUMENTS_ON_TRAU";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_TRAU = "VIEW_MANAGE_DOCUMENTS_ON_TRAU";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU = "DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU";

	// Added to IPCLK
	public static final String IPCLK_ELEMENT = "IPCLK_ELEMENT";
	public static final String IPCLK_CUSTOMIZABLE_CONFIGURATION = "IPCLK_CUSTOMIZABLE_CONFIGURATION";
	public static final String IPCLK_CUSTOMIZABLE_CONFIGURATION_REPORT = "IPCLK_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_IPCLK_CUSTOMIZABLE_CONFIGURATION = "EXPORT_IPCLK_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_IPCLK_CUSTOMIZABLE_CONFIGURATION = "CREATE_IPCLK_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_IPCLK_CUSTOMIZABLE_CONFIGURATION = "EDIT_IPCLK_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_IPCLK_CUSTOMIZABLE_CONFIGURATION = "DELETE_IPCLK_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_IPCLK = "CONNECTION_ON_IPCLK";
	public static final String CONNECTION_ON_IPCLK_REPORT = "CONNECTION_ON_IPCLK_REPORT";
	public static final String EXPORT_CONNECTION_ON_IPCLK = "EXPORT_CONNECTION_ON_IPCLK";
	public static final String INVENTORY_ON_IPCLK = "INVENTORY_ON_IPCLK";
	public static final String INVENTORY_ON_IPCLK_REPORT = "INVENTORY_ON_IPCLK_REPORT";
	public static final String EXPORT_INVENTORY_ON_IPCLK = "EXPORT_INVENTORY_ON_IPCLK";
	public static final String IP_CONFIGURATION_ON_IPCLK = "IP_CONFIGURATION_ON_IPCLK";
	public static final String IP_CONFIGURATION_V4_ON_IPCLK_REPORT = "IP_CONFIGURATION_V4_ON_IPCLK_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_IPCLK = "EXPORT_IP_CONFIGURATION_V4_ON_IPCLK";
	public static final String IP_CONFIGURATION_V6_ON_IPCLK_REPORT = "IP_CONFIGURATION_V6_ON_IPCLK_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_IPCLK = "EXPORT_IP_CONFIGURATION_V6_ON_IPCLK";
	public static final String VLAN_ON_IPCLK = "VLAN_ON_IPCLK";
	public static final String VLAN_ON_IPCLK_REPORT = "VLAN_ON_IPCLK_REPORT";
	public static final String EXPORT_VLAN_ON_IPCLK = "EXPORT_VLAN_ON_IPCLK";
	public static final String IPCLK_MANAGE_DOCUMENTS = "IPCLK_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_IPCLK = "MANAGE_DOCUMENTS_REPORT_ON_IPCLK";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IPCLK = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IPCLK";
	public static final String ADD_MANAGE_DOCUMENTS_ON_IPCLK = "ADD_MANAGE_DOCUMENTS_ON_IPCLK";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_IPCLK = "DELETE_MANAGE_DOCUMENTS_ON_IPCLK";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_IPCLK = "VIEW_MANAGE_DOCUMENTS_ON_IPCLK";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_IPCLK = "DOWNLOAD_MANAGE_DOCUMENTS_ON_IPCLK";

	// Added to MTA
	public static final String MTA_ELEMENT = "MTA_ELEMENT";
	public static final String MTA_CUSTOMIZABLE_CONFIGURATION = "MTA_CUSTOMIZABLE_CONFIGURATION";
	public static final String MTA_CUSTOMIZABLE_CONFIGURATION_REPORT = "MTA_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MTA_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MTA_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MTA_CUSTOMIZABLE_CONFIGURATION = "CREATE_MTA_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MTA_CUSTOMIZABLE_CONFIGURATION = "EDIT_MTA_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MTA_CUSTOMIZABLE_CONFIGURATION = "DELETE_MTA_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MTA = "CONNECTION_ON_MTA";
	public static final String CONNECTION_ON_MTA_REPORT = "CONNECTION_ON_MTA_REPORT";
	public static final String EXPORT_CONNECTION_ON_MTA = "EXPORT_CONNECTION_ON_MTA";
	public static final String INVENTORY_ON_MTA = "INVENTORY_ON_MTA";
	public static final String INVENTORY_ON_MTA_REPORT = "INVENTORY_ON_MTA_REPORT";
	public static final String EXPORT_INVENTORY_ON_MTA = "EXPORT_INVENTORY_ON_MTA";
	public static final String IP_CONFIGURATION_ON_MTA = "IP_CONFIGURATION_ON_MTA";
	public static final String IP_CONFIGURATION_V4_ON_MTA_REPORT = "IP_CONFIGURATION_V4_ON_MTA_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MTA = "EXPORT_IP_CONFIGURATION_V4_ON_MTA";
	public static final String IP_CONFIGURATION_V6_ON_MTA_REPORT = "IP_CONFIGURATION_V6_ON_MTA_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MTA = "EXPORT_IP_CONFIGURATION_V6_ON_MTA";
	public static final String VLAN_ON_MTA = "VLAN_ON_MTA";
	public static final String VLAN_ON_MTA_REPORT = "VLAN_ON_MTA_REPORT";
	public static final String EXPORT_VLAN_ON_MTA = "EXPORT_VLAN_ON_MTA";
	public static final String MTA_NE_ASSOCIATION = "MTA_NE_ASSOCIATION";
	public static final String MTA_MANAGE_DOCUMENTS = "MTA_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MTA = "MANAGE_DOCUMENTS_REPORT_ON_MTA";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MTA = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MTA";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MTA = "ADD_MANAGE_DOCUMENTS_ON_MTA";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MTA = "DELETE_MANAGE_DOCUMENTS_ON_MTA";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MTA = "VIEW_MANAGE_DOCUMENTS_ON_MTA";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MTA = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MTA";
	public static final String MTA_ROUTING = "ROUTER_ROUTING";
	public static final String MTA_ROUTING_VALID_ROUTING_TABLE = "ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String MTA_ROUTING_VALID_ROUTING_TABLE_REPORT = "ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT";
	public static final String EXPORT_MTA_ROUTING_VALID_ROUTING_TABLE = "EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String CREATE_MTA_ROUTING_VALID_ROUTING_TABLE = "CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String EDIT_MTA_ROUTING_VALID_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String DELETE_MTA_ROUTING_VALID_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String MTA_ROUTING_STATIC_ROUTING_TABLE = "ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String MTA_ROUTING_STATIC_ROUTING_TABLE_REPORT = "ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT";
	public static final String EXPORT_MTA_ROUTING_STATIC_ROUTING_TABLE = "EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String CREATE_MTA_ROUTING_STATIC_ROUTING_TABLE = "CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String EDIT_MTA_ROUTING_STATIC_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String DELETE_MTA_ROUTING_STATIC_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE";

	// Added to MDU
	public static final String MDU_ELEMENT = "MDU_ELEMENT";
	public static final String MDU_CUSTOMIZABLE_CONFIGURATION = "MDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String MDU_CUSTOMIZABLE_CONFIGURATION_REPORT = "MDU_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MDU_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MDU_CUSTOMIZABLE_CONFIGURATION = "CREATE_MDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MDU_CUSTOMIZABLE_CONFIGURATION = "EDIT_MDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MDU_CUSTOMIZABLE_CONFIGURATION = "DELETE_MDU_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_MDU = "CONNECTION_ON_MDU";
	public static final String CONNECTION_ON_MDU_REPORT = "CONNECTION_ON_MDU_REPORT";
	public static final String EXPORT_CONNECTION_ON_MDU = "EXPORT_CONNECTION_ON_MDU";
	public static final String INVENTORY_ON_MDU = "INVENTORY_ON_MDU";
	public static final String INVENTORY_ON_MDU_REPORT = "INVENTORY_ON_MDU_REPORT";
	public static final String EXPORT_INVENTORY_ON_MDU = "EXPORT_INVENTORY_ON_MDU";
	public static final String IP_CONFIGURATION_ON_MDU = "IP_CONFIGURATION_ON_MDU";
	public static final String IP_CONFIGURATION_V4_ON_MDU_REPORT = "IP_CONFIGURATION_V4_ON_MDU_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_MDU = "EXPORT_IP_CONFIGURATION_V4_ON_MDU";
	public static final String IP_CONFIGURATION_V6_ON_MDU_REPORT = "IP_CONFIGURATION_V6_ON_MDU_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_MDU = "EXPORT_IP_CONFIGURATION_V6_ON_MDU";
	public static final String VLAN_ON_MDU = "VLAN_ON_MDU";
	public static final String VLAN_ON_MDU_REPORT = "VLAN_ON_MDU_REPORT";
	public static final String EXPORT_VLAN_ON_MDU = "EXPORT_VLAN_ON_MDU";
	public static final String MDU_NE_ASSOCIATION = "MDU_NE_ASSOCIATION";
	public static final String MDU_MANAGE_DOCUMENTS = "MDU_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MDU = "MANAGE_DOCUMENTS_REPORT_ON_MDU";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MDU = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MDU";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MDU = "ADD_MANAGE_DOCUMENTS_ON_MDU";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MDU = "DELETE_MANAGE_DOCUMENTS_ON_MDU";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MDU = "VIEW_MANAGE_DOCUMENTS_ON_MDU";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MDU = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MDU";

	// Added to Wdm
	public static final String WDM_ELEMENT = "WDM_ELEMENT";
	public static final String WDM_CUSTOMIZABLE_CONFIGURATION = "WDM_CUSTOMIZABLE_CONFIGURATION";
	public static final String WDM_CUSTOMIZABLE_CONFIGURATION_REPORT = "WDM_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_WDM_CUSTOMIZABLE_CONFIGURATION = "EXPORT_WDM_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_WDM_CUSTOMIZABLE_CONFIGURATION = "CREATE_WDM_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_WDM_CUSTOMIZABLE_CONFIGURATION = "EDIT_WDM_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_WDM_CUSTOMIZABLE_CONFIGURATION = "DELETE_WDM_CUSTOMIZABLE_CONFIGURATION";
	public static final String CONNECTION_ON_WDM = "CONNECTION_ON_WDM";
	public static final String CONNECTION_ON_WDM_REPORT = "CONNECTION_ON_WDM_REPORT";
	public static final String EXPORT_CONNECTION_ON_WDM = "EXPORT_CONNECTION_ON_WDM";
	public static final String INVENTORY_ON_WDM = "INVENTORY_ON_WDM";
	public static final String INVENTORY_ON_WDM_REPORT = "INVENTORY_ON_WDM_REPORT";
	public static final String EXPORT_INVENTORY_ON_WDM = "EXPORT_INVENTORY_ON_WDM";
	public static final String IP_CONFIGURATION_ON_WDM = "IP_CONFIGURATION_ON_WDM";
	public static final String IP_CONFIGURATION_V4_ON_WDM_REPORT = "IP_CONFIGURATION_V4_ON_WDM_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_WDM = "EXPORT_IP_CONFIGURATION_V4_ON_WDM";
	public static final String IP_CONFIGURATION_V6_ON_WDM_REPORT = "IP_CONFIGURATION_V6_ON_WDM_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_WDM = "EXPORT_IP_CONFIGURATION_V6_ON_WDM";
	public static final String VLAN_ON_WDM = "VLAN_ON_WDM";
	public static final String VLAN_ON_WDM_REPORT = "VLAN_ON_WDM_REPORT";
	public static final String EXPORT_VLAN_ON_WDM = "EXPORT_VLAN_ON_WDM";
	public static final String WDM_NE_ASSOCIATION = "WDM_NE_ASSOCIATION";
	public static final String WDM_MANAGE_DOCUMENTS = "WDM_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_WDM = "MANAGE_DOCUMENTS_REPORT_ON_WDM";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_WDM = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_WDM";
	public static final String ADD_MANAGE_DOCUMENTS_ON_WDM = "ADD_MANAGE_DOCUMENTS_ON_WDM";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_WDM = "DELETE_MANAGE_DOCUMENTS_ON_WDM";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_WDM = "VIEW_MANAGE_DOCUMENTS_ON_WDM";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_WDM = "DOWNLOAD_MANAGE_DOCUMENTS_ON_WDM";

	// Added to Router
	public static final String ROUTER_ELEMENT = "ROUTER_ELEMENT";
	public static final String CONNECTION_ON_ROUTER = "CONNECTION_ON_ROUTER";
	public static final String CONNECTION_ON_ROUTER_REPORT = "CONNECTION_ON_ROUTER_REPORT";
	public static final String EXPORT_CONNECTION_ON_ROUTER = "EXPORT_CONNECTION_ON_ROUTER";
	public static final String INVENTORY_ON_ROUTER = "INVENTORY_ON_ROUTER";
	public static final String INVENTORY_ON_ROUTER_REPORT = "INVENTORY_ON_ROUTER_REPORT";
	public static final String EXPORT_INVENTORY_ON_ROUTER = "EXPORT_INVENTORY_ON_ROUTER";
	public static final String IP_CONFIGURATION_ON_ROUTER = "IP_CONFIGURATION_ON_ROUTER";
	public static final String IP_CONFIGURATION_V4_ON_ROUTER_REPORT = "IP_CONFIGURATION_V4_ON_ROUTER_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_ROUTER = "EXPORT_IP_CONFIGURATION_V4_ON_ROUTER";
	public static final String IP_CONFIGURATION_V6_ON_ROUTER_REPORT = "IP_CONFIGURATION_V6_ON_ROUTER_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_ROUTER = "EXPORT_IP_CONFIGURATION_V6_ON_ROUTER";
	public static final String VLAN_ON_ROUTER = "VLAN_ON_ROUTER";
	public static final String VLAN_ON_ROUTER_REPORT = "VLAN_ON_ROUTER_REPORT";
	public static final String EXPORT_VLAN_ON_ROUTER = "EXPORT_VLAN_ON_ROUTER";
	public static final String ROUTER_NE_ASSOCIATION = "ROUTER_NE_ASSOCIATION";
	public static final String ROUTER_QOS_PROFILE = "ROUTER_QOS_PROFILE";
	public static final String ROUTER_QOS_PROFILE_BASIC_QOS = "ROUTER_QOS_PROFILE_BASIC_QOS";
	public static final String ROUTER_QOS_PROFILE_OS_QOS = "ROUTER_QOS_PROFILE_OS_QOS";
	public static final String ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER = "ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER";

	public static final String ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_REPORT = "ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_REPORT";
	public static final String CREATE_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER = "CREATE_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER";
	public static final String EDIT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER = "EDIT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER";
	public static final String DELETE_QOS_PROFILE_OS_QOS_CLASSIFIER = "DELETE_QOS_PROFILE_OS_QOS_CLASSIFIER";
	public static final String EXPORT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER = "EXPORT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER";

	public static final String ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR = "ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR";

	public static final String ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_REPORT = "ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_REPORT";
	public static final String CREATE_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR = "CREATE_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR";
	public static final String EDIT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR = "EDIT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR";
	public static final String DELETE_QOS_PROFILE_OS_QOS_BEHAVIOR = "DELETE_QOS_PROFILE_OS_QOS_BEHAVIOR";
	public static final String EXPORT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR = "EXPORT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR";

	public static final String ROUTER_QOS_PROFILE_OS_QOS_POLICY = "ROUTER_QOS_PROFILE_OS_QOS_POLICY";

	public static final String ROUTER_QOS_PROFILE_OS_QOS_POLICY_REPORT = "ROUTER_QOS_PROFILE_OS_QOS_POLICY_REPORT";
	public static final String CREATE_ROUTER_QOS_PROFILE_OS_QOS_POLICY = "CREATE_ROUTER_QOS_PROFILE_OS_QOS_POLICY";
	public static final String EDIT_ROUTER_QOS_PROFILE_OS_QOS_POLICY = "EDIT_ROUTER_QOS_PROFILE_OS_QOS_POLICY";
	public static final String DELETE_QOS_PROFILE_OS_QOS_POLICY = "DELETE_QOS_PROFILE_OS_QOS_POLICY";
	public static final String EXPORT_ROUTER_QOS_PROFILE_OS_QOS_POLICY = "EXPORT_ROUTER_QOS_PROFILE_OS_QOS_POLICY";

	public static final String ROUTER_ROUTING = "ROUTER_ROUTING";
	public static final String ROUTER_ROUTING_VALID_ROUTING_TABLE = "ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT = "ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE = "EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE = "CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_VRF_ROUTING_TABLE = "ROUTER_ROUTING_VRF_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_VRF_ROUTING_TABLE_REPORT = "ROUTER_ROUTING_VRF_ROUTING_TABLE_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_VRF_ROUTING_TABLE = "EXPORT_ROUTER_ROUTING_VRF_ROUTING_TABLE";
	public static final String CREATE_ROUTER_ROUTING_VRF_ROUTING_TABLE = "CREATE_ROUTER_ROUTING_VRF_ROUTING_TABLE";
	public static final String EDIT_ROUTER_ROUTING_VRF_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_VRF_ROUTING_TABLE";
	public static final String DELETE_ROUTER_ROUTING_VRF_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_VRF_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_NEIGHBORS = "ROUTER_ROUTING_NEIGHBORS";
	public static final String ROUTER_ROUTING_NEIGHBORS_REPORT = "ROUTER_ROUTING_NEIGHBORS_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_NEIGHBORS = "EXPORT_ROUTER_ROUTING_NEIGHBORS";
	public static final String ROUTER_ROUTING_ACCESS_LIST_STANDARD = "ROUTER_ROUTING_ACCESS_LIST_STANDARD";
	public static final String ROUTER_ROUTING_ACCESS_LIST_STANDARD_REPORT = "ROUTER_ROUTING_ACCESS_LIST_STANDARD_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_ACCESS_LIST_STANDARD = "EXPORT_ROUTER_ROUTING_ACCESS_LIST_STANDARD";
	public static final String EDIT_ROUTER_ROUTING_ACCESS_LIST_STANDARD = "EDIT_ROUTER_ROUTING_ACCESS_LIST_STANDARD";
	public static final String DELETE_ROUTER_ROUTING_ACCESS_LIST_STANDARD = "DELETE_ROUTER_ROUTING_ACCESS_LIST_STANDARD";
	public static final String CREATE_ROUTER_ROUTING_ACCESS_LIST_STANDARD = "CREATE_ROUTER_ROUTING_ACCESS_LIST_STANDARD";
	public static final String ROUTER_ROUTING_IP_PREFIX_LIST = "ROUTER_ROUTING_IP_PREFIX_LIST";
	public static final String ROUTER_ROUTING_IP_PREFIX_LIST_REPORT = "ROUTER_ROUTING_IP_PREFIX_LIST_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_IP_PREFIX_LIST = "EXPORT_ROUTER_ROUTING_IP_PREFIX_LIST";
	public static final String CREATE_ROUTER_ROUTING_IP_PREFIX_LIST = "CREATE_ROUTER_ROUTING_IP_PREFIX_LIST";
	public static final String EDIT_ROUTER_ROUTING_IP_PREFIX_LIST = "EDIT_ROUTER_ROUTING_IP_PREFIX_LIST";
	public static final String DELETE_ROUTER_ROUTING_IP_PREFIX_LIST = "DELETE_ROUTER_ROUTING_IP_PREFIX_LIST";
	public static final String ROUTER_ROUTING_ROUTE_POLICY = "ROUTER_ROUTING_ROUTE_POLICY";
	public static final String ROUTER_ROUTING_ROUTING_PROTOCOL = "ROUTER_ROUTING_ROUTING_PROTOCOL";
	public static final String ROUTER_CUSTOMIZABLE_CONFIGURATION = "ROUTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String ROUTER_CUSTOMIZABLE_CONFIGURATION_REPORT = "ROUTER_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_ROUTER_CUSTOMIZABLE_CONFIGURATION = "EXPORT_ROUTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_ROUTER_CUSTOMIZABLE_CONFIGURATION = "CREATE_ROUTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_ROUTER_CUSTOMIZABLE_CONFIGURATION = "EDIT_ROUTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_ROUTER_CUSTOMIZABLE_CONFIGURATION = "DELETE_ROUTER_CUSTOMIZABLE_CONFIGURATION";
	public static final String ROUTER_MANAGE_DOCUMENTS = "ROUTER_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_ROUTER = "MANAGE_DOCUMENTS_REPORT_ON_ROUTER";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ROUTER = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ROUTER";
	public static final String ADD_MANAGE_DOCUMENTS_ON_ROUTER = "ADD_MANAGE_DOCUMENTS_ON_ROUTER";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_ROUTER = "DELETE_MANAGE_DOCUMENTS_ON_ROUTER";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_ROUTER = "VIEW_MANAGE_DOCUMENTS_ON_ROUTER";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_ROUTER = "DOWNLOAD_MANAGE_DOCUMENTS_ON_ROUTER";
	public static final String ROUTER_USED_VALN = "ROUTER_USED_VALN";
	public static final String ROUTER_USED_VALN_REPORT = "ROUTER_USED_VALN_REPORT";
	public static final String EXPORT_ROUTER_USED_VALN = "EXPORT_ROUTER_USED_VALN";
	public static final String ROUTER_RESERVED_VALN = "ROUTER_RESERVED_VALN";
	public static final String ROUTER_RESERVED_VALN_REPORT = "ROUTER_RESERVED_VALN_REPORT";
	public static final String EXPORT_ROUTER_RESERVED_VALN = "EXPORT_ROUTER_RESERVED_VALN";
	public static final String ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE = "ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_REPORT = "ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE = "EXPORT_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String CREATE_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE = "CREATE_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String EDIT_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String DELETE_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE = "ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_REPORT = "ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE = "EXPORT_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String CREATE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE = "CREATE_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String EDIT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String DELETE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String ROUTER_VPN = "ROUTER_VPN";
	public static final String ROUTER_VPN_L2VPN = "ROUTER_VPN_L2VPN";
	public static final String ROUTER_VPN_L3VPN = "ROUTER_VPN_L3VPN";

	// Added to Circuit Traffic
	public static final String CIRCUIT_TRAFFIC_ELEMENT = "CIRCUIT_TRAFFIC_ELEMENT";
	public static final String CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT = "CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "EXPORT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "CREATE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "EDIT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION = "DELETE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION";
	public static final String CIRCUIT_TRAFFIC_MANAGE_DOCUMENTS = "CIRCUIT_TRAFFIC_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_CIRCUIT_TRAFFIC = "MANAGE_DOCUMENTS_REPORT_ON_CIRCUIT_TRAFFIC";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC";
	public static final String ADD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC = "ADD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC = "DELETE_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC = "VIEW_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC = "DOWNLOAD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC";

	// Added to Transmision Link
	public static final String TRANSMISSION_LINK_ELEMENT = "TRANSMISSION_LINK_ELEMENT";
	public static final String TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION = "TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT = "TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION = "EXPORT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION = "CREATE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION = "EDIT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION = "DELETE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION";
	public static final String TRANSMISSION_LINK_PORT_ASSOCIATIONS = "TRANSMISSION_LINK_PORT_ASSOCIATIONS";
	public static final String TRANSMISSION_LINK_MANAGE_DOCUMENTS = "TRANSMISSION_LINK_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_TRANSMISSION_LINK = "MANAGE_DOCUMENTS_REPORT_ON_TRANSMISSION_LINK";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK";
	public static final String ADD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK = "ADD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK = "DELETE_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK = "VIEW_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK = "DOWNLOAD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK";

	// Added to Trau Board
	public static final String TRAU_BOARD_ELEMENT = "TRAU_BOARD_ELEMENT";
	public static final String TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION = "TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION";
	public static final String TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_REPORT = "TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION = "EXPORT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION = "CREATE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION = "EDIT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION = "DELETE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION";
	public static final String TRAU_BOARD_CONNECTION = "TRAU_BOARD_CONNECTION";
	public static final String TRAU_BOARD_CONNECTION_REPORT = "TRAU_BOARD_CONNECTION_REPORT";
	public static final String EXPORT_TRAU_BOARD_CONNECTION = "EXPORT_TRAU_BOARD_CONNECTION";
	public static final String TRAU_BOARD_INVENTORY = "TRAU_BOARD_INVENTORY";
	public static final String TRAU_BOARD_INVENTORY_REPORT = "TRAU_BOARD_INVENTORY_REPORT";
	public static final String EXPORT_TRAU_BOARD_INVENTORY = "EXPORT_TRAU_BOARD_INVENTORY";
	public static final String IP_CONFIGURATION_ON_TRAU_BOARD = "IP_CONFIGURATION_ON_TRAU_BOARD";
	public static final String IP_CONFIGURATION_V4_ON_TRAU_BOARD_REPORT = "IP_CONFIGURATION_V4_ON_TRAU_BOARD_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V4_ON_TRAU_BOARD = "EXPORT_IP_CONFIGURATION_V4_ON_TRAU_BOARD";
	public static final String IP_CONFIGURATION_V6_ON_TRAU_BOARD_REPORT = "IP_CONFIGURATION_V6_ON_TRAU_BOARD_REPORT";
	public static final String EXPORT_IP_CONFIGURATION_V6_ON_TRAU_BOARD = "EXPORT_IP_CONFIGURATION_V6_ON_TRAU_BOARD";
	public static final String TRAU_BOARD_MANAGE_DOCUMENTS = "TRAU_BOARD_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_TRAU_BOARD = "MANAGE_DOCUMENTS_REPORT_ON_TRAU_BOARD";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_BOARD = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_BOARD";
	public static final String ADD_MANAGE_DOCUMENTS_ON_TRAU_BOARD = "ADD_MANAGE_DOCUMENTS_ON_TRAU_BOARD";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_TRAU_BOARD = "DELETE_MANAGE_DOCUMENTS_ON_TRAU_BOARD";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_TRAU_BOARD = "VIEW_MANAGE_DOCUMENTS_ON_TRAU_BOARD";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_BOARD = "DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_BOARD";

	// Added to Masks
	public static final String MASK_ELEMENT = "MASK_ELEMENT";
	public static final String MASK_CUSTOMIZABLE_CONFIGURATION = "MASK_CUSTOMIZABLE_CONFIGURATION";
	public static final String MASK_CUSTOMIZABLE_CONFIGURATION_REPORT = "MASK_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_MASK_CUSTOMIZABLE_CONFIGURATION = "EXPORT_MASK_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_MASK_CUSTOMIZABLE_CONFIGURATION = "CREATE_MASK_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_MASK_CUSTOMIZABLE_CONFIGURATION = "EDIT_MASK_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_MASK_CUSTOMIZABLE_CONFIGURATION = "DELETE_MASK_CUSTOMIZABLE_CONFIGURATION";
	public static final String MASK_MANAGE_DOCUMENTS = "MASK_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_MASK = "MANAGE_DOCUMENTS_REPORT_ON_MASK";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MASK = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MASK";
	public static final String ADD_MANAGE_DOCUMENTS_ON_MASK = "ADD_MANAGE_DOCUMENTS_ON_MASK";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_MASK = "DELETE_MANAGE_DOCUMENTS_ON_MASK";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_MASK = "VIEW_MANAGE_DOCUMENTS_ON_MASK";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_MASK = "DOWNLOAD_MANAGE_DOCUMENTS_ON_MASK";

	// Added to Splice Modules
	public static final String SPLICE_MODULE_ELEMENT = "SPLICE_MODULE_ELEMENT";
	public static final String SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION = "SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION";
	public static final String SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_REPORT = "SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION = "EXPORT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION = "CREATE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION = "EDIT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION = "DELETE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION";
	public static final String SPLICE_MODULE_MANAGE_DOCUMENTS = "SPLICE_MODULE_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_SPLICE_MODULE = "MANAGE_DOCUMENTS_REPORT_ON_SPLICE_MODULE";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SPLICE_MODULE = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SPLICE_MODULE";
	public static final String ADD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE = "ADD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_SPLICE_MODULE = "DELETE_MANAGE_DOCUMENTS_ON_SPLICE_MODULE";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_SPLICE_MODULE = "VIEW_MANAGE_DOCUMENTS_ON_SPLICE_MODULE";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE = "DOWNLOAD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE";

	// Added to Osp Pathways
	public static final String OSP_PATHWAY_ELEMENT = "OSP_PATHWAY_ELEMENT";
	public static final String OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION = "OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION";
	public static final String OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_REPORT = "OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION = "EXPORT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION = "CREATE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION = "EDIT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION = "DELETE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION";
	public static final String OSP_PATHWAY_MANAGE_DOCUMENTS = "OSP_PATHWAY_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_OSP_PATHWAY = "MANAGE_DOCUMENTS_REPORT_ON_OSP_PATHWAY";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OSP_PATHWAY = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OSP_PATHWAY";
	public static final String ADD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY = "ADD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_OSP_PATHWAY = "DELETE_MANAGE_DOCUMENTS_ON_OSP_PATHWAY";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_OSP_PATHWAY = "VIEW_MANAGE_DOCUMENTS_ON_OSP_PATHWAY";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY = "DOWNLOAD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY";

	// Added to Coax Cable
	public static final String COAX_CABLE_ELEMENT = "COAX_CABLE_ELEMENT";
	public static final String COAX_CABLE_CUSTOMIZABLE_CONFIGURATION = "COAX_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT = "COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION = "EXPORT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION = "CREATE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION = "EDIT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION = "DELETE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String COAX_CABLE_MANAGE_DOCUMENTS = "COAX_CABLE_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_COAX_CABLE = "MANAGE_DOCUMENTS_REPORT_ON_COAX_CABLE";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COAX_CABLE = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COAX_CABLE";
	public static final String ADD_MANAGE_DOCUMENTS_ON_COAX_CABLE = "ADD_MANAGE_DOCUMENTS_ON_COAX_CABLE";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_COAX_CABLE = "DELETE_MANAGE_DOCUMENTS_ON_COAX_CABLE";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_COAX_CABLE = "VIEW_MANAGE_DOCUMENTS_ON_COAX_CABLE";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_COAX_CABLE = "DOWNLOAD_MANAGE_DOCUMENTS_ON_COAX_CABLE";

	// Added to Copper Cable
	public static final String COPPER_CABLE_ELEMENT = "COPPER_CABLE_ELEMENT";
	public static final String COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION = "COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT = "COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT";
	public static final String EXPORT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION = "EXPORT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String CREATE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION = "CREATE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String EDIT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION = "EDIT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String DELETE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION = "DELETE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION";
	public static final String COPPER_CABLE_MANAGE_DOCUMENTS = "COPPER_CABLE_MANAGE_DOCUMENTS";
	public static final String MANAGE_DOCUMENTS_REPORT_ON_COPPER_CABLE = "MANAGE_DOCUMENTS_REPORT_ON_COPPER_CABLE";
	public static final String CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_CABLE = "CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_CABLE";
	public static final String ADD_MANAGE_DOCUMENTS_ON_COPPER_CABLE = "ADD_MANAGE_DOCUMENTS_ON_COPPER_CABLE";
	public static final String DELETE_MANAGE_DOCUMENTS_ON_COPPER_CABLE = "DELETE_MANAGE_DOCUMENTS_ON_COPPER_CABLE";
	public static final String VIEW_MANAGE_DOCUMENTS_ON_COPPER_CABLE = "VIEW_MANAGE_DOCUMENTS_ON_COPPER_CABLE";
	public static final String DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_CABLE = "DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_CABLE";

	// Home Icon
	public static final String HOME_ICON = "HOME_ICON";

	// only report
	public static final String SITE_MILESTONES_SHOW_REPORT = "SITE_MILESTONES_SHOW_REPORT";
	public static final String EXPORT_SITE_MILESTONES = "EXPORT_SITE_MILESTONES";
	public static final String SUB_INTERFACE_SHOW_REPORT = "SUB_INTERFACE_SHOW_REPORT";
	public static final String EXPORT_SUB_INTERFACE = "EXPORT_SUB_INTERFACE";
	public static final String IP_DATA_SHOW_REPORT = "IP_DATA_SHOW_REPORT";
	public static final String EXPORT_IP_DATA = "EXPORT_IP_DATA";
	public static final String IP_DATA_V6_SHOW_REPORT = "IP_DATA_V6_SHOW_REPORT";
	public static final String EXPORT_IP_DATA_V6 = "EXPORT_IP_DATA_V6";
	public static final String IP_VRF_RECORDS_SHOW_REPORT = "IP_VRF_RECORDS_SHOW_REPORT";
	public static final String EXPORT_IP_VRF_RECORDS = "EXPORT_IP_VRF_RECORDS";
	public static final String IP_RANGE_SHOW_REPORT = "IP_RANGE_SHOW_REPORT";
	public static final String EXPORT_IP_RANGE = "EXPORT_IP_RANGE";
	public static final String COPPER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT = "COPPER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT";
	public static final String EXPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE = "EXPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String COPPER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT = "COPPER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT";
	public static final String EXPORT_COPPER_DISTRIBUTION_FRAME_CABINET = "EXPORT_COPPER_DISTRIBUTION_FRAME_CABINET";
	public static final String DISTRIBUTION_FRAME_CONNECTIVITY_SHOW_REPORT = "DISTRIBUTION_FRAME_CONNECTIVITY_SHOW_REPORT";
	public static final String EXPORT_OLT_SUBSCRIBER = "EXPORT_OLT_SUBSCRIBER";
	public static final String OLT_SUBSCRIBER_SHOW_REPORT = "OLT_SUBSCRIBER_SHOW_REPORT";
	public static final String EXPORT_DISTRIBUTION_FRAME_CONNECTIVITY = "EXPORT_DISTRIBUTION_FRAME_CONNECTIVITY";
	public static final String ODF_CONFIGURATION_SHOW_REPORT = "ODF_CONFIGURATION_SHOW_REPORT";
	public static final String EXPORT_ODF_CONFIGURATION = "EXPORT_ODF_CONFIGURATION";
	public static final String DDF_SHOW_REPORT = "DDF_SHOW_REPORT";
	public static final String EXPORT_DDF = "EXPORT_DDF";
	public static final String DDF_CONNECTIVITY_SHOW_REPORT = "DDF_CONNECTIVITY_SHOW_REPORT";
	public static final String EXPORT_DDF_CONNECTIVITY = "EXPORT_DDF_CONNECTIVITY";
	public static final String CONFIGURED_RING_SHOW_REPORT = "CONFIGURED_RING_SHOW_REPORT";
	public static final String EXPORT_CONFIGURED_RING = "EXPORT_CONFIGURED_RING";
	public static final String DXX_CONFIGURATION_SHOW_REPORT = "DXX_CONFIGURATION_SHOW_REPORT";
	public static final String EXPORT_DXX_CONFIGURATION = "EXPORT_DXX_CONFIGURATION";
	public static final String DDF_CONFIGURATION_SHOW_REPORT = "DDF_CONFIGURATION_SHOW_REPORT";
	public static final String EXPORT_DDF_CONFIGURATION = "EXPORT_DDF_CONFIGURATION";
	public static final String AUTO_DEDUCED_RING_SHOW_REPORT = "AUTO_DEDUCED_RING_SHOW_REPORT";
	public static final String EXPORT_AUTO_DEDUCED_RING = "EXPORT_AUTO_DEDUCED_RING";
	public static final String MATRIX_RESSOURCE_USAGE_SHOW_REPORT = "MATRIX_RESSOURCE_USAGE_SHOW_REPORT";
	public static final String EXPORT_MATRIX_RESSOURCE_USAGE = "EXPORT_MATRIX_RESSOURCE_USAGE";
	public static final String CAPACITY_PLANNING_INFO_SHOW_REPORT = "CAPACITY_PLANNING_INFO_SHOW_REPORT";
	public static final String EXPORT_CAPACITY_PLANNING_INFO = "EXPORT_CAPACITY_PLANNING_INFO";
	public static final String CC_INFORMATION_SHOW_REPORT = "CC_INFORMATION_SHOW_REPORT";
	public static final String EXPORT_CC_INFORMATION = "EXPORT_CC_INFORMATION";
	public static final String AUTO_DEDUCED_CONFIGURED_RING_SHOW_REPORT = "AUTO_DEDUCED_CONFIGURED_RING_SHOW_REPORT";
	public static final String EXPORT_AUTO_DEDUCED_CONFIGURED_RING = "EXPORT_AUTO_DEDUCED_CONFIGURED_RING";
	public static final String E1_STATUS_SHOW_REPORT = "E1_STATUS_SHOW_REPORT";
	public static final String EXPORT_E1_STATUS = "EXPORT_E1_STATUS";
	public static final String VC_STATUS_SHOW_REPORT = "VC_STATUS_SHOW_REPORT";
	public static final String EXPORT_VC_STATUS = "EXPORT_VC_STATUS";
	public static final String INVENTORY_SHOW_REPORT = "INVENTORY_SHOW_REPORT";
	public static final String EXPORT_INVENTORY = "EXPORT_INVENTORY";
	public static final String CABINET_SHOW_REPORT = "CABINET_SHOW_REPORT";
	public static final String EXPORT_CABINET = "EXPORT_CABINET";
	public static final String SHELF_SHOW_REPORT = "SHELF_SHOW_REPORT";
	public static final String EXPORT_SHELF = "EXPORT_SHELF";
	public static final String BOARD_SHOW_REPORT = "BOARD_SHOW_REPORT";
	public static final String EXPORT_BOARD = "EXPORT_BOARD";
	public static final String PORT_SHOW_REPORT = "PORT_SHOW_REPORT";
	public static final String EXPORT_PORT = "EXPORT_PORT";
	public static final String CUSTOM_NE_SHOW_REPORT = "CUSTOM_NE_SHOW_REPORT";
	public static final String EXPORT_CUSTOM_NE = "EXPORT_CUSTOM_NE";
	public static final String ASSET_TRACKING_SHOW_REPORT = "ASSET_TRACKING_SHOW_REPORT";
	public static final String EXPORT_ASSET_TRACKING = "EXPORT_ASSET_TRACKING";
	public static final String SIGNAL_FLOW_SHOW_REPORT = "SIGNAL_FLOW_SHOW_REPORT";
	public static final String EXPORT_SIGNAL_FLOW = "EXPORT_SIGNAL_FLOW";
	public static final String TRANSCEIVER_DETAILS_SHOW_REPORT = "TRANSCEIVER_DETAILS_SHOW_REPORT";
	public static final String EXPORT_TRANSCEIVER_DETAILS = "EXPORT_TRANSCEIVER_DETAILS";
	public static final String REDUNDANCY_SHOW_REPORT = "REDUNDANCY_SHOW_REPORT";
	public static final String EXPORT_REDUNDANCY = "EXPORT_REDUNDANCY";
	public static final String DEVICE_MANAGEMENT_SHOW_REPORT = "DEVICE_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_DEVICE_MANAGEMENT = "EXPORT_DEVICE_MANAGEMENT";
	public static final String BGP_ROUTER_REFLECTOR_SHOW_REPORT = "BGP_ROUTER_REFLECTOR_SHOW_REPORT";
	public static final String EXPORT_BGP_ROUTER_REFLECTOR = "EXPORT_BGP_ROUTER_REFLECTOR";
	public static final String POWER_BUDGETING_SHOW_REPORT = "POWER_BUDGETING_SHOW_REPORT";
	public static final String EXPORT_POWER_BUDGETING = "EXPORT_POWER_BUDGETING";
	public static final String CR_LOG_SHOW_REPORT = "CR_LOG_SHOW_REPORT";
	public static final String EXPORT_CR_LOG = "EXPORT_CR_LOG";
	public static final String CUSTOMER_SERVICE_SHOW_REPORT = "CUSTOMER_SERVICE_SHOW_REPORT";
	public static final String EXPORT_CUSTOMER_SERVICE = "EXPORT_CUSTOMER_SERVICE";
	public static final String KQI_TICKET_MANAGEMENT_SHOW_REPORT = "KQI_TICKET_MANAGEMENT_SHOW_REPORT";
	public static final String EXPORT_KQI_TICKET_MANAGEMENT = "EXPORT_KQI_TICKET_MANAGEMENT";
	public static final String SHOW_VSAT_REPORT = "SHOW_VSAT_REPORT";
	public static final String EXPORT_VSAT = "EXPORT_VSAT";
	public static final String SHOW_VLAN_REPORT = "SHOW_VLAN_REPORT";
	public static final String EXPORT_VLAN = "EXPORT_VLAN";
	public static final String EXPORT_MUX_RATIO = "EXPORT_MUX_RATIO";
	public static final String SERVICE_INSTANCE_INTERFACE_SHOW_REPORT = "SERVICE_INSTANCE_INTERFACE_SHOW_REPORT";
	public static final String EXPORT_SERVICE_INSTANCE_INTERFACE = "EXPORT_SERVICE_INSTANCE_INTERFACE";
	public static final String TRIBUTARIES_CONFIGURATION_SHOW_REPORT = "TRIBUTARIES_CONFIGURATION_SHOW_REPORT";
	public static final String EXPORT_TRIBUTARIES_CONFIGURATION = "EXPORT_TRIBUTARIES_CONFIGURATION";
	public static final String LOGICAL_INTERFACE_SHOW_REPORT = "LOGICAL_INTERFACE_SHOW_REPORT";
	public static final String EXPORT_LOGICAL_INTERFACE = "EXPORT_LOGICAL_INTERFACE";
	public static final String CR_LOG_HISTORY_SHOW_REPORT = "CR_LOG_HISTORY_SHOW_REPORT";
	public static final String EXPORT_CR_LOG_HISTORY = "EXPORT_CR_LOG_HISTORY";
	public static final String TICKET_REPORT = "TICKET_REPORT";
	public static final String CREATE_OSP_CONNECTION = "CREATE_OSP_CONNECTION";
	public static final String RESERVED_VALN_REPORT = "RESERVED_VALN_REPORT";
	public static final String EXPORT_RESERVED_VALN = "EXPORT_RESERVED_VALN";
	public static final String LOGICAL_CONFIGURATION_ON_ONT = "LOGICAL_CONFIGURATION_ON_ONT";
	public static final String LOGICAL_CONFIGURATION_ON_MDU = "LOGICAL_CONFIGURATION_ON_MDU";
	public static final String ONT_LOGICAL_CONFIGURATION = "ONT_LOGICAL_CONFIGURATION";
	public static final String MDU_LOGICAL_CONFIGURATION = "MDU_LOGICAL_CONFIGURATION";
	public static final String LOGICAL_CONFIGURATION_ON_MTA = "LOGICAL_CONFIGURATION_ON_MTA";
	public static final String MTA_LOGICAL_CONFIGURATION = "MTA_LOGICAL_CONFIGURATION";
	public static final String LOGICAL_CONFIGURATION_ON_ROUTER = "LOGICAL_CONFIGURATION_ON_ROUTER";
	public static final String ROUTER_LOGICAL_CONFIGURATION = "ROUTER_LOGICAL_CONFIGURATION";
	public static final String REGION_SHOW_REPORT = "REGION_SHOW_REPORT";
	public static final String EXPORT_REGION = "EXPORT_REGION";
	public static final String SITE_OVERLAPPING_SHOW_REPORT = "SITE_OVERLAPPING_SHOW_REPORT";
	public static final String EXPORT_SITE_OVERLAPPING = "EXPORT_SITE_OVERLAPPING";

	// only Import
	public static final String IMPORT_SITE = "IMPORT_SITE";
	public static final String IMPORT_ZONE = "IMPORT_ZONE";
	public static final String IMPORT_BTS = "IMPORT_BTS";
	public static final String IMPORT_NODEB = "IMPORT_NODEB";
	public static final String IMPORT_ENODEB = "IMPORT_ENODEB";
	public static final String IMPORT_BSC = "IMPORT_BSC";
	public static final String IMPORT_RAN_BS = "IMPORT_RAN_BS";
	public static final String IMPORT_RNC = "IMPORT_RNC";
	public static final String IMPORT_RAN_CONTROLLER = "IMPORT_RAN_CONTROLLER";
	public static final String IMPORT_IDU = "IMPORT_IDU";
	public static final String IMPORT_ADM = "IMPORT_ADM";
	public static final String IMPORT_ROUTER = "IMPORT_ROUTER";
	public static final String IMPORT_ETHERNET_SWITCH = "IMPORT_ETHERNET_SWITCH";
	public static final String IMPORT_CORE_ELEMENT = "IMPORT_CORE_ELEMENT";
	public static final String IMPORT_SGSN = "IMPORT_SGSN";
	public static final String IMPORT_GGSN = "IMPORT_GGSN";
	public static final String IMPORT_MSS = "IMPORT_MSS";
	public static final String IMPORT_SGW = "IMPORT_SGW";
	public static final String IMPORT_HSS = "IMPORT_HSS";
	public static final String IMPORT_HLR = "IMPORT_HLR";
	public static final String IMPORT_PGW = "IMPORT_PGW";
	public static final String IMPORT_MSC = "IMPORT_MSC";
	public static final String IMPORT_MGW = "IMPORT_MGW";
	public static final String IMPORT_MME = "IMPORT_MME";
	public static final String IMPORT_MFS = "IMPORT_MFS";
	public static final String IMPORT_TRAU = "IMPORT_TRAU";
	public static final String IMPORT_IPCLK = "IMPORT_IPCLK";
	public static final String IMPORT_MTA = "IMPORT_MTA";
	public static final String IMPORT_MDU = "IMPORT_MDU";
	public static final String IMPORT_WDM = "IMPORT_WDM";
	public static final String IMPORT_XDSL_SPLITTER = "IMPORT_XDSL_SPLITTER";
	public static final String IMPORT_XDSL_BOX = "IMPORT_XDSL_BOX";
	public static final String IMPORT_ONT = "IMPORT_ONT";
	public static final String IMPORT_OPTICAL_SPLITTER = "IMPORT_OPTICAL_SPLITTER";
	public static final String IMPORT_COPPER_DISTRIBUTION_FRAME = "IMPORT_COPPER_DISTRIBUTION_FRAME";
	public static final String IMPORT_FIBER_DISTRIBUTION_FRAME = "IMPORT_FIBER_DISTRIBUTION_FRAME";
	public static final String IMPORT_OSP_PATHWAYS = "IMPORT_OSP_PATHWAYS";
	public static final String IMPORT_COPPER_CABLE = "IMPORT_COPPER_CABLE";
	public static final String IMPORT_COAX_CABLE = "IMPORT_COAX_CABLE";
	public static final String IMPORT_FO_CABLE = "IMPORT_FO_CABLE";
	public static final String IMPORT_COPPER_DISTRIBUTION_FRAME_CABINET = "IMPORT_COPPER_DISTRIBUTION_FRAME_CABINET";
	public static final String IMPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE = "IMPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String IMPORT_FIBER_DISTRIBUTION_FRAME_CABINET = "IMPORT_FIBER_DISTRIBUTION_FRAME_CABINET";
	public static final String IMPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE = "IMPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE";
	public static final String IMPORT_FIBER_DISTRIBUTION_FRAME_PORT = "IMPORT_FIBER_DISTRIBUTION_FRAME_PORT";
	public static final String IMPORT_COPPER_DISTRIBUTION_FRAME_PORT = "IMPORT_COPPER_DISTRIBUTION_FRAME_PORT";
	public static final String IMPORT_ATM_SWITCH = "IMPORT_ATM_SWITCH";
	public static final String IMPORT_SMART_EXTENSION = "IMPORT_SMART_EXTENSION";
	public static final String IMPORT_DXX = "IMPORT_DXX";
	public static final String IMPORT_IT_MISC_TRAFFIC = "IMPORT_IT_MISC_TRAFFIC";
	public static final String IMPORT_TRIBUTARY_CONFIGURATION = "IMPORT_TRIBUTARY_CONFIGURATION";
	public static final String IMPORT_GNODEB = "IMPORT_GNODEB";
	public static final String IMPORT_TRAU_BOARD = "IMPORT_TRAU_BOARD";
	public static final String IMPORT_EXCHANGE = "IMPORT_EXCHANGE";

	public static final String IMPORT_VLAN = "IMPORT_VLAN";
	public static final String IMPORT_RESERVED = "IMPORT_RESERVED";
	public static final String IMPORT_IP_DATA = "IMPORT_IP_DATA";
	public static final String IMPORT_IP_DATA_V6 = "IMPORT_IP_DATA_V6";
	public static final String IMPORT_IP_RANGE = "IMPORT_IP_RANGE";
	public static final String IMPORT_SUB_INTERFACE = "IMPORT_SUB_INTERFACE";
	public static final String IMPORT_SERVICE_INSTANCE_INTERFACE = "IMPORT_SERVICE_INSTANCE_INTERFACE";
	public static final String IMPORT_RSVP = "IMPORT_RSVP";
	public static final String IMPORT_HSRP = "IMPORT_HSRP";
	public static final String IMPORT_IP_ROUTING_TABLE = "IMPORT_IP_ROUTING_TABLE";
	public static final String IMPORT_DDF_CABINETS = "IMPORT_DDF_CABINETS";
	public static final String IMPORT_DDF_MAGAZINE = "IMPORT_DDF_MAGAZINE";
	public static final String IMPORT_DDF_PORT = "IMPORT_DDF_PORT";
	public static final String IMPORT_LOGICAL_CONFIGURATION = "IMPORT_LOGICAL_CONFIGURATION";
	public static final String IMPORT_SITE_COMPONENT = "IMPORT_SITE_COMPONENT";
	public static final String IMPORT_SITE_INFORMATION = "IMPORT_SITE_INFORMATION";
	public static final String IMPORT_REGION = "IMPORT_REGION";
	public static final String IMPORT_ZONE_LIST = "IMPORT_ZONE_LIST";
	public static final String IMPORT_OPERATOR = "IMPORT_OPERATOR";
	public static final String IMPORT_GROUP = "IMPORT_GROUP";
	public static final String IMPORT_PASSIVE_CATEGORY = "IMPORT_PASSIVE_CATEGORY";
	public static final String IMPORT_PASSIVE_ELEMENT = "IMPORT_PASSIVE_ELEMENT";
	public static final String IMPORT_SERVICE_TRAIL = "IMPORT_SERVICE_TRAIL";
	public static final String IMPORT_CABINET = "IMPORT_CABINET";
	public static final String IMPORT_BOARD = "IMPORT_BOARD";
	public static final String IMPORT_PORT = "IMPORT_PORT";
	public static final String IMPORT_SHELF = "IMPORT_SHELF";
	public static final String IMPORT_PORT_CONNECTION = "IMPORT_PORT_CONNECTION";
	public static final String IMPORT_PROBE = "IMPORT_PROBE";
	public static final String IMPORT_ASSET_TRACKING_HISTORY = "IMPORT_ASSET_TRACKING_HISTORY";
	public static final String IMPORT_DP_AREA_BOUNDARY = "IMPORT_DP_AREA_BOUNDARY";
	public static final String IMPORT_CABINET_AREA_BOUNDARY = "IMPORT_CABINET_AREA_BOUNDARY";
	public static final String IMPORT_EXCHANGE_AREA_BOUNDARY = "IMPORT_EXCHANGE_AREA_BOUNDARY";
	public static final String IMPORT_SITE_WHAREHOUSE_ASSOCIATION = "IMPORT_SITE_WHAREHOUSE_ASSOCIATION";
	public static final String IMPORT_CUSTOM_NE_ASSOCIATION = "IMPORT_CUSTOM_NE_ASSOCIATION";
	public static final String IMPORT_NEIGHBOR_RECORD = "IMPORT_NEIGHBOR_RECORD";
	public static final String IMPORT_LOGICAL_CIRCUIT = "IMPORT_LOGICAL_CIRCUIT";
	public static final String IMPORT_MULTIPLEXING_RATIO = "IMPORT_MULTIPLEXING_RATIO";
	public static final String IMPORT_DEVICE_MANAGEMENT = "IMPORT_DEVICE_MANAGEMENT";
	public static final String IMPORT_ZONE_GEOGRAPHICAL_COORDINATES = "IMPORT_ZONE_GEOGRAPHICAL_COORDINATES";
	public static final String IMPORT_ADDITIONAL_INFORMATION = "IMPORT_ADDITIONAL_INFORMATION";
	public static final String IMPORT_INTERFACE_CONFIGURATION = "IMPORT_INTERFACE_CONFIGURATION";
	public static final String IMPORT_PHYSICAL_CONFIGURATION = "IMPORT_PHYSICAL_CONFIGURATION";
	public static final String IMPORT_LEASED_LINE_LINK_TYPE = "IMPORT_LEASED_LINE_LINK_TYPE";
	public static final String IMPORT_NON_LEASED_LINK_TYPE = "IMPORT_NON_LEASED_LINK_TYPE";
	public static final String IMPORT_CAPACITY_PLANNING_INFO = "IMPORT_CAPACITY_PLANNING_INFO";
	public static final String IMPORT_VI_GLOBAL_MP_GROUP = "IMPORT_VI_GLOBAL_MP_GROUP";
	public static final String IMPORT_VI_C_POS_TRUNK = "IMPORT_VI_C_POS_TRUNK";
	public static final String IMPORT_VI_RING = "IMPORT_VI_RING";
	public static final String IMPORT_VI_VIRTUAL_ETHERNET = "IMPORT_VI_VIRTUAL_ETHERNET";
	public static final String IMPORT_VI_SYSTEM = "IMPORT_VI_SYSTEM";
	public static final String IMPORT_VI_SERVICE = "IMPORT_VI_SERVICE";
	public static final String IMPORT_VI_LAG = "IMPORT_VI_LAG";
	public static final String IMPORT_VI_BRIDGE_DOMAIN_INTERFACE = "IMPORT_VI_BRIDGE_DOMAIN_INTERFACE";
	public static final String IMPORT_VI_MP_GROUP = "IMPORT_VI_MP_GROUP";
	public static final String IMPORT_VI_ETHERNET_TRUNK = "IMPORT_VI_ETHERNET_TRUNK";
	public static final String IMPORT_VI_IP_TRUNK = "IMPORT_VI_IP_TRUNK";
	public static final String IMPORT_VI_TUNNEL = "IMPORT_VI_TUNNEL";
	public static final String IMPORT_VI_LOOPBACK = "IMPORT_VI_LOOPBACK";
	public static final String IMPORT_VI_L2_VLAN_INTERFACE = "IMPORT_VI_L2_VLAN_INTERFACE";
	public static final String IMPORT_VI_L3_VLAN_INTERFACE = "IMPORT_VI_L3_VLAN_INTERFACE";
	public static final String IMPORT_VI_PORT_CHANNEL = "IMPORT_VI_PORT_CHANNEL";
	public static final String IMPORT_BUILD_STATIC_CONNECTIVITY = "IMPORT_BUILD_STATIC_CONNECTIVITY";
	public static final String IMPORT_TRANSMISSION_LINK = "IMPORT_TRANSMISSION_LINK";
	public static final String IMPORT_CONFIGURED_RING = "IMPORT_CONFIGURED_RING";
	public static final String IMPORT_CC_INFORMATION = "IMPORT_CC_INFORMATION";
	public static final String IMPORT_ERICSSON_TERMINAL_FAREND_ID = "IMPORT_ERICSSON_TERMINAL_FAREND_ID";
	public static final String IMPORT_DXX_TRUNK_CONFIGURATION = "IMPORT_DXX_TRUNK_CONFIGURATION";
	public static final String IMPORT_DISTRIBUTION_FRAME_PORT_ALLOCATION = "IMPORT_DISTRIBUTION_FRAME_PORT_ALLOCATION";
	public static final String IMPORT_OSP_JUMPERING_CONFIGURATION = "IMPORT_OSP_JUMPERING_CONFIGURATION";
	public static final String IMPORT_FO_CABLE_MEASUREMENT_TO_COMPARE = "IMPORT_FO_CABLE_MEASUREMENT_TO_COMPARE";

	// Show Assignee Circuit
	public static final String SHOW_ASSIGNEE_CIRCUITS_BTS_REPORT = "SHOW_ASSIGNEE_CIRCUITS_BTS_REPORT";
	public static final String SHOW_ASSIGNEE_CIRCUITS_BTS_EXPORT = "SHOW_ASSIGNEE_CIRCUITS_BTS_EXPORT";
	public static final String SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT = "SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT";
	public static final String SHOW_ASSIGNEE_CIRCUITS_NODEB_EXPORT = "SHOW_ASSIGNEE_CIRCUITS_NODEB_EXPORT";
	public static final String SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_REPORT = "SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_REPORT";
	public static final String SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_EXPORT = "SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_EXPORT";

	public static final String PASSIVE_ELEMENTS_PREFERENCES_NODE = "PASSIVE_ELEMENTS_PREFERENCES_NODE";
	public static final String PASSIVE_ELEMENTS_PREFERENCES_CATALOG = "PASSIVE_ELEMENTS_PREFERENCES_CATALOG";

	public static final String PASSIVE_CATEGORY_NODE_ELEMENT = "PASSIVE_CATEGORY_NODE_ELEMENT";
	public static final String PASSIVE_CATEGORY_CATALOG_ELEMENT = "PASSIVE_CATEGORY_CATALOG_ELEMENT";

	public static final String EQUIPMENTS_PREFERENCES = "EQUIPMENTS_PREFERENCES";
	public static final String NAMING_RULES = "NAMING_RULES";
	public static final String VERSION_MANAGEMENT = "Version Management";

	public static final String SYSTEM_PREFERENCES = "SYSTEM_PREFERENCES";

	public static final String STATUS_CONFIGURATION_SHOW_REPORT = "STATUS_CONFIGURATION_SHOW_REPORT";
	public static final String STATUS_CONFIGURATION = "STATUS_CONFIGURATION";
	public static final String EXPORT_STATUS_CONFIGURATION = "EXPORT_STATUS_CONFIGURATION";
	public static final String CREATE_STATUS_CONFIGURATION = "CREATE_STATUS_CONFIGURATION";
	public static final String EDIT_STATUS_CONFIGURATION = "EDIT_STATUS_CONFIGURATION";
	public static final String DELETE_STATUS_CONFIGURATION = "DELETE_STATUS_CONFIGURATION";

	public static final String NODE_SHOW_REPORT = "NODE_SHOW_REPORT";
	public static final String NODE = "NODE";
	public static final String EXPORT_NODE = "EXPORT_NODE";
	public static final String CREATE_NODE = "CREATE_NODE";
	public static final String EDIT_NODE = "EDIT_NODE";
	public static final String DELETE_NODE = "DELETE_NODE";

	public static final String CATALOG_SHOW_REPORT = "CATALOG_SHOW_REPORT";
	public static final String CATALOG = "CATALOG";
	public static final String EXPORT_CATALOG = "EXPORT_CATALOG";
	public static final String CREATE_CATALOG = "CREATE_CATALOG";
	public static final String EDIT_CATALOG = "EDIT_CATALOG";
	public static final String DELETE_CATALOG = "DELETE_CATALOG";

	public static final String CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT = "CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT";
	public static final String EXPORT_CUSTOMIZED_CONFIGURATION_TEMPLATES = "EXPORT_CUSTOMIZED_CONFIGURATION_TEMPLATES";
	public static final String CREATE_CUSTOMIZED_CONFIGURATION_TEMPLATES = "CREATE_CUSTOMIZED_CONFIGURATION_TEMPLATES";
	public static final String EDIT_CUSTOMIZED_CONFIGURATION_TEMPLATES = "EDIT_CUSTOMIZED_CONFIGURATION_TEMPLATES";
	public static final String DELETE_CUSTOMIZED_CONFIGURATION_TEMPLATES = "DELETE_CUSTOMIZED_CONFIGURATION_TEMPLATES";

	public static final String PASSIVE_ELEMENTS_PREFERENCES_STATUS_CONFIGURATION = "PASSIVE_ELEMENTS_PREFERENCES_STATUS_CONFIGURATION";
	public static final String PASSIVE_CATEGORY_STATUS_CONFIGURATION_ELEMENT = "PASSIVE_CATEGORY_STATUS_CONFIGURATION_ELEMENT";
	public static final String PORT_CONNECTION = "PORT_CONNECTION";
	public static final String PORT_CONNECTION_SHOW_REPORT = "PORT_CONNECTION_SHOW_REPORT";
	public static final String IP_POOL = "IP_POOL";

	// Circuit Details for the Circuit Traffic
	public static final String SHOW_CIRCUIT_DETAILS = "SHOW_CIRCUIT_DETAILS";

	public static final String SITE_HISTORY_SHOW_REPORT = "SITE_HISTORY_SHOW_REPORT";

//	Route Map in the Routing in the Router (Route Policy)
	public static final String ROUTER_ROUTING_ROUTE_POLICY_REPORT = "ROUTER_ROUTING_ROUTE_POLICY_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_ROUTE_POLICY = "EXPORT_ROUTER_ROUTING_ROUTE_POLICY";
	public static final String CREATE_ROUTER_ROUTING_ROUTE_POLICY = "CREATE_ROUTER_ROUTING_ROUTE_POLICY";
	public static final String DELETE_ROUTER_ROUTING_ROUTE_POLICY = "DELETE_ROUTER_ROUTING_ROUTE_POLICY";
	public static final String EDIT_ROUTER_ROUTING_ROUTE_POLICY = "EDIT_ROUTER_ROUTING_ROUTE_POLICY";

	public static final String CREATE_NEIGHBOR_RECORD = "CREATE_NEIGHBOR_RECORD";
	public static final String EDIT_NEIGHBOR_RECORD = "EDIT_NEIGHBOR_RECORD";
	public static final String DELETE_NEIGHBOR_RECORD = "DELETE_NEIGHBOR_RECORD";
	public static final String EXPORT_NEIGHBOR_RECORD = "EXPORT_NEIGHBOR_RECORD";

	public static final String ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_REPORT = "ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_REPORT";
	public static final String EXPORT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED = "EXPORT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED";
	public static final String DELETE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED = "DELETE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED";
	public static final String EDIT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED = "EDIT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED";
	public static final String CREATE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED = "CREATE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED";

	public static final String ROUTER_ROUTING_BGP_PEER = "ROUTER_ROUTING_BGP_PEER";
	public static final String EDIT_BGP_PEER = "EDIT_BGP_PEER";
	public static final String DELETE_BGP_PEER = "DELETE_BGP_PEER";
	public static final String CREATE_BGP_PEER = "CREATE_BGP_PEER";
	public static final String EXPORT_BGP_PEER = "EXPORT_BGP_PEER";

	public static final String ROUTER_HUAWEI_CLASSIFIER = "ROUTER_HUAWEI_CLASSIFIER";
	public static final String EDIT_HUAWEI_CLASSIFIER = "EDIT_HUAWEI_CLASSIFIER";
	public static final String DELETE_HUAWEI_CLASSIFIER = "DELETE_HUAWEI_CLASSIFIER";
	public static final String CREATE_HUAWEI_CLASSIFIER = "CREATE_HUAWEI_CLASSIFIER";
	public static final String EXPORT_HUAWEI_CLASSIFIER = "EXPORT_HUAWEI_CLASSIFIER";

	public static final String ROUTER_HUAWEI_BEHAVIOR = "ROUTER_HUAWEI_BEHAVIOR";
	public static final String EDIT_HUAWEI_BEHAVIOR = "EDIT_HUAWEI_BEHAVIOR";
	public static final String DELETE_HUAWEI_BEHAVIOR = "DELETE_HUAWEI_BEHAVIOR";
	public static final String CREATE_HUAWEI_BEHAVIOR = "CREATE_HUAWEI_BEHAVIOR";
	public static final String EXPORT_HUAWEI_BEHAVIOR = "EXPORT_HUAWEI_BEHAVIOR";

	public static final String ROUTER_HUAWEI_POLICY = "ROUTER_HUAWEI_POLICY";
	public static final String EDIT_HUAWEI_POLICY = "EDIT_HUAWEI_POLICY";
	public static final String DELETE_HUAWEI_POLICY = "DELETE_HUAWEI_POLICY";
	public static final String CREATE_HUAWEI_POLICY = "CREATE_HUAWEI_POLICY";
	public static final String EXPORT_HUAWEI_POLICY = "EXPORT_HUAWEI_POLICY";

	public static final String ROUTER_CISCO_POLICY_MAP = "ROUTER_CISCO_POLICY_MAP";
	public static final String EDIT_CISCO_POLICY_MAP = "EDIT_CISCO_POLICY_MAP";
	public static final String DELETE_CISCO_POLICY_MAP = "DELETE_CISCO_POLICY_MAP";
	public static final String CREATE_CISCO_POLICY_MAP = "CREATE_CISCO_POLICY_MAP";
	public static final String EXPORT_CISCO_POLICY_MAP = "EXPORT_CISCO_POLICY_MAP";

	public static final String ROUTER_CISCO_CLASS_MAP = "ROUTER_CISCO_CLASS_MAP";
	public static final String EDIT_CISCO_CLASS_MAP = "EDIT_CISCO_CLASS_MAP";
	public static final String DELETE_CISCO_CLASS_MAP = "DELETE_CISCO_CLASS_MAP";
	public static final String CREATE_CISCO_CLASS_MAP = "CREATE_CISCO_CLASS_MAP";
	public static final String EXPORT_CISCO_CLASS_MAP = "EXPORT_CISCO_CLASS_MAP";

	public static final String IP_DATA = "IP_DATA";
	public static final String CREATE_IP_DATA_PER_INTERFACE = "CREATE_IP_DATA_PER_INTERFACE";
	public static final String EDIT_IP_DATA_PER_INTERFACE = "EDIT_IP_DATA_PER_INTERFACE";
	public static final String DELETE_IP_DATA_PER_INTERFACE = "DELETE_IP_DATA_PER_INTERFACE";
	public static final String EXPORT_IP_DATA_PER_INTERFACE = "EXPORT_IP_DATA_PER_INTERFACE";

	public static final String CREATE_IP_ROUTING_TABLE_RECORD = "CREATE_IP_ROUTING_TABLE_RECORD";
	public static final String EDIT_IP_ROUTING_TABLE_RECORD = "EDIT_IP_ROUTING_TABLE_RECORD";
	public static final String DELETE_IP_ROUTING_TABLE_RECORD = "DELETE_IP_ROUTING_TABLE_RECORD";
	public static final String EXPORT_IP_ROUTING_TABLE_RECORD = "EXPORT_IP_ROUTING_TABLE_RECORD";
	public static final String IP_ROUTING_TABLE_RECORD_SHOW_REPORT = "IP_ROUTING_TABLE_RECORD_SHOW_REPORT";

	public static final String CREATE_CAPACITY_PLANNING_INFO = "CREATE_CAPACITY_PLANNING_INFO";
	public static final String EDIT_CAPACITY_PLANNING_INFO = "EDIT_CAPACITY_PLANNING_INFO";
	public static final String DELETE_CAPACITY_PLANNING_INFO = "DELETE_CAPACITY_PLANNING_INFO";

	public static final String IP_DATA_V6 = "IP_DATA_V6";
	public static final String CREATE_IP_DATA_V6_PER_INTERFACE = "CREATE_IP_DATA_V6_PER_INTERFACE";
	public static final String EDIT_IP_DATA_V6_PER_INTERFACE = "EDIT_IP_DATA_V6_PER_INTERFACE";
	public static final String DELETE_IP_DATA_V6_PER_INTERFACE = "DELETE_IP_DATA_V6_PER_INTERFACE";
	public static final String EXPORT_IP_DATA_V6_PER_INTERFACE = "EXPORT_IP_DATA_V6_PER_INTERFACE";
	public static final String LINK_HISTORY_SHOW_REPORT = "LINK_HISTORY_SHOW_REPORT";
	public static final String E_LINE_HISTORY_SHOW_REPORT = "E_LINE_HISTORY_SHOW_REPORT";
	public static final String SHOW_ASSIGNED_CIRCUITS_BSC_REPORT = "SHOW_ASSIGNED_CIRCUITS_BSC_REPORT";
	public static final String SHOW_ASSIGNED_CIRCUITS_ENODEB_REPORT = "SHOW_ASSIGNED_CIRCUITS_ENODEB_REPORT";
	public static final String SHOW_ASSIGNED_CIRCUITS_GNODEB_REPORT = "SHOW_ASSIGNED_CIRCUITS_GNODEB_REPORT";
	public static final String SHOW_ASSIGNED_CIRCUITS_RAN_BS_REPORT = "SHOW_ASSIGNED_CIRCUITS_RAN_BS_REPORT";
	public static final String SHOW_ASSIGNED_CIRCUITS_SRAN_CONTROLLER_REPORT = "SHOW_ASSIGNED_CIRCUITS_SRAN_CONTROLLER_REPORT";
	public static final String SHOW_ASSIGNED_CIRCUITS_RNC_REPORT = "SHOW_ASSIGNED_CIRCUITS_RNC_REPORT";
	public static final String SITE_COMPONENT_SHOW_REPORT = "SITE_COMPONENT_SHOW_REPORT";

	public static final String NODES_ROUTES_SHOW_REPORT = "NODES_ROUTES_SHOW_REPORT";
	public static final String NODE_TRAFFIC_REPORT = "NODE_TRAFFIC_REPORT";
	public static final String TRLINK_ROUTES_SHOW_REPORT = "TRLINK_ROUTES_SHOW_REPORT";

	// failure impact analysis
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_IDU = "NE_FAILURE_IMPACT_ANALYSIS_ON_IDU";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_ADM = "NE_FAILURE_IMPACT_ANALYSIS_ON_ADM";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_ONT = "NE_FAILURE_IMPACT_ANALYSIS_ON_ONT";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_MTA = "NE_FAILURE_IMPACT_ANALYSIS_ON_MTA";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_ROUTER = "NE_FAILURE_IMPACT_ANALYSIS_ON_ROUTER";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_CORE_ELEMENT = "NE_FAILURE_IMPACT_ANALYSIS_ON_CORE_ELEMENT";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_GGSN = "NE_FAILURE_IMPACT_ANALYSIS_ON_GGSN";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_MGW = "NE_FAILURE_IMPACT_ANALYSIS_ON_MGW";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_MME = "NE_FAILURE_IMPACT_ANALYSIS_ON_MME";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_MSS = "NE_FAILURE_IMPACT_ANALYSIS_ON_MSS";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_OPTICAL_SPLITTER = "NE_FAILURE_IMPACT_ANALYSIS_ON_OPTICAL_SPLITTER";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_RNC = "NE_FAILURE_IMPACT_ANALYSIS_ON_RNC";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_SGSN = "NE_FAILURE_IMPACT_ANALYSIS_ON_SGSN";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_SGW = "NE_FAILURE_IMPACT_ANALYSIS_ON_SGW";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_SRAN_CONTROLLER = "NE_FAILURE_IMPACT_ANALYSIS_ON_SRAN_CONTROLLER";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_BOX = "NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_BOX";
	public static final String NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_SPLITTER = "NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_SPLITTER";
	public static final String FAILURE_IMPACT_ANALYSIS_ON_SITE = "FAILURE_IMPACT_ANALYSIS_ON_SITE";
	public static final String FAILURE_IMPACT_ANALYSIS_ON_LINK = "FAILURE_IMPACT_ANALYSIS_ON_LINK";
	public static final String TRAFFIC_REPORT = "TRAFFIC_REPORT";
	public static final String DEMANDS_REPORT = "DEMANDS_REPORT";
	public static final String EDIT_ROUTER_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE = "EDIT_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String DELETE_ROUTER_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE = "DELETE_ROUTER_ROUTING_PROTOCOL_VALID_ROUTING_TABLE";
	public static final String ADD_NEW_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE = "ADD_NEW_ROUTING_PROTOCOL_ISIS_ROUTING_TABLE";

	public static final String DEMANDS_AGGREGATED_REPORT = "DEMANDS_AGGREGATED_REPORT";
	public static final String MULTIPLEXING_RADIO_REPORT = "muxRadio";
	public static final String ROUTE_HOPS_CHECK_REPORT = "ROUTE-HOPS-CHECK-REPORT";
	public static final String NON_ROUTED_SITE_REPORT = "NON-ROUTED-SITE-REPORT";
	// logical Interface
	public static final String SERVICE_INTERFACE_SHOW_REPORT = "SERVICE_INTERFACE_SHOW_REPORT";
	public static final String ETHERNET_TRUNK_SHOW_REPORT = "ETHERNET_TRUNK_SHOW_REPORT";
	public static final String IP_TRUNK_SHOW_REPORT = "IP_TRUNK_SHOW_REPORT";
	public static final String LAG_SHOW_REPORT = "LAG_SHOW_REPORT";
	public static final String MPGROUP_SHOW_REPORT = "MPGROUP_SHOW_REPORT";
	public static final String GLOBAL_MPGROUP_SHOW_REPORT = "GLOABL_MPGROUP_SHOW_REPORT";
	public static final String CPOS_TRUNK_SHOW_REPORT = "CPOS_TRUNK_SHOW_REPORT";
	public static final String PORT_CHANNEL_SHOW_REPORT = "PORT_CHANNEL_SHOW_REPORT";
	public static final String LOOP_BACK_SHOW_REPORT = "LOOP_BACK_SHOW_REPORT";
	public static final String VIRTUAL_ETHERNET_SHOW_REPORT = "VIRTUAL_ETHERNET_SHOW_REPORT";
	public static final String VLAN_INTERFACE_SHOW_REPORT = "VLAN_INTERFACE_SHOW_REPORT";
	public static final String BDI_INTERFACE_SHOW_REPORT = "BDI_INTERFACE_SHOW_REPORT";
	public static final String RING_INTERFACE_SHOW_REPORT = "RING_INTERFACE_SHOW_REPORT";
	public static final String MULTIPLEXING_RATIO_SHOW_REPORT = "MULTIPLEXING_RATIO_SHOW_REPORT";

	public static final String OPERATOR_SHOW_REPORT = "OPERATOR_SHOW_REPORT";

	public static final String AUTO_IMPORTER_REPORTS = "AUTO_IMPORTER_REPORTS";
	public static final String SHOW_ASSET_HISTORY_RAN_BS_REPORT = "SHOW_ASSET_HISTORY_RAN_BS_REPORT";

	// asset history

	public static final String SITE_ASSET_HISTORY = "SITE_ASSET_HISTORY";
	public static final String COPPER_DISTRIBUTION_FRAME_ASSET_HISTORY = "COPPER_DISTRIBUTION_FRAME_ASSET_HISTORY";
	public static final String FIBER_DISTRIBUTION_FRAME_ASSET_HISTORY = "FIBER_DISTRIBUTION_FRAME_ASSET_HISTORY";
	public static final String INTERNAL_LINK_ASSET_HISTORY = "INTERNAL_LINK_ASSET_HISTORY";
	public static final String TR_LINK_ASSET_HISTORY = "TR_LINK_ASSET_HISTORY";
	public static final String COPPER_CABLE_ASSET_HISTORY = "COPPER_CABLE_ASSET_HISTORY";
	public static final String COAX_CABLE_ASSET_HISTORY = "COAX_CABLE_ASSET_HISTORY";
	public static final String FO_CABLE_ASSET_HISTORY = "FO_CABLE_ASSET_HISTORY";
	public static final String MASK_ASSET_HISTORY = "MASK_ASSET_HISTORY";
	public static final String ROUTER_ASSET_HISTORY = "ROUTER_ASSET_HISTORY";
	public static final String ETHERNET_SWITCH_ASSET_HISTORY = "ETHERNET_SWITCH_ASSET_HISTORY";
	public static final String WDM_ASSET_HISTORY = "WDM_ASSET_HISTORY";
	public static final String ONT_ASSET_HISTORY = "ONT_ASSET_HISTORY";
	public static final String XDSL_BOX_ASSET_HISTORY = "XDSL_BOX_ASSET_HISTORY";
	public static final String XDSL_SPLITTER_ASSET_HISTORY = "XDSL_SPLITTER_ASSET_HISTORY";
	public static final String MTA_ASSET_HISTORY = "MTA_ASSET_HISTORY";
	public static final String IDU_ASSET_HISTORY = "IDU_ASSET_HISTORY";
	public static final String BTS_ASSET_HISTORY = "BTS_ASSET_HISTORY";
	public static final String NODEB_ASSET_HISTORY = "NODEB_ASSET_HISTORY";
	public static final String ENODEB_ASSET_HISTORY = "ENODEB_ASSET_HISTORY";
	public static final String BSC_ASSET_HISTORY = "BSC_ASSET_HISTORY";
	public static final String SGW_ASSET_HISTORY = "SGW_ASSET_HISTORY";
	public static final String RNC_ASSET_HISTORY = "RNC_ASSET_HISTORY";
	public static final String MSC_ASSET_HISTORY = "MSC_ASSET_HISTORY";
	public static final String MSS_ASSET_HISTORY = "MSS_ASSET_HISTORY";
	public static final String SGSN_ASSET_HISTORY = "SGSN_ASSET_HISTORY";
	public static final String GGSN_ASSET_HISTORY = "GGSN_ASSET_HISTORY";
	public static final String MGW_ASSET_HISTORY = "MGW_ASSET_HISTORY";
	public static final String GNODEB_ASSET_HISTORY = "GNODEB_ASSET_HISTORY";
	public static final String MISCTRAFFIC_ASSET_HISTORY = "MISCTRAFFIC_ASSET_HISTORY";
	public static final String COREELEMENT_ASSET_HISTORY = "COREELEMENT_ASSET_HISTORY";
	
	// Configure Ring
	public static final String CONFIGURED_RING_SHOW_HISTORY = "CONFIGURED_RING_SHOW_HISTORY";
	
	// network elements
	public static final String NETWORK_ELEMENTS_SHOW_HISTORY = "NETWORK_ELEMENTS_SHOW_HISTORY";

	public static Map<String, String> getElementAdditionalInformationPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case Site:
			result.put(DELETE, DELETE_SITE_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_SITE_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_SITE_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_SITE_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, SITE_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case Zone:
			result.put(DELETE, DELETE_ZONE_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ZONE_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ZONE_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ZONE_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ZONE_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case BTS:
			result.put(DELETE, DELETE_BTS_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_BTS_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_BTS_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_BTS_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, BTS_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case NodeB:
			result.put(DELETE, DELETE_NODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_NODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_NODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_NODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, NODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case eNodeB:
			result.put(DELETE, DELETE_ENODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ENODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ENODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ENODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ENODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case BSC:
			result.put(DELETE, DELETE_BSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_BSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_BSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_BSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, BSC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case RanBs:
			result.put(DELETE, DELETE_RAN_BS_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_RAN_BS_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_RAN_BS_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_RAN_BS_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, RAN_BS_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case RNC:
			result.put(DELETE, DELETE_RNC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_RNC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_RNC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_RNC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, RNC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case SRanController:
			result.put(DELETE, DELETE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case gNodeB:
			result.put(DELETE, DELETE_GNODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_GNODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_GNODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_GNODE_B_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, GNODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case GSM_LAC:
			result.put(DELETE, DELETE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case UMTS_LAC:
			result.put(DELETE, DELETE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case GSM_RAC:
			result.put(DELETE, DELETE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case UMTS_RAC:
			result.put(DELETE, DELETE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case TAC:
			result.put(DELETE, DELETE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case IDU:
			result.put(DELETE, DELETE_IDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_IDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_IDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_IDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, IDU_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case ADM:
			result.put(DELETE, DELETE_ADM_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ADM_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ADM_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ADM_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ADM_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case Router:
			result.put(DELETE, DELETE_ROUTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ROUTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ROUTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ROUTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ROUTER_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case EthernetSwitch:
			result.put(DELETE, DELETE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case VPN:
			result.put(DELETE, DELETE_VPN_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_VPN_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_VPN_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_VPN_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, VPN_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case COREELEMENT:
			result.put(DELETE, DELETE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case SGSN:
			result.put(DELETE, DELETE_SGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_SGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_SGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_SGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, SGSN_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MSS:
			result.put(DELETE, DELETE_MSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MSS_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case GGSN:
			result.put(DELETE, DELETE_GGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_GGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_GGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_GGSN_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, GGSN_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case SGW:
			result.put(DELETE, DELETE_SGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_SGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_SGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_SGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, SGW_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case HSS:
			result.put(DELETE, DELETE_HSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_HSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_HSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_HSS_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, HSS_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case HLR:
			result.put(DELETE, DELETE_HLR_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_HLR_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_HLR_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_HLR_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, HLR_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case PGW:
			result.put(DELETE, DELETE_PGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_PGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_PGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_PGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, PGW_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MSC:
			result.put(DELETE, DELETE_MSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MSC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MSC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MGW:
			result.put(DELETE, DELETE_MGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MGW_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MGW_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MME:
			result.put(DELETE, DELETE_MME_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MME_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MME_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MME_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MME_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MFS:
			result.put(DELETE, DELETE_MFS_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MFS_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MFS_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MFS_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MFS_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case TRAU:
			result.put(DELETE, DELETE_TRAU_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_TRAU_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_TRAU_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_TRAU_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, TRAU_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case Trau_Board:
			result.put(DELETE, DELETE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case IPCLK:
			result.put(DELETE, DELETE_IPCLK_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_IPCLK_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_IPCLK_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_IPCLK_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, IPCLK_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MultiTechnologyAccess:
			result.put(DELETE, DELETE_MTA_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MTA_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MTA_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MTA_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MTA_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MDU:
			result.put(DELETE, DELETE_MDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MDU_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MDU_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case WDM:
			result.put(DELETE, DELETE_WDM_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_WDM_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_WDM_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_WDM_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, WDM_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case PASSIVENODE:
			result.put(DELETE, DELETE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case PassiveCatalog:
			result.put(DELETE, DELETE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case ONT:
			result.put(DELETE, DELETE_ONT_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ONT_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ONT_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ONT_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ONT_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case Optical_Splitter:
			result.put(DELETE, DELETE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case COPPER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case FIBER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case XDSL_BOX:
			result.put(DELETE, DELETE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case XDSL_SPLITTER:
			result.put(DELETE, DELETE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case ATMSwitch:
			result.put(DELETE, DELETE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case SmartExtension:
			result.put(DELETE, DELETE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case DXX:
			result.put(DELETE, DELETE_DXX_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_DXX_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_DXX_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_DXX_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, DXX_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MiscTraffic:
			result.put(DELETE, DELETE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case Repeater:
			result.put(DELETE, DELETE_REPEATER_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_REPEATER_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_REPEATER_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_REPEATER_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, REPEATER_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case internal_link:
			result.put(DELETE, DELETE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case CircuitTraffic:
			result.put(DELETE, DELETE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case trlink:
			result.put(DELETE, DELETE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case MASK:
			result.put(DELETE, DELETE_MASK_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_MASK_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_MASK_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_MASK_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, MASK_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case SpliceModule:
			result.put(DELETE, DELETE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case OspPathway:
			result.put(DELETE, DELETE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case COAX_CABLE:
			result.put(DELETE, DELETE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		case CopperCable:
			result.put(DELETE, DELETE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(CREATE, CREATE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(UPDATE, EDIT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(EXPORT, EXPORT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION);
			result.put(REPORT, COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT);
			break;
		default:
			break;
		}

		return result;
	}

	public static Map<String, String> getManageDocumentPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (PossibleNodeType.valueOf(nodeType.name())) {
		case Site:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_SITE);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SITE);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_SITE);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_SITE);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_SITE);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_SITE);
			break;
		case BTS:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_BTS);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BTS);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_BTS);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_BTS);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_BTS);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_BTS);
			break;
		case NodeB:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_NODE_B);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_NODE_B);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_NODE_B);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_NODE_B);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_NODE_B);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_NODE_B);
			break;
		case eNodeB:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_ENODE_B);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ENODE_B);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_ENODE_B);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_ENODE_B);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_ENODE_B);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_ENODE_B);
			break;
		case BSC:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_BSC);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BSC);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_BSC);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_BSC);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_BSC);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_BSC);
			break;
		case RanBs:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_RAN_BS);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RAN_BS);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_RAN_BS);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_RAN_BS);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_RAN_BS);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_RAN_BS);
			break;
		case RNC:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_RNC);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RNC);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_RNC);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_RNC);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_RNC);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_RNC);
			break;
		case SRanController:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_SRAN_CONTROLLER);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER);
			break;
		case gNodeB:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_GNODE_B);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GNODE_B);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_GNODE_B);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_GNODE_B);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_GNODE_B);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_GNODE_B);
			break;
		case IDU:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_IDU);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IDU);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_IDU);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_IDU);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_IDU);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_IDU);
			break;
		case ADM:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_ADM);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ADM);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_ADM);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_ADM);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_ADM);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_ADM);
			break;
		case Router:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_ROUTER);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ROUTER);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_ROUTER);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_ROUTER);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_ROUTER);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_ROUTER);
			break;
		case EthernetSwitch:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_ETHERNET_SWITCH);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH);
			break;
		case COREELEMENT:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_CORE_ELEMENT);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CORE_ELEMENT);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_CORE_ELEMENT);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_CORE_ELEMENT);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT);
			break;
		case SGSN:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_SGSN);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGSN);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_SGSN);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_SGSN);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_SGSN);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_SGSN);
			break;
		case MSS:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MSS);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSS);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MSS);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MSS);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MSS);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MSS);
			break;
		case GGSN:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_GGSN);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GGSN);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_GGSN);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_GGSN);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_GGSN);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_GGSN);
			break;
		case SGW:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_SGW);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGW);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_SGW);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_SGW);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_SGW);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_SGW);
			break;
		case HSS:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_HSS);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HSS);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_HSS);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_HSS);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_HSS);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_HSS);
			break;
		case HLR:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_HLR);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HLR);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_HLR);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_HLR);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_HLR);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_HLR);
			break;
		case PGW:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_PGW);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PGW);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_PGW);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_PGW);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_PGW);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_PGW);
			break;
		case MSC:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MSC);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSC);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MSC);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MSC);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MSC);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MSC);
			break;
		case MGW:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MGW);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MGW);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MGW);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MGW);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MGW);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MGW);
			break;
		case MME:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MME);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MME);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MME);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MME);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MME);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MME);
			break;
		case MFS:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MFS);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MFS);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MFS);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MFS);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MFS);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MFS);
			break;
		case TRAU:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_TRAU);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_TRAU);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_TRAU);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_TRAU);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU);
			break;
		case Trau_Board:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_TRAU_BOARD);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_BOARD);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_TRAU_BOARD);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_TRAU_BOARD);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_TRAU_BOARD);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_BOARD);
			break;
		case IPCLK:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_IPCLK);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IPCLK);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_IPCLK);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_IPCLK);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_IPCLK);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_IPCLK);
			break;
		case MultiTechnologyAccess:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MTA);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MTA);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MTA);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MTA);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MTA);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MTA);
			break;
		case MDU:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MDU);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MDU);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MDU);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MDU);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MDU);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MDU);
			break;
		case WDM:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_WDM);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_WDM);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_WDM);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_WDM);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_WDM);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_WDM);
			break;
		case PASSIVENODE:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_NODE);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_NODE);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_NODE);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_NODE);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE);
			break;
		case PassiveCatalog:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_CATALOG);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG);
			break;
		case ONT:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_ONT);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ONT);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_ONT);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_ONT);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_ONT);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_ONT);
			break;
		case Optical_Splitter:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_OPTICAL_SPLITTER);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER);
			break;
		case COPPER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_COPPER_DISTRIBUTION_FRAME);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME);
			break;
		case FIBER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_FIBER_DISTRIBUTION_FRAME);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME);
			break;
		case XDSL_BOX:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_XDSL_BOX);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_BOX);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_XDSL_BOX);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_XDSL_BOX);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_XDSL_BOX);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_BOX);
			break;
		case XDSL_SPLITTER:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_XDSL_SPLITTER);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER);
			break;
		case ATMSwitch:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_ATM_SWITCH);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ATM_SWITCH);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_ATM_SWITCH);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_ATM_SWITCH);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_ATM_SWITCH);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_ATM_SWITCH);
			break;
		case SmartExtension:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_SMART_EXTENSION);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SMART_EXTENSION);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_SMART_EXTENSION);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_SMART_EXTENSION);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION);
			break;
		case DXX:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_DXX);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_DXX);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_DXX);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_DXX);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_DXX);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_DXX);
			break;
		case MiscTraffic:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_IP_MISC_TRAFFIC);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC);
			break;
		case internal_link:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_INTERNAL_LINK);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_INTERNAL_LINK);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_INTERNAL_LINK);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_INTERNAL_LINK);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK);
			break;
		case CircuitTraffic:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_CIRCUIT_TRAFFIC);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC);
			break;
		case trlink:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_TRANSMISSION_LINK);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK);
			break;
		case MASK:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_MASK);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MASK);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_MASK);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_MASK);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_MASK);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_MASK);
			break;
		case SpliceModule:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_SPLICE_MODULE);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SPLICE_MODULE);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_SPLICE_MODULE);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_SPLICE_MODULE);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE);
			break;
		case OspPathway:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_OSP_PATHWAY);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OSP_PATHWAY);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_OSP_PATHWAY);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_OSP_PATHWAY);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY);
			break;
		case COAX_CABLE:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_COAX_CABLE);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COAX_CABLE);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_COAX_CABLE);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_COAX_CABLE);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_COAX_CABLE);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_COAX_CABLE);
			break;
		case CopperCable:
			result.put(DELETE, DELETE_MANAGE_DOCUMENTS_ON_COPPER_CABLE);
			result.put(CREATE_FOLDER, CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_CABLE);
			result.put(VIEW, VIEW_MANAGE_DOCUMENTS_ON_COPPER_CABLE);
			result.put(ADD, ADD_MANAGE_DOCUMENTS_ON_COPPER_CABLE);
			result.put(REPORT, MANAGE_DOCUMENTS_REPORT_ON_COPPER_CABLE);
			result.put(DOWNLOAD, DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_CABLE);
			break;
		default:
			break;
		}
		return result;
	}

	// trlink tab
	public static Map<String, String> getConnectionsPermissions(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case Site:
			result.put(EXPORT, EXPORT_SITE_CONNECTED_TRANSMISSION_LINK);
			result.put(REPORT, SITE_CONNECTED_TRANSMISSION_LINK_REPORT);
			break;
		case BTS:
			result.put(EXPORT, EXPORT_CONNECTION_ON_BTS);
			result.put(REPORT, CONNECTION_ON_BTS_REPORT);
			break;
		case NodeB:
			result.put(EXPORT, EXPORT_CONNECTION_ON_NODE_B);
			result.put(REPORT, CONNECTION_ON_NODE_B_REPORT);
			break;
		case eNodeB:
			result.put(EXPORT, EXPORT_CONNECTION_ON_ENODE_B);
			result.put(REPORT, CONNECTION_ON_ENODE_B_REPORT);
			break;
		case BSC:
			result.put(EXPORT, EXPORT_CONNECTION_ON_BSC);
			result.put(REPORT, CONNECTION_ON_BSC_REPORT);
			break;
		case RanBs:
			result.put(EXPORT, EXPORT_CONNECTION_ON_RAN_BS);
			result.put(REPORT, CONNECTION_ON_RAN_BS_REPORT);
			break;
		case RNC:
			result.put(EXPORT, EXPORT_CONNECTION_ON_RNC);
			result.put(REPORT, CONNECTION_ON_RNC_REPORT);
			break;
		case SRanController:
			result.put(EXPORT, EXPORT_CONNECTION_ON_SRAN_CONTROLLER);
			result.put(REPORT, CONNECTION_ON_SRAN_CONTROLLER_REPORT);
			break;
		case gNodeB:
			result.put(EXPORT, EXPORT_CONNECTION_ON_GNODE_B);
			result.put(REPORT, CONNECTION_ON_GNODE_B_REPORT);
			break;
		case IDU:
			result.put(EXPORT, EXPORT_CONNECTION_ON_IDU);
			result.put(REPORT, CONNECTION_ON_IDU_REPORT);
			break;
		case ADM:
			result.put(EXPORT, EXPORT_CONNECTION_ON_ADM);
			result.put(REPORT, CONNECTION_ON_ADM_REPORT);
		case Router:
			result.put(EXPORT, EXPORT_CONNECTION_ON_ROUTER);
			result.put(REPORT, CONNECTION_ON_ROUTER_REPORT);
			break;
		case EthernetSwitch:
			result.put(EXPORT, EXPORT_CONNECTION_ON_ETHERNET_SWITCH);
			result.put(REPORT, CONNECTION_ON_ETHERNET_SWITCH_REPORT);
			break;
		case COREELEMENT:
			result.put(EXPORT, EXPORT_CONNECTION_ON_CORE_ELEMENT);
			result.put(REPORT, CONNECTION_ON_CORE_ELEMENT_REPORT);
			break;
		case SGSN:
			result.put(EXPORT, EXPORT_CONNECTION_ON_SGSN);
			result.put(REPORT, CONNECTION_ON_SGSN_REPORT);
			break;
		case MSS:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MSS);
			result.put(REPORT, CONNECTION_ON_MSS_REPORT);
			break;
		case GGSN:
			result.put(EXPORT, EXPORT_CONNECTION_ON_GGSN);
			result.put(REPORT, CONNECTION_ON_GGSN_REPORT);
			break;
		case SGW:
			result.put(EXPORT, EXPORT_CONNECTION_ON_SGW);
			result.put(REPORT, CONNECTION_ON_SGW_REPORT);
			break;
		case HSS:
			result.put(EXPORT, EXPORT_CONNECTION_ON_HSS);
			result.put(REPORT, CONNECTION_ON_HSS_REPORT);
			break;
		case HLR:
			result.put(EXPORT, EXPORT_CONNECTION_ON_HLR);
			result.put(REPORT, CONNECTION_ON_HLR_REPORT);
			break;
		case PGW:
			result.put(EXPORT, EXPORT_CONNECTION_ON_PGW);
			result.put(REPORT, CONNECTION_ON_PGW_REPORT);
			break;
		case MSC:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MSC);
			result.put(REPORT, CONNECTION_ON_MSC_REPORT);
			break;
		case MGW:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MGW);
			result.put(REPORT, CONNECTION_ON_MGW_REPORT);
			break;
		case MME:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MME);
			result.put(REPORT, CONNECTION_ON_MME_REPORT);
			break;
		case MFS:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MFS);
			result.put(REPORT, CONNECTION_ON_MFS_REPORT);
			break;
		case TRAU:
			result.put(EXPORT, EXPORT_CONNECTION_ON_TRAU);
			result.put(REPORT, CONNECTION_ON_TRAU_REPORT);
			break;
		case Trau_Board:
			result.put(EXPORT, EXPORT_TRAU_BOARD_CONNECTION);
			result.put(REPORT, TRAU_BOARD_CONNECTION_REPORT);
			break;
		case IPCLK:
			result.put(EXPORT, EXPORT_CONNECTION_ON_IPCLK);
			result.put(REPORT, CONNECTION_ON_IPCLK_REPORT);
			break;
		case MultiTechnologyAccess:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MTA);
			result.put(REPORT, CONNECTION_ON_MTA_REPORT);
			break;
		case MDU:
			result.put(EXPORT, EXPORT_CONNECTION_ON_MDU);
			result.put(REPORT, CONNECTION_ON_MDU_REPORT);
			break;
		case WDM:
			result.put(EXPORT, EXPORT_CONNECTION_ON_WDM);
			result.put(REPORT, CONNECTION_ON_WDM_REPORT);
			break;
		case ONT:
			result.put(EXPORT, EXPORT_ONT_CONNECTION);
			result.put(REPORT, ONT_CONNECTION_REPORT);
			break;
		case Optical_Splitter:
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER_CONNECTION);
			result.put(REPORT, OPTICAL_SPLITTER_CONNECTION_REPORT);
			break;
		case XDSL_BOX:
			result.put(EXPORT, EXPORT_CONNECTION_ON_XDSL_BOX);
			result.put(REPORT, CONNECTION_ON_XDSL_BOX_REPORT);
			break;
		case XDSL_SPLITTER:
			result.put(EXPORT, EXPORT_CONNECTION_ON_XDSL_SPLITTER);
			result.put(REPORT, CONNECTION_ON_XDSL_SPLITTER_REPORT);
			break;
		case ATMSwitch:
			result.put(EXPORT, EXPORT_CONNECTION_ON_ATM_SWITCH);
			result.put(REPORT, CONNECTION_ON_ATM_SWITCH_REPORT);
			break;
		case SmartExtension:
			result.put(EXPORT, EXPORT_CONNECTION_ON_SMART_EXTENSION);
			result.put(REPORT, CONNECTION_ON_SMART_EXTENSION_REPORT);
			break;
		case DXX:
			result.put(EXPORT, EXPORT_CONNECTION_ON_DXX);
			result.put(REPORT, CONNECTION_ON_DXX_REPORT);
			break;
		case MiscTraffic:
			result.put(EXPORT, EXPORT_CONNECTION_ON_IP_MISC_TRAFFIC);
			result.put(REPORT, CONNECTION_ON_IP_MISC_TRAFFIC_REPORT);
			break;

		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getSiteComponentPermission() {
		Map<String, String> result = new HashMap<>();
		result.put(EXPORT, EXPORT_SITE_COMPONENT);
		result.put(REPORT, SITE_COMPONENT_REPORT);
		return result;
	}

	public static Map<String, String> getInventoryPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case Site:
			result.put(EXPORT, EXPORT_SITE_INVENTORY);
			result.put(REPORT, SITE_INVENTORY_REPORT);
			break;
		case BTS:
			result.put(EXPORT, EXPORT_INVENTORY_ON_BTS);
			result.put(REPORT, INVENTORY_ON_BTS_REPORT);
			break;
		case NodeB:
			result.put(EXPORT, EXPORT_INVENTORY_ON_NODE_B);
			result.put(REPORT, INVENTORY_ON_NODE_B_REPORT);
			break;
		case eNodeB:
			result.put(EXPORT, EXPORT_INVENTORY_ON_ENODE_B);
			result.put(REPORT, INVENTORY_ON_ENODE_B_REPORT);
			break;
		case BSC:
			result.put(EXPORT, EXPORT_INVENTORY_ON_BSC);
			result.put(REPORT, INVENTORY_ON_BSC_REPORT);
			break;
		case RanBs:
			result.put(EXPORT, EXPORT_INVENTORY_ON_RAN_BS);
			result.put(REPORT, INVENTORY_ON_RAN_BS_REPORT);
			break;
		case RNC:
			result.put(EXPORT, EXPORT_INVENTORY_ON_RNC);
			result.put(REPORT, INVENTORY_ON_RNC_REPORT);
			break;
		case SRanController:
			result.put(EXPORT, EXPORT_INVENTORY_ON_SRAN_CONTROLLER);
			result.put(REPORT, INVENTORY_ON_SRAN_CONTROLLER_REPORT);
			break;
		case gNodeB:
			result.put(EXPORT, EXPORT_INVENTORY_ON_GNODE_B);
			result.put(REPORT, INVENTORY_ON_GNODE_B_REPORT);
			break;
		case IDU:
			result.put(EXPORT, EXPORT_INVENTORY_ON_IDU);
			result.put(REPORT, INVENTORY_ON_IDU_REPORT);
			break;
		case ADM:
			result.put(EXPORT, EXPORT_INVENTORY_ON_ADM);
			result.put(REPORT, INVENTORY_ON_ADM_REPORT);
			break;
		case Router:
			result.put(EXPORT, EXPORT_INVENTORY_ON_ROUTER);
			result.put(REPORT, INVENTORY_ON_ROUTER_REPORT);
			break;
		case EthernetSwitch:
			result.put(EXPORT, EXPORT_INVENTORY_ON_ETHERNET_SWITCH);
			result.put(REPORT, INVENTORY_ON_ETHERNET_SWITCH_REPORT);
			break;
		case COREELEMENT:
			result.put(EXPORT, EXPORT_INVENTORY_ON_CORE_ELEMENT);
			result.put(REPORT, INVENTORY_ON_CORE_ELEMENT_REPORT);
			break;
		case SGSN:
			result.put(EXPORT, EXPORT_INVENTORY_ON_SGSN);
			result.put(REPORT, INVENTORY_ON_SGSN_REPORT);
			break;
		case MSS:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MSS);
			result.put(REPORT, INVENTORY_ON_MSS_REPORT);
			break;
		case GGSN:
			result.put(EXPORT, EXPORT_INVENTORY_ON_GGSN);
			result.put(REPORT, INVENTORY_ON_GGSN_REPORT);
			break;
		case SGW:
			result.put(EXPORT, EXPORT_INVENTORY_ON_SGW);
			result.put(REPORT, INVENTORY_ON_SGW_REPORT);
			break;
		case HSS:
			result.put(EXPORT, EXPORT_INVENTORY_ON_HSS);
			result.put(REPORT, INVENTORY_ON_HSS_REPORT);
			break;
		case HLR:
			result.put(EXPORT, EXPORT_INVENTORY_ON_HLR);
			result.put(REPORT, INVENTORY_ON_HLR_REPORT);
			break;
		case PGW:
			result.put(EXPORT, EXPORT_INVENTORY_ON_PGW);
			result.put(REPORT, INVENTORY_ON_PGW_REPORT);
			break;
		case MSC:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MSC);
			result.put(REPORT, INVENTORY_ON_MSC_REPORT);
			break;
		case MGW:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MGW);
			result.put(REPORT, INVENTORY_ON_MGW_REPORT);
			break;
		case MME:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MME);
			result.put(REPORT, INVENTORY_ON_MME_REPORT);
			break;
		case MFS:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MFS);
			result.put(REPORT, INVENTORY_ON_MFS_REPORT);
			break;
		case TRAU:
			result.put(EXPORT, EXPORT_INVENTORY_ON_TRAU);
			result.put(REPORT, INVENTORY_ON_TRAU_REPORT);
			break;
		case Trau_Board:
			result.put(EXPORT, EXPORT_TRAU_BOARD_INVENTORY);
			result.put(REPORT, TRAU_BOARD_INVENTORY_REPORT);
			break;
		case IPCLK:
			result.put(EXPORT, EXPORT_INVENTORY_ON_IPCLK);
			result.put(REPORT, INVENTORY_ON_IPCLK_REPORT);
			break;
		case MultiTechnologyAccess:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MTA);
			result.put(REPORT, INVENTORY_ON_MTA_REPORT);
			break;
		case MDU:
			result.put(EXPORT, EXPORT_INVENTORY_ON_MDU);
			result.put(REPORT, INVENTORY_ON_MDU_REPORT);
			break;
		case WDM:
			result.put(EXPORT, EXPORT_INVENTORY_ON_WDM);
			result.put(REPORT, INVENTORY_ON_WDM_REPORT);
			break;
		case ONT:
			result.put(EXPORT, EXPORT_ONT_CONNECTION);
			result.put(REPORT, ONT_CONNECTION_REPORT);
			break;
		case Optical_Splitter:
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER_CONNECTION);
			result.put(REPORT, OPTICAL_SPLITTER_CONNECTION_REPORT);
			break;
		case XDSL_BOX:
			result.put(EXPORT, EXPORT_INVENTORY_ON_XDSL_BOX);
			result.put(REPORT, INVENTORY_ON_XDSL_BOX_REPORT);
			break;
		case XDSL_SPLITTER:
			result.put(EXPORT, EXPORT_INVENTORY_ON_XDSL_SPLITTER);
			result.put(REPORT, INVENTORY_ON_XDSL_SPLITTER_REPORT);
			break;
		case ATMSwitch:
			result.put(EXPORT, EXPORT_INVENTORY_ON_ATM_SWITCH);
			result.put(REPORT, INVENTORY_ON_ATM_SWITCH_REPORT);
			break;
		case SmartExtension:
			result.put(EXPORT, EXPORT_INVENTORY_ON_SMART_EXTENSION);
			result.put(REPORT, INVENTORY_ON_SMART_EXTENSION_REPORT);
			break;
		case DXX:
			result.put(EXPORT, EXPORT_INVENTORY_ON_DXX);
			result.put(REPORT, INVENTORY_ON_DXX_REPORT);
			break;
		case MiscTraffic:
			result.put(EXPORT, EXPORT_INVENTORY_ON_IP_MISC_TRAFFIC);
			result.put(REPORT, INVENTORY_ON_IP_MISC_TRAFFIC_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getVLANPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case NodeB:
			result.put(EXPORT, EXPORT_VLAN_ON_NODE_B);
			result.put(REPORT, VLAN_ON_NODE_B_REPORT);
			break;
		case eNodeB:
			result.put(EXPORT, EXPORT_VLAN_ON_ENODE_B);
			result.put(REPORT, VLAN_ON_ENODE_B_REPORT);
			break;
		case BSC:
			result.put(EXPORT, EXPORT_VLAN_ON_BSC);
			result.put(REPORT, VLAN_ON_BSC_REPORT);
			break;
		case RanBs:
			result.put(EXPORT, EXPORT_VLAN_ON_RAN_BS);
			result.put(REPORT, VLAN_ON_RAN_BS_REPORT);
			break;
		case BTS:
			result.put(EXPORT, EXPORT_VLAN_ON_BTS);
			result.put(REPORT, VLAN_ON_BTS_REPORT);
			break;
		case RNC:
			result.put(EXPORT, EXPORT_VLAN_ON_RNC);
			result.put(REPORT, VLAN_ON_RNC_REPORT);
			break;
		case SRanController:
			result.put(EXPORT, EXPORT_VLAN_ON_SRAN_CONTROLLER);
			result.put(REPORT, VLAN_ON_SRAN_CONTROLLER_REPORT);
			break;
		case gNodeB:
			result.put(EXPORT, EXPORT_VLAN_ON_GNODE_B);
			result.put(REPORT, VLAN_ON_GNODE_B_REPORT);
			break;
		case SGSN:
			result.put(EXPORT, EXPORT_VLAN_ON_SGSN);
			result.put(REPORT, VLAN_ON_SGSN_REPORT);
			break;
		case MSS:
			result.put(EXPORT, EXPORT_VLAN_ON_MSS);
			result.put(REPORT, VLAN_ON_MSS_REPORT);
			break;
		case GGSN:
			result.put(EXPORT, EXPORT_VLAN_ON_GGSN);
			result.put(REPORT, VLAN_ON_GGSN_REPORT);
			break;
		case SGW:
			result.put(EXPORT, EXPORT_VLAN_ON_SGW);
			result.put(REPORT, VLAN_ON_SGW_REPORT);
			break;
		case HSS:
			result.put(EXPORT, EXPORT_VLAN_ON_HSS);
			result.put(REPORT, VLAN_ON_HSS_REPORT);
			break;
		case HLR:
			result.put(EXPORT, EXPORT_VLAN_ON_HLR);
			result.put(REPORT, VLAN_ON_HLR_REPORT);
			break;
		case IDU:
			result.put(EXPORT, EXPORT_VLAN_ON_IDU);
			result.put(REPORT, VLAN_ON_IDU_REPORT);
			break;
		case ADM:
			result.put(EXPORT, EXPORT_VLAN_ON_ADM);
			result.put(REPORT, VLAN_ON_ADM_REPORT);
			break;
		case EthernetSwitch:
			result.put(EXPORT, EXPORT_VLAN_ON_ETHERNET_SWITCH);
			result.put(REPORT, VLAN_ON_ETHERNET_SWITCH_REPORT);
			break;
		case COREELEMENT:
			result.put(EXPORT, EXPORT_VLAN_ON_CORE_ELEMENT);
			result.put(REPORT, VLAN_ON_CORE_ELEMENT_REPORT);
			break;
		case MME:
			result.put(EXPORT, EXPORT_VLAN_ON_MME);
			result.put(REPORT, VLAN_ON_MME_REPORT);
			break;
		case MFS:
			result.put(EXPORT, EXPORT_VLAN_ON_MFS);
			result.put(REPORT, VLAN_ON_MFS_REPORT);
			break;
		case TRAU:
			result.put(EXPORT, EXPORT_VLAN_ON_TRAU);
			result.put(REPORT, VLAN_ON_TRAU_REPORT);
			break;
		case IPCLK:
			result.put(EXPORT, EXPORT_VLAN_ON_IPCLK);
			result.put(REPORT, VLAN_ON_IPCLK_REPORT);
			break;
		case MultiTechnologyAccess:
			result.put(EXPORT, EXPORT_VLAN_ON_MTA);
			result.put(REPORT, VLAN_ON_MTA_REPORT);
			break;
		case MDU:
			result.put(EXPORT, EXPORT_VLAN_ON_MDU);
			result.put(REPORT, VLAN_ON_MDU_REPORT);
			break;
		case PGW:
			result.put(EXPORT, EXPORT_VLAN_ON_PGW);
			result.put(REPORT, VLAN_ON_PGW_REPORT);
			break;
		case MSC:
			result.put(EXPORT, EXPORT_VLAN_ON_MSC);
			result.put(REPORT, VLAN_ON_MSC_REPORT);
			break;
		case MGW:
			result.put(EXPORT, EXPORT_VLAN_ON_MGW);
			result.put(REPORT, VLAN_ON_MGW_REPORT);
			break;
		case ONT:
			result.put(EXPORT, EXPORT_ONT_VLAN);
			result.put(REPORT, ONT_VLAN_REPORT);
			break;
		case Optical_Splitter:
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER_VLAN);
			result.put(REPORT, OPTICAL_SPLITTER_VLAN_REPORT);
			break;
		case XDSL_BOX:
			result.put(EXPORT, EXPORT_VLAN_ON_XDSL_BOX);
			result.put(REPORT, VLAN_ON_XDSL_BOX_REPORT);
			break;
		case XDSL_SPLITTER:
			result.put(EXPORT, EXPORT_VLAN_ON_XDSL_SPLITTER);
			result.put(REPORT, VLAN_ON_XDSL_SPLITTER_REPORT);
			break;
		case ATMSwitch:
			result.put(EXPORT, EXPORT_VLAN_ON_ATM_SWITCH);
			result.put(REPORT, VLAN_ON_ATM_SWITCH_REPORT);
			break;
		case SmartExtension:
			result.put(EXPORT, EXPORT_VLAN_ON_SMART_EXTENSION);
			result.put(REPORT, VLAN_ON_SMART_EXTENSION_REPORT);
			break;
		case DXX:
			result.put(EXPORT, EXPORT_VLAN_ON_DXX);
			result.put(REPORT, VLAN_ON_DXX_REPORT);
			break;
		case MiscTraffic:
			result.put(EXPORT, EXPORT_VLAN_ON_IP_MISC_TRAFFIC);
			result.put(REPORT, VLAN_ON_IP_MISC_TRAFFIC_REPORT);
			break;
		case WDM:
			result.put(EXPORT, EXPORT_VLAN_ON_WDM);
			result.put(REPORT, VLAN_ON_WDM_REPORT);
			break;
		case Router:
			result.put(EXPORT, EXPORT_VLAN_ON_ROUTER);
			result.put(REPORT, VLAN_ON_ROUTER_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getInterfacesPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case BTS:
			result.put(DELETE, DELETE_BTS_INTERFACES);
			result.put(CREATE, CREATE_BTS_INTERFACES);
			result.put(UPDATE, EDIT_BTS_INTERFACES);
			result.put(EXPORT, EXPORT_BTS_INTERFACES);
			result.put(REPORT, BTS_INTERFACES_REPORT);
			break;
		case NodeB:
			result.put(DELETE, DELETE_NODE_B_INTERFACES);
			result.put(CREATE, CREATE_NODE_B_INTERFACES);
			result.put(UPDATE, EDIT_NODE_B_INTERFACES);
			result.put(EXPORT, EXPORT_NODE_B_INTERFACES);
			result.put(REPORT, NODE_B_INTERFACES_REPORT);
			break;
		case eNodeB:
			result.put(DELETE, DELETE_ENODE_B_INTERFACES);
			result.put(CREATE, CREATE_ENODE_B_INTERFACES);
			result.put(UPDATE, EDIT_ENODE_B_INTERFACES);
			result.put(EXPORT, EXPORT_ENODE_B_INTERFACES);
			result.put(REPORT, ENODE_B_INTERFACES_REPORT);
			break;
		case BSC:
			result.put(DELETE, DELETE_BSC_INTERFACES);
			result.put(CREATE, CREATE_BSC_INTERFACES);
			result.put(UPDATE, EDIT_BSC_INTERFACES);
			result.put(EXPORT, EXPORT_BSC_INTERFACES);
			result.put(REPORT, BSC_INTERFACES_REPORT);
			break;
		case RanBs:
			result.put(DELETE, DELETE_RAN_BS_INTERFACES);
			result.put(CREATE, CREATE_RAN_BS_INTERFACES);
			result.put(UPDATE, EDIT_RAN_BS_INTERFACES);
			result.put(EXPORT, EXPORT_RAN_BS_INTERFACES);
			result.put(REPORT, RAN_BS_INTERFACES_REPORT);
			break;
		case RNC:
			result.put(DELETE, DELETE_RNC_INTERFACES);
			result.put(CREATE, CREATE_RNC_INTERFACES);
			result.put(UPDATE, EDIT_RNC_INTERFACES);
			result.put(EXPORT, EXPORT_RNC_INTERFACES);
			result.put(REPORT, RNC_INTERFACES_REPORT);
			break;
		case SRanController:
			result.put(DELETE, DELETE_SRAN_CONTROLLER_INTERFACES);
			result.put(CREATE, CREATE_SRAN_CONTROLLER_INTERFACES);
			result.put(UPDATE, EDIT_SRAN_CONTROLLER_INTERFACES);
			result.put(EXPORT, EXPORT_SRAN_CONTROLLER_INTERFACES);
			result.put(REPORT, SRAN_CONTROLLER_INTERFACES_REPORT);
			break;
		case gNodeB:
			result.put(DELETE, DELETE_GNODE_B_INTERFACES);
			result.put(CREATE, CREATE_GNODE_B_INTERFACES);
			result.put(UPDATE, EDIT_GNODE_B_INTERFACES);
			result.put(EXPORT, EXPORT_GNODE_B_INTERFACES);
			result.put(REPORT, GNODE_B_INTERFACES_REPORT);
			break;
		case ADM:
			result.put(DELETE, DELETE_ADM_INTERFACES);
			result.put(CREATE, CREATE_ADM_INTERFACES);
			result.put(UPDATE, EDIT_ADM_INTERFACES);
			result.put(EXPORT, EXPORT_ADM_INTERFACES);
			result.put(REPORT, ADM_INTERFACES_REPORT);
			break;
		case COREELEMENT:
			result.put(DELETE, DELETE_CORE_ELEMENT_INTERFACES);
			result.put(CREATE, CREATE_CORE_ELEMENT_INTERFACES);
			result.put(UPDATE, EDIT_CORE_ELEMENT_INTERFACES);
			result.put(EXPORT, EXPORT_CORE_ELEMENT_INTERFACES);
			result.put(REPORT, CORE_ELEMENT_INTERFACES_REPORT);
			break;
		case SGSN:
			result.put(DELETE, DELETE_SGSN_INTERFACES);
			result.put(CREATE, CREATE_SGSN_INTERFACES);
			result.put(UPDATE, EDIT_SGSN_INTERFACES);
			result.put(EXPORT, EXPORT_SGSN_INTERFACES);
			result.put(REPORT, SGSN_INTERFACES_REPORT);
			break;
		case MSS:
			result.put(DELETE, DELETE_MSS_INTERFACES);
			result.put(CREATE, CREATE_MSS_INTERFACES);
			result.put(UPDATE, EDIT_MSS_INTERFACES);
			result.put(EXPORT, EXPORT_MSS_INTERFACES);
			result.put(REPORT, MSS_INTERFACES_REPORT);
			break;
		case GGSN:
			result.put(DELETE, DELETE_GGSN_INTERFACES);
			result.put(CREATE, CREATE_GGSN_INTERFACES);
			result.put(UPDATE, EDIT_GGSN_INTERFACES);
			result.put(EXPORT, EXPORT_GGSN_INTERFACES);
			result.put(REPORT, GGSN_INTERFACES_REPORT);
			break;
		case SGW:
			result.put(DELETE, DELETE_SGW_INTERFACES);
			result.put(CREATE, CREATE_SGW_INTERFACES);
			result.put(UPDATE, EDIT_SGW_INTERFACES);
			result.put(EXPORT, EXPORT_SGW_INTERFACES);
			result.put(REPORT, SGW_INTERFACES_REPORT);
			break;
		case HLR:
			result.put(DELETE, DELETE_HLR_INTERFACES);
			result.put(CREATE, CREATE_HLR_INTERFACES);
			result.put(UPDATE, EDIT_HLR_INTERFACES);
			result.put(EXPORT, EXPORT_HLR_INTERFACES);
			result.put(REPORT, HLR_INTERFACES_REPORT);
			break;
		case PGW:
			result.put(DELETE, DELETE_PGW_INTERFACES);
			result.put(CREATE, CREATE_PGW_INTERFACES);
			result.put(UPDATE, EDIT_PGW_INTERFACES);
			result.put(EXPORT, EXPORT_PGW_INTERFACES);
			result.put(REPORT, PGW_INTERFACES_REPORT);
			break;
		case MSC:
			result.put(DELETE, DELETE_MSC_INTERFACES);
			result.put(CREATE, CREATE_MSC_INTERFACES);
			result.put(UPDATE, EDIT_MSC_INTERFACES);
			result.put(EXPORT, EXPORT_MSC_INTERFACES);
			result.put(REPORT, MSC_INTERFACES_REPORT);
			break;
		case MGW:
			result.put(DELETE, DELETE_MGW_INTERFACES);
			result.put(CREATE, CREATE_MGW_INTERFACES);
			result.put(UPDATE, EDIT_MGW_INTERFACES);
			result.put(EXPORT, EXPORT_MGW_INTERFACES);
			result.put(REPORT, MGW_INTERFACES_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getItemPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case Site:
			result.put(DELETE, DELETE_SITE);
			result.put(CREATE, CREATE_SITE);
			result.put(UPDATE, EDIT_SITE);
			result.put(EXPORT, EXPORT_SITE);
			result.put(REPORT, SITE_SHOW_REPORT);
			result.put(IMPORT, IMPORT_SITE);
			break;
		case Zone:
			result.put(DELETE, DELETE_ZONE);
			result.put(CREATE, CREATE_ZONE);
			result.put(UPDATE, EDIT_ZONE);
			result.put(EXPORT, EXPORT_ZONE);
			result.put(REPORT, ZONE_SHOW_REPORT);
			result.put(IMPORT, IMPORT_ZONE);
			break;
		case BTS:
			result.put(DELETE, DELETE_BTS);
			result.put(CREATE, CREATE_BTS);
			result.put(UPDATE, EDIT_BTS);
			result.put(EXPORT, EXPORT_BTS);
			result.put(REPORT, BTS_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_BTS);
			result.put(IMPORT, IMPORT_BTS);
			break;
		case NodeB:
			result.put(DELETE, DELETE_NODEB);
			result.put(CREATE, CREATE_NODEB);
			result.put(UPDATE, EDIT_NODEB);
			result.put(EXPORT, EXPORT_NODEB);
			result.put(REPORT, NODEB_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_NODEB);
			result.put(IMPORT, IMPORT_NODEB);
			break;
		case eNodeB:
			result.put(DELETE, DELETE_ENODEB);
			result.put(CREATE, CREATE_ENODEB);
			result.put(UPDATE, EDIT_ENODEB);
			result.put(EXPORT, EXPORT_ENODEB);
			result.put(REPORT, ENODEB_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_ENODEB);
			result.put(IMPORT, IMPORT_ENODEB);
			break;
		case BSC:
			result.put(DELETE, DELETE_BSC);
			result.put(CREATE, CREATE_BSC);
			result.put(UPDATE, EDIT_BSC);
			result.put(EXPORT, EXPORT_BSC);
			result.put(REPORT, BSC_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_BSC);
			result.put(IMPORT, IMPORT_BSC);
			break;
		case RanBs:
			result.put(DELETE, DELETE_RAN_BS);
			result.put(CREATE, CREATE_RAN_BS);
			result.put(UPDATE, EDIT_RAN_BS);
			result.put(EXPORT, EXPORT_RAN_BS);
			result.put(REPORT, RAN_BS_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_RAN_BS);
			result.put(IMPORT, IMPORT_RAN_BS);
			break;
		case RNC:
			result.put(DELETE, DELETE_RNC);
			result.put(CREATE, CREATE_RNC);
			result.put(UPDATE, EDIT_RNC);
			result.put(EXPORT, EXPORT_RNC);
			result.put(REPORT, RNC_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_RNC);
			result.put(IMPORT, IMPORT_RNC);
			break;
		case SRanController:
			result.put(DELETE, DELETE_RAN_CONTROLLER);
			result.put(CREATE, CREATE_RAN_CONTROLLER);
			result.put(UPDATE, EDIT_RAN_CONTROLLER);
			result.put(EXPORT, EXPORT_RAN_CONTROLLER);
			result.put(REPORT, RAN_CONTROLLER_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_RAN_CONTROLLER);
			result.put(IMPORT, IMPORT_RAN_CONTROLLER);
			break;
		case gNodeB:
			result.put(DELETE, DELETE_GNODEB);
			result.put(CREATE, CREATE_GNODEB);
			result.put(UPDATE, EDIT_GNODEB);
			result.put(EXPORT, EXPORT_GNODEB);
			result.put(REPORT, GNODEB_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_GNODEB);
			result.put(IMPORT, IMPORT_GNODEB);
			break;
		case GSM_LAC:
			result.put(DELETE, DELETE_TWOG_LAC);
			result.put(CREATE, CREATE_TWOG_LAC);
			result.put(UPDATE, EDIT_TWOG_LAC);
			result.put(EXPORT, EXPORT_TWOG_LAC);
			result.put(REPORT, TWOG_LAC_SHOW_REPORT);
			break;
		case UMTS_LAC:
			result.put(DELETE, DELETE_THREEG_LAC);
			result.put(CREATE, CREATE_THREEG_LAC);
			result.put(UPDATE, EDIT_THREEG_LAC);
			result.put(EXPORT, EXPORT_THREEG_LAC);
			result.put(REPORT, THREEG_LAC_SHOW_REPORT);
			break;
		case GSM_RAC:
			result.put(DELETE, DELETE_TWOG_RAC);
			result.put(CREATE, CREATE_TWOG_RAC);
			result.put(UPDATE, EDIT_TWOG_RAC);
			result.put(EXPORT, EXPORT_TWOG_RAC);
			result.put(REPORT, TWOG_RAC_SHOW_REPORT);
			break;
		case UMTS_RAC:
			result.put(DELETE, DELETE_THREEG_RAC);
			result.put(CREATE, CREATE_THREEG_RAC);
			result.put(UPDATE, EDIT_THREEG_RAC);
			result.put(EXPORT, EXPORT_THREEG_RAC);
			result.put(REPORT, THREEG_RAC_SHOW_REPORT);
			break;
		case TAC:
			result.put(DELETE, DELETE_TRACKING_AREA);
			result.put(CREATE, CREATE_TRACKING_AREA);
			result.put(UPDATE, EDIT_TRACKING_AREA);
			result.put(EXPORT, EXPORT_TRACKING_AREA);
			result.put(REPORT, TRACKING_AREA_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_TRACKING_AREA);
			break;
		case IDU:
			result.put(DELETE, DELETE_IDU);
			result.put(CREATE, CREATE_IDU);
			result.put(UPDATE, EDIT_IDU);
			result.put(EXPORT, EXPORT_IDU);
			result.put(REPORT, IDU_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_IDU);
			result.put(IMPORT, IMPORT_IDU);
			break;
		case ADM:
			result.put(DELETE, DELETE_ADM);
			result.put(CREATE, CREATE_ADM);
			result.put(UPDATE, EDIT_ADM);
			result.put(EXPORT, EXPORT_ADM);
			result.put(REPORT, ADM_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_ADM);
			result.put(IMPORT, IMPORT_ADM);
			break;
		case Router:
			result.put(DELETE, DELETE_ROUTER);
			result.put(CREATE, CREATE_ROUTER);
			result.put(UPDATE, EDIT_ROUTER);
			result.put(EXPORT, EXPORT_ROUTER);
			result.put(REPORT, ROUTER_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_ROUTER);
			result.put(IMPORT, IMPORT_ROUTER);
			break;
		case EthernetSwitch:
			result.put(DELETE, DELETE_ETHERNET_SWITCH);
			result.put(CREATE, CREATE_ETHERNET_SWITCH);
			result.put(UPDATE, EDIT_ETHERNET_SWITCH);
			result.put(EXPORT, EXPORT_ETHERNET_SWITCH);
			result.put(REPORT, ETHERNET_SWITCH_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_ETHERNET_SWITCH);
			result.put(IMPORT, IMPORT_ETHERNET_SWITCH);
			break;
		case VPN:
			result.put(DELETE, DELETE_VPN);
			result.put(CREATE, CREATE_VPN);
			result.put(UPDATE, EDIT_VPN);
			result.put(EXPORT, EXPORT_VPN);
			result.put(REPORT, VPN_SHOW_REPORT);
			break;
		case COREELEMENT:
			result.put(DELETE, DELETE_CORE_ELEMENT);
			result.put(CREATE, CREATE_CORE_ELEMENT);
			result.put(UPDATE, EDIT_CORE_ELEMENT);
			result.put(EXPORT, EXPORT_CORE_ELEMENT);
			result.put(REPORT, CORE_ELEMENT_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_CORE_ELEMENT);
			result.put(IMPORT, IMPORT_CORE_ELEMENT);
			break;
		case SGSN:
			result.put(DELETE, DELETE_SGSN);
			result.put(CREATE, CREATE_SGSN);
			result.put(UPDATE, EDIT_SGSN);
			result.put(EXPORT, EXPORT_SGSN);
			result.put(REPORT, SGSN_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_SGSN);
			result.put(IMPORT, IMPORT_SGSN);
			break;
		case MSS:
			result.put(DELETE, DELETE_MSS);
			result.put(CREATE, CREATE_MSS);
			result.put(UPDATE, EDIT_MSS);
			result.put(EXPORT, EXPORT_MSS);
			result.put(REPORT, MSS_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MSS);
			result.put(IMPORT, IMPORT_MSS);
			break;
		case GGSN:
			result.put(DELETE, DELETE_GGSN);
			result.put(CREATE, CREATE_GGSN);
			result.put(UPDATE, EDIT_GGSN);
			result.put(EXPORT, EXPORT_GGSN);
			result.put(REPORT, GGSN_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_GGSN);
			result.put(IMPORT, IMPORT_GGSN);
			break;
		case SGW:
			result.put(DELETE, DELETE_SGW);
			result.put(CREATE, CREATE_SGW);
			result.put(UPDATE, EDIT_SGW);
			result.put(EXPORT, EXPORT_SGW);
			result.put(REPORT, SGW_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_SGW);
			result.put(IMPORT, IMPORT_SGW);
			break;
		case HSS:
			result.put(DELETE, DELETE_HSS);
			result.put(CREATE, CREATE_HSS);
			result.put(UPDATE, EDIT_HSS);
			result.put(EXPORT, EXPORT_HSS);
			result.put(REPORT, HSS_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_HSS);
			result.put(IMPORT, IMPORT_HSS);
			break;
		case HLR:
			result.put(DELETE, DELETE_HLR);
			result.put(CREATE, CREATE_HLR);
			result.put(UPDATE, EDIT_HLR);
			result.put(EXPORT, EXPORT_HLR);
			result.put(REPORT, HLR_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_HLR);
			result.put(IMPORT, IMPORT_HLR);
			break;
		case PGW:
			result.put(DELETE, DELETE_PGW);
			result.put(CREATE, CREATE_PGW);
			result.put(UPDATE, EDIT_PGW);
			result.put(EXPORT, EXPORT_PGW);
			result.put(REPORT, PGW_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_PGW);
			result.put(IMPORT, IMPORT_PGW);
			break;
		case MSC:
			result.put(DELETE, DELETE_MSC);
			result.put(CREATE, CREATE_MSC);
			result.put(UPDATE, EDIT_MSC);
			result.put(EXPORT, EXPORT_MSC);
			result.put(REPORT, MSC_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MSC);
			result.put(IMPORT, IMPORT_MSC);
			break;
		case MGW:
			result.put(DELETE, DELETE_MGW);
			result.put(CREATE, CREATE_MGW);
			result.put(UPDATE, EDIT_MGW);
			result.put(EXPORT, EXPORT_MGW);
			result.put(REPORT, MGW_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MGW);
			result.put(IMPORT, IMPORT_MGW);
			break;
		case MME:
			result.put(DELETE, DELETE_MME);
			result.put(CREATE, CREATE_MME);
			result.put(UPDATE, EDIT_MME);
			result.put(EXPORT, EXPORT_MME);
			result.put(REPORT, MME_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MME);
			result.put(IMPORT, IMPORT_MME);
			break;
		case MFS:
			result.put(DELETE, DELETE_MFS);
			result.put(CREATE, CREATE_MFS);
			result.put(UPDATE, EDIT_MFS);
			result.put(EXPORT, EXPORT_MFS);
			result.put(REPORT, MFS_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MFS);
			result.put(IMPORT, IMPORT_MFS);
			break;
		case TRAU:
			result.put(DELETE, DELETE_TRAU);
			result.put(CREATE, CREATE_TRAU);
			result.put(UPDATE, EDIT_TRAU);
			result.put(EXPORT, EXPORT_TRAU);
			result.put(REPORT, TRAU_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_TRAU);
			result.put(IMPORT, IMPORT_TRAU);
			break;
		case Trau_Board:
			result.put(DELETE, DELETE_TRAU_BOARD);
			result.put(CREATE, CREATE_TRAU_BOARD);
			result.put(UPDATE, EDIT_TRAU_BOARD);
			result.put(EXPORT, EXPORT_TRAU_BOARD);
			result.put(REPORT, TRAU_BOARD_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_TRAU);
			result.put(IMPORT, IMPORT_TRAU_BOARD);
			break;
		case IPCLK:
			result.put(DELETE, DELETE_IPCLK);
			result.put(CREATE, CREATE_IPCLK);
			result.put(UPDATE, EDIT_IPCLK);
			result.put(EXPORT, EXPORT_IPCLK);
			result.put(REPORT, IPCLK_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_IPCLK);
			result.put(IMPORT, IMPORT_IPCLK);
			break;
		case MultiTechnologyAccess:
			result.put(DELETE, DELETE_MTA);
			result.put(CREATE, CREATE_MTA);
			result.put(UPDATE, EDIT_MTA);
			result.put(EXPORT, EXPORT_MTA);
			result.put(REPORT, MTA_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MTA);
			result.put(IMPORT, IMPORT_MTA);
			break;
		case MDU:
			result.put(DELETE, DELETE_MDU);
			result.put(CREATE, CREATE_MDU);
			result.put(UPDATE, EDIT_MDU);
			result.put(EXPORT, EXPORT_MDU);
			result.put(REPORT, MDU_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MDU);
			result.put(IMPORT, IMPORT_MDU);
			break;
		case WDM:
			result.put(DELETE, DELETE_WDM);
			result.put(CREATE, CREATE_WDM);
			result.put(UPDATE, EDIT_WDM);
			result.put(EXPORT, EXPORT_WDM);
			result.put(REPORT, WDM_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_WDM);
			result.put(IMPORT, IMPORT_WDM);
			break;
		case PASSIVENODE:
			result.put(DELETE, DELETE_PASSIVE_NODE);
			result.put(CREATE, CREATE_PASSIVE_NODE);
			result.put(UPDATE, EDIT_PASSIVE_NODE);
			result.put(EXPORT, EXPORT_PASSIVE_NODE);
			result.put(REPORT, PASSIVE_NODE_SHOW_REPORT);
			break;
		case PassiveCatalog:
			result.put(DELETE, DELETE_PASSIVE_CATALOG);
			result.put(CREATE, CREATE_PASSIVE_CATALOG);
			result.put(UPDATE, EDIT_PASSIVE_CATALOG);
			result.put(EXPORT, EXPORT_PASSIVE_CATALOG);
			result.put(REPORT, PASSIVE_CATALOG_SHOW_REPORT);
			break;
		case ONT:
			result.put(DELETE, DELETE_ONT);
			result.put(CREATE, CREATE_ONT);
			result.put(UPDATE, EDIT_ONT);
			result.put(EXPORT, EXPORT_ONT);
			result.put(REPORT, ONT_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_ONT);
			result.put(IMPORT, IMPORT_ONT);
			break;
		case Optical_Splitter:
			result.put(DELETE, DELETE_OPTICAL_SPLITTER);
			result.put(CREATE, CREATE_OPTICAL_SPLITTER);
			result.put(UPDATE, EDIT_OPTICAL_SPLITTER);
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER);
			result.put(REPORT, OPTICAL_SPLITTER_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_OPTICAL_SPLITTER);
			result.put(IMPORT, IMPORT_OPTICAL_SPLITTER);
			break;
		case COPPER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_COPPER_DISTRIBUTION_FRAME);
			result.put(CREATE, CREATE_COPPER_DISTRIBUTION_FRAME);
			result.put(UPDATE, EDIT_COPPER_DISTRIBUTION_FRAME);
			result.put(EXPORT, EXPORT_COPPER_DISTRIBUTION_FRAME);
			result.put(REPORT, COPPER_DISTRIBUTION_FRAME_SHOW_REPORT);
			result.put(IMPORT, IMPORT_COPPER_DISTRIBUTION_FRAME);
			break;
		case FIBER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_FIBER_DISTRIBUTION_FRAME);
			result.put(CREATE, CREATE_FIBER_DISTRIBUTION_FRAME);
			result.put(UPDATE, EDIT_FIBER_DISTRIBUTION_FRAME);
			result.put(EXPORT, EXPORT_FIBER_DISTRIBUTION_FRAME);
			result.put(REPORT, FIBER_DISTRIBUTION_FRAME_SHOW_REPORT);
			result.put(IMPORT, IMPORT_FIBER_DISTRIBUTION_FRAME);
			break;
		case XDSL_BOX:
			result.put(DELETE, DELETE_XDSL_BOX);
			result.put(CREATE, CREATE_XDSL_BOX);
			result.put(UPDATE, EDIT_XDSL_BOX);
			result.put(EXPORT, EXPORT_XDSL_BOX);
			result.put(REPORT, XDSL_BOX_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_XDSL_BOX);
			result.put(IMPORT, IMPORT_XDSL_BOX);
			break;
		case XDSL_SPLITTER:
			result.put(DELETE, DELETE_XDSL_SPLITTER);
			result.put(CREATE, CREATE_XDSL_SPLITTER);
			result.put(UPDATE, EDIT_XDSL_SPLITTER);
			result.put(EXPORT, EXPORT_XDSL_SPLITTER);
			result.put(REPORT, XDSL_SPLITTER_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_XDSL_SPLITTER);
			result.put(IMPORT, IMPORT_XDSL_SPLITTER);
			break;
		case ATMSwitch:
			result.put(DELETE, DELETE_ATM_SWITCH);
			result.put(CREATE, CREATE_ATM_SWITCH);
			result.put(UPDATE, EDIT_ATM_SWITCH);
			result.put(EXPORT, EXPORT_ATM_SWITCH);
			result.put(REPORT, ATM_SWITCH_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_ATM_SWITCH);
			result.put(IMPORT, IMPORT_ATM_SWITCH);
			break;
		case SmartExtension:
			result.put(DELETE, DELETE_SMART_EXTENSION);
			result.put(CREATE, CREATE_SMART_EXTENSION);
			result.put(UPDATE, EDIT_SMART_EXTENSION);
			result.put(EXPORT, EXPORT_SMART_EXTENSION);
			result.put(REPORT, SMART_EXTENSION_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_SMART_EXTENSION);
			result.put(IMPORT, IMPORT_SMART_EXTENSION);
			break;
		case DXX:
			result.put(DELETE, DELETE_DXX);
			result.put(CREATE, CREATE_DXX);
			result.put(UPDATE, EDIT_DXX);
			result.put(EXPORT, EXPORT_DXX);
			result.put(REPORT, DXX_SHOW_REPORT);
			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_DXX);
			result.put(IMPORT, IMPORT_DXX);
			break;
		case MiscTraffic:
			result.put(DELETE, DELETE_IT_MISC_TRAFFIC);
			result.put(CREATE, CREATE_IT_MISC_TRAFFIC);
			result.put(UPDATE, EDIT_IT_MISC_TRAFFIC);
			result.put(EXPORT, EXPORT_IT_MISC_TRAFFIC);
			result.put(REPORT, IT_MISC_TRAFFIC_SHOW_REPORT);
			result.put(IMPORT, IMPORT_IT_MISC_TRAFFIC);
			break;
		case Repeater:
			result.put(DELETE, DELETE_REPEATER);
			result.put(CREATE, CREATE_REPEATER);
			result.put(UPDATE, EDIT_REPEATER);
			result.put(EXPORT, EXPORT_REPEATER);
			result.put(REPORT, REPEATER_SHOW_REPORT);
			break;
		case internal_link:
			result.put(DELETE, DELETE_INTERNAL_LINK);
			result.put(CREATE, CREATE_INTERNAL_LINK);
			result.put(UPDATE, EDIT_INTERNAL_LINK);
			result.put(EXPORT, EXPORT_INTERNAL_LINK);
			result.put(REPORT, INTERNAL_LINK_SHOW_REPORT);
			break;
		case CircuitTraffic:
			result.put(DELETE, DELETE_CIRCUIT_TRAFFIC);
			result.put(CREATE, CREATE_CIRCUIT_TRAFFIC);
			result.put(UPDATE, EDIT_CIRCUIT_TRAFFIC);
			result.put(EXPORT, EXPORT_CIRCUIT_TRAFFIC);
			result.put(REPORT, CIRCUIT_TRAFFIC_SHOW_REPORT);
			break;
		case trlink:
			result.put(DELETE, DELETE_TRANSMISSION_LINK);
			result.put(CREATE, CREATE_TRANSMISSION_LINK);
			result.put(UPDATE, EDIT_TRANSMISSION_LINK);
			result.put(EXPORT, EXPORT_TRANSMISSION_LINK);
			result.put(REPORT, TRANSMISSION_LINK_SHOW_REPORT);
			break;
		case GSM_CELL:
			result.put(DELETE, DELETE_BTS_2G_CELL);
			result.put(CREATE, CREATE_BTS_2G_CELL);
			result.put(UPDATE, EDIT_BTS_2G_CELL);
			result.put(EXPORT, EXPORT_BTS_2G_CELL);
			result.put(REPORT, BTS_2G_CELL_REPORT);
			break;
		case ThreeGCell:
			result.put(DELETE, DELETE_NODE_B_3G_CELL);
			result.put(CREATE, CREATE_NODE_B_3G_CELL);
			result.put(UPDATE, EDIT_NODE_B_3G_CELL);
			result.put(EXPORT, EXPORT_NODE_B_3G_CELL);
			result.put(REPORT, NODE_B_3G_CELL_REPORT);
			break;
		case LTE_CELL:
			result.put(DELETE, DELETE_ENODE_B_4G_CELL);
			result.put(CREATE, CREATE_ENODE_B_4G_CELL);
			result.put(UPDATE, EDIT_ENODE_B_4G_CELL);
			result.put(EXPORT, EXPORT_ENODE_B_4G_CELL);
			result.put(REPORT, ENODE_B_4G_CELL_REPORT);
			break;
		case MASK:
			result.put(DELETE, DELETE_MASK);
			result.put(CREATE, CREATE_MASK);
			result.put(UPDATE, EDIT_MASK);
			result.put(EXPORT, EXPORT_MASK);
			result.put(REPORT, MASK_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MASK);
			break;
		case SpliceModule:
			result.put(DELETE, DELETE_SPLICE_MODULE);
			result.put(CREATE, CREATE_SPLICE_MODULE);
			result.put(UPDATE, EDIT_SPLICE_MODULE);
			result.put(EXPORT, EXPORT_SPLICE_MODULE);
			result.put(REPORT, SPLICE_MODULE_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_MASK);
			break;
		case OspPathway:
			result.put(DELETE, DELETE_OSP_PATHWAY);
			result.put(CREATE, CREATE_OSP_PATHWAY);
			result.put(UPDATE, EDIT_OSP_PATHWAY);
			result.put(EXPORT, EXPORT_OSP_PATHWAY);
			result.put(REPORT, OSP_PATHWAY_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_OSP_PATHWAY);
			result.put(IMPORT, IMPORT_OSP_PATHWAYS);
			break;
		case CopperCable:
			result.put(DELETE, DELETE_COPPER_CABLE);
			result.put(CREATE, CREATE_COPPER_CABLE);
			result.put(UPDATE, EDIT_COPPER_CABLE);
			result.put(EXPORT, EXPORT_COPPER_CABLE);
			result.put(REPORT, COPPER_CABLE_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_COPPER_CABLE);
			result.put(IMPORT, IMPORT_COPPER_CABLE);
			break;
		case COAX_CABLE:
			result.put(DELETE, DELETE_COAX_CABLE);
			result.put(CREATE, CREATE_COAX_CABLE);
			result.put(UPDATE, EDIT_COAX_CABLE);
			result.put(EXPORT, EXPORT_COAX_CABLE);
			result.put(REPORT, COAX_CABLE_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_COAX_CABLE);
			result.put(IMPORT, IMPORT_COAX_CABLE);
			break;
		case FoCable:
			result.put(DELETE, DELETE_FO_CABLE);
			result.put(CREATE, CREATE_FO_CABLE);
			result.put(UPDATE, EDIT_FO_CABLE);
			result.put(EXPORT, EXPORT_FO_CABLE);
			result.put(REPORT, FO_CABLE_SHOW_REPORT);
//			result.put(PHYSICAL_CONFIGURATION, SHOW_PHYSICAL_CONFIGURATION_FO_CABLE);
			result.put(IMPORT, IMPORT_FO_CABLE);
		case DRA:
			result.put(DELETE, DELETE_VERSION);
			result.put(CREATE, CREATE_VERSION);
			result.put(UPDATE, EDIT_VERSION);
			result.put(EXPORT, EXPORT_VERSION);
			result.put(REPORT, VERSION_SHOW_REPORT);
			break;
		default:
			result = new HashMap<>();
			break;
		}
		return result;
	}

	public static Map<String, String> getTwoGPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case GSM_LAC:
			result.put(DELETE, DELETE_TWOG_LAC_GSM_CELL);
			result.put(CREATE, CREATE_TWOG_LAC_GSM_CELL);
			result.put(UPDATE, EDIT_TWOG_LAC_GSM_CELL);
			result.put(EXPORT, EXPORT_TWOG_LAC_GSM_CELL);
			result.put(REPORT, TWOG_LAC_GSM_CELL_REPORT);
			break;
		case GSM_RAC:
			result.put(DELETE, DELETE_TWOG_RAC_GSM_CELL);
			result.put(CREATE, CREATE_TWOG_RAC_GSM_CELL);
			result.put(UPDATE, EDIT_TWOG_RAC_GSM_CELL);
			result.put(EXPORT, EXPORT_TWOG_RAC_GSM_CELL);
			result.put(REPORT, TWOG_RAC_GSM_CELL_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getThreeGPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case NodeB:
			result.put(DELETE, DELETE_NODE_B_3G_CELL);
			result.put(CREATE, CREATE_NODE_B_3G_CELL);
			result.put(UPDATE, EDIT_NODE_B_3G_CELL);
			result.put(EXPORT, EXPORT_NODE_B_3G_CELL);
			result.put(REPORT, NODE_B_3G_CELL_REPORT);
			break;
		case UMTS_LAC:
			result.put(DELETE, DELETE_THREEG_LAC_THREEG_CELL);
			result.put(CREATE, CREATE_THREEG_LAC_THREEG_CELL);
			result.put(UPDATE, EDIT_THREEG_LAC_THREEG_CELL);
			result.put(EXPORT, EXPORT_THREEG_LAC_THREEG_CELL);
			result.put(REPORT, THREEG_LAC_THREEG_CELL_REPORT);
			break;
		case UMTS_RAC:
			result.put(DELETE, DELETE_THREEG_RAC_THREEG_CELL);
			result.put(CREATE, CREATE_THREEG_RAC_THREEG_CELL);
			result.put(UPDATE, EDIT_THREEG_RAC_THREEG_CELL);
			result.put(EXPORT, EXPORT_THREEG_RAC_THREEG_CELL);
			result.put(REPORT, THREEG_RAC_THREEG_CELL_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getFourGPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case eNodeB:
			result.put(DELETE, DELETE_ENODE_B_4G_CELL);
			result.put(CREATE, CREATE_ENODE_B_4G_CELL);
			result.put(UPDATE, EDIT_ENODE_B_4G_CELL);
			result.put(EXPORT, EXPORT_ENODE_B_4G_CELL);
			result.put(REPORT, ENODE_B_4G_CELL_REPORT);
			break;

		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getRoutingPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case MultiTechnologyAccess:
			result.put(DELETE, DELETE_MTA_ROUTING_VALID_ROUTING_TABLE);
			result.put(CREATE, CREATE_MTA_ROUTING_VALID_ROUTING_TABLE);
			result.put(UPDATE, EDIT_MTA_ROUTING_VALID_ROUTING_TABLE);
			result.put(EXPORT, EXPORT_MTA_ROUTING_VALID_ROUTING_TABLE);
			result.put(REPORT, MTA_ROUTING_VALID_ROUTING_TABLE_REPORT);

			result.put(DELETE, DELETE_MTA_ROUTING_STATIC_ROUTING_TABLE);
			result.put(CREATE, CREATE_MTA_ROUTING_STATIC_ROUTING_TABLE);
			result.put(UPDATE, EDIT_MTA_ROUTING_STATIC_ROUTING_TABLE);
			result.put(EXPORT, EXPORT_MTA_ROUTING_STATIC_ROUTING_TABLE);
			result.put(REPORT, MTA_ROUTING_STATIC_ROUTING_TABLE_REPORT);
			break;

		case Router:
			result.put(DELETE, DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE);
			result.put(CREATE, CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE);
			result.put(UPDATE, EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE);
			result.put(EXPORT, EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE);
			result.put(REPORT, ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT);

			result.put(DELETE, DELETE_ROUTER_ROUTING_VRF_ROUTING_TABLE);
			result.put(CREATE, CREATE_ROUTER_ROUTING_VRF_ROUTING_TABLE);
			result.put(UPDATE, EDIT_ROUTER_ROUTING_VRF_ROUTING_TABLE);
			result.put(EXPORT, EXPORT_ROUTER_ROUTING_VRF_ROUTING_TABLE);
			result.put(REPORT, ROUTER_ROUTING_VRF_ROUTING_TABLE_REPORT);

			result.put(EXPORT, EXPORT_ROUTER_ROUTING_NEIGHBORS);
			result.put(REPORT, ROUTER_ROUTING_NEIGHBORS_REPORT);

			result.put(EXPORT, EXPORT_ROUTER_ROUTING_ACCESS_LIST_STANDARD);
			result.put(REPORT, ROUTER_ROUTING_ACCESS_LIST_STANDARD_REPORT);

			result.put(EXPORT, EXPORT_ROUTER_ROUTING_IP_PREFIX_LIST);
			result.put(REPORT, ROUTER_ROUTING_IP_PREFIX_LIST_REPORT);

		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getIpConfigurationPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case BTS:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_BTS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_BTS);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_BTS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_BTS);
			break;
		case NodeB:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_NODE_B_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_NODE_B);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_NODE_B_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_NODE_B);
			break;
		case eNodeB:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_ENODE_B_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_ENODE_B);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_ENODE_B_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_ENODE_B);
			break;
		case BSC:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_BSC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_BSC);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_BSC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_BSC);
			break;
		case RanBs:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_RAN_BS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_RAN_BS);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_RAN_BS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_RAN_BS);
			break;
		case RNC:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_RNC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_RNC);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_RNC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_RNC);
			break;
		case SRanController:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER);
			break;
		case gNodeB:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_GNODE_B_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_GNODE_B);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_GNODE_B_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_GNODE_B);
			break;
		case IDU:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_IDU_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_IDU);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_IDU_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_IDU);
			break;
		case ADM:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_ADM_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_ADM);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_ADM_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_ADM);
			break;
		case Router:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_ROUTER_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_ROUTER);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_ROUTER_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_ROUTER);
			break;
		case EthernetSwitch:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH);
			break;
		case COREELEMENT:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_CORE_ELEMENT_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_CORE_ELEMENT);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_CORE_ELEMENT_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_CORE_ELEMENT);
			break;
		case SGSN:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_SGSN_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_SGSN);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_SGSN_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_SGSN);
			break;
		case MSS:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MSS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MSS);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MSS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MSS);
			break;
		case GGSN:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_GGSN_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_GGSN);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_GGSN_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_GGSN);
			break;
		case SGW:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_SGW_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_SGW);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_SGW_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_SGW);
			break;
		case HSS:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_HSS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_HSS);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_HSS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_HSS);
			break;
		case HLR:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_HLR_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_HLR);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_HLR_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_HLR);
			break;
		case PGW:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_PGW_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_PGW);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_PGW_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_PGW);
			break;
		case MSC:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MSC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MSC);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MSC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MSC);
			break;
		case MGW:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MGW_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MGW);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MGW_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MGW);
			break;
		case MME:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MME_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MME);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MME_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MME);
			break;
		case MFS:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MFS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MFS);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MFS_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MFS);
			break;
		case TRAU:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_TRAU_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_TRAU);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_TRAU_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_TRAU);
			break;
		case Trau_Board:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_TRAU_BOARD_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_TRAU_BOARD);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_TRAU_BOARD_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_TRAU_BOARD);
			break;
		case IPCLK:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_IPCLK_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_IPCLK);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_IPCLK_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_IPCLK);
			break;
		case MultiTechnologyAccess:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MTA_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MTA);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MTA_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MTA);
			break;
		case MDU:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_MDU_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_MDU);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_MDU_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_MDU);
			break;
		case WDM:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_WDM_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_WDM);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_WDM_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_WDM);
			break;
		case ONT:
			result.put(REPORT, ONT_IP_CONFIGURATION_V4_REPORT);
			result.put(EXPORT, EXPORT_ONT_IP_CONFIGURATION_V4);
			result.put(REPORT, ONT_IP_CONFIGURATION_V6_REPORT);
			result.put(EXPORT, EXPORT_ONT_IP_CONFIGURATION_V6);
			break;
		case Optical_Splitter:
			result.put(REPORT, OPTICAL_SPLITTER_IP_CONFIGURATION_V4_REPORT);
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V4);
			result.put(REPORT, OPTICAL_SPLITTER_IP_CONFIGURATION_V6_REPORT);
			result.put(EXPORT, EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V6);
			break;
		case XDSL_BOX:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_XDSL_BOX_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_XDSL_BOX);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_XDSL_BOX_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_XDSL_BOX);
			break;
		case XDSL_SPLITTER:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_XDSL_SPLITTER);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_XDSL_SPLITTER);
			break;
		case ATMSwitch:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_ATM_SWITCH_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_ATM_SWITCH);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_ATM_SWITCH_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_ATM_SWITCH);
			break;
		case SmartExtension:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_SMART_EXTENSION_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_SMART_EXTENSION);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_SMART_EXTENSION_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_SMART_EXTENSION);
			break;
		case DXX:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_DXX_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_DXX);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_DXX_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_DXX);
			break;
		case MiscTraffic:
			result.put(REPORT, IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC);
			result.put(REPORT, IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_REPORT);
			result.put(EXPORT, EXPORT_IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getUsedVlanPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case EthernetSwitch:
			result.put(EXPORT, EXPORT_ETHERNET_SWITCH_USED_VALN);
			result.put(REPORT, ETHERNET_SWITCH_USED_VALN_REPORT);
			break;
		case Router:
			result.put(EXPORT, EXPORT_ROUTER_USED_VALN);
			result.put(REPORT, ROUTER_USED_VALN_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getReservedVlanPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case EthernetSwitch:
			result.put(EXPORT, EXPORT_ETHERNET_SWITCH_RESERVED_VALN);
			result.put(REPORT, ETHERNET_SWITCH_RESERVED_VALN_REPORT);
			break;
		case Router:
			result.put(EXPORT, EXPORT_ROUTER_RESERVED_VALN);
			result.put(REPORT, ROUTER_RESERVED_VALN_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getOspConnectionPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case COPPER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(CREATE, CREATE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(UPDATE, EDIT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(EXPORT, EXPORT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(REPORT, COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT);
			break;
		case FIBER_DISTRIBUTION_FRAME:
			result.put(DELETE, DELETE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(CREATE, CREATE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(UPDATE, EDIT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(EXPORT, EXPORT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION);
			result.put(REPORT, FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getPreferencesPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case PassiveCategory:
			result.put(DELETE, DELETE_STATUS_CONFIGURATION);
			result.put(CREATE, CREATE_STATUS_CONFIGURATION);
			result.put(UPDATE, EDIT_STATUS_CONFIGURATION);
			result.put(EXPORT, EXPORT_STATUS_CONFIGURATION);
			result.put(REPORT, STATUS_CONFIGURATION_SHOW_REPORT);
			break;
		case PassiveCatalog:
			result.put(DELETE, DELETE_CATALOG);
			result.put(CREATE, CREATE_CATALOG);
			result.put(UPDATE, EDIT_CATALOG);
			result.put(EXPORT, EXPORT_CATALOG);
			result.put(REPORT, CATALOG_SHOW_REPORT);
			break;
		case PASSIVENODE:
			result.put(DELETE, DELETE_NODE);
			result.put(CREATE, CREATE_NODE);
			result.put(UPDATE, EDIT_NODE);
			result.put(EXPORT, EXPORT_NODE);
			result.put(REPORT, NODE_SHOW_REPORT);
			break;
		case physical_conf:
			result.put(DELETE, DELETE_CUSTOMIZED_CONFIGURATION_TEMPLATES);
			result.put(CREATE, CREATE_CUSTOMIZED_CONFIGURATION_TEMPLATES);
			result.put(UPDATE, EDIT_CUSTOMIZED_CONFIGURATION_TEMPLATES);
			result.put(EXPORT, EXPORT_CUSTOMIZED_CONFIGURATION_TEMPLATES);
			result.put(REPORT, CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getAssetHistoryPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case BTS:
			result.put(EXPORT, ASSET_TRACKING_AREA_BTS_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_BTS_REPORT);
			break;
		case BSC:
			result.put(EXPORT, ASSET_TRACKING_AREA_BSC_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_BSC_REPORT);
			break;
		case ADM:
			result.put(EXPORT, ASSET_TRACKING_AREA_ADM_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_ADM_REPORT);
			break;
		case eNodeB:
			result.put(EXPORT, ASSET_TRACKING_AREA_ENODEB_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_ENODEB_REPORT);
			break;
		case GGSN:
			result.put(EXPORT, ASSET_TRACKING_AREA_GGSN_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_GGSN_REPORT);
			break;
		case gNodeB:
			result.put(EXPORT, ASSET_TRACKING_AREA_GNODEB_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_GNODEB_REPORT);
			break;
		case HLR:
			result.put(EXPORT, ASSET_TRACKING_AREA_HLR_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_HLR_REPORT);
			break;
		case HSS:
			result.put(EXPORT, ASSET_TRACKING_AREA_HSS_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_HSS_REPORT);
			break;
		case IDU:
			result.put(EXPORT, ASSET_TRACKING_AREA_IDU_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_IDU_REPORT);
			break;
		case MDU:
			result.put(EXPORT, ASSET_TRACKING_AREA_MDU_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_MDU_REPORT);
			break;
		case MFS:
			result.put(EXPORT, ASSET_TRACKING_AREA_MFS_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_MFS_REPORT);
			break;
		case MGW:
			result.put(EXPORT, ASSET_TRACKING_AREA_MGW_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_MGW_REPORT);
			break;
		case MME:
			result.put(EXPORT, ASSET_TRACKING_AREA_MME_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_MME_REPORT);
			break;
		case MSC:
			result.put(EXPORT, ASSET_TRACKING_AREA_MSC_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_MSC_REPORT);
			break;
		case MSS:
			result.put(EXPORT, ASSET_TRACKING_AREA_MSS_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_MSS_REPORT);
			break;
		case NodeB:
			result.put(EXPORT, ASSET_TRACKING_AREA_NODEB_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_NODEB_REPORT);
			break;
		case ONT:
			result.put(EXPORT, ASSET_TRACKING_AREA_ONT_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_ONT_REPORT);
			break;
		case PGW:
			result.put(EXPORT, ASSET_TRACKING_AREA_PGW_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_PGW_REPORT);
			break;
		case SGSN:
			result.put(EXPORT, ASSET_TRACKING_AREA_SGSN_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_SGSN_REPORT);
			break;
		case SGW:
			result.put(EXPORT, ASSET_TRACKING_AREA_SGW_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_SGW_REPORT);
			break;
		case WDM:
			result.put(EXPORT, ASSET_TRACKING_AREA_WDM_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_WDM_REPORT);
			break;
		case XDSL_BOX:
			result.put(EXPORT, ASSET_TRACKING_AREA_XDSL_BOX_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_XDSL_BOX_REPORT);
			break;
		case XDSL_SPLITTER:
			result.put(EXPORT, ASSET_TRACKING_AREA_XDSL_SPLITTER_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_XDSL_SPLITTER_REPORT);
			break;
		case SpliceModule:
			result.put(EXPORT, ASSET_TRACKING_AREA_SPLICE_MODULE_EXPORT);
			result.put(REPORT, ASSET_TRACKING_AREA_SPLICE_MODULE_REPORT);
			break;
		default:
			break;
		}
		return result;
	}

	public static Map<String, String> getAssigneeCircuitPermission(PossibleNodeType nodeType) {
		Map<String, String> result = new HashMap<>();
		switch (nodeType) {
		case BTS:
			result.put(EXPORT, SHOW_ASSIGNEE_CIRCUITS_BTS_EXPORT);
			result.put(REPORT, SHOW_ASSIGNEE_CIRCUITS_BTS_REPORT);
			break;
		case NodeB:
			result.put(EXPORT, SHOW_ASSIGNEE_CIRCUITS_NODEB_EXPORT);
			result.put(REPORT, SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT);
			break;
		case MiscTraffic:
			result.put(EXPORT, SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_EXPORT);
			result.put(REPORT, SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_REPORT);
			break;
		default:
			break;
		}
		return result;
	}
}
