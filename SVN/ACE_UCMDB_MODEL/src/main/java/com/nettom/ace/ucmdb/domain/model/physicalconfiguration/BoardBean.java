package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.awt.Color;
import java.time.LocalDateTime;
import java.util.Collection;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NptObjectImpl;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionDirection;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeBoard;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeInterface;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.PIUtil;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class BoardBean extends NptObjectImpl<NodeBoard>
		implements INodeBoard, IElementWithAdditionalInfo, IElementWithName {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unused")

	private int cabinet;
	private Integer indexOnCartRidge;
	private int shelf;
	private int slot;
	private NodeBoard boardView;
	private BoardBean protectionBoard;
	private BoardBean mergedBoard;
	private InvNode node;
	private BoardBean xpicBoard;
	private String nodeId;
	private InvNetworkElement invNetworkElement;

	private Color color;

	public static final int MOTHER_BOARD_INDEX = -1;

	public static enum PossibleBoardTypes {// Atm, Router, Ethernet Switch
		E1x32, FETHx8, STM, E1x24, E1x4x2, FETHx2, FETHx2x2, FETHx4x2, GETHx8, GETHx2, GETHx2x2, FETHx6_GETHx2,
		SIP200_8xE1, SIP200_4xFETH, SIP200_8xFETH, SIP400_2x1GETH, SIP400_5x1GETH, SIP400_1x10GETH, SIP400_8xE1,
		SIP400_24xE1CEoP, SIP600_1x10GETH, SIP600_10x1GETH, SIP600_5x1GETH, CEF720_48xGETH, ES_PLUS_20x1GETH,
		SupervisorEngine_720, SupervisorEngine_32, RouterSwitchProcessor_720, EnhancedFlexWAN, ServiceModule, SFPx2x2,
		E3x3, IOM, M10_1GB_XP_SFP, M20_1GB_XP_SFP, M20_1GB_XP_TX, ETHERNET_MDA_XP_48_miniRJ_21, M1_10GB_XP_XFP,
		M2_10GB_XP_XFP, ETHERNET_MDA_20_SFP, ETHERNET_MDA_60miniRJ21, ETHERNET_MDA_1XFP_10SFP, ETHERNET_MDA_1LC,
		HIGH_SCALE_MDA_10SFP, HIGH_SCALE_MDA_1XFP, PoS_MDA_8_SFP, PoS_MDA_16SFP, PoS_MDA_2_SFP, M4_CHOC3_AS_SFP,
		IMM_1_CFP, IMM_3_QSFP, IMM_12_SFPplus, IMM_4_XFP, IMM_5_XFP, IMM_8_XFP, IMM_48_SFP, IMM_48_RJ45, SF_CPM,
		ISA_MULTISERVICE, ISM_MG, PoS_MDA_1SC, M1_CHOC12_AS_SFP, CES_MDA_4_SFP, ATM_MDA_4_SFP, CES_MDA_1_SFP,
		ATM_MDA_16SFP, MCM_XP, CMA, CMA_4_SFP, CMA_5_SFP, CMA_8_RJ48c, CMA_8_RJ45, CMA_1000Base_1_SFP, CMA_CES_1_SFP,
		CMA_2_SFP, CMA_IMA_8_RJ48c, CMA_4_E3, M12_CHDS3_AS, DEFAULT, MDA_ETHERNET_XP_10_SFP, MDA_ETHERNET_XP_20_SFP,
		MDA_ETHERNET_XP_20_RJ45, MDA_ETHERNET_XP_48_miniRJ_21, MDA_ETHERNET_XP_1XFP, MDA_ETHERNET_XP_2XFP,
		MDA_ETHERNET_XP_4XFP, MDA_ETHERNET_20SFP, MDA_ETHERNET_60miniRJ21, MDA_ETHERNET_1XFP_10SFP, MDA_ETHERNET_1LC,
		MDA_HIGH_SCALE_10SFP, MDA_HIGH_SCALE_1XFP, MDA_PoS_16SFP, MDA_PoS_8SFP, MDA_PoS_2SFP, MDA_PoS_4SFP,
		// added for Cisco 12410
		PEM, BLOWER_MODULE, CSC, SFC, GSR16_ALARM, PRP2, PRP3, _12000_SIP_400, _12000_SIP_401, _12000_SIP_501,
		_12000_SIP_601, _12000_SIP_600, SPA_OC192POS_VSR, SPA_OC192POS_LR, SPA_OC192POS_XFP, SPA_2XOC48POS_RPR,
		SPA_1XCHOC12_DS0, SPA_1XCHSTM1_OC3, SPA_1XOC48POS_RPR, SPA_2XOC12_POS, SPA_4XOC12_POS, SPA_4XOC3_POS_V2,
		SPA_8XOC12_POS, SPA_8XOC3_POS, SPA_8XCHT1_E1, SPA_1XCHOC48_DS3, SPA_1XOC3_ATM_V2, SPA_3XOC3_ATM_V2,
		SPA_1XOC12_ATM_V2, SPA_2CHT3_CE_ATM, _4GE_SFP_LC, SPA_5X1GE_V2, SPA_8X1GE_V2, SPA_8X1FE_TX_V2, SPA_8XFE_TX,
		SPA_10X1GE_V2, SPA_1X10GE_L_V2, SPA_5X1GE, SPA_10X1GE, SPA_1XTENGE_XFP, SPA_2X1GE_V2, SPA_2XCT3_DS0,
		SPA_4XCT3_DS0, SPA_2XT3_E3, SPA_4XT3_E3,
		// added by dany for router Cisco 7609
		WS_X6748_GE_TX, _76_ES_T_2TG, _76_ES_T_2TGQ, WS_X6724_SFP, WS_F6700_DFC3BXL, WS_F6K_PFC3BXL, WS_F6700_CFC,
		// added for ethernet switch cisco catalyst 3750
		WS_C3750G_24TS, WS_C3750G_48TS, WS_C3750_24TS, WS_C3750_24T, WS_C3750_12S, WS_C3750_48TS, WS_C3750_24FS,
		// added for Router Cisco 7613
		WS_SVC_AGM_1_K9, ACE20_MOD_K9, WS_X6K_S2U_MSFC2, RSP720_3C, RSP720_3CXL, WS_SUP720, WS_SUP720_3B,
		WS_SUP720_3BXL, WS_SUP32_GE_3B, WS_SUP32_10GE_3B, PWR_6000_DC, WS_CAC_6000W, PWR_4000_DC, WS_CAC_4000W_US,
		WS_CAC_4000W_INT, WS_CAC_3000W, WS_C6K_13SLOT_FAN, SPA_4XCHT3_E3, SIP400_4xSTM1, SIP600_1xSTM64, SIP_200,
		SIP_400, SIP_600, SIP_SSC_400,
		// added for ethernet switch cisco catalyst 4948 and Nexus 5010
		WS_C4948, WS_C4948_10GE, N5K_C5010P_BF,
		// added for ethernet switch cisco catalyst 2960S
		WS_C2960S_48TD_L, WS_C2960S_24TD_L, WS_C2960S_48TS_L, WS_C2960S_24TS_L, WS_C2960S_48FPS_L, WS_C2960S_48FPD_L,
		WS_C2960S_48LPD_L, WS_C2960S_24PD_L, WS_C2960S_48LPS_L, WS_C2960S_24PS_L, WS_C2960S_STACK, WS_C2960PD_8TT_L,
		WS_C2960_8TC_L, WS_C2960_24TT_L, WS_C2960_48TT_L, WS_C2960_24LT_L, WS_C2960_24PC_L, WS_C2960_48PST_L,
		WS_C2960_48TC_L, WS_C2960G_8TC_L, WS_C2960G_24TC_L, WS_C2960G_48TC_L,
		// added for Router Cisco 7206VXR
		PA_MC_8TE1, PA_2E3, PA_MC_STM_1, PA_2FE, PA_GE, PA_A2_4E1XC_OC3SM, PA_A2_4E1XC_E3ATM, PA_A2_4E1YC_OC3SM,
		PA_A2_4E1YC_E3ATM, PA_A2_4T1C_OC3SM, PA_A2_4T1C_T3ATM, PA_A3_T3, PA_A3_E3, PA_A3_8T1IMA, PA_A3_8E1IMA,
		PA_12E_2FE, PA_8E, PA_5EFL, PA_4E, PA_2FEISL_TX, PA_2FEISL_FX, C7200_VXR_IO_2FE_E, PA_FE_TX, PA_FE_FX,
		C7200_VXR_IO, PA_E3, PA_T3, PA_T3_Plus, PA_CT3_4T1, PA_2CE1_PRI_75, PA_2CE1_PRI_120, PA_2CT1_PRI,
		PA_MC_8TE1_Plus, PA_MC_E3, PA_MC_T3, PA_MC_2T3_Plus, PA_MC_8E1_120, PA_MC_2E1_120, PA_MC_4T1, PA_MC_8T1, PA_2T3,
		PA_2T3_Plus, PA_4E1G_120, PA_4E1G_75, PA_MCX_2TE1, PA_MCX_4TE1, PA_MCX_8TE1, PA_MCX_8TE1_Plus,
		PA_VXA_1TE1_24_Plus, PA_VXA_1TE_30_Plus, PA_VXB_2TE1, PA_VXC_2TE1, PA_VXB_2TE1_Plus, PA_VXC_2TE1_Plus,
		C7200_VXR_IO_GE_E, PA_A1_OC3MM, PA_A1_OC3SMI, PA_A3_0C3MM, PA_A3_0C3SMI, PA_A3_OC3_SML, PA_SRP_OC12MM,
		PA_SRP_OC12SI, PA_100VG, C7200_IO, PA_POS_OC3_MM, PA_POS_OC3_SMI, PA_POS_OC_3SML,
		// added for Cisco AS5350
		_2E1_T1_DFC, RouterAS5350_MotherBoard, _4E1_T1_DFC, _8E1_T1_DFC, DFC,
		// added for Cisco AS5300
		Quad_E1_PRI, Octal_E1_PRI, MICA, Microcom, VoIP, _2BuiltIn_ETH_3cardsSlots,
		// added for ethernet switch cisco catalyst 3550
		WS_C3550_48_SMI, WS_C3550_48_EMI, WS_C3550_24_SMI, WS_C3550_24_EMI, WS_C3550_24PWR_SMI, WS_C3550_24PWR_EMI,
		WS_C3550_24_DC_SMI, WS_C3550_24_FX_SMI, WS_C3550_12G, WS_C3550_12T,
		// added for ethernet switch cisco catalyst 2950
		WS_C2950G_48_EI, WS_C2950G_24_EI, WS_C2950G_24_EI_DC, WS_C2950G_12_EI,
		// added for Ethernet 6509
		WS_X6K_S2_PFC2, WS_X6K_S2_MSFC2, WS_S32_GE_PISA, WS_S32_10GE_PISA, WS_SUP720_3BXL_WS_F6K_PFC3BXL, VS_S720_10G,
		VS_S720_10G_3C, VS_S720_10G_3CXL, WS_X6066_SLB_S_K9, WS_X6024_10FL_MT, WS_X6148_FE_SFP, WS_X6324_100FX_MM,
		WS_X6324_100FX_SM, WS_X6524_100FX_MM, WS_X6148_GE_TX, WS_X6148A_GE_TX, WS_X6148_RJ21, WS_X6148_21AF,
		WS_X6148_RJ21V, WS_X6148_RJ_45, WS_X6148_45AF, WS_X6148_RJ45V, WS_X6148A_RJ_45, WS_X6148A_RJ45AF,
		WS_X6148E_GE_45AT, WS_X6148X2_RJ_45, WS_X6148X2_45AF, WS_X6196_RJ_21, WS_X6196_21AF, WS_X6348_RJ21V,
		WS_X6348_RJ45, WS_X6348_RJ45V, WS_X6516_GE_TX, WS_X6548_GE_TX, WS_X6548_GE_45AF, WS_X6548V_GE_TX,
		WS_X6548_RJ_21, WS_X6548_RJ_45, WS_X6408A_GBIC, WS_X6416_GBIC, WS_X6516_GBIC, WS_X6516A_GBIC, WS_X6748_SFP,
		WS_X6816_GBIC, WS_X6704_10GE, WS_X6708_10G_3C, WS_X6708_10G_3CXL, WS_X6716_10G_3C, WS_X6716_10G_3CXL,
		VS_S2T_10G, VS_S2T_10G_XL, WS_X6148_GE_45AF, WS_X6148V_GE_TX, WS_X6148A_GE_45AF, WS_X6848_TX_2T,
		WS_X6848_TX_2TXL, WS_X6824_SFP_2T, WS_X6824_SFP_2TXL, WS_X6848_SFP_2T, WS_X6848_SFP_2TXL, WS_X6816_10G_2T,
		WS_X6816_10G_2TXL, WS_X6716_10T_3C, WS_X6716_10T_3CXL, WS_X6816_10T_2T, WS_X6816_10T_2TXL, WS_X6908_10G_2T,
		WS_X6908_10G_2TXL, WS_X6904_40G_2T, WS_X6904_40G_2TXL, _2x1000BASE_X, _2x10_100_1000BASE_TX, _2x10_100BASE_T,
		_16xE1_T1, WS_X6K_SUP2_2GE,
		// added for ethernet switch cisco catalyst 3560
		WS_C3560_8PC_S, WS_C3560_12PC_S, WS_C3560_24TS_S, WS_C3560_24TS_E, WS_3560_48TS_S, WS_3560_48TS_E,
		WS_3560_24PS_S, WS_3560_24PS_E, WS_3560_48PS_S, WS_3560_48PS_E, WS_3560G_24TS_S, WS_3560G_24TS_E,
		WS_3560G_48TS_S, WS_3560G_48TS_E, WS_3560G_24PS_S, WS_3560G_24PS_E, WS_C3560G_48PS_S, WS_C3560G_48PS_E,
		// added for Nexus 7010
		N7K_SUP2E, N7K_SUP2, N7K_SUP1, N7K_M224XP_23L, N7K_M206FQ_23L, N7K_M202CF_22L, N7K_M108X2_12L, N7K_M132XP_12L,
		N7K_M132XP_12, N7K_M148GS_11L, N7K_M148GS_11, N7K_M148GT_11L, N7K_M148GT_11, N7K_F248XP_25, N7K_F132XP_15,
		N7K_C7010_FAB_1, N7K_C7010_FAB_2, N7K_C7010_FAN_S, N7K_C7010_FAN_F, N7K_AC_6KW, N7K_AC_7_5KW_INT, N7K_DC_6KW,
		// added for ALU 7705 SAR 8
		_16_port_T1_E1_ASAP_Adapter_card, _32_port_T1_E1_ASAP_Adapter_card, _8_port_Ethernet_Adapter_Card,
		_8_port_Gigabit_Ethernet_Adapter_Card, _4_port_STM1_Clear_Channel_Adapter_Card,
		_2_port_STM1_Clear_Channel_Adapter_Card, _4_port_DS3_E3_Adapter_Card, _6_port_E_M__Adapter_Card,
		_12_port_Serial_Data_Interface_Card, Auxiliary_ALarm_Card, Packet_Microwave_Adapter_Card, Power_Injector_Card,
		_8_port_Voice_Teleprotection_Card, WDM_CWDM_1CH, CSM_A, CSM_B, WDM_CWDM_2CH, WDM_CWDM_4CH, WDM_CWDM_8CH,
		// added for Router 7750 R-7
		M48_1GB_XP_TX, M4_10GB_XP_XFP, _100BASE_FX, _10_100ETH_TX, GIGE_1_PORT_10GBASE, _10GB_DWDM_TUN, OC_12_SFP,
		OC_48_STM_16, OC_192_SR1_SM, OC3_CES_SFP_1_PORT, OC3_CES_SFP_4_PORT, OC12_CES_SFP, IMM_1x100GBASE,
		IMM_3x40GBASE, IMM_1x40GBASE_DWDM, IMM_12x10GBASE, _5_PORT_10GB_XFP, _8_PORT_10GB_XFP, _48_Port_1GB_SFP,
		IMM_1xSTM_256c_DWDM,
		// added new board for Router 7613
		WS_X6066_SLB_S_K9_7613, WS_X6708_10G,
		// added new board for Router 7609
		_7600_ES_40G3C, _7600_ES_40G3CXL, _76_ES_T_40G, _7600_ES_3CXL, _7600_ES_20G3CXL, _7600_ES_20G3C, RSP720_3B,
		RSP720_3BXL, RSP720_3C_GE, RSP720_3CXL_GE, RSP720_3C_10GE, RSP720_3CXL_10GE, SPA_4XOC3_ATM, SPA_4X1FE_TX_V2,
		SPA_24CHT1_CE_ATM,
		// added for Router Cisco 7606S
		_7600_SIP_200, _7600_SIP_400, _7600_SIP_600, SPA_2XOC3_POS, SPA_4XOC3_POS, SPA_1XOC12_POS,
		OSM_1OC48_POS_SS_Plus, OSM_1OC48_POS_SI_Plus, OSM_1OC48_POS_SL_Plus, OSM_2OC12_POS_MM_Plus,
		OSM_2OC12_POS_SI_Plus, OSM_4OC12_POS_SI_Plus, OSM_4OC3_POS_SI_Plus, OSM_8OC3_POS_SI_Plus, OSM_8OC3_POS_SL_Plus,
		SPA_2X1GE, _7600_ES20_10G3C, _7600_ES20_10G3CXL, _7600_ES20_GE3C, _7600_ES20_GE3CXL, SPA_1CHOC3_CE_ATM,
		SPA_4XT_Serial, OSM_1CHOC12_T1_SI, OSM_12CT3_T1, SPA_2XOC3_ATM, SPA_1XOC12_ATM, SPA_1XOC48_ATM, _7600_SSC_400,
		SPA_IPSEC_2G, WS_X6582_2PA, SPA_IPSEC_SSC400_1, SPA_IPSEC_SSC400_2, _7600_ES_Plus_2TG3C, _7600_ES_Plus_2TG3CXL,
		_7600_ES_Plus_20G3C, _7600_ES_Plus_20G3CXL, _7600_ES_Plus_4TG3C, _7600_ES_Plus_4TG3CXL, _7600_ES_Plus_40G3C,
		_7600_ES_Plus_40G3CXL, _76_ES_Plus_T_20G, _76_ES_Plus_T_40G, _76_ES_Plus_T_2TG, _76_ES_Plus_T_4TG,
		_76_ES_Plus_XC_20G3C, _76_ES_Plus_XC_20G3CXL, _76_ES_Plus_XC_40G3C, _76_ES_Plus_XC_40G3CXL,
		_76_ES_Plus_XT_2TG3C, _76_ES_Plus_XT_2TG3CXL, _76_ES_Plus_XT_4TG3C, _76_ES_Plus_XT_4TG3CXL, WS_SVC_SAMI_BB_K9,
		ACE20_SBC_K9, SPA_4XOC48POS_RPR, WS_SVC_SSL_1_K9,
		// added for Cisco Router 7301
		Cisco7301,
		// added new board for router 6509
		WS_X6716_10GE, WS_X6248_RJ_45,
		// added new board for Nexus 5010
		N5K_M1600, N5K_M1404, N5K_M1008, N5K_M1060,
		// added new board for ethernet switch cisco catalyst 3750
		WS_C3750G_24T_E, WS_C3750G_24TS_E, WS_C3750G_48PS_E, WS_C3750G_24TS_S1U, WS_C3750G_24TS_S, WS_C3750G_24PS_S,
		WS_C3750G_48TS_E, WS_C3750G_24TS_E1U, WS_C3750G_24T_S, WS_C3750G_48TS_S, WS_C3750G_48PS_S, WS_C3750_48PS_E,
		WS_C3750_48PS_S, WS_C3750_48TS_E, WS_C3750_48TS_S, WS_C3750G_24PS_E, WS_C3750_24PS_E, WS_C3750_24PS_S,
		WS_C3750_24TS_S, WS_C3750G_12S_E, WS_C3750G_12S_S, WS_C3750G_12S_SD, WS_C3750_24FS_S, WS_C3750G_16TD_E,
		WS_C3750G_16TD_S, WS_C3750G_24WS_S25, WS_C3750G_24WS_S50, WS_C3750G_24T,
		// added for Router Tellabs 8660
		_8_Port_Ethernet_10_100BASE_TX_IFM, _8_Port_Ethernet_100BASE_X_IFM,
		_2_PLus_6_Port_Ethernet_10_100_1000BASE_COMBO_IFM, _2_Port_Ethernet_1000BASE_X_IFM,
		_8_Port_Ethernet_1000BASE_X_IFM, _8_Port_STM_1_OC_3_POS_IFM, _4_Port_STM_4_OC_12_POS_IFM,
		_1_Port_STM_16_OC_48_POS_IFM, _4_Port_STM_1_OC3_ATM_IFM, _1_Port_chSTM_1_OC_3_Multiservice_IFM,
		_24_Port_chE1_T1_Multiservice_IFM,
		// added board for Router Cisco 2801
		VWIC_2MFT_E1, CISCO2801,
		// Cisco 6513
		WS_SUP720_BASE, WS_SVC_WISM_1_K9, WS_C6K_13SLT_FAN2, WS_F6K_PFC3A, WS_SVC_WISM_1_K9_D, WS_F6K_FE48_AF,
		WS_F6K_PWR, WS_F6K_VPWR, WS_F6700_DFC3CXL,

		// NEP Router
		NEP_64xE1, NEP_16xE2, NEP_4xE3, NEP_4xE4, NEP_16xSTM_1, NEP_16xSTM_4, NEP_16xSTM_16, NEP_16xSTM_64,
		NEP_16xSTM_256, NEP_48xEthernet, NEP_48xFastEthernet, NEP_48xGigaBitEthernet, NEP_48xTenGigaBitEthernet,
		NEP_48xFourtyGigaBitEthernet, NEP_24xSFP, NEP_64xFastEthernet, NEP_64xFastEthernet_5xE1, NEP_64xGigaBitEthernet,
		// Router 7513
		RSP16, RSP8, RSP4, RSP4PLUS, VIP6_80, VIP4_80, PA_2FE_TX, PA_POS_2OC3, VIP4_50, VIP2_50, VIP2_40,
		// Router 7705 SAR 18
		alarm, CSM, a2_choc3, a4_oc3, a4_chds3, a8_ethv2, a16_chds1v2, a16_chds1, a32_chds1v2,
		// Router 7705 SAR-M
		iom_sar, i7_lgb, i16_chds1, csm_3g,
		// Add missing board for Router 7609
		SPA_1XTENGE_XFP_V2, SPA_2X1GE_SYNCE,
		// Add missing board for Router 7705 SR 7
		_1GB_SFP_B, _10GB_XFP, _48_Port_1GB_TX,
		// Add new Board for Router 12416
		_1OC12X_ATM_SM, _1OC12X_ATM_MM, _4OC12X_POS_I_SC, _4OC12X_POS_M_SC, _1OC48X_POS_LR_SC, _1OC48X_POS_SR_SC,
		_16OC3X_POS_I_LC, _16OC3X_POS_M_MJ, _8OC3X_POS_IR_LC, _8OC3X_POS_MM_MJ, _4OC3X_POS_IR_LC, _4OC3X_POS_LR_LC,
		_4OC3X_POS_MM_MJ, _4OC3X_ATM_MM_SC, _4OC_3_ATM_ISE_IR_SC,
		// Add new Board for Router 7206
		NPE_G1, NPE_G2, NPE_400, SA_VAM2_PLUS, PA_4T_PLUS,
		// NE40E_8
		POS_8X155M_CARD, FLEX_ETH_8XGE_CARD, LAN_WAN_2X10G_N_CARD, ETH_12XGE_CARD, SRU, SFU, MPU, ETH_12XGF_CARD,

		// Add Board For NSN Flexi Edge
		ESMA, EXGA, ERGA, ESEA, EXDA, ERDA, EWGB, FPAA, EWGA, FPMA, FIPA,

		FIFA, BBU, PAS, PMU_POWER,
		// Add board for BTS3812E
		MAFU, WRFU, MTRU, NFAN, PSU, HBBI, EBBI, HBOI, EBOI, NBBI, HDLP, EDLP, NDLP, HULP, EULP, EULPd, NCCU, NDTI,
		NUTI, NMON, NMPT,
		// Add board for BTS3900
		GRFU, DRFU, FMU, GTMU, FAN, UPEU, USCU, UEIU, UCIU, UBRI, WMPT, WBBP, GTMUb,
		// Add board for BTS3900L
		MRFU, LRFU, LMPT, UTRP, LBBP,
		// Add board for DBS380
		MRRU, HBBU, EBBC,
		// Add board for DBS 3900
		TCU, UELP, UFLP, USLP2, GRRU, DRRU,
		// Add board for Nokia Metro BTS
		ESMB, FXDA, TRE, ESMC, FXEA,
		// Add Board For UltraSite GSM Edge BTS
		BBB, BOIA, DVGA, IFB, M2LA, PWSB, TSGB, TSX, VXRB,
		// Add Board For NSN Flexi WCDMA
		FTFA, FTIB, FTLB, WMHD, FTIA, MHAC, MHAD, FSMB, FRGC, FSMD, FRGF, FRGL, FSME, FRGP, FRGD,
		// Add board for ZTE BS 8700
		CC, UBPG, BPC, FS, SA, SE, PM, FA, ADTR_GU908, RTR_U216,
		// Add board for ZTE BS 8800
		FCE, RSU40_U216, RSU60E_GU908, RSU82_GU9016,
		// Add board for BTS 3900A
		UMPT, ME_3600X_24FS_M, PWR_ME3KX_DC, PWR_ME3KX_AC, ASA5580_20, ASA5580_2X10GE_SR, ASA5580_4GE_CU, ASA_SSM_20,
		ASA_180W_PWR_AC, ASA5540_K8,

		ACE_4710_K9,
		// Board for Cisco Router 2811
		CiscoRouter2811_MotherBoard, HWIC_D_9ESW, HWIC_D_9_ESW_POE, HWIC_4ESW, HWIC_4ESW_POE, HWIC_1GE_SFP, NME_16ES_1G,
		NME_16ES_1G_P, NM_16ESW, NM_16ESW_PWR, NM_16ESW_1GIG, NM_16ESW_PWR_1GIG,
		// Ps Board
		PWR_950_DC, PWR_1500_DC, PWR_1900_DC, PWR_2500_DC, PWR_2700_DC, PWR_4500_DC, PWR_7200_AC, PWR_7200_DC,
		PWR_GSR10_DC_B, _12000_16_DC_PEM, _12000_10_DC_PEM,

		// new board for Cisco 12416
		_4OC3X_ATM_IR_SC, SPA_1X10GE_WL_V2,

		WS_C3560_48PS_E, WS_C3750X_48T_S, WS_C3560_48PS_S,

		// Merged from wataniya: Cisco Routers
		PA_8T_V35, PA_8T_232, PA_8T_X21, PA_MC_2T1, PA_MC_STM1_MM, PA_A6_OC3MM, PA_A6_OC3SMI, PA_A6_OC3SML, PA_A6_T3,
		PA_A6_E3, PA_MC_STM1, PA_A3_OC3_MM, PA_A3_OC3SMI, PA_A3_OC3_SMI, PA_POS_OC3_SML, PA_POS_2OC_3SML,
		PA_POS_2OC_3MM, PA_POS_2OC_3SMI, PA_H, PA_2H, PA_A3_IMA_T1_E1, PA_POS_1OC3, PA_1FE_FX, PA_1FE_TX, PA_2FE_FX,
		// new board for ZTE BSCiZXG10
		SBCX, CMP, CLKG, ICM, RSVB,
		// new board for Cisco 12416
		ETH_1G_O_25_7345, ETH_10G_O_26_7345, CORE_FSMD, CORE_FSME, FPBA, FTPB, FTHA, PAS_BOARD, CORE_FXDA, CORE_FXEA,
		CORE_FXFB,
		// Tellabs 6310
		Tellabs6310_Chassis, SF20H, CCP1D_A, CDSP_DH, NP2GE_B, NP8S1_B, TSS3_A, HDS_B, TBUF, MCP18_B, CCP18_C, CCP18_A,
		MX1G6_A, TSS3,
		// IDU 20x
		IDU_20x, WD22GTMU1, WD22GTMUb,

		// BSC6900 GSM, UMTS, GU
		WP11PSAUa, WP11PSAUc, WP11SCUa, WP11PSCU0, WP11SCUb, WP11AEUa, WP11EIUa, WP11PCIU0, WP11PEUa, WP11AOUa,
		WD11TAO20, WP11UOIc, WP11DPUa, WP11AOUc, WP11OIUa, WP11POIU0, WP11POUa, WP11POUc, WP11UOIa, WD11TUO10, WP11SAUa,
		CORE_FSMD_Power, CORE_FRGP, HDS_C, WD22CMUEA, WD2E6FAN, WD22CMUA, WD41AFMU, WD2E5FAN, QWM2UTRP3, WD5MIRU281,
		WD5MJRUA880,
		// BTS3012
		DTMU, DEMU, NFCB, TRU, GMK1DBRU0, DDPU,

		// GPON
		GPON
	};

	public BoardBean(InvNode node, int cabinet, int shelf, int slot, int indexOnSlot, String boardType,
			TransmissionDirection direction, String relatedBoardType) {

		boardView = new NodeBoard();
		boardView.setBoardIndexOnSlot(indexOnSlot);

		this.cabinet = cabinet;
		this.shelf = shelf;
		this.slot = slot;
		this.node = node;
		boardView.setBoardTypeCode(boardType);
		boardView.setRelatedNodeBoard(relatedBoardType);
		boardView.setTransmissionDirection(direction);

		if (boardType != null) {
			// boardView.setSupportPmp(boardType.isSupportPmp());
			// boardView.setXpicSupport(boardType.isXpicSupport());
			// boardView.setPowerConsumption(boardType.getPower());
		}
	}

	public BoardBean(InvNode node, int cabinet, int shelf, Integer indexOnCartRidge, int slot, int indexOnSlot,
			String boardType, TransmissionDirection direction, String relatedBoardType) {

		boardView = new NodeBoard();
		boardView.setBoardIndexOnSlot(indexOnSlot);

		this.indexOnCartRidge = indexOnCartRidge;
		this.cabinet = cabinet;
		this.shelf = shelf;
		this.slot = slot;
		this.node = node;
		boardView.setBoardTypeCode(boardType);
		boardView.setRelatedNodeBoard(relatedBoardType);
		boardView.setTransmissionDirection(direction);

		if (boardType != null) {
			// boardView.setSupportPmp(boardType.isSupportPmp());
			// boardView.setXpicSupport(boardType.isXpicSupport());
			// boardView.setPowerConsumption(boardType.getPower());
		}
	}

	public BoardBean(InvNode node, int cabinet, int shelf, int slot, NodeBoard boardView, Color color) {
		this.cabinet = cabinet;
		this.shelf = shelf;
		this.color = color;
		this.slot = slot;
		this.boardView = boardView;
		this.node = node;
	}

	/*public BoardBean(InvNode node, int cabinet, int shelf, int slot, NodeBoard boardView) {
		this.cabinet = cabinet;
		this.shelf = shelf;
		this.slot = slot;
		this.boardView = boardView;
		this.node = node;
	}*/
	
	public BoardBean(String nodeId, int cabinet, int shelf, int slot, NodeBoard boardView) {
		this.cabinet = cabinet;
		this.shelf = shelf;
		this.slot = slot;
		this.boardView = boardView;
		this.nodeId = nodeId;
	}

	/*public BoardBean(String nodeId, int cabinet, int shelf, int slot, NodeBoard boardView) {
		this.cabinet = cabinet;
		this.shelf = shelf;
		this.slot = slot;
		this.boardView = boardView;
		this.nodeId = nodeId;
	}*/
	public BoardBean(InvNode node, int cabinet, int shelf, Integer indexOnCartRidge, int slot, NodeBoard boardView) {
		this.cabinet = cabinet;
		this.shelf = shelf;
		this.indexOnCartRidge = indexOnCartRidge;
		this.slot = slot;
		this.boardView = boardView;
		this.node = node;
	}

	public BoardBean(InvNode node, NodeBoard bb) {

		this.boardView = bb;
		this.node = node;
	}

	public BoardBean(InvNetworkElement invNetworkElement, NodeBoard nodeBoard) {
		this.invNetworkElement = invNetworkElement;
		this.boardView = nodeBoard;
	}

	public BoardBean copy() {

		BoardBean newInstance = new BoardBean(node.getId(), cabinet, shelf, slot, boardView);
		// (boardView.getId(), cabinet, shelf, slot, boardView.getBoardIndexOnSlot(),
		// boardView.getBoardTypeCode(), getDirection(),
		// boardView.getRelatedNodeBoard());
		newInstance.setIndexOnCartRidge(indexOnCartRidge);
		newInstance.getBoardView().setSlotId(boardView.getSlotId());
		newInstance.setProtection(isProtectionBoard());
		newInstance.setProtectionBoard(getProtectionBoard());
		newInstance.setXpicBoardInstance(getXpicBoardInstance());
		newInstance.setMergedBoard(getMergedBoard());
		newInstance.getBoardView().setNetStatus(boardView.getNetStatus());
		return newInstance;
	}

	public Color getColor() {
		return color;
	}

	public void setColor(Color color) {
		this.color = color;
	}

	public PossibleNodeType getNodeType() {
		if (node != null)
			return node.getNodeType();
		return null;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		if (node != null)
			node.setNodeType(nodeType);
	}

	public InvNode getNode() {
		return node;
	}

	public void setNode(InvNode node) {
		this.node = node;
	}

	public int getCabinet() {
		return cabinet;
	}

	public void setCabinet(int cabinet) {
		this.cabinet = cabinet;
	}

	public int getShelf() {
		return shelf;
	}

	public void setShelf(int shelf) {
		this.shelf = shelf;
	}

	public int getSlot() {
		return slot;
	}

	public void setSlot(int slot) {
		this.slot = slot;
	}

	public int getIndexOnSlot() {
		if (boardView.getBoardIndexOnSlot() == null)
			return 0;
		return boardView.getBoardIndexOnSlot();
	}

	public void setIndexOnSlot(int indexOnSlot) {
		this.boardView.setBoardIndexOnSlot(indexOnSlot);
	}

	public String getBoardTypeCode() {
		return boardView.getBoardTypeCode();
	}

	public void setBoardTypeCode(String boardDictionnary) {
		boardView.setBoardTypeCode(boardDictionnary);
	}

	public BoardBean getProtectionBoard() {
		return protectionBoard;
	}

	public String getCaption() {
		return boardView.getCaption();
	}

	public void setCaption(String caption) {
		boardView.setCaption(caption);
	}

	public String getTerminalId() {
		return boardView.getTerminalId();
	}

	public void setTerminalId(String terminalId) {
		boardView.setTerminalId(terminalId);
	}

	public String getFarEndId() {
		return boardView.getFarEndId();
	}

	public void setFarEndId(String farEndId) {
		boardView.setFarEndId(farEndId);
	}

	public void setModel(String model) {
		boardView.setModel(model);
	}

	public String getModel() {
		return boardView.getModel();
	}

	public void setPartNumber(String partNumber) {
		boardView.setPartNumber(partNumber);
	}

	public String getPartNumber() {
		return boardView.getPartNumber();
	}

	public String getDescription() {
		return boardView.getDescription();
	}

	public void setDescription(String desciprion) {
		this.boardView.setDescription(desciprion);
	}

	public String getManufacturerName() {
		return boardView.getManufacturerName();
	}

	public void setManufacturerName(String manufacturerName) {
		this.boardView.setManufacturerName(manufacturerName);
	}

	public LocalDateTime getManufacturingDate() {
		return boardView.getManufacturingDate();
	}

	public void setManufacturingDate(LocalDateTime manufacturingDate) {
		this.boardView.setManufacturingDate(manufacturingDate);
	}

	public String getBoardSerialNumber() {
		return boardView.getBoardSerialNumber();
	}

	public void setBoardSerialNumber(String boardSerialNumber) {
		this.boardView.setBoardSerialNumber(boardSerialNumber);
	}

	public TransmissionDirection getDirection() {
		return boardView.getTransmissionDirection();
	}

	public void setDirection(TransmissionDirection direction) {
		boardView.setTransmissionDirection(direction);
	}

	public String getId_Npt() {
		return boardView.getId();
	}

	public void setId_Npt(String id_Npt) {
		this.boardView.setId(id_Npt);
	}

	public String getRelatedBoardType() {
		return boardView.getRelatedNodeBoard();
	}

	public void setRelatedBoardType(String relatedBoardType) {
		this.boardView.setRelatedNodeBoard(relatedBoardType);
	}

	public static PossibleBoardTypes getPossibleBoardTypeFromString(String type) {

		for (PossibleBoardTypes atype : PossibleBoardTypes.values()) {
			if (type.compareTo(atype.toString()) == 0) {
				return atype;
			}
		}
		return null;
	}

	public PossibleBoardTypes getPossibleBoardType() {

		if (getBoardType() == null)
			return null;

		return getPossibleBoardTypeFromString(getBoardType());
	}

	public void setProtectionBoard(BoardBean protectionBoard) {
		this.protectionBoard = protectionBoard;
		boardView.setProtectionBoardId(protectionBoard == null ? null : protectionBoard.getId_Npt());
	}

	public BoardBean getMergedBoard() {
		return mergedBoard;
	}

	public void setMergedBoard(BoardBean mergedBoard) {
		this.mergedBoard = mergedBoard;
		if (mergedBoard != null)
			boardView.setMergedBoardId(mergedBoard.getId_Npt());
		else
			boardView.setMergedBoardId(null);
	}

	public BoardBean clone() {

		NodeBoard boardViewCloned = new NodeBoard(boardView.getId());
		boardViewCloned.setBoardIndexOnSlot(boardView.getBoardIndexOnSlot());
		boardViewCloned.setBoardSerialNumber(boardView.getBoardSerialNumber());
		boardViewCloned.setBoardTypeCode(boardView.getBoardTypeCode());
		boardViewCloned.setCaption(boardView.getCaption());
		boardViewCloned.setDescription(boardView.getDescription());
		boardViewCloned.setExternalCode(boardView.getExternalCode());
		boardViewCloned.setFarEndId(boardView.getFarEndId());
		boardViewCloned.setInformationSource(boardView.getInformationSource());
		boardViewCloned.setIssueNumber(boardView.getIssueNumber());
		boardViewCloned.setUsedTechnology(boardView.getUsedTechnology());
		boardViewCloned.setInterfaceType(boardView.getInterfaceType());
		boardViewCloned.setRanInterfaceTransmissionTechnology(boardView.getRanInterfaceTransmissionTechnology());
		boardViewCloned.setManufacturerName(boardView.getManufacturerName());
		boardViewCloned.setManufacturingDate(boardView.getManufacturingDate());
		boardViewCloned.setNodeInterfaces(boardView.getNodeInterfaces());
		boardViewCloned.setRelatedNodeBoard(boardView.getRelatedNodeBoard());
		boardViewCloned.setSlotId(boardView.getSlotId());
		boardViewCloned.setTerminalId(boardView.getTerminalId());
		boardViewCloned.setTransmissionDirection(boardView.getTransmissionDirection());
		boardViewCloned.setVersion(boardView.getVersion());
		boardViewCloned.setProtection(boardView.isProtection());
		boardViewCloned.setProtectionBoardId(boardView.getProtectionBoardId());
		boardViewCloned.setMergedBoardId(boardView.getMergedBoardId());
		boardViewCloned.setModel(boardView.getModel());
		boardViewCloned.setPartNumber(boardView.getPartNumber());
		boardViewCloned.setPowerConsumption(boardView.getPowerConsumption());
		boardViewCloned.setDimensionsAndWeight(boardView.getDimensionsAndWeight());
		boardViewCloned.setAdditionalInformation(boardView.getAdditionalInformation());
		boardViewCloned.setMinRxSensitivity(boardView.getMinRxSensitivity());
		boardViewCloned.setMaxRxSensitivity(boardView.getMaxRxSensitivity());
		boardViewCloned.setReceiverSensitivity(boardView.getReceiverSensitivity());
		boardViewCloned.setOutputPower(boardView.getOutputPower());
		boardViewCloned.setNoseFigure(boardView.getNoseFigure());
		boardViewCloned.setBandwidth(boardView.getBandwidth());
		boardViewCloned.setOsnrTolerance(boardView.getOsnrTolerance());
		boardViewCloned.setZeroDispersionSlope(boardView.getZeroDispersionSlope());
		boardViewCloned.setChromaticDispersionSlope(boardView.getChromaticDispersionSlope());
		boardViewCloned.setAttenuation(boardView.getAttenuation());
		boardViewCloned.setAmplifierGain(boardView.getAmplifierGain());
		boardViewCloned.setXpicBoardId(boardView.getXpicBoardId());
		boardViewCloned.setXpicSupport(boardView.isXpicSupport());
		boardViewCloned.setXpicBoard(boardView.isXpicBoard());
		boardViewCloned.setMaximumCapacity(boardView.getMaximumCapacity());
		boardViewCloned.setIsOdukProtection(boardView.getIsOdukProtection());
		boardViewCloned.setIsTransponderProtection(boardView.getIsTransponderProtection());
		boardViewCloned.setDumpsSerialNumber(boardView.getDumpsSerialNumber());

		BoardBean b = new BoardBean(node, cabinet, shelf, indexOnCartRidge, slot, boardViewCloned);
		return b;
	}

	public String getBoardType() {
		return boardView.getBoardTypeCode();

	}

	public NodeBoard getBoardView() {
		return boardView;
	}

	public String getInformationSource() {
		return boardView.getInformationSource();
	}

	public void setInformationSource(String informationSource) {
		this.boardView.setInformationSource(informationSource);
	}

	public void setBoardView(NodeBoard boardView) {
		this.boardView = boardView;
	}

	public Integer getIndexOnCartRidge() {
		return indexOnCartRidge;
	}

	public void setIndexOnCartRidge(Integer indexOnCartRidge) {
		this.indexOnCartRidge = indexOnCartRidge;
	}

	@Override
	public String toString() {
		return PIUtil.strValue(this);
	}

	public String getKey() {
		return getBoardKey(cabinet, shelf, indexOnCartRidge, slot, getIndexOnSlot());
	}

	public static String getBoardKey(int cabinet, int shelf, Integer indexOnCartRidge, int slot, int indexOnSlot) {
		StringBuffer sb = new StringBuffer();
		sb.append(cabinet);
		sb.append("_");
		sb.append(shelf);
		sb.append("_");
		if (indexOnCartRidge != null) {
			sb.append(indexOnCartRidge);
			sb.append("_");
		}
		sb.append(slot);
		sb.append("_");
		sb.append(indexOnSlot);

		return sb.toString();
	}

	public boolean isProtectionBoard() {
		if (boardView.isProtection() != null)
			return boardView.isProtection();
		return false;
	}

	public void setProtection(Boolean isProtection) {
		boardView.setProtection(isProtection);
	}

	public void setAdditionalInformation(String additionalInformation) {
		boardView.setAdditionalInformation(additionalInformation);
	}

	public String getAdditionalInformation() {
		return boardView.getAdditionalInformation();
	}

	public void setDimensionsAndWeight(String dimensionsAndWeight) {
		boardView.setDimensionsAndWeight(dimensionsAndWeight);
	}

	public String getDimensionsAndWeight() {
		return boardView.getDimensionsAndWeight();
	}

	public Float getOutputPower() {
		return boardView.getOutputPower();
	}

	public void setOutputPower(Float outputPower) {
		boardView.setOutputPower(outputPower);
	}

	public Float getMaxRxSensitivity() {
		return boardView.getMaxRxSensitivity();
	}

	public void setMaxRxSensitivity(Float maxRxSensitivity) {
		boardView.setMaxRxSensitivity(maxRxSensitivity);
	}

	public Float getMinRxSensitivity() {
		return boardView.getMinRxSensitivity();
	}

	public void setMinRxSensitivity(Float minRxSensitivity) {
		boardView.setMinRxSensitivity(minRxSensitivity);
	}

	public Float getReceiverSensitivity() {
		return boardView.getReceiverSensitivity();
	}

	public void setReceiverSensitivity(Float receiverSensitivity) {
		boardView.setReceiverSensitivity(receiverSensitivity);
	}

	public Float getOsnrTolerance() {
		return boardView.getOsnrTolerance();
	}

	public void setOsnrTolerance(Float osnrTolerance) {
		boardView.setOsnrTolerance(osnrTolerance);
	}

	public Float getChromaticDispersionSlope() {
		return boardView.getChromaticDispersionSlope();
	}

	public void setChromaticDispersionSlope(Float chromaticDispersionSlope) {
		boardView.setChromaticDispersionSlope(chromaticDispersionSlope);
	}

	public Float getZeroDispersionSlope() {
		return boardView.getZeroDispersionSlope();
	}

	public void setZeroDispersionSlope(Float zeroDispersionSlope) {
		boardView.setZeroDispersionSlope(zeroDispersionSlope);
	}

	public Float getAttenuation() {
		return boardView.getAttenuation();
	}

	public void setAttenuation(Float attenuation) {
		boardView.setAttenuation(attenuation);
	}

	public Float getNoseFigure() {
		return boardView.getNoseFigure();
	}

	public void setNoseFigure(Float noseFigure) {
		boardView.setNoseFigure(noseFigure);
	}

	public Float getBandwidth() {
		return boardView.getBandwidth();
	}

	public void setBandwidth(Float bandwidth) {
		boardView.setBandwidth(bandwidth);
	}

	public boolean isSupportPmp() {
		return boardView.isSupportPmp();
	}

	public void setSupportPmp(boolean isPMP) {
		boardView.setSupportPmp(isPMP);
	}

	public Float getAmplifierGain() {
		return boardView.getAmplifierGain();
	}

	public void setAmplifierGain(Float amplifierGain) {
		boardView.setAmplifierGain(amplifierGain);
	}

	public boolean isXpicSupport() {
		return boardView.isXpicSupport();
	}

	public void setXpicSupport(boolean xpicSupport) {
		boardView.setXpicSupport(xpicSupport);
	}

	public Boolean isXpicBoard() {
		if (boardView.isXpicBoard() != null)
			return boardView.isXpicBoard();
		return false;
	}

	public void setisXpicBoard(boolean isXpicBoard) {
		boardView.setXpicBoard(isXpicBoard);
	}

	public BoardBean getXpicBoardInstance() {
		return xpicBoard;
	}

	public void setPowerConsumption(Float powerConsumption) {
		boardView.setPowerConsumption(powerConsumption);
	}

	public Float getPowerConsumption() {
		return boardView.getPowerConsumption();
	}

	public Integer getIssueNumber() {
		return boardView.getIssueNumber();
	}

	public void setIssueNumber(Integer issueNumber) {
		this.boardView.setIssueNumber(issueNumber);
	}

	public void setXpicBoardInstance(BoardBean xpicBoard) {
		this.xpicBoard = xpicBoard;
		boardView.setXpicBoardId(xpicBoard == null ? null : xpicBoard.getId_Npt());
	}

	@Override
	public String getID_NPT() {
		return getId_Npt();
	}

	public String getName() {
		return getCaption();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Override
	public NodeBoard getNptView() {
		return boardView;
	}

	@Override
	public String getProtectionBoardId() {
		return (getProtectionBoard() != null) ? getProtectionBoard().getId_Npt() : null;
	}

	@Override
	public String getXpicBoardId() {
		return (getXpicBoardInstance() != null) ? getXpicBoardInstance().getId_Npt() : null;
	}

	public String getNetStatus() {
		return boardView.getNetStatus();
	}

	public void setNetStatus(String netStatus) {
		boardView.setNetStatus(netStatus);
	}

	public Float getMaximumCapacity() {
		return boardView.getMaximumCapacity();
	}

	public void setMaximumCapacity(Float maximumCapacity) {
		boardView.setMaximumCapacity(maximumCapacity);
	}

	public Boolean getIsOdukProtection() {
		return boardView.getIsOdukProtection();
	}

	public void setIsOdukProtection(Boolean isOdukProtection) {
		boardView.setIsOdukProtection(isOdukProtection);
	}

	public Boolean getIsTransponderProtection() {
		return boardView.getIsTransponderProtection();
	}

	public void setIsTransponderProtection(Boolean isTransponderProtection) {
		boardView.setIsTransponderProtection(isTransponderProtection);
	}

	@Override
	public String getElementName() {
		return getName();
	}

	public String getQualifiedName() {
		if (boardView.getBoardTypeCode() != null && getNode() != null && getNode().getNodeType() != null
				&& getNode().getName() != null) {

			String subSlot = getIndexOnSlot() == 0 ? "" + getIndexOnSlot() : "";

			StringBuffer buffer = new StringBuffer("Board ");
			buffer.append(boardView.getBoardTypeCode());
			buffer.append(" Sh");
			buffer.append(getShelf());
			buffer.append("/S");
			buffer.append(getSlot());
			buffer.append("/SS");
			buffer.append(subSlot);
			buffer.append(" at ");
			buffer.append(getNode().getNodeType());
			buffer.append(" ");
			buffer.append(getNode().getName());

			return buffer.toString();
		}
		return "";
	}

	public String getKeyCaption() {
		if (getBoardView().getBoardTypeCode() != null && getBoardView().getBoardTypeCode() != null) {

			String subSlot = getIndexOnSlot() == 0 ? "" + getIndexOnSlot() : "";

			StringBuffer buffer = new StringBuffer("[");
			buffer.append(getBoardView().getBoardTypeCode());
			buffer.append("-");
			buffer.append(" Sh");
			buffer.append(getShelf());
			buffer.append("/Slot");
			buffer.append(getSlot());
			buffer.append("/SS");
			buffer.append(subSlot);
			buffer.append("]");

			return buffer.toString();
		}
		return "";
	}

	@Override
	public String getElementId() {
		return getID_NPT();
	}

	public String getElementAdditionalInfoKey() {
		return getNode().getObjectId() + "/c" + getCabinet() + "/sh" + getShelf() + "/s" + getSlot() + "/sb"
				+ getIndexOnSlot();
	}

	public String getDumpsSerialNumber() {
		return getBoardView().getDumpsSerialNumber();
	}

	public void setDumpsSerialNumber(String dumpsSerialNumber) {
		getBoardView().setDumpsSerialNumber(dumpsSerialNumber);
	}

	@Override
	public <T extends INodeInterface> Collection<T> buildNodeInterfaces() {

		return null;
	}

	@Override
	public String getNodeInterfaceTypeAt(int indexOnBoard) {
		return null;
	}

	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	
}