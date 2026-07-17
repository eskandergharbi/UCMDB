package com.nettom.ace.ucmdb.ua.action;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mobinets.toolbox.ua.ActionEnum;

public class UcmdbActionEnumConst {

	private static Logger logger = LoggerFactory.getLogger(UcmdbActionEnumConst.class);

	private static final String ACTION_ENUM_VALUES_CLASS = "com.nettom.ace.ucmdb.ua.action.UcmdbActionEnumValues";

	static {
		try {
			Class.forName(ACTION_ENUM_VALUES_CLASS);
		} catch (IllegalArgumentException e) {
			validationIssue(e);
		} catch (ClassNotFoundException e) {
			validationIssue(e);
		}
	}

	public static void validationIssue(Throwable th) {
		logger.warn(String.valueOf("!!!!!" + th.getMessage()).toUpperCase() + "!!!!!");
	}

	public static ActionEnum SITE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SITE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SITE_ACTION() {
		return ActionEnum.get("CREATE_SITE_ACTION");
	}

	public static ActionEnum EDIT_SITE_ACTION() {
		return ActionEnum.get("EDIT_SITE_ACTION");
	}

	public static ActionEnum DELETE_SITE_ACTION() {
		return ActionEnum.get("DELETE_SITE_ACTION");
	}

	public static ActionEnum EXPORT_SITE_ACTION() {
		return ActionEnum.get("EXPORT_SITE_ACTION");
	}

	public static ActionEnum ZONE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ZONE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ZONE_ACTION() {
		return ActionEnum.get("CREATE_ZONE_ACTION");
	}

	public static ActionEnum EDIT_ZONE_ACTION() {
		return ActionEnum.get("EDIT_ZONE_ACTION");
	}

	public static ActionEnum DELETE_ZONE_ACTION() {
		return ActionEnum.get("DELETE_ZONE_ACTION");
	}

	public static ActionEnum EXPORT_ZONE_ACTION() {
		return ActionEnum.get("EXPORT_ZONE_ACTION");
	}

	public static ActionEnum BTS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("BTS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_BTS_ACTION() {
		return ActionEnum.get("CREATE_BTS_ACTION");
	}

	public static ActionEnum EDIT_BTS_ACTION() {
		return ActionEnum.get("EDIT_BTS_ACTION");
	}

	public static ActionEnum DELETE_BTS_ACTION() {
		return ActionEnum.get("DELETE_BTS_ACTION");
	}

	public static ActionEnum EXPORT_BTS_ACTION() {
		return ActionEnum.get("EXPORT_BTS_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_BTS_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_BTS_ACTION");
	}

	public static ActionEnum NODEB_SHOW_REPORT_ACTION() {
		return ActionEnum.get("NODEB_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_NODEB_ACTION() {
		return ActionEnum.get("CREATE_NODEB_ACTION");
	}

	public static ActionEnum EDIT_NODEB_ACTION() {
		return ActionEnum.get("EDIT_NODEB_ACTION");
	}

	public static ActionEnum DELETE_NODEB_ACTION() {
		return ActionEnum.get("DELETE_NODEB_ACTION");
	}

	public static ActionEnum EXPORT_NODEB_ACTION() {
		return ActionEnum.get("EXPORT_NODEB_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_NODEB_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_NODEB_ACTION");
	}

	public static ActionEnum ENODEB_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ENODEB_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ENODEB_ACTION() {
		return ActionEnum.get("CREATE_ENODEB_ACTION");
	}

	public static ActionEnum EDIT_ENODEB_ACTION() {
		return ActionEnum.get("EDIT_ENODEB_ACTION");
	}

	public static ActionEnum DELETE_ENODEB_ACTION() {
		return ActionEnum.get("DELETE_ENODEB_ACTION");
	}

	public static ActionEnum EXPORT_ENODEB_ACTION() {
		return ActionEnum.get("EXPORT_ENODEB_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_ENODEB_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_ENODEB_ACTION");
	}

	public static ActionEnum BSC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("BSC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_BSC_ACTION() {
		return ActionEnum.get("CREATE_BSC_ACTION");
	}

	public static ActionEnum EDIT_BSC_ACTION() {
		return ActionEnum.get("EDIT_BSC_ACTION");
	}

	public static ActionEnum DELETE_BSC_ACTION() {
		return ActionEnum.get("DELETE_BSC_ACTION");
	}

	public static ActionEnum EXPORT_BSC_ACTION() {
		return ActionEnum.get("EXPORT_BSC_ACTION");
	}
	
	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_BSC_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_BSC_ACTION");
	}

	public static ActionEnum RAN_BS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("RAN_BS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_RAN_BS_ACTION() {
		return ActionEnum.get("CREATE_RAN_BS_ACTION");
	}

	public static ActionEnum EDIT_RAN_BS_ACTION() {
		return ActionEnum.get("EDIT_RAN_BS_ACTION");
	}

	public static ActionEnum DELETE_RAN_BS_ACTION() {
		return ActionEnum.get("DELETE_RAN_BS_ACTION");
	}

	public static ActionEnum EXPORT_RAN_BS_ACTION() {
		return ActionEnum.get("EXPORT_RAN_BS_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_RAN_BS_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_RAN_BS_ACTION");
	}

	public static ActionEnum RNC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("RNC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_RNC_ACTION() {
		return ActionEnum.get("CREATE_RNC_ACTION");
	}

	public static ActionEnum EDIT_RNC_ACTION() {
		return ActionEnum.get("EDIT_RNC_ACTION");
	}

	public static ActionEnum DELETE_RNC_ACTION() {
		return ActionEnum.get("DELETE_RNC_ACTION");
	}

	public static ActionEnum EXPORT_RNC_ACTION() {
		return ActionEnum.get("EXPORT_RNC_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_RNC_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_RNC_ACTION");
	}

	public static ActionEnum RAN_CONTROLLER_SHOW_REPORT_ACTION() {
		return ActionEnum.get("RAN_CONTROLLER_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_RAN_CONTROLLER_ACTION() {
		return ActionEnum.get("CREATE_RAN_CONTROLLER_ACTION");
	}

	public static ActionEnum EDIT_RAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EDIT_RAN_CONTROLLER_ACTION");
	}

	public static ActionEnum DELETE_RAN_CONTROLLER_ACTION() {
		return ActionEnum.get("DELETE_RAN_CONTROLLER_ACTION");
	}

	public static ActionEnum EXPORT_RAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EXPORT_RAN_CONTROLLER_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_RAN_CONTROLLER_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_RAN_CONTROLLER_ACTION");
	}

	public static ActionEnum GNODEB_SHOW_REPORT_ACTION() {
		return ActionEnum.get("GNODEB_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_GNODEB_ACTION() {
		return ActionEnum.get("CREATE_GNODEB_ACTION");
	}

	public static ActionEnum EDIT_GNODEB_ACTION() {
		return ActionEnum.get("EDIT_GNODEB_ACTION");
	}

	public static ActionEnum DELETE_GNODEB_ACTION() {
		return ActionEnum.get("DELETE_GNODEB_ACTION");
	}

	public static ActionEnum EXPORT_GNODEB_ACTION() {
		return ActionEnum.get("EXPORT_GNODEB_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_GNODEB_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_GNODEB_ACTION");
	}

	public static ActionEnum TWOG_LAC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TWOG_LAC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_TWOG_LAC_ACTION() {
		return ActionEnum.get("CREATE_TWOG_LAC_ACTION");
	}

	public static ActionEnum EDIT_TWOG_LAC_ACTION() {
		return ActionEnum.get("EDIT_TWOG_LAC_ACTION");
	}

	public static ActionEnum DELETE_TWOG_LAC_ACTION() {
		return ActionEnum.get("DELETE_TWOG_LAC_ACTION");
	}

	public static ActionEnum EXPORT_TWOG_LAC_ACTION() {
		return ActionEnum.get("EXPORT_TWOG_LAC_ACTION");
	}

	public static ActionEnum THREEG_LAC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("THREEG_LAC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_THREEG_LAC_ACTION() {
		return ActionEnum.get("CREATE_THREEG_LAC_ACTION");
	}

	public static ActionEnum EDIT_THREEG_LAC_ACTION() {
		return ActionEnum.get("EDIT_THREEG_LAC_ACTION");
	}

	public static ActionEnum DELETE_THREEG_LAC_ACTION() {
		return ActionEnum.get("DELETE_THREEG_LAC_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_LAC_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_LAC_ACTION");
	}

	public static ActionEnum TWOG_RAC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TWOG_RAC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_TWOG_RAC_ACTION() {
		return ActionEnum.get("CREATE_TWOG_RAC_ACTION");
	}

	public static ActionEnum EDIT_TWOG_RAC_ACTION() {
		return ActionEnum.get("EDIT_TWOG_RAC_ACTION");
	}

	public static ActionEnum DELETE_TWOG_RAC_ACTION() {
		return ActionEnum.get("DELETE_TWOG_RAC_ACTION");
	}

	public static ActionEnum EXPORT_TWOG_RAC_ACTION() {
		return ActionEnum.get("EXPORT_TWOG_RAC_ACTION");
	}

	public static ActionEnum THREEG_RAC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("THREEG_RAC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_THREEG_RAC_ACTION() {
		return ActionEnum.get("CREATE_THREEG_RAC_ACTION");
	}

	public static ActionEnum EDIT_THREEG_RAC_ACTION() {
		return ActionEnum.get("EDIT_THREEG_RAC_ACTION");
	}

	public static ActionEnum DELETE_THREEG_RAC_ACTION() {
		return ActionEnum.get("DELETE_THREEG_RAC_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_RAC_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_RAC_ACTION");
	}

	public static ActionEnum TRACKING_AREA_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TRACKING_AREA_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_TRACKING_AREA_ACTION() {
		return ActionEnum.get("CREATE_TRACKING_AREA_ACTION");
	}

	public static ActionEnum EDIT_TRACKING_AREA_ACTION() {
		return ActionEnum.get("EDIT_TRACKING_AREA_ACTION");
	}

	public static ActionEnum DELETE_TRACKING_AREA_ACTION() {
		return ActionEnum.get("DELETE_TRACKING_AREA_ACTION");
	}

	public static ActionEnum EXPORT_TRACKING_AREA_ACTION() {
		return ActionEnum.get("EXPORT_TRACKING_AREA_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_TRACKING_AREA_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_TRACKING_AREA_ACTION");
	}

	public static ActionEnum IDU_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IDU_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_IDU_ACTION() {
		return ActionEnum.get("CREATE_IDU_ACTION");
	}

	public static ActionEnum EDIT_IDU_ACTION() {
		return ActionEnum.get("EDIT_IDU_ACTION");
	}

	public static ActionEnum DELETE_IDU_ACTION() {
		return ActionEnum.get("DELETE_IDU_ACTION");
	}

	public static ActionEnum EXPORT_IDU_ACTION() {
		return ActionEnum.get("EXPORT_IDU_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_IDU_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_IDU_ACTION");
	}

	public static ActionEnum ADM_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ADM_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ADM_ACTION() {
		return ActionEnum.get("CREATE_ADM_ACTION");
	}

	public static ActionEnum EDIT_ADM_ACTION() {
		return ActionEnum.get("EDIT_ADM_ACTION");
	}

	public static ActionEnum DELETE_ADM_ACTION() {
		return ActionEnum.get("DELETE_ADM_ACTION");
	}

	public static ActionEnum EXPORT_ADM_ACTION() {
		return ActionEnum.get("EXPORT_ADM_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_ADM_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_ADM_ACTION");
	}

	public static ActionEnum ROUTER_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_ROUTER_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_ROUTER_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("CREATE_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum EDIT_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EDIT_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum DELETE_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("DELETE_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum EXPORT_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum VPN_SHOW_REPORT_ACTION() {
		return ActionEnum.get("VPN_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_VPN_ACTION() {
		return ActionEnum.get("CREATE_VPN_ACTION");
	}

	public static ActionEnum EDIT_VPN_ACTION() {
		return ActionEnum.get("EDIT_VPN_ACTION");
	}

	public static ActionEnum DELETE_VPN_ACTION() {
		return ActionEnum.get("DELETE_VPN_ACTION");
	}

	public static ActionEnum EXPORT_VPN_ACTION() {
		return ActionEnum.get("EXPORT_VPN_ACTION");
	}

	public static ActionEnum CORE_ELEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("CREATE_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum EDIT_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EDIT_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum DELETE_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("DELETE_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum EXPORT_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EXPORT_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum SGSN_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SGSN_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SGSN_ACTION() {
		return ActionEnum.get("CREATE_SGSN_ACTION");
	}

	public static ActionEnum EDIT_SGSN_ACTION() {
		return ActionEnum.get("EDIT_SGSN_ACTION");
	}

	public static ActionEnum DELETE_SGSN_ACTION() {
		return ActionEnum.get("DELETE_SGSN_ACTION");
	}

	public static ActionEnum EXPORT_SGSN_ACTION() {
		return ActionEnum.get("EXPORT_SGSN_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_SGSN_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_SGSN_ACTION");
	}

	public static ActionEnum MSS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MSS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MSS_ACTION() {
		return ActionEnum.get("CREATE_MSS_ACTION");
	}

	public static ActionEnum EDIT_MSS_ACTION() {
		return ActionEnum.get("EDIT_MSS_ACTION");
	}

	public static ActionEnum DELETE_MSS_ACTION() {
		return ActionEnum.get("DELETE_MSS_ACTION");
	}

	public static ActionEnum EXPORT_MSS_ACTION() {
		return ActionEnum.get("EXPORT_MSS_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MSS_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MSS_ACTION");
	}

	public static ActionEnum GGSN_SHOW_REPORT_ACTION() {
		return ActionEnum.get("GGSN_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_GGSN_ACTION() {
		return ActionEnum.get("CREATE_GGSN_ACTION");
	}

	public static ActionEnum EDIT_GGSN_ACTION() {
		return ActionEnum.get("EDIT_GGSN_ACTION");
	}

	public static ActionEnum DELETE_GGSN_ACTION() {
		return ActionEnum.get("DELETE_GGSN_ACTION");
	}

	public static ActionEnum EXPORT_GGSN_ACTION() {
		return ActionEnum.get("EXPORT_GGSN_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_GGSN_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_GGSN_ACTION");
	}

	public static ActionEnum SGW_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SGW_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SGW_ACTION() {
		return ActionEnum.get("CREATE_SGW_ACTION");
	}

	public static ActionEnum EDIT_SGW_ACTION() {
		return ActionEnum.get("EDIT_SGW_ACTION");
	}

	public static ActionEnum DELETE_SGW_ACTION() {
		return ActionEnum.get("DELETE_SGW_ACTION");
	}

	public static ActionEnum EXPORT_SGW_ACTION() {
		return ActionEnum.get("EXPORT_SGW_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_SGW_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_SGW_ACTION");
	}

	public static ActionEnum HSS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("HSS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_HSS_ACTION() {
		return ActionEnum.get("CREATE_HSS_ACTION");
	}

	public static ActionEnum EDIT_HSS_ACTION() {
		return ActionEnum.get("EDIT_HSS_ACTION");
	}

	public static ActionEnum DELETE_HSS_ACTION() {
		return ActionEnum.get("DELETE_HSS_ACTION");
	}

	public static ActionEnum EXPORT_HSS_ACTION() {
		return ActionEnum.get("EXPORT_HSS_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_HSS_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_HSS_ACTION");
	}

	public static ActionEnum HLR_SHOW_REPORT_ACTION() {
		return ActionEnum.get("HLR_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_HLR_ACTION() {
		return ActionEnum.get("CREATE_HLR_ACTION");
	}

	public static ActionEnum EDIT_HLR_ACTION() {
		return ActionEnum.get("EDIT_HLR_ACTION");
	}

	public static ActionEnum DELETE_HLR_ACTION() {
		return ActionEnum.get("DELETE_HLR_ACTION");
	}

	public static ActionEnum EXPORT_HLR_ACTION() {
		return ActionEnum.get("EXPORT_HLR_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_HLR_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_HLR_ACTION");
	}

	public static ActionEnum PGW_SHOW_REPORT_ACTION() {
		return ActionEnum.get("PGW_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_PGW_ACTION() {
		return ActionEnum.get("CREATE_PGW_ACTION");
	}

	public static ActionEnum EDIT_PGW_ACTION() {
		return ActionEnum.get("EDIT_PGW_ACTION");
	}

	public static ActionEnum DELETE_PGW_ACTION() {
		return ActionEnum.get("DELETE_PGW_ACTION");
	}

	public static ActionEnum EXPORT_PGW_ACTION() {
		return ActionEnum.get("EXPORT_PGW_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_PGW_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_PGW_ACTION");
	}

	public static ActionEnum MSC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MSC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MSC_ACTION() {
		return ActionEnum.get("CREATE_MSC_ACTION");
	}

	public static ActionEnum EDIT_MSC_ACTION() {
		return ActionEnum.get("EDIT_MSC_ACTION");
	}

	public static ActionEnum DELETE_MSC_ACTION() {
		return ActionEnum.get("DELETE_MSC_ACTION");
	}

	public static ActionEnum EXPORT_MSC_ACTION() {
		return ActionEnum.get("EXPORT_MSC_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MSC_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MSC_ACTION");
	}

	public static ActionEnum MGW_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MGW_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MGW_ACTION() {
		return ActionEnum.get("CREATE_MGW_ACTION");
	}

	public static ActionEnum EDIT_MGW_ACTION() {
		return ActionEnum.get("EDIT_MGW_ACTION");
	}

	public static ActionEnum DELETE_MGW_ACTION() {
		return ActionEnum.get("DELETE_MGW_ACTION");
	}

	public static ActionEnum EXPORT_MGW_ACTION() {
		return ActionEnum.get("EXPORT_MGW_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MGW_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MGW_ACTION");
	}

	public static ActionEnum MME_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MME_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MME_ACTION() {
		return ActionEnum.get("CREATE_MME_ACTION");
	}

	public static ActionEnum EDIT_MME_ACTION() {
		return ActionEnum.get("EDIT_MME_ACTION");
	}

	public static ActionEnum DELETE_MME_ACTION() {
		return ActionEnum.get("DELETE_MME_ACTION");
	}

	public static ActionEnum EXPORT_MME_ACTION() {
		return ActionEnum.get("EXPORT_MME_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MME_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MME_ACTION");
	}

	public static ActionEnum MFS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MFS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MFS_ACTION() {
		return ActionEnum.get("CREATE_MFS_ACTION");
	}

	public static ActionEnum EDIT_MFS_ACTION() {
		return ActionEnum.get("EDIT_MFS_ACTION");
	}

	public static ActionEnum DELETE_MFS_ACTION() {
		return ActionEnum.get("DELETE_MFS_ACTION");
	}

	public static ActionEnum EXPORT_MFS_ACTION() {
		return ActionEnum.get("EXPORT_MFS_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MFS_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MFS_ACTION");
	}

	public static ActionEnum TRAU_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TRAU_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_TRAU_ACTION() {
		return ActionEnum.get("CREATE_TRAU_ACTION");
	}

	public static ActionEnum EDIT_TRAU_ACTION() {
		return ActionEnum.get("EDIT_TRAU_ACTION");
	}

	public static ActionEnum DELETE_TRAU_ACTION() {
		return ActionEnum.get("DELETE_TRAU_ACTION");
	}

	public static ActionEnum EXPORT_TRAU_ACTION() {
		return ActionEnum.get("EXPORT_TRAU_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_TRAU_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_TRAU_ACTION");
	}

	public static ActionEnum IPCLK_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IPCLK_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_IPCLK_ACTION() {
		return ActionEnum.get("CREATE_IPCLK_ACTION");
	}

	public static ActionEnum EDIT_IPCLK_ACTION() {
		return ActionEnum.get("EDIT_IPCLK_ACTION");
	}

	public static ActionEnum DELETE_IPCLK_ACTION() {
		return ActionEnum.get("DELETE_IPCLK_ACTION");
	}

	public static ActionEnum EXPORT_IPCLK_ACTION() {
		return ActionEnum.get("EXPORT_IPCLK_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_IPCLK_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_IPCLK_ACTION");
	}

	public static ActionEnum MTA_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MTA_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MTA_ACTION() {
		return ActionEnum.get("CREATE_MTA_ACTION");
	}

	public static ActionEnum EDIT_MTA_ACTION() {
		return ActionEnum.get("EDIT_MTA_ACTION");
	}

	public static ActionEnum DELETE_MTA_ACTION() {
		return ActionEnum.get("DELETE_MTA_ACTION");
	}

	public static ActionEnum EXPORT_MTA_ACTION() {
		return ActionEnum.get("EXPORT_MTA_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MTA_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MTA_ACTION");
	}

	public static ActionEnum MDU_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MDU_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MDU_ACTION() {
		return ActionEnum.get("CREATE_MDU_ACTION");
	}

	public static ActionEnum EDIT_MDU_ACTION() {
		return ActionEnum.get("EDIT_MDU_ACTION");
	}

	public static ActionEnum DELETE_MDU_ACTION() {
		return ActionEnum.get("DELETE_MDU_ACTION");
	}

	public static ActionEnum EXPORT_MDU_ACTION() {
		return ActionEnum.get("EXPORT_MDU_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_MDU_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_MDU_ACTION");
	}

	public static ActionEnum WDM_SHOW_REPORT_ACTION() {
		return ActionEnum.get("WDM_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_WDM_ACTION() {
		return ActionEnum.get("CREATE_WDM_ACTION");
	}

	public static ActionEnum EDIT_WDM_ACTION() {
		return ActionEnum.get("EDIT_WDM_ACTION");
	}

	public static ActionEnum DELETE_WDM_ACTION() {
		return ActionEnum.get("DELETE_WDM_ACTION");
	}

	public static ActionEnum EXPORT_WDM_ACTION() {
		return ActionEnum.get("EXPORT_WDM_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_WDM_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_WDM_ACTION");
	}

	public static ActionEnum PASSIVE_NODE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("PASSIVE_NODE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("CREATE_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum EDIT_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("EDIT_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum DELETE_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("DELETE_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum EXPORT_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("EXPORT_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum PASSIVE_CATALOG_SHOW_REPORT_ACTION() {
		return ActionEnum.get("PASSIVE_CATALOG_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("CREATE_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum EDIT_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("EDIT_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum DELETE_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("DELETE_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum EXPORT_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("EXPORT_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum ONT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ONT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ONT_ACTION() {
		return ActionEnum.get("CREATE_ONT_ACTION");
	}

	public static ActionEnum EDIT_ONT_ACTION() {
		return ActionEnum.get("EDIT_ONT_ACTION");
	}

	public static ActionEnum DELETE_ONT_ACTION() {
		return ActionEnum.get("DELETE_ONT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_ACTION() {
		return ActionEnum.get("EXPORT_ONT_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_ONT_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_ONT_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("EXPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum DELETE_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("DELETE_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("EXPORT_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum DELETE_FIBER_DISTRIBUTION_FRAME_CATALOG_ACTION() {
		return ActionEnum.get("DELETE_FIBER_DISTRIBUTION_FRAME_CATALOG_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_SHOW_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("CREATE_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum EDIT_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("EDIT_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum DELETE_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("DELETE_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_SHOW_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("CREATE_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum EDIT_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EDIT_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum DELETE_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("DELETE_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_SHOW_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("CREATE_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum EDIT_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EDIT_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum DELETE_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("DELETE_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum EXPORT_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EXPORT_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum XDSL_BOX_SHOW_REPORT_ACTION() {
		return ActionEnum.get("XDSL_BOX_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_XDSL_BOX_ACTION() {
		return ActionEnum.get("CREATE_XDSL_BOX_ACTION");
	}

	public static ActionEnum EDIT_XDSL_BOX_ACTION() {
		return ActionEnum.get("EDIT_XDSL_BOX_ACTION");
	}

	public static ActionEnum DELETE_XDSL_BOX_ACTION() {
		return ActionEnum.get("DELETE_XDSL_BOX_ACTION");
	}

	public static ActionEnum EXPORT_XDSL_BOX_ACTION() {
		return ActionEnum.get("EXPORT_XDSL_BOX_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_XDSL_BOX_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_XDSL_BOX_ACTION");
	}

	public static ActionEnum XDSL_SPLITTER_SHOW_REPORT_ACTION() {
		return ActionEnum.get("XDSL_SPLITTER_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("CREATE_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum EDIT_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EDIT_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum DELETE_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("DELETE_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum EXPORT_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum ATM_SWITCH_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ATM_SWITCH_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ATM_SWITCH_ACTION() {
		return ActionEnum.get("CREATE_ATM_SWITCH_ACTION");
	}

	public static ActionEnum EDIT_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EDIT_ATM_SWITCH_ACTION");
	}

	public static ActionEnum DELETE_ATM_SWITCH_ACTION() {
		return ActionEnum.get("DELETE_ATM_SWITCH_ACTION");
	}

	public static ActionEnum EXPORT_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_ATM_SWITCH_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_ATM_SWITCH_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_ATM_SWITCH_ACTION");
	}

	public static ActionEnum SMART_EXTENSION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SMART_EXTENSION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("CREATE_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum EDIT_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EDIT_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum DELETE_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("DELETE_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum EXPORT_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EXPORT_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum DXX_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DXX_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_DXX_ACTION() {
		return ActionEnum.get("CREATE_DXX_ACTION");
	}

	public static ActionEnum EDIT_DXX_ACTION() {
		return ActionEnum.get("EDIT_DXX_ACTION");
	}

	public static ActionEnum DELETE_DXX_ACTION() {
		return ActionEnum.get("DELETE_DXX_ACTION");
	}

	public static ActionEnum EXPORT_DXX_ACTION() {
		return ActionEnum.get("EXPORT_DXX_ACTION");
	}

	public static ActionEnum SHOW_PHYSICAL_CONFIGURATION_DXX_ACTION() {
		return ActionEnum.get("SHOW_PHYSICAL_CONFIGURATION_DXX_ACTION");
	}

	public static ActionEnum IT_MISC_TRAFFIC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IT_MISC_TRAFFIC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_IT_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("CREATE_IT_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum EDIT_IT_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EDIT_IT_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum DELETE_IT_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("DELETE_IT_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum EXPORT_IT_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_IT_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum TRANSMISSION_LINK_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TRANSMISSION_LINK_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("CREATE_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum EDIT_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("EDIT_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum DELETE_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("DELETE_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum EXPORT_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("EXPORT_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum INTERNAL_LINK_SHOW_REPORT_ACTION() {
		return ActionEnum.get("INTERNAL_LINK_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("CREATE_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum EDIT_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("EDIT_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum DELETE_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("DELETE_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum EXPORT_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("EXPORT_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum CIRCUIT_TRAFFIC_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CIRCUIT_TRAFFIC_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("CREATE_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum EDIT_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("EDIT_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum DELETE_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("DELETE_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum EXPORT_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum REPEATER_SHOW_REPORT_ACTION() {
		return ActionEnum.get("REPEATER_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_REPEATER_ACTION() {
		return ActionEnum.get("CREATE_REPEATER_ACTION");
	}

	public static ActionEnum EDIT_REPEATER_ACTION() {
		return ActionEnum.get("EDIT_REPEATER_ACTION");
	}

	public static ActionEnum DELETE_REPEATER_ACTION() {
		return ActionEnum.get("DELETE_REPEATER_ACTION");
	}

	public static ActionEnum EXPORT_REPEATER_ACTION() {
		return ActionEnum.get("EXPORT_REPEATER_ACTION");
	}

	public static ActionEnum ADDITIONAL_INFORMATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ADDITIONAL_INFORMATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ADDITIONAL_INFORMATION_ACTION() {
		return ActionEnum.get("CREATE_ADDITIONAL_INFORMATION_ACTION");
	}

	public static ActionEnum EDIT_ADDITIONAL_INFORMATION_ACTION() {
		return ActionEnum.get("EDIT_ADDITIONAL_INFORMATION_ACTION");
	}

//	public static ActionEnum DELETE_ADDITIONAL_INFORMATION_ACTION() {
//		return ActionEnum.get("DELETE_ADDITIONAL_INFORMATION_ACTION");
//	}

	public static ActionEnum EXPORT_ADDITIONAL_INFORMATION_ACTION() {
		return ActionEnum.get("EXPORT_ADDITIONAL_INFORMATION_ACTION");
	}

	public static ActionEnum CUSTOMER_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CUSTOMER_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_CUSTOMER_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_CUSTOMER_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_CUSTOMER_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_CUSTOMER_MANAGEMENT_ACTION");
	}

//	public static ActionEnum DELETE_ADDITIONAL_INFORMATION_ACTION() {
//		return ActionEnum.get("DELETE_ADDITIONAL_INFORMATION_ACTION");
//	}

	public static ActionEnum EXPORT_CUSTOMER_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_CUSTOMER_MANAGEMENT_ACTION");
	}

	public static ActionEnum ACTIVE_DEACTIVE_CUSTOMER_MANAGEMENT_ACTION() {
		return ActionEnum.get("ACTIVE_DEACTIVE_CUSTOMER_MANAGEMENT_ACTION");
	}

	public static ActionEnum SERVICE_ACCOUNT_NO_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SERVICE_ACCOUNT_NO_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SERVICE_ACCOUNT_NO_ACTION() {
		return ActionEnum.get("CREATE_SERVICE_ACCOUNT_NO_ACTION");
	}

	public static ActionEnum EDIT_SERVICE_ACCOUNT_NO_ACTION() {
		return ActionEnum.get("EDIT_SERVICE_ACCOUNT_NO_ACTION");
	}

//	public static ActionEnum DELETE_SERVICE_ACCOUNT_NO_ACTION() {
//		return ActionEnum.get("DELETE_SERVICE_ACCOUNT_NO_ACTION");
//	}

	public static ActionEnum EXPORT_SERVICE_ACCOUNT_NO_ACTION() {
		return ActionEnum.get("EXPORT_SERVICE_ACCOUNT_NO_ACTION");
	}

	public static ActionEnum ACTIVE_DEACTIVE_SERVICE_ACCOUNT_NO_ACTION() {
		return ActionEnum.get("ACTIVE_DEACTIVE_SERVICE_ACCOUNT_NO_ACTION");
	}

	public static ActionEnum HQ_CE_RELATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("HQ_CE_RELATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_HQ_CE_RELATION_ACTION() {
		return ActionEnum.get("CREATE_HQ_CE_RELATION_ACTION");
	}

	public static ActionEnum EDIT_HQ_CE_RELATION_ACTION() {
		return ActionEnum.get("EDIT_HQ_CE_RELATION_ACTION");
	}

	public static ActionEnum DELETE_HQ_CE_RELATION_ACTION() {
		return ActionEnum.get("DELETE_HQ_CE_RELATION_ACTION");
	}

	public static ActionEnum EXPORT_HQ_CE_RELATION_ACTION() {
		return ActionEnum.get("EXPORT_HQ_CE_RELATION_ACTION");
	}

	public static ActionEnum NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT_ACTION() {
		return ActionEnum.get("NETWORK_SERIVCE_PROVISIONNING_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_NETWORK_SERIVCE_PROVISIONNING_ACTION() {
		return ActionEnum.get("CREATE_NETWORK_SERIVCE_PROVISIONNING_ACTION");
	}

	public static ActionEnum EDIT_NETWORK_SERIVCE_PROVISIONNING_ACTION() {
		return ActionEnum.get("EDIT_NETWORK_SERIVCE_PROVISIONNING_ACTION");
	}

	public static ActionEnum DELETE_NETWORK_SERIVCE_PROVISIONNING_ACTION() {
		return ActionEnum.get("DELETE_NETWORK_SERIVCE_PROVISIONNING_ACTION");
	}

	public static ActionEnum EXPORT_NETWORK_SERIVCE_PROVISIONNING_ACTION() {
		return ActionEnum.get("EXPORT_NETWORK_SERIVCE_PROVISIONNING_ACTION");
	}

	public static ActionEnum GENERATE_WO_NETWORK_SERIVCE_PROVISIONNING_ACTION() {
		return ActionEnum.get("GENERATE_WO_NETWORK_SERIVCE_PROVISIONNING_ACTION");
	}

	public static ActionEnum IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_IP_ADDRESS_MANAGEMENT_ACTION");
	}

//	public static ActionEnum DELETE_NETWORK_SERIVCE_PROVISIONnING_ACTION() {
//		return ActionEnum.get("DELETE_NETWORK_SERIVCE_PROVISIONnING_ACTION");
//	}

	public static ActionEnum EXPORT_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum TRAU_BOARD_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TRAU_BOARD_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_TRAU_BOARD_ACTION() {
		return ActionEnum.get("CREATE_TRAU_BOARD_ACTION");
	}

	public static ActionEnum EDIT_TRAU_BOARD_ACTION() {
		return ActionEnum.get("EDIT_TRAU_BOARD_ACTION");
	}

	public static ActionEnum DELETE_TRAU_BOARD_ACTION() {
		return ActionEnum.get("DELETE_TRAU_BOARD_ACTION");
	}

	public static ActionEnum EXPORT_TRAU_BOARD_ACTION() {
		return ActionEnum.get("EXPORT_TRAU_BOARD_ACTION");
	}

	public static ActionEnum COPPER_CABLE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("COPPER_CABLE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_COPPER_CABLE_ACTION() {
		return ActionEnum.get("CREATE_COPPER_CABLE_ACTION");
	}

	public static ActionEnum EDIT_COPPER_CABLE_ACTION() {
		return ActionEnum.get("EDIT_COPPER_CABLE_ACTION");
	}

	public static ActionEnum DELETE_COPPER_CABLE_ACTION() {
		return ActionEnum.get("DELETE_COPPER_CABLE_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_CABLE_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_CABLE_ACTION");
	}

	public static ActionEnum SPLICE_MODULE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SPLICE_MODULE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("CREATE_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum EDIT_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("EDIT_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum DELETE_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("DELETE_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum EXPORT_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("EXPORT_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum MASK_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MASK_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_MASK_ACTION() {
		return ActionEnum.get("CREATE_MASK_ACTION");
	}

	public static ActionEnum EDIT_MASK_ACTION() {
		return ActionEnum.get("EDIT_MASK_ACTION");
	}

	public static ActionEnum DELETE_MASK_ACTION() {
		return ActionEnum.get("DELETE_MASK_ACTION");
	}

	public static ActionEnum EXPORT_MASK_ACTION() {
		return ActionEnum.get("EXPORT_MASK_ACTION");
	}

	public static ActionEnum LAMBDA_SHOW_REPORT_ACTION() {
		return ActionEnum.get("LAMBDA_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_LAMBDA_ACTION() {
		return ActionEnum.get("CREATE_LAMBDA_ACTION");
	}

	public static ActionEnum EDIT_LAMBDA_ACTION() {
		return ActionEnum.get("EDIT_LAMBDA_ACTION");
	}

	public static ActionEnum DELETE_LAMBDA_ACTION() {
		return ActionEnum.get("DELETE_LAMBDA_ACTION");
	}

	public static ActionEnum EXPORT_LAMBDA_ACTION() {
		return ActionEnum.get("EXPORT_LAMBDA_ACTION");
	}

	public static ActionEnum LAMBDA_ROUTE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("LAMBDA_ROUTE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_LAMBDA_ROUTE_ACTION() {
		return ActionEnum.get("CREATE_LAMBDA_ROUTE_ACTION");
	}

	public static ActionEnum EDIT_LAMBDA_ROUTE_ACTION() {
		return ActionEnum.get("EDIT_LAMBDA_ROUTE_ACTION");
	}

	public static ActionEnum DELETE_LAMBDA_ROUTE_ACTION() {
		return ActionEnum.get("DELETE_LAMBDA_ROUTE_ACTION");
	}

	public static ActionEnum EXPORT_LAMBDA_ROUTE_ACTION() {
		return ActionEnum.get("EXPORT_LAMBDA_ROUTE_ACTION");
	}

	public static ActionEnum LAMBDA_SERVICE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("LAMBDA_SERVICE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_LAMBDA_SERVICE_ACTION() {
		return ActionEnum.get("CREATE_LAMBDA_SERVICE_ACTION");
	}

	public static ActionEnum EDIT_LAMBDA_SERVICE_ACTION() {
		return ActionEnum.get("EDIT_LAMBDA_SERVICE_ACTION");
	}

	public static ActionEnum DELETE_LAMBDA_SERVICE_ACTION() {
		return ActionEnum.get("DELETE_LAMBDA_SERVICE_ACTION");
	}

	public static ActionEnum EXPORT_LAMBDA_SERVICE_ACTION() {
		return ActionEnum.get("EXPORT_LAMBDA_SERVICE_ACTION");
	}

	public static ActionEnum OSP_PATHWAY_SHOW_REPORT_ACTION() {
		return ActionEnum.get("OSP_PATHWAY_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("CREATE_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum EDIT_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("EDIT_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum DELETE_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("DELETE_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum EXPORT_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("EXPORT_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum FO_CABLE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("FO_CABLE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_FO_CABLE_ACTION() {
		return ActionEnum.get("CREATE_FO_CABLE_ACTION");
	}

	public static ActionEnum EDIT_FO_CABLE_ACTION() {
		return ActionEnum.get("EDIT_FO_CABLE_ACTION");
	}

	public static ActionEnum DELETE_FO_CABLE_ACTION() {
		return ActionEnum.get("DELETE_FO_CABLE_ACTION");
	}

	public static ActionEnum EXPORT_FO_CABLE_ACTION() {
		return ActionEnum.get("EXPORT_FO_CABLE_ACTION");
	}

	public static ActionEnum COAX_CABLE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("COAX_CABLE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_COAX_CABLE_ACTION() {
		return ActionEnum.get("CREATE_COAX_CABLE_ACTION");
	}

	public static ActionEnum EDIT_COAX_CABLE_ACTION() {
		return ActionEnum.get("EDIT_COAX_CABLE_ACTION");
	}

	public static ActionEnum DELETE_COAX_CABLE_ACTION() {
		return ActionEnum.get("DELETE_COAX_CABLE_ACTION");
	}

	public static ActionEnum EXPORT_COAX_CABLE_ACTION() {
		return ActionEnum.get("EXPORT_COAX_CABLE_ACTION");
	}

	public static ActionEnum RSVP_SHOW_REPORT_ACTION() {
		return ActionEnum.get("RSVP_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_RSVP_ACTION() {
		return ActionEnum.get("CREATE_RSVP_ACTION");
	}

	public static ActionEnum EDIT_RSVP_ACTION() {
		return ActionEnum.get("EDIT_RSVP_ACTION");
	}

	public static ActionEnum DELETE_RSVP_ACTION() {
		return ActionEnum.get("DELETE_RSVP_ACTION");
	}

	public static ActionEnum EXPORT_RSVP_ACTION() {
		return ActionEnum.get("EXPORT_RSVP_ACTION");
	}

	public static ActionEnum HSRP_SHOW_REPORT_ACTION() {
		return ActionEnum.get("HSRP_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_HSRP_ACTION() {
		return ActionEnum.get("CREATE_HSRP_ACTION");
	}

	public static ActionEnum EDIT_HSRP_ACTION() {
		return ActionEnum.get("EDIT_HSRP_ACTION");
	}

	public static ActionEnum DELETE_HSRP_ACTION() {
		return ActionEnum.get("DELETE_HSRP_ACTION");
	}

	public static ActionEnum EXPORT_HSRP_ACTION() {
		return ActionEnum.get("EXPORT_HSRP_ACTION");
	}

	public static ActionEnum VERSION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("VERSION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_VERSION_ACTION() {
		return ActionEnum.get("CREATE_VERSION_ACTION");
	}

	public static ActionEnum EDIT_VERSION_ACTION() {
		return ActionEnum.get("EDIT_VERSION_ACTION");
	}

	public static ActionEnum DELETE_VERSION_ACTION() {
		return ActionEnum.get("DELETE_VERSION_ACTION");
	}

	public static ActionEnum EXPORT_VERSION_ACTION() {
		return ActionEnum.get("EXPORT_VERSION_ACTION");
	}

	public static ActionEnum EMPTY_BACKUP_VERSION_ACTION() {
		return ActionEnum.get("EMPTY_BACKUP_VERSION_ACTION");
	}

	public static ActionEnum CLEAR_VERSION_ACTION() {
		return ActionEnum.get("CLEAR_VERSION_ACTION");
	}

	// Service Type under Service Catalog
	public static ActionEnum SERVICE_TYPE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SERVICE_TYPE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SERVICE_TYPE_ACTION() {
		return ActionEnum.get("CREATE_SERVICE_TYPE_ACTION");
	}

	public static ActionEnum EDIT_SERVICE_TYPE_ACTION() {
		return ActionEnum.get("EDIT_SERVICE_TYPE_ACTION");
	}

	public static ActionEnum EXPORT_SERVICE_TYPE_ACTION() {
		return ActionEnum.get("EXPORT_SERVICE_TYPE_ACTION");
	}

	public static ActionEnum DELETE_InvServiceTypeConfiguration_ACTION() {
		return ActionEnum.get("DELETE_InvServiceTypeConfiguration_ACTION");
	}

	// Service Bandwidth under Service Catalog
	public static ActionEnum SERVICE_BANDWIDTH_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SERVICE_BANDWIDTH_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SERVICE_BANDWIDTH_ACTION() {
		return ActionEnum.get("CREATE_SERVICE_BANDWIDTH_ACTION");
	}

	public static ActionEnum EDIT_SERVICE_BANDWIDTH_ACTION() {
		return ActionEnum.get("EDIT_SERVICE_BANDWIDTH_ACTION");
	}

	public static ActionEnum EXPORT_SERVICE_BANDWIDTH_ACTION() {
		return ActionEnum.get("EXPORT_SERVICE_BANDWIDTH_ACTION");
	}

	public static ActionEnum DELETE_InvServiceBandwidth_ACTION() {
		return ActionEnum.get("DELETE_InvServiceBandwidth_ACTION");
	}

	// Service Profile under Service Catalog
	public static ActionEnum SERVICE_PROFILE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SERVICE_PROFILE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_SERVICE_PROFILE_ACTION() {
		return ActionEnum.get("CREATE_SERVICE_PROFILE_ACTION");
	}

	public static ActionEnum EDIT_SERVICE_PROFILE_ACTION() {
		return ActionEnum.get("EDIT_SERVICE_PROFILE_ACTION");
	}

	public static ActionEnum EXPORT_SERVICE_PROFILE_ACTION() {
		return ActionEnum.get("EXPORT_SERVICE_PROFILE_ACTION");
	}

	public static ActionEnum ACTIVE_DEACTIVE_SERVICE_PROFILE_ACTION() {
		return ActionEnum.get("ACTIVE_DEACTIVE_SERVICE_PROFILE_ACTION");
	}

	public static ActionEnum DELETE_FixedLineDataServiceProfile_ACTION() {
		return ActionEnum.get("DELETE_FixedLineDataServiceProfile_ACTION");
	}

	// Dot1Q Vlan Management under Custom Vlan Management
	public static ActionEnum DOT1Q_VLAN_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DOT1Q_VLAN_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_DOT1Q_VLAN_ACTION() {
		return ActionEnum.get("CREATE_DOT1Q_VLAN_ACTION");
	}

	public static ActionEnum EDIT_DOT1Q_VLAN_ACTION() {
		return ActionEnum.get("EDIT_DOT1Q_VLAN_ACTION");
	}

	public static ActionEnum EXPORT_DOT1Q_VLAN_ACTION() {
		return ActionEnum.get("EXPORT_DOT1Q_VLAN_ACTION");
	}

	public static ActionEnum ACTIVE_DEACTIVE_DOT1Q_VLAN_ACTION() {
		return ActionEnum.get("ACTIVE_DEACTIVE_DOT1Q_VLAN_ACTION");
	}

	public static ActionEnum DELETE_InvDot1QVlan_ACTION() {
		return ActionEnum.get("DELETE_InvDot1QVlan_ACTION");
	}

	// QinQ Vlan P2P / ILL Service under Custom Vlan Management
	public static ActionEnum QINQ_P2P_OUTER_VLAN_SHOW_REPORT_ACTION() {
		return ActionEnum.get("QINQ_P2P_OUTER_VLAN_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_QINQ_P2P_OUTER_VLAN_ACTION() {
		return ActionEnum.get("CREATE_QINQ_P2P_OUTER_VLAN_ACTION");
	}

	public static ActionEnum EDIT_QINQ_P2P_OUTER_VLAN_ACTION() {
		return ActionEnum.get("EDIT_QINQ_P2P_OUTER_VLAN_ACTION");
	}

	public static ActionEnum EXPORT_QINQ_P2P_OUTER_VLAN_ACTION() {
		return ActionEnum.get("EXPORT_QINQ_P2P_OUTER_VLAN_ACTION");
	}

	public static ActionEnum ACTIVE_DEACTIVE_QINQ_P2P_OUTER_VLAN_ACTION() {
		return ActionEnum.get("ACTIVE_DEACTIVE_QINQ_P2P_OUTER_VLAN_ACTION");
	}

	public static ActionEnum DELETE_InvQinQP2PIllVlan_ACTION() {
		return ActionEnum.get("DELETE_InvQinQP2PIllVlan_ACTION");
	}

	// QinQ Vlan MPLS Service under Custom Vlan Management
	public static ActionEnum QINQ_MPLS_VLAN_SHOW_REPORT_ACTION() {
		return ActionEnum.get("QINQ_MPLS_VLAN_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_QINQ_MPLS_VLAN_ACTION() {
		return ActionEnum.get("CREATE_QINQ_MPLS_VLAN_ACTION");
	}

	public static ActionEnum EDIT_QINQ_MPLS_VLAN_ACTION() {
		return ActionEnum.get("EDIT_QINQ_MPLS_VLAN_ACTION");
	}

	public static ActionEnum EXPORT_QINQ_MPLS_VLAN_ACTION() {
		return ActionEnum.get("EXPORT_QINQ_MPLS_VLAN_ACTION");
	}

	public static ActionEnum ACTIVE_DEACTIVE_QINQ_MPLS_VLAN_ACTION() {
		return ActionEnum.get("ACTIVE_DEACTIVE_QINQ_MPLS_VLAN_ACTION");
	}

	public static ActionEnum DELETE_InvQinQMplsVlan_ACTION() {
		return ActionEnum.get("DELETE_InvQinQMplsVlan_ACTION");
	}

	// Added to Site
	public static ActionEnum SITE_ELEMENT_ACTION() {
		return ActionEnum.get("SITE_ELEMENT_ACTION");
	}

	public static ActionEnum SITE_MISCELLANEOUS_ACTION() {
		return ActionEnum.get("SITE_MISCELLANEOUS_ACTION");
	}

	public static ActionEnum SITE_CONNECTED_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("SITE_CONNECTED_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum SITE_CONNECTED_TRANSMISSION_LINK_REPORT_ACTION() {
		return ActionEnum.get("SITE_CONNECTED_TRANSMISSION_LINK_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SITE_CONNECTED_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("EXPORT_SITE_CONNECTED_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum SITE_COMPONENT_ACTION() {
		return ActionEnum.get("SITE_COMPONENT_ACTION");
	}

	public static ActionEnum SITE_COMPONENT_REPORT_ACTION() {
		return ActionEnum.get("SITE_COMPONENT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SITE_COMPONENT_ACTION() {
		return ActionEnum.get("EXPORT_SITE_COMPONENT_ACTION");
	}

	public static ActionEnum SITE_INVENTORY_ACTION() {
		return ActionEnum.get("SITE_INVENTORY_ACTION");
	}

	public static ActionEnum SITE_INVENTORY_REPORT_ACTION() {
		return ActionEnum.get("SITE_INVENTORY_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SITE_INVENTORY_ACTION() {
		return ActionEnum.get("EXPORT_SITE_INVENTORY_ACTION");
	}

	public static ActionEnum SITE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("SITE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SITE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("SITE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_SITE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_SITE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_SITE_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_SITE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_SITE_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SITE_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SITE_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_SITE_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_SITE_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_SITE_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_SITE_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_SITE_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_SITE_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_SITE_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_SITE_ACTION");
	}

	// Added to Zone
	public static ActionEnum ZONE_ELEMENT_ACTION() {
		return ActionEnum.get("ZONE_ELEMENT_ACTION");
	}

	public static ActionEnum ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ZONE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ZONE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ZONE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	// Added to Passive Node
	public static ActionEnum PASSIVE_NODE_ELEMENT_ACTION() {
		return ActionEnum.get("PASSIVE_NODE_ELEMENT_ACTION");
	}

	public static ActionEnum PASSIVE_NODE_ATTRIBUTE_ACTION() {
		return ActionEnum.get("PASSIVE_NODE_ATTRIBUTE_ACTION");
	}

	public static ActionEnum PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_NODE_ACTION");
	}

	// Added to Passive Catalog
	public static ActionEnum PASSIVE_CATALOG_ELEMENT_ACTION() {
		return ActionEnum.get("PASSIVE_CATALOG_ELEMENT_ACTION");
	}

	public static ActionEnum PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_PASSIVE_CATALOG_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_PASSIVE_CATALOG_ACTION");
	}

	// Added to ONT
	public static ActionEnum ONT_ELEMENT_ACTION() {
		return ActionEnum.get("ONT_ELEMENT_ACTION");
	}

	public static ActionEnum ONT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ONT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ONT_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ONT_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ONT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ONT_CONNECTION_ACTION() {
		return ActionEnum.get("ONT_CONNECTION_ACTION");
	}

	public static ActionEnum ONT_CONNECTION_REPORT_ACTION() {
		return ActionEnum.get("ONT_CONNECTION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_CONNECTION_ACTION() {
		return ActionEnum.get("EXPORT_ONT_CONNECTION_ACTION");
	}

	public static ActionEnum ONT_INVENTORY_ACTION() {
		return ActionEnum.get("ONT_INVENTORY_ACTION");
	}

	public static ActionEnum ONT_INVENTORY_REPORT_ACTION() {
		return ActionEnum.get("ONT_INVENTORY_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_INVENTORY_ACTION() {
		return ActionEnum.get("EXPORT_ONT_INVENTORY_ACTION");
	}

	public static ActionEnum ONT_IP_CONFIGURATION_ACTION() {
		return ActionEnum.get("ONT_IP_CONFIGURATION_ACTION");
	}

	public static ActionEnum ONT_IP_CONFIGURATION_V4_REPORT_ACTION() {
		return ActionEnum.get("ONT_IP_CONFIGURATION_V4_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_IP_CONFIGURATION_V4_ACTION() {
		return ActionEnum.get("EXPORT_ONT_IP_CONFIGURATION_V4_ACTION");
	}

	public static ActionEnum ONT_IP_CONFIGURATION_V6_REPORT_ACTION() {
		return ActionEnum.get("ONT_IP_CONFIGURATION_V6_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_IP_CONFIGURATION_V6_ACTION() {
		return ActionEnum.get("EXPORT_ONT_IP_CONFIGURATION_V6_ACTION");
	}

	public static ActionEnum ONT_VLAN_ACTION() {
		return ActionEnum.get("ONT_VLAN_ACTION");
	}

	public static ActionEnum ONT_VLAN_REPORT_ACTION() {
		return ActionEnum.get("ONT_VLAN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ONT_VLAN_ACTION() {
		return ActionEnum.get("EXPORT_ONT_VLAN_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_ONT_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_ONT_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_ONT_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_ONT_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ONT_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ONT_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_ONT_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_ONT_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_ONT_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_ONT_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_ONT_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_ONT_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_ONT_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_ONT_ACTION");
	}

	// Added to ONT
	public static ActionEnum OPTICAL_SPLITTER_ELEMENT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_ELEMENT_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_OPTICAL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_CONNECTION_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_CONNECTION_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_CONNECTION_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_CONNECTION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_CONNECTION_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_CONNECTION_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_INVENTORY_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_INVENTORY_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_INVENTORY_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_INVENTORY_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_INVENTORY_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_INVENTORY_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_IP_CONFIGURATION_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_IP_CONFIGURATION_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_IP_CONFIGURATION_V4_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_IP_CONFIGURATION_V4_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V4_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V4_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_IP_CONFIGURATION_V6_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_IP_CONFIGURATION_V6_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V6_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_IP_CONFIGURATION_V6_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_VLAN_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_VLAN_ACTION");
	}

	public static ActionEnum OPTICAL_SPLITTER_VLAN_REPORT_ACTION() {
		return ActionEnum.get("OPTICAL_SPLITTER_VLAN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OPTICAL_SPLITTER_VLAN_ACTION() {
		return ActionEnum.get("EXPORT_OPTICAL_SPLITTER_VLAN_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_OPTICAL_SPLITTER_ACTION");
	}

	// Added to Copper Distribution Frame
	public static ActionEnum COPPER_DISTRIBUTION_FRAME_ELEMENT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_ELEMENT_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_COPPER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_CABINET_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_CABINET_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CABINET_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EXPORT_CABINET_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum CREATE_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("CREATE_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum EDIT_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("EDIT_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum DELETE_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("DELETE_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_MAGAZINE_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_MAGAZINE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MAGAZINE_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EXPORT_MAGAZINE_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum CREATE_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("CREATE_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum EDIT_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("EDIT_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum DELETE_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("DELETE_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum CREATE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("CREATE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum EDIT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("EDIT_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum DELETE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("DELETE_COPPER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	// Added to Fiber Distribution Frame
	public static ActionEnum FIBER_DISTRIBUTION_FRAME_ELEMENT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_ELEMENT_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_FIBER_DISTRIBUTION_FRAME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_CABINET_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_CABINET_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_FIBER_DISTRIBUTION_FRAME_ON_CABINET_ACTION() {
		return ActionEnum.get("EXPORT_FIBER_DISTRIBUTION_FRAME_ON_CABINET_ACTION");
	}

	public static ActionEnum CREATE_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("CREATE_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum EDIT_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("EDIT_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum DELETE_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("DELETE_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_MAGAZINE_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_MAGAZINE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("EXPORT_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum CREATE_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("CREATE_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum EDIT_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("EDIT_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum DELETE_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAM_ACTION() {
		return ActionEnum.get("DELETE_MAGAZINE_ON_FIBER_DISTRIBUTION_FRAM_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("EXPORT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum CREATE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("CREATE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum EDIT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("EDIT_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum DELETE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("DELETE_FIBER_DISTRIBUTION_FRAME_OSP_CONNECTION_ACTION");
	}

	// Added to XDSL Splitter
	public static ActionEnum XDSL_SPLITTER_ELEMENT_ACTION() {
		return ActionEnum.get("XDSL_SPLITTER_ELEMENT_ACTION");
	}

	public static ActionEnum XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_XDSL_SPLITTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("CONNECTION_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum CONNECTION_ON_XDSL_SPLITTER_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_XDSL_SPLITTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum INVENTORY_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("INVENTORY_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum INVENTORY_ON_XDSL_SPLITTER_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_XDSL_SPLITTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum VLAN_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("VLAN_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum VLAN_ON_XDSL_SPLITTER_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_XDSL_SPLITTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_SPLITTER_ACTION");
	}

	// Added to XDSL Box
	public static ActionEnum XDSL_BOX_ELEMENT_ACTION() {
		return ActionEnum.get("XDSL_BOX_ELEMENT_ACTION");
	}

	public static ActionEnum XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_XDSL_BOX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("CONNECTION_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum CONNECTION_ON_XDSL_BOX_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_XDSL_BOX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum INVENTORY_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("INVENTORY_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum INVENTORY_ON_XDSL_BOX_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_XDSL_BOX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_XDSL_BOX_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_XDSL_BOX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_XDSL_BOX_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_XDSL_BOX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum VLAN_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("VLAN_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum VLAN_ON_XDSL_BOX_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_XDSL_BOX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_XDSL_BOX_ACTION");
	}

	// Added to ATM Switch
	public static ActionEnum ATM_SWITCH_ELEMENT_ACTION() {
		return ActionEnum.get("ATM_SWITCH_ELEMENT_ACTION");
	}

	public static ActionEnum ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ATM_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ATM_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ATM_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ATM_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ATM_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_ATM_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_ATM_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_ATM_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_ATM_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum VLAN_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("VLAN_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum VLAN_ON_ATM_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_ATM_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_ATM_SWITCH_ACTION");
	}

	// Added to Smart Extension
	public static ActionEnum SMART_EXTENSION_ELEMENT_ACTION() {
		return ActionEnum.get("SMART_EXTENSION_ELEMENT_ACTION");
	}

	public static ActionEnum SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_SMART_EXTENSION_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SMART_EXTENSION_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SMART_EXTENSION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SMART_EXTENSION_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SMART_EXTENSION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_SMART_EXTENSION_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_SMART_EXTENSION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_SMART_EXTENSION_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_SMART_EXTENSION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum VLAN_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("VLAN_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum VLAN_ON_SMART_EXTENSION_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_SMART_EXTENSION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_SMART_EXTENSION_ACTION");
	}

	// Added to Dxx
	public static ActionEnum DXX_ELEMENT_ACTION() {
		return ActionEnum.get("DXX_ELEMENT_ACTION");
	}

	public static ActionEnum DXX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DXX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DXX_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("DXX_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_DXX_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_DXX_ACTION() {
		return ActionEnum.get("CONNECTION_ON_DXX_ACTION");
	}

	public static ActionEnum CONNECTION_ON_DXX_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_DXX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_DXX_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_DXX_ACTION");
	}

	public static ActionEnum INVENTORY_ON_DXX_ACTION() {
		return ActionEnum.get("INVENTORY_ON_DXX_ACTION");
	}

	public static ActionEnum INVENTORY_ON_DXX_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_DXX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_DXX_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_DXX_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_DXX_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_DXX_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_DXX_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_DXX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_DXX_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_DXX_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_DXX_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_DXX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_DXX_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_DXX_ACTION");
	}

	public static ActionEnum VLAN_ON_DXX_ACTION() {
		return ActionEnum.get("VLAN_ON_DXX_ACTION");
	}

	public static ActionEnum VLAN_ON_DXX_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_DXX_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_DXX_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_DXX_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_DXX_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_DXX_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_DXX_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_DXX_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_DXX_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_DXX_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_DXX_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_DXX_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_DXX_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_DXX_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_DXX_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_DXX_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_DXX_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_DXX_ACTION");
	}

	// Added to IP/MISC Traffic
	public static ActionEnum IP_MISC_TRAFFIC_ELEMENT_ACTION() {
		return ActionEnum.get("IP_MISC_TRAFFIC_ELEMENT_ACTION");
	}

	public static ActionEnum IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_IP_MISC_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("CONNECTION_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum CONNECTION_ON_IP_MISC_TRAFFIC_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_IP_MISC_TRAFFIC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("INVENTORY_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_IP_MISC_TRAFFIC_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_IP_MISC_TRAFFIC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum VLAN_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("VLAN_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum VLAN_ON_IP_MISC_TRAFFIC_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_IP_MISC_TRAFFIC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_IP_MISC_TRAFFIC_ACTION");
	}

	// Added to Repeater
	public static ActionEnum REPEATER_ELEMENT_ACTION() {
		return ActionEnum.get("REPEATER_ELEMENT_ACTION");
	}

	public static ActionEnum REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum REPEATER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("REPEATER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_REPEATER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	// Added to Logical Interface

	public static ActionEnum LOOPBACK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("LOOPBACK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum LOOPBACK_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("LOOPBACK_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_LOOPBACK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_LOOPBACK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum ETHERNET_TRUNK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("ETHERNET_TRUNK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum ETHERNET_TRUNK_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("ETHERNET_TRUNK_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ETHERNET_TRUNK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_ETHERNET_TRUNK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum VIRTUAL_ETHERNET_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("VIRTUAL_ETHERNET_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum VIRTUAL_ETHERNET_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("VIRTUAL_ETHERNET_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VIRTUAL_ETHERNET_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_VIRTUAL_ETHERNET_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum TUNNEL_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("TUNNEL_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum TUNNEL_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("TUNNEL_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TUNNEL_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_TUNNEL_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum LAG_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("LAG_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum LAG_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("LAG_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_LAG_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_LAG_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum SERVICE_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("SERVICE_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum SERVICE_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("SERVICE_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SERVICE_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_SERVICE_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum VLAN_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("VLAN_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum VLAN_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("VLAN_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum IP_TRUNK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("IP_TRUNK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum IP_TRUNK_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("IP_TRUNK_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_TRUNK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_IP_TRUNK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum MP_GROUP_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("MP_GROUP_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum MP_GROUP_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("MP_GROUP_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MP_GROUP_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_MP_GROUP_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum RING_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("RING_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum RING_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("RING_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_RING_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_RING_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum SYSTEM_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("SYSTEM_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum SYSTEM_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("SYSTEM_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SYSTEM_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_SYSTEM_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_BRIDGE_DOMAIN_INTERFACE_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum GLOBAL_MP_GROUP_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("GLOBAL_MP_GROUP_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum GLOBAL_MP_GROUP_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("GLOBAL_MP_GROUP_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_GLOBAL_MP_GROUP_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_GLOBAL_MP_GROUP_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum CPOS_TRUNK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("CPOS_TRUNK_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum CPOS_TRUNK_LOGICAL_INTERFACE_REPORT_ACTION() {
		return ActionEnum.get("CPOS_TRUNK_LOGICAL_INTERFACE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CPOS_TRUNK_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_CPOS_TRUNK_LOGICAL_INTERFACE_ACTION");
	}

	// Added to Customers Management
	public static ActionEnum CUSTOMERS_MANAGEMENT_ELEMENT_ACTION() {
		return ActionEnum.get("CUSTOMERS_MANAGEMENT_ELEMENT_ACTION");
	}

	// Added to IP Address Management
	public static ActionEnum IP_SEARCH_V4_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("IP_SEARCH_V4_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum IP_SEARCH_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("IP_SEARCH_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum IP_DATA_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_DATA_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_IP_DATA_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvIPData_ACTION() {
		return ActionEnum.get("DELETE_InvIPData_ACTION");
	}

	public static ActionEnum IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvIPDataV6_ACTION() {
		return ActionEnum.get("DELETE_InvIPDataV6_ACTION");
	}

	public static ActionEnum IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_IP_RANGE_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvIPRange_ACTION() {
		return ActionEnum.get("DELETE_InvIPRange_ACTION");
	}

	public static ActionEnum NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvNgooss_ACTION() {
		return ActionEnum.get("DELETE_InvNgooss_ACTION");
	}

	public static ActionEnum ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum ADSL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ADSL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_ADSL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvAdsl_ACTION() {
		return ActionEnum.get("DELETE_InvAdsl_ACTION");
	}

	public static ActionEnum ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum ILL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ILL_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_ILL_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvIll_ACTION() {
		return ActionEnum.get("DELETE_InvIll_ACTION");
	}

	public static ActionEnum PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvIpPrefix_ACTION() {
		return ActionEnum.get("DELETE_InvIpPrefix_ACTION");
	}

	public static ActionEnum DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum CREATE_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("CREATE_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum EDIT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION() {
		return ActionEnum.get("EDIT_DHCP_IP_ON_IP_ADDRESS_MANAGEMENT_ACTION");
	}

	public static ActionEnum DELETE_InvDhcpIp_ACTION() {
		return ActionEnum.get("DELETE_InvDhcpIp_ACTION");
	}

	// Added to Internal Link
	public static ActionEnum INTERNAL_LINK_ELEMENT_ACTION() {
		return ActionEnum.get("INTERNAL_LINK_ELEMENT_ACTION");
	}

	public static ActionEnum INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_INTERNAL_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum INTERNAL_LINK_PORT_ASSOCIATIONS_ACTION() {
		return ActionEnum.get("INTERNAL_LINK_PORT_ASSOCIATIONS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_INTERNAL_LINK_ACTION");
	}

	// Added to BTS
	public static ActionEnum BTS_ELEMENT_ACTION() {
		return ActionEnum.get("BTS_ELEMENT_ACTION");
	}

	public static ActionEnum BTS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("BTS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum BTS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("BTS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_BTS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_BTS_ACTION() {
		return ActionEnum.get("CONNECTION_ON_BTS_ACTION");
	}

	public static ActionEnum CONNECTION_ON_BTS_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_BTS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_BTS_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_BTS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_BTS_ACTION() {
		return ActionEnum.get("INVENTORY_ON_BTS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_BTS_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_BTS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_BTS_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_BTS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_BTS_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_BTS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_BTS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_BTS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_BTS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_BTS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_BTS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_BTS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_BTS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_BTS_ACTION");
	}

	public static ActionEnum VLAN_ON_BTS_ACTION() {
		return ActionEnum.get("VLAN_ON_BTS_ACTION");
	}

	public static ActionEnum VLAN_ON_BTS_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_BTS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_BTS_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_BTS_ACTION");
	}

	public static ActionEnum BTS_NETWORKING_ACTION() {
		return ActionEnum.get("BTS_NETWORKING_ACTION");
	}

	public static ActionEnum BTS_DIMENSIONING_ACTION() {
		return ActionEnum.get("BTS_DIMENSIONING_ACTION");
	}

	public static ActionEnum BTS_INTERFACES_ACTION() {
		return ActionEnum.get("BTS_INTERFACES_ACTION");
	}

	public static ActionEnum BTS_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("BTS_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BTS_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_BTS_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_BTS_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_BTS_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_BTS_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_BTS_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_BTS_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_BTS_INTERFACES_ACTION");
	}

	public static ActionEnum BTS_2G_CELL_ACTION() {
		return ActionEnum.get("BTS_2G_CELL_ACTION");
	}

	public static ActionEnum BTS_2G_CELL_REPORT_ACTION() {
		return ActionEnum.get("BTS_2G_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BTS_2G_CELL_ACTION() {
		return ActionEnum.get("EXPORT_BTS_2G_CELL_ACTION");
	}

	public static ActionEnum CREATE_BTS_2G_CELL_ACTION() {
		return ActionEnum.get("CREATE_BTS_2G_CELL_ACTION");
	}

	public static ActionEnum EDIT_BTS_2G_CELL_ACTION() {
		return ActionEnum.get("EDIT_BTS_2G_CELL_ACTION");
	}

	public static ActionEnum DELETE_BTS_2G_CELL_ACTION() {
		return ActionEnum.get("DELETE_BTS_2G_CELL_ACTION");
	}

	public static ActionEnum BTS_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("BTS_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_BTS_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_BTS_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BTS_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BTS_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_BTS_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_BTS_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_BTS_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_BTS_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_BTS_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_BTS_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_BTS_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_BTS_ACTION");
	}

	// Added to NodeB
	public static ActionEnum NODE_B_ELEMENT_ACTION() {
		return ActionEnum.get("NODE_B_ELEMENT_ACTION");
	}

	public static ActionEnum NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum NODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("NODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_NODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_NODE_B_ACTION() {
		return ActionEnum.get("CONNECTION_ON_NODE_B_ACTION");
	}

	public static ActionEnum CONNECTION_ON_NODE_B_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_NODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_NODE_B_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_NODE_B_ACTION");
	}

	public static ActionEnum INVENTORY_ON_NODE_B_ACTION() {
		return ActionEnum.get("INVENTORY_ON_NODE_B_ACTION");
	}

	public static ActionEnum INVENTORY_ON_NODE_B_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_NODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_NODE_B_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_NODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_NODE_B_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_NODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_NODE_B_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_NODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_NODE_B_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_NODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_NODE_B_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_NODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_NODE_B_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_NODE_B_ACTION");
	}

	public static ActionEnum VLAN_ON_NODE_B_ACTION() {
		return ActionEnum.get("VLAN_ON_NODE_B_ACTION");
	}

	public static ActionEnum VLAN_ON_NODE_B_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_NODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_NODE_B_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_NODE_B_ACTION");
	}

	public static ActionEnum NODE_B_NETWORKING_ACTION() {
		return ActionEnum.get("NODE_B_NETWORKING_ACTION");
	}

	public static ActionEnum NODE_B_DIMENSIONING_ACTION() {
		return ActionEnum.get("NODE_B_DIMENSIONING_ACTION");
	}

	public static ActionEnum NODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("NODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum NODE_B_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("NODE_B_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_NODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_NODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_NODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_NODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_NODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_NODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_NODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_NODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum NODE_B_3G_CELL_ACTION() {
		return ActionEnum.get("NODE_B_3G_CELL_ACTION");
	}

	public static ActionEnum NODE_B_3G_CELL_REPORT_ACTION() {
		return ActionEnum.get("NODE_B_3G_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_NODE_B_3G_CELL_ACTION() {
		return ActionEnum.get("EXPORT_NODE_B_3G_CELL_ACTION");
	}

	public static ActionEnum CREATE_NODE_B_3G_CELL_ACTION() {
		return ActionEnum.get("CREATE_NODE_B_3G_CELL_ACTION");
	}

	public static ActionEnum EDIT_NODE_B_3G_CELL_ACTION() {
		return ActionEnum.get("EDIT_NODE_B_3G_CELL_ACTION");
	}

	public static ActionEnum DELETE_NODE_B_3G_CELL_ACTION() {
		return ActionEnum.get("DELETE_NODE_B_3G_CELL_ACTION");
	}

	public static ActionEnum NODE_B_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("NODE_B_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_NODE_B_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_NODE_B_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_NODE_B_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_NODE_B_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_NODE_B_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_NODE_B_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_NODE_B_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_NODE_B_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_NODE_B_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_NODE_B_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_NODE_B_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_NODE_B_ACTION");
	}

	// Added to ENodeB
	public static ActionEnum ENODE_B_ELEMENT_ACTION() {
		return ActionEnum.get("ENODE_B_ELEMENT_ACTION");
	}

	public static ActionEnum ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ENODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ENODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ENODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ENODE_B_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ENODE_B_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ENODE_B_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ENODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_ENODE_B_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_ENODE_B_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ENODE_B_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ENODE_B_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ENODE_B_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ENODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_ENODE_B_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_ENODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_ENODE_B_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_ENODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_ENODE_B_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_ENODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_ENODE_B_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_ENODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_ENODE_B_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_ENODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_ENODE_B_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_ENODE_B_ACTION");
	}

	public static ActionEnum VLAN_ON_ENODE_B_ACTION() {
		return ActionEnum.get("VLAN_ON_ENODE_B_ACTION");
	}

	public static ActionEnum VLAN_ON_ENODE_B_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_ENODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_ENODE_B_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_ENODE_B_ACTION");
	}

	public static ActionEnum ENODE_B_NETWORKING_ACTION() {
		return ActionEnum.get("ENODE_B_NETWORKING_ACTION");
	}

	public static ActionEnum ENODE_B_DIMENSIONING_ACTION() {
		return ActionEnum.get("ENODE_B_DIMENSIONING_ACTION");
	}

	public static ActionEnum ENODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("ENODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum ENODE_B_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("ENODE_B_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ENODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_ENODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_ENODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_ENODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_ENODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_ENODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_ENODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_ENODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum ENODE_B_4G_CELL_ACTION() {
		return ActionEnum.get("ENODE_B_4G_CELL_ACTION");
	}

	public static ActionEnum ENODE_B_4G_CELL_REPORT_ACTION() {
		return ActionEnum.get("ENODE_B_4G_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ENODE_B_4G_CELL_ACTION() {
		return ActionEnum.get("EXPORT_ENODE_B_4G_CELL_ACTION");
	}

	public static ActionEnum CREATE_ENODE_B_4G_CELL_ACTION() {
		return ActionEnum.get("CREATE_ENODE_B_4G_CELL_ACTION");
	}

	public static ActionEnum EDIT_ENODE_B_4G_CELL_ACTION() {
		return ActionEnum.get("EDIT_ENODE_B_4G_CELL_ACTION");
	}

	public static ActionEnum DELETE_ENODE_B_4G_CELL_ACTION() {
		return ActionEnum.get("DELETE_ENODE_B_4G_CELL_ACTION");
	}

	public static ActionEnum ENODE_B_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("ENODE_B_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_ENODE_B_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_ENODE_B_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_ENODE_B_ACTION");
	}

	// Added to Bsc
	public static ActionEnum BSC_ELEMENT_ACTION() {
		return ActionEnum.get("BSC_ELEMENT_ACTION");
	}

	public static ActionEnum BSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("BSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum BSC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("BSC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_BSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_BSC_ACTION() {
		return ActionEnum.get("CONNECTION_ON_BSC_ACTION");
	}

	public static ActionEnum CONNECTION_ON_BSC_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_BSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_BSC_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_BSC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_BSC_ACTION() {
		return ActionEnum.get("INVENTORY_ON_BSC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_BSC_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_BSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_BSC_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_BSC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_BSC_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_BSC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_BSC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_BSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_BSC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_BSC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_BSC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_BSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_BSC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_BSC_ACTION");
	}

	public static ActionEnum VLAN_ON_BSC_ACTION() {
		return ActionEnum.get("VLAN_ON_BSC_ACTION");
	}

	public static ActionEnum VLAN_ON_BSC_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_BSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_BSC_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_BSC_ACTION");
	}

	public static ActionEnum BSC_NETWORKING_ACTION() {
		return ActionEnum.get("BSC_NETWORKING_ACTION");
	}

	public static ActionEnum BSC_DIMENSIONING_ACTION() {
		return ActionEnum.get("BSC_DIMENSIONING_ACTION");
	}

	public static ActionEnum BSC_INTERFACES_ACTION() {
		return ActionEnum.get("BSC_INTERFACES_ACTION");
	}

	public static ActionEnum BSC_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("BSC_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BSC_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_BSC_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_BSC_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_BSC_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_BSC_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_BSC_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_BSC_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_BSC_INTERFACES_ACTION");
	}

	public static ActionEnum BSC_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("BSC_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_BSC_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_BSC_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BSC_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_BSC_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_BSC_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_BSC_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_BSC_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_BSC_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_BSC_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_BSC_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_BSC_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_BSC_ACTION");
	}

	// Added to Ran_Bs
	public static ActionEnum RAN_BS_ELEMENT_ACTION() {
		return ActionEnum.get("RAN_BS_ELEMENT_ACTION");
	}

	public static ActionEnum RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum RAN_BS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("RAN_BS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_RAN_BS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum VLAN_ON_RAN_BS_ACTION() {
		return ActionEnum.get("VLAN_ON_RAN_BS_ACTION");
	}

	public static ActionEnum VLAN_ON_RAN_BS_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_RAN_BS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_RAN_BS_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_RAN_BS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_RAN_BS_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_RAN_BS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_RAN_BS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_RAN_BS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_RAN_BS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_RAN_BS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_RAN_BS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_RAN_BS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_RAN_BS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_RAN_BS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_RAN_BS_ACTION() {
		return ActionEnum.get("INVENTORY_ON_RAN_BS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_RAN_BS_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_RAN_BS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_RAN_BS_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_RAN_BS_ACTION");
	}

	public static ActionEnum CONNECTION_ON_RAN_BS_ACTION() {
		return ActionEnum.get("CONNECTION_ON_RAN_BS_ACTION");
	}

	public static ActionEnum CONNECTION_ON_RAN_BS_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_RAN_BS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_RAN_BS_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_RAN_BS_ACTION");
	}

	public static ActionEnum RAN_BS_NETWORKING_ACTION() {
		return ActionEnum.get("RAN_BS_NETWORKING_ACTION");
	}

	public static ActionEnum RAN_BS_DIMENSIONING_ACTION() {
		return ActionEnum.get("RAN_BS_DIMENSIONING_ACTION");
	}

	public static ActionEnum RAN_BS_INTERFACES_ACTION() {
		return ActionEnum.get("RAN_BS_INTERFACES_ACTION");
	}

	public static ActionEnum RAN_BS_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("RAN_BS_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_RAN_BS_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_RAN_BS_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_RAN_BS_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_RAN_BS_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_RAN_BS_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_RAN_BS_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_RAN_BS_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_RAN_BS_INTERFACES_ACTION");
	}

	public static ActionEnum RAN_BS_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("RAN_BS_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_RAN_BS_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_RAN_BS_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_RAN_BS_ACTION");
	}

	// Added to Rnc
	public static ActionEnum RNC_ELEMENT_ACTION() {
		return ActionEnum.get("RNC_ELEMENT_ACTION");
	}

	public static ActionEnum CONNECTION_ON_RNC_ACTION() {
		return ActionEnum.get("CONNECTION_ON_RNC_ACTION");
	}

	public static ActionEnum CONNECTION_ON_RNC_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_RNC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_RNC_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_RNC_ACTION");
	}

	public static ActionEnum RNC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("RNC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum RNC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("RNC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_RNC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum INVENTORY_ON_RNC_ACTION() {
		return ActionEnum.get("INVENTORY_ON_RNC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_RNC_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_RNC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_RNC_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_RNC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_RNC_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_RNC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_RNC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_RNC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_RNC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_RNC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_RNC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_RNC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_RNC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_RNC_ACTION");
	}

	public static ActionEnum VLAN_ON_RNC_ACTION() {
		return ActionEnum.get("VLAN_ON_RNC_ACTION");
	}

	public static ActionEnum VLAN_ON_RNC_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_RNC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_RNC_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_RNC_ACTION");
	}

	public static ActionEnum RNC_NETWORKING_ACTION() {
		return ActionEnum.get("RNC_NETWORKING_ACTION");
	}

	public static ActionEnum RNC_DIMENSIONING_ACTION() {
		return ActionEnum.get("RNC_DIMENSIONING_ACTION");
	}

	public static ActionEnum RNC_INTERFACES_ACTION() {
		return ActionEnum.get("RNC_INTERFACES_ACTION");
	}

	public static ActionEnum RNC_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("RNC_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_RNC_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_RNC_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_RNC_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_RNC_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_RNC_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_RNC_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_RNC_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_RNC_INTERFACES_ACTION");
	}

	public static ActionEnum RNC_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("RNC_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_RNC_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_RNC_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RNC_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_RNC_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_RNC_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_RNC_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_RNC_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_RNC_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_RNC_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_RNC_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_RNC_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_RNC_ACTION");
	}

	// Added to SRan Controller
	public static ActionEnum SRAN_CONTROLLER_ELEMENT_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_ELEMENT_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_SRAN_CONTROLLER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SRAN_CONTROLLER_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SRAN_CONTROLLER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SRAN_CONTROLLER_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SRAN_CONTROLLER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum VLAN_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("VLAN_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum VLAN_ON_SRAN_CONTROLLER_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_SRAN_CONTROLLER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_NETWORKING_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_NETWORKING_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_DIMENSIONING_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_DIMENSIONING_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_INTERFACES_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_INTERFACES_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SRAN_CONTROLLER_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_SRAN_CONTROLLER_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_SRAN_CONTROLLER_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_SRAN_CONTROLLER_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_SRAN_CONTROLLER_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_SRAN_CONTROLLER_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_SRAN_CONTROLLER_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_SRAN_CONTROLLER_INTERFACES_ACTION");
	}

	public static ActionEnum SRAN_CONTROLLER_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("SRAN_CONTROLLER_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_SRAN_CONTROLLER_ACTION");
	}

	// Added to GNodeB
	public static ActionEnum GNODE_B_ELEMENT_ACTION() {
		return ActionEnum.get("GNODE_B_ELEMENT_ACTION");
	}

	public static ActionEnum GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum GNODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("GNODE_B_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_GNODE_B_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_GNODE_B_ACTION() {
		return ActionEnum.get("CONNECTION_ON_GNODE_B_ACTION");
	}

	public static ActionEnum CONNECTION_ON_GNODE_B_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_GNODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_GNODE_B_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_GNODE_B_ACTION");
	}

	public static ActionEnum INVENTORY_ON_GNODE_B_ACTION() {
		return ActionEnum.get("INVENTORY_ON_GNODE_B_ACTION");
	}

	public static ActionEnum INVENTORY_ON_GNODE_B_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_GNODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_GNODE_B_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_GNODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_GNODE_B_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_GNODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_GNODE_B_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_GNODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_GNODE_B_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_GNODE_B_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_GNODE_B_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_GNODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_GNODE_B_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_GNODE_B_ACTION");
	}

	public static ActionEnum VLAN_ON_GNODE_B_ACTION() {
		return ActionEnum.get("VLAN_ON_GNODE_B_ACTION");
	}

	public static ActionEnum VLAN_ON_GNODE_B_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_GNODE_B_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_GNODE_B_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_GNODE_B_ACTION");
	}

	public static ActionEnum GNODE_B_NETWORKING_ACTION() {
		return ActionEnum.get("GNODE_B_NETWORKING_ACTION");
	}

	public static ActionEnum GNODE_B_DIMENSIONING_ACTION() {
		return ActionEnum.get("GNODE_B_DIMENSIONING_ACTION");
	}

	public static ActionEnum GNODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("GNODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum GNODE_B_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("GNODE_B_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_GNODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_GNODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_GNODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_GNODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_GNODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_GNODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_GNODE_B_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_GNODE_B_INTERFACES_ACTION");
	}

	public static ActionEnum GNODE_B_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("GNODE_B_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_GNODE_B_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_GNODE_B_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_GNODE_B_ACTION");
	}

	// Added to 2G Lac
	public static ActionEnum TWOG_LAC_ELEMENT_ACTION() {
		return ActionEnum.get("TWOG_LAC_ELEMENT_ACTION");
	}

	public static ActionEnum TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TWOG_LAC_GSM_CELL_ACTION() {
		return ActionEnum.get("TWOG_LAC_GSM_CELL_ACTION");
	}

	public static ActionEnum TWOG_LAC_GSM_CELL_REPORT_ACTION() {
		return ActionEnum.get("TWOG_LAC_GSM_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TWOG_LAC_GSM_CELL_ACTION() {
		return ActionEnum.get("EXPORT_TWOG_LAC_GSM_CELL_ACTION");
	}

	public static ActionEnum CREATE_TWOG_LAC_GSM_CELL_ACTION() {
		return ActionEnum.get("CREATE_TWOG_LAC_GSM_CELL_ACTION");
	}

	public static ActionEnum EDIT_TWOG_LAC_GSM_CELL_ACTION() {
		return ActionEnum.get("EDIT_TWOG_LAC_GSM_CELL_ACTION");
	}

	public static ActionEnum DELETE_TWOG_LAC_GSM_CELL_ACTION() {
		return ActionEnum.get("DELETE_TWOG_LAC_GSM_CELL_ACTION");
	}

	// Added to 3G Lac
	public static ActionEnum THREEG_LAC_ELEMENT_ACTION() {
		return ActionEnum.get("THREEG_LAC_ELEMENT_ACTION");
	}

	public static ActionEnum THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_THREEG_LAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum THREEG_LAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("THREEG_LAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum THREEG_LAC_THREEG_CELL_REPORT_ACTION() {
		return ActionEnum.get("THREEG_LAC_THREEG_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_LAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_LAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum CREATE_THREEG_LAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("CREATE_THREEG_LAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum EDIT_THREEG_LAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("EDIT_THREEG_LAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum DELETE_THREEG_LAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("DELETE_THREEG_LAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum THREEG_LAC_SAC_ACTION() {
		return ActionEnum.get("THREEG_LAC_SAC_ACTION");
	}

	public static ActionEnum THREEG_LAC_SAC_REPORT_ACTION() {
		return ActionEnum.get("THREEG_LAC_SAC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_LAC_SAC_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_LAC_SAC_ACTION");
	}

	public static ActionEnum CREATE_THREEG_LAC_SAC_ACTION() {
		return ActionEnum.get("CREATE_THREEG_LAC_SAC_ACTION");
	}

	public static ActionEnum EDIT_THREEG_LAC_SAC_ACTION() {
		return ActionEnum.get("EDIT_THREEG_LAC_SAC_ACTION");
	}

	public static ActionEnum DELETE_THREEG_LAC_SAC_ACTION() {
		return ActionEnum.get("DELETE_THREEG_LAC_SAC_ACTION");
	}

	// Added to 2G Rac
	public static ActionEnum TWOG_RAC_ELEMENT_ACTION() {
		return ActionEnum.get("TWOG_RAC_ELEMENT_ACTION");
	}

	public static ActionEnum TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_TWOG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TWOG_RAC_GSM_CELL_ACTION() {
		return ActionEnum.get("TWOG_RAC_GSM_CELL_ACTION");
	}

	public static ActionEnum TWOG_RAC_GSM_CELL_REPORT_ACTION() {
		return ActionEnum.get("TWOG_RAC_GSM_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TWOG_RAC_GSM_CELL_ACTION() {
		return ActionEnum.get("EXPORT_TWOG_RAC_GSM_CELL_ACTION");
	}

	public static ActionEnum CREATE_TWOG_RAC_GSM_CELL_ACTION() {
		return ActionEnum.get("CREATE_TWOG_RAC_GSM_CELL_ACTION");
	}

	public static ActionEnum EDIT_TWOG_RAC_GSM_CELL_ACTION() {
		return ActionEnum.get("EDIT_TWOG_RAC_GSM_CELL_ACTION");
	}

	public static ActionEnum DELETE_TWOG_RAC_GSM_CELL_ACTION() {
		return ActionEnum.get("DELETE_TWOG_RAC_GSM_CELL_ACTION");
	}

	// Added to 3G Rac
	public static ActionEnum THREEG_RAC_ELEMENT_ACTION() {
		return ActionEnum.get("THREEG_RAC_ELEMENT_ACTION");
	}

	public static ActionEnum THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_THREEG_RAC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum THREEG_RAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("THREEG_RAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum THREEG_RAC_THREEG_CELL_REPORT_ACTION() {
		return ActionEnum.get("THREEG_RAC_THREEG_CELL_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_RAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_RAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum CREATE_THREEG_RAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("CREATE_THREEG_RAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum EDIT_THREEG_RAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("EDIT_THREEG_RAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum DELETE_THREEG_RAC_THREEG_CELL_ACTION() {
		return ActionEnum.get("DELETE_THREEG_RAC_THREEG_CELL_ACTION");
	}

	public static ActionEnum THREEG_RAC_URA_ACTION() {
		return ActionEnum.get("THREEG_RAC_URA_ACTION");
	}

	public static ActionEnum THREEG_RAC_URA_REPORT_ACTION() {
		return ActionEnum.get("THREEG_RAC_URA_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_THREEG_RAC_URA_ACTION() {
		return ActionEnum.get("EXPORT_THREEG_RAC_URA_ACTION");
	}

	public static ActionEnum CREATE_THREEG_RAC_URA_ACTION() {
		return ActionEnum.get("CREATE_THREEG_RAC_URA_ACTION");
	}

	public static ActionEnum EDIT_THREEG_RAC_URA_ACTION() {
		return ActionEnum.get("EDIT_THREEG_RAC_URA_ACTION");
	}

	public static ActionEnum DELETE_THREEG_RAC_URA_ACTION() {
		return ActionEnum.get("DELETE_THREEG_RAC_URA_ACTION");
	}

	// Added to Tracking Area
	public static ActionEnum TRACKING_AREA_ELEMENT_ACTION() {
		return ActionEnum.get("TRACKING_AREA_ELEMENT_ACTION");
	}

	public static ActionEnum TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_TRACKING_AREA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	// Added to IDU
	public static ActionEnum IDU_ELEMENT_ACTION() {
		return ActionEnum.get("IDU_ELEMENT_ACTION");
	}

	public static ActionEnum IDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("IDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum IDU_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("IDU_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_IDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_IDU_ACTION() {
		return ActionEnum.get("CONNECTION_ON_IDU_ACTION");
	}

	public static ActionEnum CONNECTION_ON_IDU_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_IDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_IDU_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_IDU_ACTION");
	}

	public static ActionEnum INVENTORY_ON_IDU_ACTION() {
		return ActionEnum.get("INVENTORY_ON_IDU_ACTION");
	}

	public static ActionEnum INVENTORY_ON_IDU_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_IDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_IDU_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_IDU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_IDU_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_IDU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_IDU_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_IDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_IDU_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_IDU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_IDU_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_IDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_IDU_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_IDU_ACTION");
	}

	public static ActionEnum VLAN_ON_IDU_ACTION() {
		return ActionEnum.get("VLAN_ON_IDU_ACTION");
	}

	public static ActionEnum VLAN_ON_IDU_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_IDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_IDU_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_IDU_ACTION");
	}

	public static ActionEnum IDU_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("IDU_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum IDU_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("IDU_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_IDU_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_IDU_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IDU_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IDU_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_IDU_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_IDU_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_IDU_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_IDU_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_IDU_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_IDU_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_IDU_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_IDU_ACTION");
	}

	// Added to ADM
	public static ActionEnum ADM_ELEMENT_ACTION() {
		return ActionEnum.get("ADM_ELEMENT_ACTION");
	}

	public static ActionEnum ADM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ADM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ADM_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ADM_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ADM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ADM_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ADM_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ADM_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ADM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_ADM_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_ADM_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ADM_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ADM_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ADM_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ADM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_ADM_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_ADM_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_ADM_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_ADM_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_ADM_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_ADM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_ADM_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_ADM_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_ADM_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_ADM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_ADM_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_ADM_ACTION");
	}

	public static ActionEnum VLAN_ON_ADM_ACTION() {
		return ActionEnum.get("VLAN_ON_ADM_ACTION");
	}

	public static ActionEnum VLAN_ON_ADM_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_ADM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_ADM_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_ADM_ACTION");
	}

	public static ActionEnum ADM_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("ADM_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum ADM_INTERFACES_ACTION() {
		return ActionEnum.get("ADM_INTERFACES_ACTION");
	}

	public static ActionEnum ADM_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("ADM_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ADM_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_ADM_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_ADM_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_ADM_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_ADM_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_ADM_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_ADM_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_ADM_INTERFACES_ACTION");
	}

	public static ActionEnum ADM_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("ADM_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_ADM_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_ADM_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ADM_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ADM_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_ADM_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_ADM_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_ADM_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_ADM_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_ADM_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_ADM_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_ADM_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_ADM_ACTION");
	}

	// Added to Ethernet Switch
	public static ActionEnum ETHERNET_SWITCH_ELEMENT_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_ELEMENT_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ETHERNET_SWITCH_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ETHERNET_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ETHERNET_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ETHERNET_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ETHERNET_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum VLAN_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("VLAN_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum VLAN_ON_ETHERNET_SWITCH_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_ETHERNET_SWITCH_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_USED_VALN_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_USED_VALN_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_USED_VALN_REPORT_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_USED_VALN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ETHERNET_SWITCH_USED_VALN_ACTION() {
		return ActionEnum.get("EXPORT_ETHERNET_SWITCH_USED_VALN_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_RESERVED_VALN_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_RESERVED_VALN_ACTION");
	}

	public static ActionEnum ETHERNET_SWITCH_RESERVED_VALN_REPORT_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_RESERVED_VALN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ETHERNET_SWITCH_RESERVED_VALN_ACTION() {
		return ActionEnum.get("EXPORT_ETHERNET_SWITCH_RESERVED_VALN_ACTION");
	}

	// Added to VPN
	public static ActionEnum VPN_ELEMENT_ACTION() {
		return ActionEnum.get("VPN_ELEMENT_ACTION");
	}

	public static ActionEnum VPN_SITE_CONFIGURATION_ACTION() {
		return ActionEnum.get("VPN_SITE_CONFIGURATION_ACTION");
	}

	public static ActionEnum VPN_SITE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("VPN_SITE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum CREATE_VPN_SITE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_VPN_SITE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_VPN_SITE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_VPN_SITE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_VPN_SITE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_VPN_SITE_CONFIGURATION_ACTION");
	}

	public static ActionEnum VPN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("VPN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum VPN_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("VPN_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_VPN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	// Added to Core Element
	public static ActionEnum CORE_ELEMENT_ELEMENT_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_ELEMENT_ACTION");
	}

	public static ActionEnum CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_CORE_ELEMENT_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum CONNECTION_ON_CORE_ELEMENT_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_CORE_ELEMENT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum INVENTORY_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum INVENTORY_ON_CORE_ELEMENT_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_CORE_ELEMENT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_CORE_ELEMENT_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_CORE_ELEMENT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_CORE_ELEMENT_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_CORE_ELEMENT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum VLAN_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("VLAN_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum VLAN_ON_CORE_ELEMENT_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_CORE_ELEMENT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum CORE_ELEMENT_INTERFACES_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_INTERFACES_ACTION");
	}

	public static ActionEnum CORE_ELEMENT_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CORE_ELEMENT_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_CORE_ELEMENT_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_CORE_ELEMENT_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_CORE_ELEMENT_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_CORE_ELEMENT_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_CORE_ELEMENT_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_CORE_ELEMENT_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_CORE_ELEMENT_INTERFACES_ACTION");
	}

	public static ActionEnum CORE_ELEMENT_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("CORE_ELEMENT_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_CORE_ELEMENT_ACTION");
	}

	// Added to SGSN
	public static ActionEnum SGSN_ELEMENT_ACTION() {
		return ActionEnum.get("SGSN_ELEMENT_ACTION");
	}

	public static ActionEnum SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SGSN_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("SGSN_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_SGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SGSN_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SGSN_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SGSN_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_SGSN_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_SGSN_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SGSN_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SGSN_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SGSN_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_SGSN_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_SGSN_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_SGSN_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_SGSN_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_SGSN_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_SGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_SGSN_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_SGSN_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_SGSN_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_SGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_SGSN_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_SGSN_ACTION");
	}

	public static ActionEnum VLAN_ON_SGSN_ACTION() {
		return ActionEnum.get("VLAN_ON_SGSN_ACTION");
	}

	public static ActionEnum VLAN_ON_SGSN_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_SGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_SGSN_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_SGSN_ACTION");
	}

	public static ActionEnum SGSN_NETWORKING_ACTION() {
		return ActionEnum.get("SGSN_NETWORKING_ACTION");
	}

	public static ActionEnum SGSN_DIMENSIONING_ACTION() {
		return ActionEnum.get("SGSN_DIMENSIONING_ACTION");
	}

	public static ActionEnum SGSN_INTERFACES_ACTION() {
		return ActionEnum.get("SGSN_INTERFACES_ACTION");
	}

	public static ActionEnum SGSN_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("SGSN_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SGSN_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_SGSN_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_SGSN_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_SGSN_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_SGSN_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_SGSN_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_SGSN_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_SGSN_INTERFACES_ACTION");
	}

	public static ActionEnum SGSN_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("SGSN_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_SGSN_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_SGSN_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGSN_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGSN_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_SGSN_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_SGSN_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_SGSN_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_SGSN_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_SGSN_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_SGSN_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_SGSN_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_SGSN_ACTION");
	}

	// Added to MSS
	public static ActionEnum MSS_ELEMENT_ACTION() {
		return ActionEnum.get("MSS_ELEMENT_ACTION");
	}

	public static ActionEnum MSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MSS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MSS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MSS_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MSS_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MSS_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MSS_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MSS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MSS_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MSS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MSS_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MSS_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MSS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MSS_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MSS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MSS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MSS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MSS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MSS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MSS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MSS_ACTION");
	}

	public static ActionEnum VLAN_ON_MSS_ACTION() {
		return ActionEnum.get("VLAN_ON_MSS_ACTION");
	}

	public static ActionEnum VLAN_ON_MSS_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MSS_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MSS_ACTION");
	}

	public static ActionEnum MSS_NETWORKING_ACTION() {
		return ActionEnum.get("MSS_NETWORKING_ACTION");
	}

	public static ActionEnum MSS_DIMENSIONING_ACTION() {
		return ActionEnum.get("MSS_DIMENSIONING_ACTION");
	}

	public static ActionEnum MSS_INTERFACES_ACTION() {
		return ActionEnum.get("MSS_INTERFACES_ACTION");
	}

	public static ActionEnum MSS_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("MSS_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MSS_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_MSS_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_MSS_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_MSS_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_MSS_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_MSS_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_MSS_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_MSS_INTERFACES_ACTION");
	}

	public static ActionEnum MSS_MISCELLANEOUS_ACTION() {
		return ActionEnum.get("MSS_MISCELLANEOUS_ACTION");
	}

	public static ActionEnum MSS_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MSS_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MSS_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MSS_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSS_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSS_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MSS_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MSS_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MSS_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MSS_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MSS_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MSS_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MSS_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MSS_ACTION");
	}

	// Added to GGSN
	public static ActionEnum GGSN_ELEMENT_ACTION() {
		return ActionEnum.get("GGSN_ELEMENT_ACTION");
	}

	public static ActionEnum GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum GGSN_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("GGSN_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_GGSN_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_GGSN_ACTION() {
		return ActionEnum.get("CONNECTION_ON_GGSN_ACTION");
	}

	public static ActionEnum CONNECTION_ON_GGSN_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_GGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_GGSN_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_GGSN_ACTION");
	}

	public static ActionEnum INVENTORY_ON_GGSN_ACTION() {
		return ActionEnum.get("INVENTORY_ON_GGSN_ACTION");
	}

	public static ActionEnum INVENTORY_ON_GGSN_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_GGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_GGSN_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_GGSN_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_GGSN_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_GGSN_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_GGSN_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_GGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_GGSN_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_GGSN_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_GGSN_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_GGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_GGSN_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_GGSN_ACTION");
	}

	public static ActionEnum VLAN_ON_GGSN_ACTION() {
		return ActionEnum.get("VLAN_ON_GGSN_ACTION");
	}

	public static ActionEnum VLAN_ON_GGSN_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_GGSN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_GGSN_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_GGSN_ACTION");
	}

	public static ActionEnum GGSN_NETWORKING_ACTION() {
		return ActionEnum.get("GGSN_NETWORKING_ACTION");
	}

	public static ActionEnum GGSN_DIMENSIONING_ACTION() {
		return ActionEnum.get("GGSN_DIMENSIONING_ACTION");
	}

	public static ActionEnum GGSN_INTERFACES_ACTION() {
		return ActionEnum.get("GGSN_INTERFACES_ACTION");
	}

	public static ActionEnum GGSN_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("GGSN_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_GGSN_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_GGSN_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_GGSN_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_GGSN_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_GGSN_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_GGSN_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_GGSN_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_GGSN_INTERFACES_ACTION");
	}

	public static ActionEnum GGSN_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("GGSN_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_GGSN_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_GGSN_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GGSN_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_GGSN_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_GGSN_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_GGSN_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_GGSN_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_GGSN_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_GGSN_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_GGSN_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_GGSN_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_GGSN_ACTION");
	}

	// Added to SGW
	public static ActionEnum SGW_ELEMENT_ACTION() {
		return ActionEnum.get("SGW_ELEMENT_ACTION");
	}

	public static ActionEnum SGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("SGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SGW_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("SGW_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_SGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum VLAN_ON_SGW_ACTION() {
		return ActionEnum.get("VLAN_ON_SGW_ACTION");
	}

	public static ActionEnum VLAN_ON_SGW_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_SGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_SGW_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_SGW_ACTION");
	}

	public static ActionEnum SGW_INTERFACES_ACTION() {
		return ActionEnum.get("SGW_INTERFACES_ACTION");
	}

	public static ActionEnum SGW_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("SGW_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SGW_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_SGW_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_SGW_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_SGW_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_SGW_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_SGW_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_SGW_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_SGW_INTERFACES_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_SGW_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_SGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_SGW_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_SGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_SGW_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_SGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_SGW_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_SGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_SGW_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_SGW_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SGW_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SGW_ACTION");
	}

	public static ActionEnum INVENTORY_ON_SGW_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_SGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_SGW_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_SGW_ACTION");
	}

	public static ActionEnum SGW_NETWORKING_ACTION() {
		return ActionEnum.get("SGW_NETWORKING_ACTION");
	}

	public static ActionEnum SGW_DIMENSIONING_ACTION() {
		return ActionEnum.get("SGW_DIMENSIONING_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SGW_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SGW_ACTION");
	}

	public static ActionEnum CONNECTION_ON_SGW_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_SGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_SGW_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_SGW_ACTION");
	}

	public static ActionEnum SGW_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("SGW_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_SGW_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_SGW_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGW_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SGW_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_SGW_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_SGW_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_SGW_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_SGW_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_SGW_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_SGW_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_SGW_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_SGW_ACTION");
	}

	// Added to HSS
	public static ActionEnum HSS_ELEMENT_ACTION() {
		return ActionEnum.get("HSS_ELEMENT_ACTION");
	}

	public static ActionEnum HSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("HSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum HSS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("HSS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_HSS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_HSS_ACTION() {
		return ActionEnum.get("CONNECTION_ON_HSS_ACTION");
	}

	public static ActionEnum CONNECTION_ON_HSS_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_HSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_HSS_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_HSS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_HSS_ACTION() {
		return ActionEnum.get("INVENTORY_ON_HSS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_HSS_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_HSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_HSS_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_HSS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_HSS_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_HSS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_HSS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_HSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_HSS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_HSS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_HSS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_HSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_HSS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_HSS_ACTION");
	}

	public static ActionEnum VLAN_ON_HSS_ACTION() {
		return ActionEnum.get("VLAN_ON_HSS_ACTION");
	}

	public static ActionEnum VLAN_ON_HSS_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_HSS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_HSS_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_HSS_ACTION");
	}

	public static ActionEnum HSS_NETWORKING_ACTION() {
		return ActionEnum.get("HSS_NETWORKING_ACTION");
	}

	public static ActionEnum HSS_DIMENSIONING_ACTION() {
		return ActionEnum.get("HSS_DIMENSIONING_ACTION");
	}

	public static ActionEnum HSS_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("HSS_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_HSS_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_HSS_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HSS_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HSS_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_HSS_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_HSS_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_HSS_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_HSS_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_HSS_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_HSS_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_HSS_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_HSS_ACTION");
	}

	// Added to HLR
	public static ActionEnum HLR_ELEMENT_ACTION() {
		return ActionEnum.get("HLR_ELEMENT_ACTION");
	}

	public static ActionEnum HLR_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("HLR_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum HLR_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("HLR_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_HLR_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_HLR_ACTION() {
		return ActionEnum.get("CONNECTION_ON_HLR_ACTION");
	}

	public static ActionEnum CONNECTION_ON_HLR_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_HLR_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_HLR_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_HLR_ACTION");
	}

	public static ActionEnum INVENTORY_ON_HLR_ACTION() {
		return ActionEnum.get("INVENTORY_ON_HLR_ACTION");
	}

	public static ActionEnum INVENTORY_ON_HLR_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_HLR_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_HLR_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_HLR_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_HLR_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_HLR_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_HLR_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_HLR_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_HLR_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_HLR_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_HLR_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_HLR_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_HLR_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_HLR_ACTION");
	}

	public static ActionEnum VLAN_ON_HLR_ACTION() {
		return ActionEnum.get("VLAN_ON_HLR_ACTION");
	}

	public static ActionEnum VLAN_ON_HLR_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_HLR_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_HLR_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_HLR_ACTION");
	}

	public static ActionEnum HLR_NETWORKING_ACTION() {
		return ActionEnum.get("HLR_NETWORKING_ACTION");
	}

	public static ActionEnum HLR_DIMENSIONING_ACTION() {
		return ActionEnum.get("HLR_DIMENSIONING_ACTION");
	}

	public static ActionEnum HLR_INTERFACES_ACTION() {
		return ActionEnum.get("HLR_INTERFACES_ACTION");
	}

	public static ActionEnum HLR_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("HLR_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_HLR_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_HLR_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_HLR_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_HLR_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_HLR_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_HLR_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_HLR_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_HLR_INTERFACES_ACTION");
	}

	public static ActionEnum HLR_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("HLR_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_HLR_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_HLR_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HLR_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_HLR_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_HLR_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_HLR_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_HLR_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_HLR_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_HLR_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_HLR_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_HLR_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_HLR_ACTION");
	}

	// Added to Pgw
	public static ActionEnum PGW_ELEMENT_ACTION() {
		return ActionEnum.get("PGW_ELEMENT_ACTION");
	}

	public static ActionEnum PGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("PGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum PGW_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("PGW_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_PGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_PGW_ACTION() {
		return ActionEnum.get("CONNECTION_ON_PGW_ACTION");
	}

	public static ActionEnum CONNECTION_ON_PGW_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_PGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_PGW_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_PGW_ACTION");
	}

	public static ActionEnum INVENTORY_ON_PGW_ACTION() {
		return ActionEnum.get("INVENTORY_ON_PGW_ACTION");
	}

	public static ActionEnum INVENTORY_ON_PGW_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_PGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_PGW_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_PGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_PGW_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_PGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_PGW_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_PGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_PGW_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_PGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_PGW_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_PGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_PGW_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_PGW_ACTION");
	}

	public static ActionEnum VLAN_ON_PGW_ACTION() {
		return ActionEnum.get("VLAN_ON_PGW_ACTION");
	}

	public static ActionEnum VLAN_ON_PGW_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_PGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_PGW_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_PGW_ACTION");
	}

	public static ActionEnum PGW_NETWORKING_ACTION() {
		return ActionEnum.get("PGW_NETWORKING_ACTION");
	}

	public static ActionEnum PGW_DIMENSIONING_ACTION() {
		return ActionEnum.get("PGW_DIMENSIONING_ACTION");
	}

	public static ActionEnum PGW_INTERFACES_ACTION() {
		return ActionEnum.get("PGW_INTERFACES_ACTION");
	}

	public static ActionEnum PGW_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("PGW_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_PGW_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_PGW_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_PGW_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_PGW_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_PGW_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_PGW_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_PGW_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_PGW_INTERFACES_ACTION");
	}

	public static ActionEnum PGW_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("PGW_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_PGW_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_PGW_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PGW_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_PGW_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_PGW_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_PGW_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_PGW_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_PGW_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_PGW_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_PGW_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_PGW_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_PGW_ACTION");
	}

	// Added to MSC
	public static ActionEnum MSC_ELEMENT_ACTION() {
		return ActionEnum.get("MSC_ELEMENT_ACTION");
	}

	public static ActionEnum MSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MSC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MSC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MSC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MSC_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MSC_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MSC_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MSC_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MSC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MSC_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MSC_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MSC_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MSC_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MSC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MSC_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MSC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MSC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MSC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MSC_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MSC_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MSC_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MSC_ACTION");
	}

	public static ActionEnum VLAN_ON_MSC_ACTION() {
		return ActionEnum.get("VLAN_ON_MSC_ACTION");
	}

	public static ActionEnum VLAN_ON_MSC_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MSC_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MSC_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MSC_ACTION");
	}

	public static ActionEnum MSC_NETWORKING_ACTION() {
		return ActionEnum.get("MSC_NETWORKING_ACTION");
	}

	public static ActionEnum MSC_DIMENSIONING_ACTION() {
		return ActionEnum.get("MSC_DIMENSIONING_ACTION");
	}

	public static ActionEnum MSC_INTERFACES_ACTION() {
		return ActionEnum.get("MSC_INTERFACES_ACTION");
	}

	public static ActionEnum MSC_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("MSC_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MSC_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_MSC_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_MSC_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_MSC_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_MSC_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_MSC_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_MSC_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_MSC_INTERFACES_ACTION");
	}

	public static ActionEnum MSC_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MSC_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MSC_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MSC_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSC_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MSC_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MSC_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MSC_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MSC_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MSC_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MSC_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MSC_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MSC_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MSC_ACTION");
	}

	// Added to Mgw
	public static ActionEnum MGW_ELEMENT_ACTION() {
		return ActionEnum.get("MGW_ELEMENT_ACTION");
	}

	public static ActionEnum MGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MGW_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MGW_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MGW_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MGW_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MGW_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MGW_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MGW_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MGW_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MGW_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MGW_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MGW_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MGW_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MGW_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MGW_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MGW_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MGW_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MGW_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MGW_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MGW_ACTION");
	}

	public static ActionEnum VLAN_ON_MGW_ACTION() {
		return ActionEnum.get("VLAN_ON_MGW_ACTION");
	}

	public static ActionEnum VLAN_ON_MGW_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MGW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MGW_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MGW_ACTION");
	}

	public static ActionEnum MGW_NETWORKING_ACTION() {
		return ActionEnum.get("MGW_NETWORKING_ACTION");
	}

	public static ActionEnum MGW_DIMENSIONING_ACTION() {
		return ActionEnum.get("MGW_DIMENSIONING_ACTION");
	}

	public static ActionEnum MGW_INTERFACES_ACTION() {
		return ActionEnum.get("MGW_INTERFACES_ACTION");
	}

	public static ActionEnum MGW_INTERFACES_REPORT_ACTION() {
		return ActionEnum.get("MGW_INTERFACES_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MGW_INTERFACES_ACTION() {
		return ActionEnum.get("EXPORT_MGW_INTERFACES_ACTION");
	}

	public static ActionEnum CREATE_MGW_INTERFACES_ACTION() {
		return ActionEnum.get("CREATE_MGW_INTERFACES_ACTION");
	}

	public static ActionEnum EDIT_MGW_INTERFACES_ACTION() {
		return ActionEnum.get("EDIT_MGW_INTERFACES_ACTION");
	}

	public static ActionEnum DELETE_MGW_INTERFACES_ACTION() {
		return ActionEnum.get("DELETE_MGW_INTERFACES_ACTION");
	}

	public static ActionEnum MGW_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MGW_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MGW_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MGW_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MGW_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MGW_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MGW_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MGW_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MGW_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MGW_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MGW_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MGW_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MGW_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MGW_ACTION");
	}

	// Added to MME
	public static ActionEnum MME_ELEMENT_ACTION() {
		return ActionEnum.get("MME_ELEMENT_ACTION");
	}

	public static ActionEnum MME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MME_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MME_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MME_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MME_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MME_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MME_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MME_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MME_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MME_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MME_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MME_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MME_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MME_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MME_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MME_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MME_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MME_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MME_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MME_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MME_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MME_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MME_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MME_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MME_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MME_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MME_ACTION");
	}

	public static ActionEnum VLAN_ON_MME_ACTION() {
		return ActionEnum.get("VLAN_ON_MME_ACTION");
	}

	public static ActionEnum VLAN_ON_MME_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MME_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MME_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MME_ACTION");
	}

	public static ActionEnum MME_NETWORKING_ACTION() {
		return ActionEnum.get("MME_NETWORKING_ACTION");
	}

	public static ActionEnum MME_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MME_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MME_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MME_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MME_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MME_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MME_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MME_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MME_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MME_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MME_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MME_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MME_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MME_ACTION");
	}

	// Added to MFS
	public static ActionEnum MFS_ELEMENT_ACTION() {
		return ActionEnum.get("MFS_ELEMENT_ACTION");
	}

	public static ActionEnum MFS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MFS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MFS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MFS_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MFS_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MFS_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MFS_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MFS_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MFS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MFS_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MFS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MFS_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MFS_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MFS_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MFS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MFS_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MFS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MFS_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MFS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MFS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MFS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MFS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MFS_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MFS_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MFS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MFS_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MFS_ACTION");
	}

	public static ActionEnum VLAN_ON_MFS_ACTION() {
		return ActionEnum.get("VLAN_ON_MFS_ACTION");
	}

	public static ActionEnum VLAN_ON_MFS_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MFS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MFS_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MFS_ACTION");
	}

	public static ActionEnum MFS_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MFS_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MFS_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MFS_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MFS_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MFS_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MFS_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MFS_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MFS_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MFS_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MFS_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MFS_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MFS_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MFS_ACTION");
	}

	// Added to Trau
	public static ActionEnum TRAU_ELEMENT_ACTION() {
		return ActionEnum.get("TRAU_ELEMENT_ACTION");
	}

	public static ActionEnum TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TRAU_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("TRAU_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_TRAU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_TRAU_ACTION() {
		return ActionEnum.get("CONNECTION_ON_TRAU_ACTION");
	}

	public static ActionEnum CONNECTION_ON_TRAU_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_TRAU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_TRAU_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_TRAU_ACTION");
	}

	public static ActionEnum INVENTORY_ON_TRAU_ACTION() {
		return ActionEnum.get("INVENTORY_ON_TRAU_ACTION");
	}

	public static ActionEnum INVENTORY_ON_TRAU_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_TRAU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_TRAU_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_TRAU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_TRAU_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_TRAU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_TRAU_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_TRAU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_TRAU_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_TRAU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_TRAU_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_TRAU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_TRAU_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_TRAU_ACTION");
	}

	public static ActionEnum VLAN_ON_TRAU_ACTION() {
		return ActionEnum.get("VLAN_ON_TRAU_ACTION");
	}

	public static ActionEnum VLAN_ON_TRAU_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_TRAU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_TRAU_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_TRAU_ACTION");
	}

	public static ActionEnum TRAU_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("TRAU_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_TRAU_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_TRAU_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_TRAU_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_TRAU_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_TRAU_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_TRAU_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_TRAU_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_TRAU_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_ACTION");
	}

	// Added to IPCLK
	public static ActionEnum IPCLK_ELEMENT_ACTION() {
		return ActionEnum.get("IPCLK_ELEMENT_ACTION");
	}

	public static ActionEnum IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum IPCLK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("IPCLK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_IPCLK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_IPCLK_ACTION() {
		return ActionEnum.get("CONNECTION_ON_IPCLK_ACTION");
	}

	public static ActionEnum CONNECTION_ON_IPCLK_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_IPCLK_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_IPCLK_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_IPCLK_ACTION");
	}

	public static ActionEnum INVENTORY_ON_IPCLK_ACTION() {
		return ActionEnum.get("INVENTORY_ON_IPCLK_ACTION");
	}

	public static ActionEnum INVENTORY_ON_IPCLK_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_IPCLK_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_IPCLK_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_IPCLK_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_IPCLK_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_IPCLK_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_IPCLK_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_IPCLK_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_IPCLK_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_IPCLK_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_IPCLK_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_IPCLK_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_IPCLK_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_IPCLK_ACTION");
	}

	public static ActionEnum VLAN_ON_IPCLK_ACTION() {
		return ActionEnum.get("VLAN_ON_IPCLK_ACTION");
	}

	public static ActionEnum VLAN_ON_IPCLK_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_IPCLK_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_IPCLK_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_IPCLK_ACTION");
	}

	public static ActionEnum IPCLK_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("IPCLK_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_IPCLK_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_IPCLK_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IPCLK_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_IPCLK_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_IPCLK_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_IPCLK_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_IPCLK_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_IPCLK_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_IPCLK_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_IPCLK_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_IPCLK_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_IPCLK_ACTION");
	}

	// Added to MTA
	public static ActionEnum MTA_ELEMENT_ACTION() {
		return ActionEnum.get("MTA_ELEMENT_ACTION");
	}

	public static ActionEnum MTA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MTA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MTA_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MTA_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MTA_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MTA_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MTA_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MTA_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MTA_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MTA_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MTA_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MTA_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MTA_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MTA_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MTA_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MTA_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MTA_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MTA_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MTA_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MTA_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MTA_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MTA_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MTA_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MTA_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MTA_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MTA_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MTA_ACTION");
	}

	public static ActionEnum VLAN_ON_MTA_ACTION() {
		return ActionEnum.get("VLAN_ON_MTA_ACTION");
	}

	public static ActionEnum VLAN_ON_MTA_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MTA_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MTA_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MTA_ACTION");
	}

	public static ActionEnum MTA_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("MTA_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum MTA_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MTA_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MTA_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MTA_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MTA_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MTA_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MTA_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MTA_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MTA_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MTA_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MTA_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MTA_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MTA_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MTA_ACTION");
	}

	public static ActionEnum MTA_ROUTING_ACTION() {
		return ActionEnum.get("MTA_ROUTING_ACTION");
	}

	public static ActionEnum MTA_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("MTA_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum MTA_ROUTING_VALID_ROUTING_TABLE_REPORT_ACTION() {
		return ActionEnum.get("MTA_ROUTING_VALID_ROUTING_TABLE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EXPORT_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum CREATE_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("CREATE_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum EDIT_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EDIT_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum DELETE_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("DELETE_MTA_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum MTA_ROUTING_STATIC_ROUTING_TABLE_REPORT_ACTION() {
		return ActionEnum.get("MTA_ROUTING_STATIC_ROUTING_TABLE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EXPORT_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum CREATE_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("CREATE_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum EDIT_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EDIT_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum DELETE_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("DELETE_MTA_ROUTING_STATIC_ROUTING_TABLE_ACTION");
	}

	// Added to MDU
	public static ActionEnum MDU_ELEMENT_ACTION() {
		return ActionEnum.get("MDU_ELEMENT_ACTION");
	}

	public static ActionEnum MDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MDU_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MDU_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MDU_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MDU_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MDU_ACTION");
	}

	public static ActionEnum CONNECTION_ON_MDU_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_MDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_MDU_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_MDU_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MDU_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MDU_ACTION");
	}

	public static ActionEnum INVENTORY_ON_MDU_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_MDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_MDU_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_MDU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_MDU_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_MDU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_MDU_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_MDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_MDU_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_MDU_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_MDU_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_MDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_MDU_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_MDU_ACTION");
	}

	public static ActionEnum VLAN_ON_MDU_ACTION() {
		return ActionEnum.get("VLAN_ON_MDU_ACTION");
	}

	public static ActionEnum VLAN_ON_MDU_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_MDU_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_MDU_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_MDU_ACTION");
	}

	public static ActionEnum MDU_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("MDU_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum MDU_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MDU_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MDU_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MDU_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MDU_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MDU_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MDU_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MDU_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MDU_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MDU_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MDU_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MDU_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MDU_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MDU_ACTION");
	}

	// Added to Wdm
	public static ActionEnum WDM_ELEMENT_ACTION() {
		return ActionEnum.get("WDM_ELEMENT_ACTION");
	}

	public static ActionEnum WDM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("WDM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum WDM_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("WDM_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_WDM_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CONNECTION_ON_WDM_ACTION() {
		return ActionEnum.get("CONNECTION_ON_WDM_ACTION");
	}

	public static ActionEnum CONNECTION_ON_WDM_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_WDM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_WDM_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_WDM_ACTION");
	}

	public static ActionEnum INVENTORY_ON_WDM_ACTION() {
		return ActionEnum.get("INVENTORY_ON_WDM_ACTION");
	}

	public static ActionEnum INVENTORY_ON_WDM_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_WDM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_WDM_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_WDM_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_WDM_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_WDM_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_WDM_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_WDM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_WDM_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_WDM_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_WDM_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_WDM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_WDM_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_WDM_ACTION");
	}

	public static ActionEnum VLAN_ON_WDM_ACTION() {
		return ActionEnum.get("VLAN_ON_WDM_ACTION");
	}

	public static ActionEnum VLAN_ON_WDM_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_WDM_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_WDM_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_WDM_ACTION");
	}

	public static ActionEnum WDM_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("WDM_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum WDM_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("WDM_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_WDM_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_WDM_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_WDM_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_WDM_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_WDM_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_WDM_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_WDM_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_WDM_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_WDM_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_WDM_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_WDM_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_WDM_ACTION");
	}

	// Added to Router
	public static ActionEnum ROUTER_ELEMENT_ACTION() {
		return ActionEnum.get("ROUTER_ELEMENT_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ROUTER_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ROUTER_ACTION");
	}

	public static ActionEnum CONNECTION_ON_ROUTER_REPORT_ACTION() {
		return ActionEnum.get("CONNECTION_ON_ROUTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONNECTION_ON_ROUTER_ACTION() {
		return ActionEnum.get("EXPORT_CONNECTION_ON_ROUTER_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ROUTER_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ROUTER_ACTION");
	}

	public static ActionEnum INVENTORY_ON_ROUTER_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_ON_ROUTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ON_ROUTER_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ON_ROUTER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_ROUTER_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_ROUTER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_ROUTER_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_ROUTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_ROUTER_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_ROUTER_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_ROUTER_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_ROUTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_ROUTER_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_ROUTER_ACTION");
	}

	public static ActionEnum VLAN_ON_ROUTER_ACTION() {
		return ActionEnum.get("VLAN_ON_ROUTER_ACTION");
	}

	public static ActionEnum VLAN_ON_ROUTER_REPORT_ACTION() {
		return ActionEnum.get("VLAN_ON_ROUTER_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ON_ROUTER_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ON_ROUTER_ACTION");
	}

	public static ActionEnum ROUTER_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("ROUTER_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_BASIC_QOS_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_BASIC_QOS_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_QOS_PROFILE_OS_QOS_CLASSIFIER_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_QOS_PROFILE_OS_QOS_BEHAVIOR_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION");
	}

	public static ActionEnum ROUTER_QOS_PROFILE_OS_QOS_POLICY_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_QOS_PROFILE_OS_QOS_POLICY_REPORT_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_QOS_PROFILE_OS_QOS_POLICY_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_VALID_ROUTING_TABLE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_VALID_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_VRF_ROUTING_TABLE_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_VRF_ROUTING_TABLE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_VRF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_NEIGHBORS_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_NEIGHBORS_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_NEIGHBORS_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_NEIGHBORS_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_NEIGHBORS_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_NEIGHBORS_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ACCESS_LIST_STANDARD_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ACCESS_LIST_STANDARD_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_IP_PREFIX_LIST_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_IP_PREFIX_LIST_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_IP_PREFIX_LIST_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_IP_PREFIX_LIST_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ROUTE_POLICY_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ROUTE_POLICY_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ROUTING_PROTOCOL_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ROUTING_PROTOCOL_ACTION");
	}

	public static ActionEnum ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ROUTER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum ROUTER_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("ROUTER_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_ROUTER_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_ROUTER_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ROUTER_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_ROUTER_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_ROUTER_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_ROUTER_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_ROUTER_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_ROUTER_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_ROUTER_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_ROUTER_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_ROUTER_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_ROUTER_ACTION");
	}

	public static ActionEnum ROUTER_USED_VALN_ACTION() {
		return ActionEnum.get("ROUTER_USED_VALN_ACTION");
	}

	public static ActionEnum ROUTER_USED_VALN_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_USED_VALN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_USED_VALN_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_USED_VALN_ACTION");
	}

	public static ActionEnum ROUTER_RESERVED_VALN_ACTION() {
		return ActionEnum.get("ROUTER_RESERVED_VALN_ACTION");
	}

	public static ActionEnum ROUTER_RESERVED_VALN_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_RESERVED_VALN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_RESERVED_VALN_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_RESERVED_VALN_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_PROTOCOL_STATIC_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_PROTOCOL_OSPF_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum ROUTER_VPN_ACTION() {
		return ActionEnum.get("ROUTER_VPN_ACTION");
	}

	public static ActionEnum ROUTER_VPN_L2VPN_ACTION() {
		return ActionEnum.get("ROUTER_VPN_L2VPN_ACTION");
	}

	public static ActionEnum ROUTER_VPN_L3VPN_ACTION() {
		return ActionEnum.get("ROUTER_VPN_L3VPN_ACTION");
	}

	// Added to Circuit Traffic
	public static ActionEnum CIRCUIT_TRAFFIC_ELEMENT_ACTION() {
		return ActionEnum.get("CIRCUIT_TRAFFIC_ELEMENT_ACTION");
	}

	public static ActionEnum CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_CIRCUIT_TRAFFIC_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CIRCUIT_TRAFFIC_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("CIRCUIT_TRAFFIC_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_CIRCUIT_TRAFFIC_ACTION");
	}

	// Added to Transmission Link
	public static ActionEnum TRANSMISSION_LINK_ELEMENT_ACTION() {
		return ActionEnum.get("TRANSMISSION_LINK_ELEMENT_ACTION");
	}

	public static ActionEnum TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_TRANSMISSION_LINK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TRANSMISSION_LINK_PORT_ASSOCIATIONS_ACTION() {
		return ActionEnum.get("TRANSMISSION_LINK_PORT_ASSOCIATIONS_ACTION");
	}

	public static ActionEnum TRANSMISSION_LINK_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("TRANSMISSION_LINK_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_TRANSMISSION_LINK_ACTION");
	}

	// Added to Trau Board
	public static ActionEnum TRAU_BOARD_ELEMENT_ACTION() {
		return ActionEnum.get("TRAU_BOARD_ELEMENT_ACTION");
	}

	public static ActionEnum TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_TRAU_BOARD_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum TRAU_BOARD_CONNECTION_ACTION() {
		return ActionEnum.get("TRAU_BOARD_CONNECTION_ACTION");
	}

	public static ActionEnum TRAU_BOARD_CONNECTION_REPORT_ACTION() {
		return ActionEnum.get("TRAU_BOARD_CONNECTION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRAU_BOARD_CONNECTION_ACTION() {
		return ActionEnum.get("EXPORT_TRAU_BOARD_CONNECTION_ACTION");
	}

	public static ActionEnum TRAU_BOARD_INVENTORY_ACTION() {
		return ActionEnum.get("TRAU_BOARD_INVENTORY_ACTION");
	}

	public static ActionEnum TRAU_BOARD_INVENTORY_REPORT_ACTION() {
		return ActionEnum.get("TRAU_BOARD_INVENTORY_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRAU_BOARD_INVENTORY_ACTION() {
		return ActionEnum.get("EXPORT_TRAU_BOARD_INVENTORY_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V4_ON_TRAU_BOARD_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V4_ON_TRAU_BOARD_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V4_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V4_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum IP_CONFIGURATION_V6_ON_TRAU_BOARD_REPORT_ACTION() {
		return ActionEnum.get("IP_CONFIGURATION_V6_ON_TRAU_BOARD_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_CONFIGURATION_V6_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("EXPORT_IP_CONFIGURATION_V6_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum TRAU_BOARD_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("TRAU_BOARD_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_TRAU_BOARD_ACTION");
	}

	// Added to Masks
	public static ActionEnum MASK_ELEMENT_ACTION() {
		return ActionEnum.get("MASK_ELEMENT_ACTION");
	}

	public static ActionEnum MASK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("MASK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MASK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("MASK_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_MASK_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum MASK_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("MASK_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_MASK_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_MASK_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MASK_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_MASK_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_MASK_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_MASK_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_MASK_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_MASK_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_MASK_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_MASK_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_MASK_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_MASK_ACTION");
	}

	// Added to Splice Modules
	public static ActionEnum SPLICE_MODULE_ELEMENT_ACTION() {
		return ActionEnum.get("SPLICE_MODULE_ELEMENT_ACTION");
	}

	public static ActionEnum SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_SPLICE_MODULE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum SPLICE_MODULE_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("SPLICE_MODULE_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_SPLICE_MODULE_ACTION");
	}

	// Added to Osp Pathways
	public static ActionEnum OSP_PATHWAY_ELEMENT_ACTION() {
		return ActionEnum.get("OSP_PATHWAY_ELEMENT_ACTION");
	}

	public static ActionEnum OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum OSP_PATHWAY_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("OSP_PATHWAY_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_OSP_PATHWAY_ACTION");
	}

	// Added to Coax Cable
	public static ActionEnum COAX_CABLE_ELEMENT_ACTION() {
		return ActionEnum.get("COAX_CABLE_ELEMENT_ACTION");
	}

	public static ActionEnum COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_COAX_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum COAX_CABLE_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("COAX_CABLE_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_COAX_CABLE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_COAX_CABLE_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_COAX_CABLE_ACTION");
	}

	// Added to Copper Cable
	public static ActionEnum COPPER_CABLE_ELEMENT_ACTION() {
		return ActionEnum.get("COPPER_CABLE_ELEMENT_ACTION");
	}

	public static ActionEnum COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION() {
		return ActionEnum.get("COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum DELETE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_COPPER_CABLE_CUSTOMIZABLE_CONFIGURATION_ACTION");
	}

	public static ActionEnum COPPER_CABLE_MANAGE_DOCUMENTS_ACTION() {
		return ActionEnum.get("COPPER_CABLE_MANAGE_DOCUMENTS_ACTION");
	}

	public static ActionEnum MANAGE_DOCUMENTS_REPORT_ON_COPPER_CABLE_ACTION() {
		return ActionEnum.get("MANAGE_DOCUMENTS_REPORT_ON_COPPER_CABLE_ACTION");
	}

	public static ActionEnum CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION() {
		return ActionEnum.get("CREATE_FOLDER_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION");
	}

	public static ActionEnum ADD_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION() {
		return ActionEnum.get("ADD_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION");
	}

	public static ActionEnum DELETE_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION() {
		return ActionEnum.get("DELETE_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION");
	}

	public static ActionEnum VIEW_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION() {
		return ActionEnum.get("VIEW_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION");
	}

	public static ActionEnum DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION() {
		return ActionEnum.get("DOWNLOAD_MANAGE_DOCUMENTS_ON_COPPER_CABLE_ACTION");
	}

	// Home Icon
	public static ActionEnum HOME_ICON_ACTION() {
		return ActionEnum.get("HOME_ICON_ACTION");
	}

	// Only Report
	public static ActionEnum SITE_MILESTONES_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SITE_MILESTONES_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SITE_MILESTONES_ACTION() {
		return ActionEnum.get("EXPORT_SITE_MILESTONES_ACTION");
	}

	public static ActionEnum SUB_INTERFACE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SUB_INTERFACE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SUB_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_SUB_INTERFACE_ACTION");
	}

	public static ActionEnum IP_DATA_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_DATA_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_DATA_ACTION() {
		return ActionEnum.get("EXPORT_IP_DATA_ACTION");
	}

	public static ActionEnum IP_DATA_V6_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_DATA_V6_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_DATA_V6_ACTION() {
		return ActionEnum.get("EXPORT_IP_DATA_V6_ACTION");
	}

	public static ActionEnum IP_VRF_RECORDS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_VRF_RECORDS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_VRF_RECORDS_ACTION() {
		return ActionEnum.get("EXPORT_IP_VRF_RECORDS_ACTION");
	}

	public static ActionEnum IP_RANGE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_RANGE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_IP_RANGE_ACTION() {
		return ActionEnum.get("EXPORT_IP_RANGE_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_MAGAZINE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_CABINET_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("EXPORT_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum DISTRIBUTION_FRAME_CONNECTIVITY_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DISTRIBUTION_FRAME_CONNECTIVITY_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DISTRIBUTION_FRAME_CONNECTIVITY_ACTION() {
		return ActionEnum.get("EXPORT_DISTRIBUTION_FRAME_CONNECTIVITY_ACTION");
	}

	public static ActionEnum OLT_SUBSCRIBER_SHOW_REPORT_ACTION() {
		return ActionEnum.get("OLT_SUBSCRIBER_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_OLT_SUBSCRIBER_ACTION() {
		return ActionEnum.get("EXPORT_OLT_SUBSCRIBER_ACTION");
	}

	public static ActionEnum ODF_CONFIGURATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ODF_CONFIGURATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ODF_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_ODF_CONFIGURATION_ACTION");
	}

	public static ActionEnum DDF_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DDF_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DDF_ACTION() {
		return ActionEnum.get("EXPORT_DDF_ACTION");
	}

	public static ActionEnum DDF_CONNECTIVITY_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DDF_CONNECTIVITY_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DDF_CONNECTIVITY_ACTION() {
		return ActionEnum.get("EXPORT_DDF_CONNECTIVITY_ACTION");
	}

	public static ActionEnum CONFIGURED_RING_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CONFIGURED_RING_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CONFIGURED_RING_ACTION() {
		return ActionEnum.get("EXPORT_CONFIGURED_RING_ACTION");
	}

	public static ActionEnum DXX_CONFIGURATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DXX_CONFIGURATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DXX_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_DXX_CONFIGURATION_ACTION");
	}

	public static ActionEnum DDF_CONFIGURATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DDF_CONFIGURATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DDF_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_DDF_CONFIGURATION_ACTION");
	}

	public static ActionEnum AUTO_DEDUCED_RING_SHOW_REPORT_ACTION() {
		return ActionEnum.get("AUTO_DEDUCED_RING_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_AUTO_DEDUCED_RING_ACTION() {
		return ActionEnum.get("EXPORT_AUTO_DEDUCED_RING_ACTION");
	}

	public static ActionEnum MATRIX_RESSOURCE_USAGE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("MATRIX_RESSOURCE_USAGE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_MATRIX_RESSOURCE_USAGE_ACTION() {
		return ActionEnum.get("EXPORT_MATRIX_RESSOURCE_USAGE_ACTION");
	}

	public static ActionEnum CAPACITY_PLANNING_INFO_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CAPACITY_PLANNING_INFO_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CAPACITY_PLANNING_INFO_ACTION() {
		return ActionEnum.get("EXPORT_CAPACITY_PLANNING_INFO_ACTION");
	}

	public static ActionEnum CC_INFORMATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CC_INFORMATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CC_INFORMATION_ACTION() {
		return ActionEnum.get("EXPORT_CC_INFORMATION_ACTION");
	}

	public static ActionEnum AUTO_DEDUCED_CONFIGURED_RING_SHOW_REPORT_ACTION() {
		return ActionEnum.get("AUTO_DEDUCED_CONFIGURED_RING_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_AUTO_DEDUCED_CONFIGURED_RING_ACTION() {
		return ActionEnum.get("EXPORT_AUTO_DEDUCED_CONFIGURED_RING_ACTION");
	}

	public static ActionEnum E1_STATUS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("E1_STATUS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_E1_STATUS_ACTION() {
		return ActionEnum.get("EXPORT_E1_STATUS_ACTION");
	}

	public static ActionEnum VC_STATUS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("VC_STATUS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VC_STATUS_ACTION() {
		return ActionEnum.get("EXPORT_VC_STATUS_ACTION");
	}

	public static ActionEnum INVENTORY_SHOW_REPORT_ACTION() {
		return ActionEnum.get("INVENTORY_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_INVENTORY_ACTION() {
		return ActionEnum.get("EXPORT_INVENTORY_ACTION");
	}

	public static ActionEnum CABINET_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CABINET_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CABINET_ACTION() {
		return ActionEnum.get("EXPORT_CABINET_ACTION");
	}

	public static ActionEnum SHELF_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SHELF_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SHELF_ACTION() {
		return ActionEnum.get("EXPORT_SHELF_ACTION");
	}

	public static ActionEnum BOARD_SHOW_REPORT_ACTION() {
		return ActionEnum.get("BOARD_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BOARD_ACTION() {
		return ActionEnum.get("EXPORT_BOARD_ACTION");
	}

	public static ActionEnum PORT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("PORT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_PORT_ACTION() {
		return ActionEnum.get("EXPORT_PORT_ACTION");
	}

	public static ActionEnum CUSTOM_NE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CUSTOM_NE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CUSTOM_NE_ACTION() {
		return ActionEnum.get("EXPORT_CUSTOM_NE_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_SHOW_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ASSET_TRACKING_ACTION() {
		return ActionEnum.get("EXPORT_ASSET_TRACKING_ACTION");
	}

	public static ActionEnum SIGNAL_FLOW_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SIGNAL_FLOW_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SIGNAL_FLOW_ACTION() {
		return ActionEnum.get("EXPORT_SIGNAL_FLOW_ACTION");
	}

	public static ActionEnum TRANSCEIVER_DETAILS_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TRANSCEIVER_DETAILS_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRANSCEIVER_DETAILS_ACTION() {
		return ActionEnum.get("EXPORT_TRANSCEIVER_DETAILS_ACTION");
	}

	public static ActionEnum REDUNDANCY_SHOW_REPORT_ACTION() {
		return ActionEnum.get("REDUNDANCY_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_REDUNDANCY_ACTION() {
		return ActionEnum.get("EXPORT_REDUNDANCY_ACTION");
	}

	public static ActionEnum DEVICE_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("DEVICE_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_DEVICE_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_DEVICE_MANAGEMENT_ACTION");
	}

	public static ActionEnum BGP_ROUTER_REFLECTOR_SHOW_REPORT_ACTION() {
		return ActionEnum.get("BGP_ROUTER_REFLECTOR_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_BGP_ROUTER_REFLECTOR_ACTION() {
		return ActionEnum.get("EXPORT_BGP_ROUTER_REFLECTOR_ACTION");
	}

	public static ActionEnum POWER_BUDGETING_SHOW_REPORT_ACTION() {
		return ActionEnum.get("POWER_BUDGETING_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_POWER_BUDGETING_ACTION() {
		return ActionEnum.get("EXPORT_POWER_BUDGETING_ACTION");
	}

	public static ActionEnum CR_LOG_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CR_LOG_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CR_LOG_ACTION() {
		return ActionEnum.get("EXPORT_CR_LOG_ACTION");
	}

	public static ActionEnum CUSTOMER_SERVICE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CUSTOMER_SERVICE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CUSTOMER_SERVICE_ACTION() {
		return ActionEnum.get("EXPORT_CUSTOMER_SERVICE_ACTION");
	}

	public static ActionEnum KQI_TICKET_MANAGEMENT_SHOW_REPORT_ACTION() {
		return ActionEnum.get("KQI_TICKET_MANAGEMENT_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_KQI_TICKET_MANAGEMENT_ACTION() {
		return ActionEnum.get("EXPORT_KQI_TICKET_MANAGEMENT_ACTION");
	}

	public static ActionEnum SHOW_VSAT_REPORT_ACTION() {
		return ActionEnum.get("SHOW_VSAT_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VSAT_ACTION() {
		return ActionEnum.get("EXPORT_VSAT_ACTION");
	}

	public static ActionEnum SHOW_VLAN_REPORT_ACTION() {
		return ActionEnum.get("SHOW_VLAN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_VLAN_ACTION() {
		return ActionEnum.get("EXPORT_VLAN_ACTION");
	}

	public static ActionEnum SERVICE_INSTANCE_INTERFACE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("SERVICE_INSTANCE_INTERFACE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_SERVICE_INSTANCE_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_SERVICE_INSTANCE_INTERFACE_ACTION");
	}

	public static ActionEnum TRIBUTARIES_CONFIGURATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("TRIBUTARIES_CONFIGURATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_TRIBUTARIES_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_TRIBUTARIES_CONFIGURATION_ACTION");
	}

	public static ActionEnum LOGICAL_INTERFACE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("LOGICAL_INTERFACE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_LOGICAL_INTERFACE_ACTION() {
		return ActionEnum.get("EXPORT_LOGICAL_INTERFACE_ACTION");
	}

	public static ActionEnum CR_LOG_HISTORY_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CR_LOG_HISTORY_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_CR_LOG_HISTORY_ACTION() {
		return ActionEnum.get("EXPORT_CR_LOG_HISTORY_ACTION");
	}

	public static ActionEnum TICKET_REPORT_ACTION() {
		return ActionEnum.get("TICKET_REPORT_ACTION");
	}

	public static ActionEnum CREATE_OSP_CONNECTION_ACTION() {
		return ActionEnum.get("CREATE_OSP_CONNECTION_ACTION");
	}

	public static ActionEnum RESERVED_VALN_REPORT_ACTION() {
		return ActionEnum.get("RESERVED_VALN_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_RESERVED_VALN_ACTION() {
		return ActionEnum.get("EXPORT_RESERVED_VALN_ACTION");
	}

	// only Import
	public static ActionEnum IMPORT_SITE_ACTION() {
		return ActionEnum.get("IMPORT_SITE_ACTION");
	}

	public static ActionEnum IMPORT_ZONE_ACTION() {
		return ActionEnum.get("IMPORT_ZONE_ACTION");
	}

	public static ActionEnum IMPORT_BTS_ACTION() {
		return ActionEnum.get("IMPORT_BTS_ACTION");
	}

	public static ActionEnum IMPORT_NODEB_ACTION() {
		return ActionEnum.get("IMPORT_NODEB_ACTION");
	}

	public static ActionEnum IMPORT_ENODEB_ACTION() {
		return ActionEnum.get("IMPORT_ENODEB_ACTION");
	}

	public static ActionEnum IMPORT_BSC_ACTION() {
		return ActionEnum.get("IMPORT_BSC_ACTION");
	}

	public static ActionEnum IMPORT_RAN_BS_ACTION() {
		return ActionEnum.get("IMPORT_RAN_BS_ACTION");
	}

	public static ActionEnum IMPORT_RNC_ACTION() {
		return ActionEnum.get("IMPORT_RNC_ACTION");
	}

	public static ActionEnum IMPORT_RAN_CONTROLLER_ACTION() {
		return ActionEnum.get("IMPORT_RAN_CONTROLLER_ACTION");
	}

	public static ActionEnum IMPORT_IDU_ACTION() {
		return ActionEnum.get("IMPORT_IDU_ACTION");
	}

	public static ActionEnum IMPORT_ADM_ACTION() {
		return ActionEnum.get("IMPORT_ADM_ACTION");
	}

	public static ActionEnum IMPORT_ROUTER_ACTION() {
		return ActionEnum.get("IMPORT_ROUTER_ACTION");
	}

	public static ActionEnum IMPORT_ETHERNET_SWITCH_ACTION() {
		return ActionEnum.get("IMPORT_ETHERNET_SWITCH_ACTION");
	}

	public static ActionEnum IMPORT_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("IMPORT_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum IMPORT_SGSN_ACTION() {
		return ActionEnum.get("IMPORT_SGSN_ACTION");
	}

	public static ActionEnum IMPORT_GGSN_ACTION() {
		return ActionEnum.get("IMPORT_GGSN_ACTION");
	}

	public static ActionEnum IMPORT_MSS_ACTION() {
		return ActionEnum.get("IMPORT_MSS_ACTION");
	}

	public static ActionEnum IMPORT_SGW_ACTION() {
		return ActionEnum.get("IMPORT_SGW_ACTION");
	}

	public static ActionEnum IMPORT_HSS_ACTION() {
		return ActionEnum.get("IMPORT_HSS_ACTION");
	}

	public static ActionEnum IMPORT_HLR_ACTION() {
		return ActionEnum.get("IMPORT_HLR_ACTION");
	}

	public static ActionEnum IMPORT_PGW_ACTION() {
		return ActionEnum.get("IMPORT_PGW_ACTION");
	}

	public static ActionEnum IMPORT_MSC_ACTION() {
		return ActionEnum.get("IMPORT_MSC_ACTION");
	}

	public static ActionEnum IMPORT_MGW_ACTION() {
		return ActionEnum.get("IMPORT_MGW_ACTION");
	}

	public static ActionEnum IMPORT_MME_ACTION() {
		return ActionEnum.get("IMPORT_MME_ACTION");
	}

	public static ActionEnum IMPORT_MFS_ACTION() {
		return ActionEnum.get("IMPORT_MFS_ACTION");
	}

	public static ActionEnum IMPORT_TRAU_ACTION() {
		return ActionEnum.get("IMPORT_TRAU_ACTION");
	}

	public static ActionEnum IMPORT_IPCLK_ACTION() {
		return ActionEnum.get("IMPORT_IPCLK_ACTION");
	}

	public static ActionEnum IMPORT_MTA_ACTION() {
		return ActionEnum.get("IMPORT_MTA_ACTION");
	}

	public static ActionEnum IMPORT_MDU_ACTION() {
		return ActionEnum.get("IMPORT_MDU_ACTION");
	}

	public static ActionEnum IMPORT_WDM_ACTION() {
		return ActionEnum.get("IMPORT_WDM_ACTION");
	}

	public static ActionEnum IMPORT_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("IMPORT_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum IMPORT_XDSL_BOX_ACTION() {
		return ActionEnum.get("IMPORT_XDSL_BOX_ACTION");
	}

	public static ActionEnum IMPORT_ONT_ACTION() {
		return ActionEnum.get("IMPORT_ONT_ACTION");
	}

	public static ActionEnum IMPORT_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("IMPORT_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum IMPORT_COPPER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("IMPORT_COPPER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum IMPORT_FIBER_DISTRIBUTION_FRAME_ACTION() {
		return ActionEnum.get("IMPORT_FIBER_DISTRIBUTION_FRAME_ACTION");
	}

	public static ActionEnum IMPORT_OSP_PATHWAYS_ACTION() {
		return ActionEnum.get("IMPORT_OSP_PATHWAYS_ACTION");
	}

	public static ActionEnum IMPORT_COPPER_CABLE_ACTION() {
		return ActionEnum.get("IMPORT_COPPER_CABLE_ACTION");
	}

	public static ActionEnum IMPORT_COAX_CABLE_ACTION() {
		return ActionEnum.get("IMPORT_COAX_CABLE_ACTION");
	}

	public static ActionEnum IMPORT_FO_CABLE_ACTION() {
		return ActionEnum.get("IMPORT_FO_CABLE_ACTION");
	}

	public static ActionEnum IMPORT_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("IMPORT_COPPER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum IMPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("IMPORT_FIBER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum IMPORT_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION() {
		return ActionEnum.get("IMPORT_FIBER_DISTRIBUTION_FRAME_CABINET_ACTION");
	}

	public static ActionEnum IMPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION() {
		return ActionEnum.get("IMPORT_COPPER_DISTRIBUTION_FRAME_MAGAZINE_ACTION");
	}

	public static ActionEnum IMPORT_FIBER_DISTRIBUTION_FRAME_PORT_ACTION() {
		return ActionEnum.get("IMPORT_FIBER_DISTRIBUTION_FRAME_PORT_ACTION");
	}

	public static ActionEnum IMPORT_COPPER_DISTRIBUTION_FRAME_PORT_ACTION() {
		return ActionEnum.get("IMPORT_COPPER_DISTRIBUTION_FRAME_PORT_ACTION");
	}

	public static ActionEnum IMPORT_ATM_SWITCH_ACTION() {
		return ActionEnum.get("IMPORT_ATM_SWITCH_ACTION");
	}

	public static ActionEnum IMPORT_SMART_EXTENSION_ACTION() {
		return ActionEnum.get("IMPORT_SMART_EXTENSION_ACTION");
	}

	public static ActionEnum IMPORT_DXX_ACTION() {
		return ActionEnum.get("IMPORT_DXX_ACTION");
	}

	public static ActionEnum IMPORT_IT_MISC_TRAFFIC_ACTION() {
		return ActionEnum.get("IMPORT_IT_MISC_TRAFFIC_ACTION");
	}

	public static ActionEnum IMPORT_TRIBUTARY_CONFIGURATION_ACTION() {
		return ActionEnum.get("IMPORT_TRIBUTARY_CONFIGURATION_ACTION");
	}

	public static ActionEnum IMPORT_GNODEB_ACTION() {
		return ActionEnum.get("IMPORT_GNODEB_ACTION");
	}

	public static ActionEnum IMPORT_TRAU_BOARD_ACTION() {
		return ActionEnum.get("IMPORT_TRAU_BOARD_ACTION");
	}

	public static ActionEnum IMPORT_EXCHANGE_ACTION() {
		return ActionEnum.get("IMPORT_EXCHANGE_ACTION");
	}

	public static ActionEnum IMPORT_VLAN_ACTION() {
		return ActionEnum.get("IMPORT_VLAN_ACTION");
	}

	public static ActionEnum IMPORT_RESERVED_ACTION() {
		return ActionEnum.get("IMPORT_RESERVED_ACTION");
	}

	public static ActionEnum IMPORT_IP_DATA_ACTION() {
		return ActionEnum.get("IMPORT_IP_DATA_ACTION");
	}

	public static ActionEnum IMPORT_IP_DATA_V6_ACTION() {
		return ActionEnum.get("IMPORT_IP_DATA_V6_ACTION");
	}

	public static ActionEnum IMPORT_IP_RANGE_ACTION() {
		return ActionEnum.get("IMPORT_IP_RANGE_ACTION");
	}

	public static ActionEnum IMPORT_SUB_INTERFACE_ACTION() {
		return ActionEnum.get("IMPORT_SUB_INTERFACE_ACTION");
	}

	public static ActionEnum IMPORT_SERVICE_INSTANCE_INTERFACE_ACTION() {
		return ActionEnum.get("IMPORT_SERVICE_INSTANCE_INTERFACE_ACTION");
	}

	public static ActionEnum IMPORT_RSVP_ACTION() {
		return ActionEnum.get("IMPORT_RSVP_ACTION");
	}

	public static ActionEnum IMPORT_HSRP_ACTION() {
		return ActionEnum.get("IMPORT_HSRP_ACTION");
	}

	public static ActionEnum IMPORT_IP_ROUTING_TABLE_ACTION() {
		return ActionEnum.get("IMPORT_IP_ROUTING_TABLE_ACTION");
	}

	public static ActionEnum IMPORT_DDF_CABINETS_ACTION() {
		return ActionEnum.get("IMPORT_DDF_CABINETS_ACTION");
	}

	public static ActionEnum IMPORT_DDF_MAGAZINE_ACTION() {
		return ActionEnum.get("IMPORT_DDF_MAGAZINE_ACTION");
	}

	public static ActionEnum IMPORT_DDF_PORT_ACTION() {
		return ActionEnum.get("IMPORT_DDF_PORT_ACTION");
	}

	public static ActionEnum IMPORT_LOGICAL_CONFIGURATION_ACTION() {
		return ActionEnum.get("IMPORT_LOGICAL_CONFIGURATION_ACTION");
	}

	public static ActionEnum IMPORT_SITE_COMPONENT_ACTION() {
		return ActionEnum.get("IMPORT_SITE_COMPONENT_ACTION");
	}

	public static ActionEnum IMPORT_SITE_INFORMATION_ACTION() {
		return ActionEnum.get("IMPORT_SITE_INFORMATION_ACTION");
	}

	public static ActionEnum IMPORT_REGION_ACTION() {
		return ActionEnum.get("IMPORT_REGION_ACTION");
	}

	public static ActionEnum IMPORT_ZONE_LIST_ACTION() {
		return ActionEnum.get("IMPORT_ZONE_LIST_ACTION");
	}

	public static ActionEnum IMPORT_OPERATOR_ACTION() {
		return ActionEnum.get("IMPORT_OPERATOR_ACTION");
	}

	public static ActionEnum IMPORT_GROUP_ACTION() {
		return ActionEnum.get("IMPORT_GROUP_ACTION");
	}

	public static ActionEnum IMPORT_PASSIVE_CATEGORY_ACTION() {
		return ActionEnum.get("IMPORT_PASSIVE_CATEGORY_ACTION");
	}

	public static ActionEnum IMPORT_PASSIVE_ELEMENT_ACTION() {
		return ActionEnum.get("IMPORT_PASSIVE_ELEMENT_ACTION");
	}

	public static ActionEnum IMPORT_SERVICE_TRAIL_ACTION() {
		return ActionEnum.get("IMPORT_SERVICE_TRAIL_ACTION");
	}

	public static ActionEnum IMPORT_CABINET_ACTION() {
		return ActionEnum.get("IMPORT_CABINET_ACTION");
	}

	public static ActionEnum IMPORT_BOARD_ACTION() {
		return ActionEnum.get("IMPORT_BOARD_ACTION");
	}

	public static ActionEnum IMPORT_PORT_ACTION() {
		return ActionEnum.get("IMPORT_PORT_ACTION");
	}

	public static ActionEnum IMPORT_SHELF_ACTION() {
		return ActionEnum.get("IMPORT_SHELF_ACTION");
	}

	public static ActionEnum IMPORT_PORT_CONNECTION_ACTION() {
		return ActionEnum.get("IMPORT_PORT_CONNECTION_ACTION");
	}

	public static ActionEnum IMPORT_PROBE_ACTION() {
		return ActionEnum.get("IMPORT_PROBE_ACTION");
	}

	public static ActionEnum IMPORT_ASSET_TRACKING_HISTORY_ACTION() {
		return ActionEnum.get("IMPORT_ASSET_TRACKING_HISTORY_ACTION");
	}

	public static ActionEnum IMPORT_DP_AREA_BOUNDARY_ACTION() {
		return ActionEnum.get("IMPORT_DP_AREA_BOUNDARY_ACTION");
	}

	public static ActionEnum IMPORT_CABINET_AREA_BOUNDARY_ACTION() {
		return ActionEnum.get("IMPORT_CABINET_AREA_BOUNDARY_ACTION");
	}

	public static ActionEnum IMPORT_EXCHANGE_AREA_BOUNDARY_ACTION() {
		return ActionEnum.get("IMPORT_EXCHANGE_AREA_BOUNDARY_ACTION");
	}

	public static ActionEnum IMPORT_SITE_WHAREHOUSE_ASSOCIATION_ACTION() {
		return ActionEnum.get("IMPORT_SITE_WHAREHOUSE_ASSOCIATION_ACTION");
	}

	public static ActionEnum IMPORT_CUSTOM_NE_ASSOCIATION_ACTION() {
		return ActionEnum.get("IMPORT_CUSTOM_NE_ASSOCIATION_ACTION");
	}

	public static ActionEnum IMPORT_NEIGHBOR_RECORD_ACTION() {
		return ActionEnum.get("IMPORT_NEIGHBOR_RECORD_ACTION");
	}

	public static ActionEnum IMPORT_LOGICAL_CIRCUIT_ACTION() {
		return ActionEnum.get("IMPORT_LOGICAL_CIRCUIT_ACTION");
	}

	public static ActionEnum IMPORT_MULTIPLEXING_RATIO_ACTION() {
		return ActionEnum.get("IMPORT_MULTIPLEXING_RATIO_ACTION");
	}

	public static ActionEnum IMPORT_DEVICE_MANAGEMENT_ACTION() {
		return ActionEnum.get("IMPORT_DEVICE_MANAGEMENT_ACTION");
	}

	public static ActionEnum IMPORT_ZONE_GEOGRAPHICAL_COORDINATES_ACTION() {
		return ActionEnum.get("IMPORT_ZONE_GEOGRAPHICAL_COORDINATES_ACTION");
	}

	public static ActionEnum IMPORT_ADDITIONAL_INFORMATION_ACTION() {
		return ActionEnum.get("IMPORT_ADDITIONAL_INFORMATION_ACTION");
	}

	public static ActionEnum IMPORT_INTERFACE_CONFIGURATION_ACTION() {
		return ActionEnum.get("IMPORT_INTERFACE_CONFIGURATION_ACTION");
	}

	public static ActionEnum IMPORT_PHYSICAL_CONFIGURATION_ACTION() {
		return ActionEnum.get("IMPORT_PHYSICAL_CONFIGURATION_ACTION");
	}

	public static ActionEnum IMPORT_LEASED_LINE_LINK_TYPE_ACTION() {
		return ActionEnum.get("IMPORT_LEASED_LINE_LINK_TYPE_ACTION");
	}

	public static ActionEnum IMPORT_NON_LEASED_LINK_TYPE_ACTION() {
		return ActionEnum.get("IMPORT_NON_LEASED_LINK_TYPE_ACTION");
	}

	public static ActionEnum IMPORT_CAPACITY_PLANNING_INFO_ACTION() {
		return ActionEnum.get("IMPORT_CAPACITY_PLANNING_INFO_ACTION");
	}

	public static ActionEnum IMPORT_VI_GLOBAL_MP_GROUP_ACTION() {
		return ActionEnum.get("IMPORT_VI_GLOBAL_MP_GROUP_ACTION");
	}

	public static ActionEnum IMPORT_VI_C_POS_TRUNK_ACTION() {
		return ActionEnum.get("IMPORT_VI_C_POS_TRUNK_ACTION");
	}

	public static ActionEnum IMPORT_VI_RING_ACTION() {
		return ActionEnum.get("IMPORT_VI_RING_ACTION");
	}

	public static ActionEnum IMPORT_VI_VIRTUAL_ETHERNET_ACTION() {
		return ActionEnum.get("IMPORT_VI_VIRTUAL_ETHERNET_ACTION");
	}

	public static ActionEnum IMPORT_VI_SYSTEM_ACTION() {
		return ActionEnum.get("IMPORT_VI_SYSTEM_ACTION");
	}

	public static ActionEnum IMPORT_VI_SERVICE_ACTION() {
		return ActionEnum.get("IMPORT_VI_SERVICE_ACTION");
	}

	public static ActionEnum IMPORT_VI_LAG_ACTION() {
		return ActionEnum.get("IMPORT_VI_LAG_ACTION");
	}

	public static ActionEnum IMPORT_VI_BRIDGE_DOMAIN_INTERFACE_ACTION() {
		return ActionEnum.get("IMPORT_VI_BRIDGE_DOMAIN_INTERFACE_ACTION");
	}

	public static ActionEnum IMPORT_VI_MP_GROUP_ACTION() {
		return ActionEnum.get("IMPORT_VI_MP_GROUP_ACTION");
	}

	public static ActionEnum IMPORT_VI_ETHERNET_TRUNK_ACTION() {
		return ActionEnum.get("IMPORT_VI_ETHERNET_TRUNK_ACTION");
	}

	public static ActionEnum IMPORT_VI_IP_TRUNK_ACTION() {
		return ActionEnum.get("IMPORT_VI_IP_TRUNK_ACTION");
	}

	public static ActionEnum IMPORT_VI_TUNNEL_ACTION() {
		return ActionEnum.get("IMPORT_VI_TUNNEL_ACTION");
	}

	public static ActionEnum IMPORT_VI_LOOPBACK_ACTION() {
		return ActionEnum.get("IMPORT_VI_LOOPBACK_ACTION");
	}

	public static ActionEnum IMPORT_VI_L2_VLAN_INTERFACE_ACTION() {
		return ActionEnum.get("IMPORT_VI_L2_VLAN_INTERFACE_ACTION");
	}

	public static ActionEnum IMPORT_VI_L3_VLAN_INTERFACE_ACTION() {
		return ActionEnum.get("IMPORT_VI_L3_VLAN_INTERFACE_ACTION");
	}

	public static ActionEnum IMPORT_VI_PORT_CHANNEL_ACTION() {
		return ActionEnum.get("IMPORT_VI_PORT_CHANNEL_ACTION");
	}

	public static ActionEnum IMPORT_BUILD_STATIC_CONNECTIVITY_ACTION() {
		return ActionEnum.get("IMPORT_BUILD_STATIC_CONNECTIVITY_ACTION");
	}

	public static ActionEnum IMPORT_TRANSMISSION_LINK_ACTION() {
		return ActionEnum.get("IMPORT_TRANSMISSION_LINK_ACTION");
	}

	public static ActionEnum IMPORT_CONFIGURED_RING_ACTION() {
		return ActionEnum.get("IMPORT_CONFIGURED_RING_ACTION");
	}

	public static ActionEnum IMPORT_CC_INFORMATION_ACTION() {
		return ActionEnum.get("IMPORT_CC_INFORMATION_ACTION");
	}

	public static ActionEnum IMPORT_ERICSSON_TERMINAL_FAREND_ID_ACTION() {
		return ActionEnum.get("IMPORT_ERICSSON_TERMINAL_FAREND_ID_ACTION");
	}

	public static ActionEnum IMPORT_DXX_TRUNK_CONFIGURATION_ACTION() {
		return ActionEnum.get("IMPORT_DXX_TRUNK_CONFIGURATION_ACTION");
	}

	public static ActionEnum IMPORT_DISTRIBUTION_FRAME_PORT_ALLOCATION_ACTION() {
		return ActionEnum.get("IMPORT_DISTRIBUTION_FRAME_PORT_ALLOCATION_ACTION");
	}

	public static ActionEnum IMPORT_OSP_JUMPERING_CONFIGURATION_ACTION() {
		return ActionEnum.get("IMPORT_OSP_JUMPERING_CONFIGURATION_ACTION");
	}

	public static ActionEnum IMPORT_FO_CABLE_MEASUREMENT_TO_COMPARE_ACTION() {
		return ActionEnum.get("IMPORT_FO_CABLE_MEASUREMENT_TO_COMPARE_ACTION");
	}

	public static ActionEnum REGION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("REGION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_REGION_ACTION() {
		return ActionEnum.get("EXPORT_REGION_ACTION");
	}

	public static ActionEnum DELETE_STATUS_CONFIGURATION_ACTION() {
		return ActionEnum.get("DELETE_STATUS_CONFIGURATION_ACTION");
	}

	public static ActionEnum CREATE_STATUS_CONFIGURATION_ACTION() {
		return ActionEnum.get("CREATE_STATUS_CONFIGURATION_ACTION");
	}

	public static ActionEnum EDIT_STATUS_CONFIGURATION_ACTION() {
		return ActionEnum.get("EDIT_STATUS_CONFIGURATION_ACTION");
	}

	public static ActionEnum EXPORT_STATUS_CONFIGURATION_ACTION() {
		return ActionEnum.get("EXPORT_STATUS_CONFIGURATION_ACTION");
	}

	public static ActionEnum STATUS_CONFIGURATION_SHOW_REPORT_ACTION() {
		return ActionEnum.get("STATUS_CONFIGURATION_SHOW_REPORT_ACTION");
	}

	public static ActionEnum DELETE_CATALOG_ACTION() {
		return ActionEnum.get("DELETE_CATALOG_ACTION");
	}

	public static ActionEnum CREATE_CATALOG_ACTION() {
		return ActionEnum.get("CREATE_CATALOG_ACTION");
	}

	public static ActionEnum EDIT_CATALOG_ACTION() {
		return ActionEnum.get("EDIT_CATALOG_ACTION");
	}

	public static ActionEnum EXPORT_CATALOG_ACTION() {
		return ActionEnum.get("EXPORT_CATALOG_ACTION");
	}

	public static ActionEnum CATALOG_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CATALOG_SHOW_REPORT_ACTION");
	}

	public static ActionEnum DELETE_NODE_ACTION() {
		return ActionEnum.get("DELETE_NODE_ACTION");
	}

	public static ActionEnum CREATE_NODE_ACTION() {
		return ActionEnum.get("CREATE_NODE_ACTION");
	}

	public static ActionEnum EDIT_NODE_ACTION() {
		return ActionEnum.get("EDIT_NODE_ACTION");
	}

	public static ActionEnum EXPORT_NODE_ACTION() {
		return ActionEnum.get("EXPORT_NODE_ACTION");
	}

	public static ActionEnum NODE_SHOW_REPORT_ACTION() {
		return ActionEnum.get("NODE_SHOW_REPORT_ACTION");
	}

	public static ActionEnum DELETE_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION() {
		return ActionEnum.get("DELETE_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION");
	}

	public static ActionEnum CREATE_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION() {
		return ActionEnum.get("CREATE_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION");
	}

	public static ActionEnum EDIT_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION() {
		return ActionEnum.get("EDIT_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION");
	}

	public static ActionEnum EXPORT_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION() {
		return ActionEnum.get("EXPORT_CUSTOMIZED_CONFIGURATION_TEMPLATES_ACTION");
	}

	public static ActionEnum CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT_ACTION() {
		return ActionEnum.get("CUSTOMIZED_CONFIGURATION_TEMPLATES_SHOW_REPORT_ACTION");
	}

	public static ActionEnum SYSTEM_PREFERENCES_ACTION() {
		return ActionEnum.get("SYSTEM_PREFERENCES_ACTION");
	}

	public static ActionEnum NAMING_RULES_ACTION() {
		return ActionEnum.get("NAMING_RULES_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_BTS_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_BTS_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_BTS_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_BTS_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_BSC_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_BSC_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_BSC_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_BSC_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_ADM_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_ADM_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_ADM_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_ADM_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_GGSN_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_GGSN_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_GGSN_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_GGSN_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_ENODEB_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_ENODEB_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_ENODEB_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_ENODEB_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_GNODEB_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_GNODEB_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_GNODEB_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_GNODEB_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_HLR_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_HLR_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_HLR_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_HLR_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_HSS_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_HSS_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_HSS_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_HSS_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_IDU_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_IDU_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_IDU_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_IDU_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MDU_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MDU_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MDU_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MDU_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MFS_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MFS_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MFS_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MFS_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MGW_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MGW_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MGW_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MGW_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MME_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MME_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MME_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MME_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MSC_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MSC_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MSC_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MSC_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MSS_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MSS_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_MSS_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_MSS_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_NODEB_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_NODEB_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_NODEB_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_NODEB_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_ONT_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_ONT_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_ONT_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_ONT_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_PGW_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_PGW_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_PGW_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_PGW_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_SGSN_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_SGSN_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_SGSN_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_SGSN_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_SGW_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_SGW_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_SGW_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_SGW_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_WDM_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_WDM_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_WDM_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_WDM_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_XDSL_BOX_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_XDSL_BOX_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_XDSL_BOX_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_XDSL_BOX_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_XDSL_SPLITTER_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_XDSL_SPLITTER_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_XDSL_SPLITTER_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_XDSL_SPLITTER_EXPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_SPLICE_MODULE_REPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_SPLICE_MODULE_REPORT_ACTION");
	}

	public static ActionEnum ASSET_TRACKING_AREA_SPLICE_MODULE_EXPORT_ACTION() {
		return ActionEnum.get("ASSET_TRACKING_AREA_SPLICE_MODULE_EXPORT_ACTION");
	}

	public static ActionEnum SHOW_ASSIGNEE_CIRCUITS_BTS_REPORT_ACTION() {
		return ActionEnum.get("SHOW_ASSIGNEE_CIRCUITS_BTS_REPORT_ACTION");
	}

	public static ActionEnum SHOW_ASSIGNEE_CIRCUITS_BTS_EXPORT_ACTION() {
		return ActionEnum.get("SHOW_ASSIGNEE_CIRCUITS_BTS_EXPORT_ACTION");
	}

	public static ActionEnum SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT_ACTION() {
		return ActionEnum.get("SHOW_ASSIGNEE_CIRCUITS_NODEB_REPORT_ACTION");
	}

	public static ActionEnum SHOW_ASSIGNEE_CIRCUITS_NODEB_EXPORT_ACTION() {
		return ActionEnum.get("SHOW_ASSIGNEE_CIRCUITS_NODEB_EXPORT_ACTION");
	}

	public static ActionEnum SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_REPORT_ACTION() {
		return ActionEnum.get("SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_REPORT_ACTION");
	}

	public static ActionEnum SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_EXPORT_ACTION() {
		return ActionEnum.get("SHOW_ASSIGNEE_CIRCUITS_MISC_TRAFFIC_EXPORT_ACTION");
	}

	public static ActionEnum SHOW_CIRCUIT_DETAILS_ACTION() {
		return ActionEnum.get("SHOW_CIRCUIT_DETAILS_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_IP_PREFIX_LIST_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_ACCESS_LIST_STANDARD_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_ACCESS_LIST_IP_EXTENDED_ACTION");
	}

	public static ActionEnum ROUTER_ROUTING_ROUTE_POLICY_REPORT_ACTION() {
		return ActionEnum.get("ROUTER_ROUTING_ROUTE_POLICY_REPORT_ACTION");
	}

	public static ActionEnum EXPORT_ROUTER_ROUTING_ROUTE_POLICY_ACTION() {
		return ActionEnum.get("EXPORT_ROUTER_ROUTING_ROUTE_POLICY_ACTION");
	}

	public static ActionEnum DELETE_ROUTER_ROUTING_ROUTE_POLICY_ACTION() {
		return ActionEnum.get("DELETE_ROUTER_ROUTING_ROUTE_POLICY_ACTION");
	}

	public static ActionEnum EDIT_ROUTER_ROUTING_ROUTE_POLICY_ACTION() {
		return ActionEnum.get("EDIT_ROUTER_ROUTING_ROUTE_POLICY_ACTION");
	}

	public static ActionEnum CREATE_ROUTER_ROUTING_ROUTE_POLICY_ACTION() {
		return ActionEnum.get("CREATE_ROUTER_ROUTING_ROUTE_POLICY_ACTION");
	}

	public static ActionEnum CREATE_IP_ROUTING_TABLE_RECORD_ACTION() {
		return ActionEnum.get("CREATE_IP_ROUTING_TABLE_RECORD_ACTION");
	}

	public static ActionEnum DELETE_IP_ROUTING_TABLE_RECORD_ACTION() {
		return ActionEnum.get("DELETE_IP_ROUTING_TABLE_RECORD_ACTION");
	}

	public static ActionEnum EDIT_IP_ROUTING_TABLE_RECORD_ACTION() {
		return ActionEnum.get("EDIT_IP_ROUTING_TABLE_RECORD_ACTION");
	}

	public static ActionEnum EXPORT_IP_ROUTING_TABLE_RECORD_ACTION() {
		return ActionEnum.get("EXPORT_IP_ROUTING_TABLE_RECORD_ACTION");
	}

	public static ActionEnum IP_ROUTING_TABLE_RECORD_SHOW_REPORT_ACTION() {
		return ActionEnum.get("IP_ROUTING_TABLE_RECORD_SHOW_REPORT_ACTION");
	}

	public static ActionEnum CREATE_CAPACITY_PLANNING_INFO_ACTION() {
		return ActionEnum.get("CREATE_CAPACITY_PLANNING_INFO_ACTION");
	}

	public static ActionEnum EDIT_CAPACITY_PLANNING_INFO_ACTION() {
		return ActionEnum.get("EDIT_CAPACITY_PLANNING_INFO_ACTION");
	}

	public static ActionEnum DELETE_CAPACITY_PLANNING_INFO_ACTION() {
		return ActionEnum.get("DELETE_CAPACITY_PLANNING_INFO_ACTION");
	}

	public static ActionEnum RESTRICT_EDIT_ELEMENT_CUSTOMIZED_ATTRIBUTE() {
		return ActionEnum.get("RESTRICT_EDIT_ELEMENT_CUSTOMIZED_ATTRIBUTE");
	}

	public static ActionEnum HIDE_ELEMENT_CUSTOMIZED_ATTRIBUTE() {
		return ActionEnum.get("HIDE_ELEMENT_CUSTOMIZED_ATTRIBUTE");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_IDU_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_IDU_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_ADM_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_ADM_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_ONT_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_ONT_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_MTA_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_MTA_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_ROUTER_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_ROUTER_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_CORE_ELEMENT_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_CORE_ELEMENT_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_GGSN_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_GGSN_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_MGW_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_MGW_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_MME_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_MME_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_MSS_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_MSS_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_OPTICAL_SPLITTER_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_OPTICAL_SPLITTER_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_RNC_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_RNC_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_SGSN_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_SGSN_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_SGW_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_SGW_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_SRAN_CONTROLLER_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_SRAN_CONTROLLER_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_BOX_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_BOX_ACTION");
	}

	public static ActionEnum NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_SPLITTER_ACTION() {
		return ActionEnum.get("NE_FAILURE_IMPACT_ANALYSIS_ON_XDSL_SPLITTER_ACTION");
	}

	public static ActionEnum FAILURE_IMPACT_ANALYSIS_ON_SITE_ACTION() {
		return ActionEnum.get("FAILURE_IMPACT_ANALYSIS_ON_SITE_ACTION");
	}

	public static ActionEnum FAILURE_IMPACT_ANALYSIS_ON_LINK_ACTION() {
		return ActionEnum.get("FAILURE_IMPACT_ANALYSIS_ON_LINK_ACTION");
	}

	public static ActionEnum AUTO_IMPORTER_REPORTS_ACTION() {
		return ActionEnum.get("AUTO_IMPORTER_REPORTS_ACTION");
	}

	public static ActionEnum COPPER_DISTRIBUTION_FRAME_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("COPPER_DISTRIBUTION_FRAME_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum FIBER_DISTRIBUTION_FRAME_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("FIBER_DISTRIBUTION_FRAME_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum SITE_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("SITE_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum INTERNAL_LINK_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("INTERNAL_LINK_ASSET_HISTORY_ACTION");
	}
	
	public static ActionEnum TR_LINK_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("TR_LINK_ASSET_HISTORY_ACTION");
	}
	
	public static ActionEnum COPPER_CABLE_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("COPPER_CABLE_ASSET_HISTORY_ACTION");
	}
	
	public static ActionEnum COAX_CABLE_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("COAX_CABLE_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum FO_CABLE_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("FO_CABLE_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum MASK_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("MASK_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum ROUTER_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("ROUTER_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum ETHERNET_SWITCH_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("ETHERNET_SWITCH_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum WDM_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("WDM_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum ONT_ASSET_HISTORY_ACTION() {
		return ActionEnum.get("ONT_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum XDSL_BOX_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("XDSL_BOX_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum XDSL_SPLITTER_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("XDSL_SPLITTER_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum MTA_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("MTA_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum IDU_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("IDU_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum BTS_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("BTS_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum NODEB_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("NODEB_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum ENODEB_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("ENODEB_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum BSC_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("BSC_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum SGW_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("SGW_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum RNC_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("RNC_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum MSC_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("MSC_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum MSS_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("MSS_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum SGSN_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("SGSN_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum GGSN_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("GGSN_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum MGW_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("MGW_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum GNODEB_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("GNODEB_ASSET_HISTORY_ACTION");
	}

	public static ActionEnum MISCTRAFFIC_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("MISCTRAFFIC_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum COREELEMENT_ASSET_HISTORY_ACTION() {
	    return ActionEnum.get("COREELEMENT_ASSET_HISTORY_ACTION");
	}
	public static ActionEnum CONFIGURED_RING_SHOW_HISTORY_ACTION() {
	    return ActionEnum.get("CONFIGURED_RING_SHOW_HISTORY_ACTION");
	}
	public static ActionEnum NETWORK_ELEMENTS_SHOW_HISTORY_ACTION() {
	    return ActionEnum.get("NETWORK_ELEMENTS_SHOW_HISTORY_ACTION");
	}
}