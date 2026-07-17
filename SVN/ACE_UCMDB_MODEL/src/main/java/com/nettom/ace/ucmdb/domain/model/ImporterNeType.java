package com.nettom.ace.ucmdb.domain.model;

public class ImporterNeType {

	public enum NeTypes {

		ADM(1), ATM(2), BSC(3), BSC_ROUTE(4), BTS(5), BTS_ROUTE(6), DDF(7), DXX(8), ETHERNETSWITCH(9), GGSN(10),
		GSM_CELL(11), IDU(12), Internal_Link(13), MFS(14), MFS_ROUTE(15), MISC_ROUTE(16), Misc_Traffic(17),
		Misc_TrafficDestination(18), MSC(19), NODE_SLOT(20), NODE_SLOT_INTERCONNECTION(21), NODEB(22), NODEB_ROUTE(23),
		ODF(24), OPTICAL_LAMBDA(25), PROVISIONED_CIRCUIT(26), RNC(27), RNC_ROUTE(28), ROUTER(29), SGSN(30), SITE(31),
		Smart_Extension(32), SYNC_ROUTE(33), Sync_Traffic(34), TRANSMISSION_LINK(35), TRAU(36), TRAUBOARD(37),
		TRIBUTARY(38), KLM(39), TRAFFICMAPPING(40), SIGNALFLOW(41), CCINFORMATION(41), LAMBDAROUTE(42),
		NETWORKELEMENT(43), TRX(44), STATICROUTING(45), OSPFROUTING(46), VPN(47), RSVP(48), IPDATA(49), VLAN(50),
		SUBINTERFACE(51), LOOPBACKINTERFACE(52), VRF(53), OSPF(54), HSRP(55), ISISROUTING(56), Circuit_ROUTE(57),
		ATMSwitch(58), RSVP_Destination(59), Sync_Traffic_Destination(60), CIRCUIT_TRAFFIC(61), WDM(62), MSS(63),
		MGW(64), DWDM(65), RAN_BS(66), BATTERY(67), GENERATOR(68), IPVRFRECORD(69), ROUTING_TABLE(70), ACCESS_LIST(71),
		IP_PREFIX_LIST(72), ROUTE_MAP(73), MDU(74), OPTICAL_SPLITTER(75), ONT(76), MULTI_TECHNOLOGY_ACCESS(77), MDF(78),
		ZONE(79), LAC(80), RAC(81), PCU_CARD(82), ThreeG_CELL(83), ThreeGCarrier(84), GROUP(85), OPERATOR(86),
		GlobalValidationError(87), ENODEB(88), MME(89), SGW(90), SRanController(91), COREELEMENT(92), MW_CONFIG(93),
		LTE_CELL(94), TAC(95), INVENTORYNEIGHBOR(96), LambdaService(97), Circuit(98), LOGICALCIRCUIT(99),
		NECONNECTION(100), SAC(101), URA(102), FOCABLE(103), PW_CIRCUIT(104), AntennaSupport(105), RadioAntenna(106),
		AntennaArm(107), Repeater(108), Combiner(109), Splitter(110), TMA(111), TMB(112), Jumper(113), Feeder(114),
		PASSIVECATALOGCATEGORY(115), PASSIVENODECATEGORY(116), PASSIVECATALOG(117), PASSIVENODE(118), HLR(119),
		CGP(120), IPCLK(121), ENODEB_ROUTE(122), ALU_CIRCUIT(123), PlannedNode(124), LOS(125), Actual_Demand(126),
		SERVICEINSTANCE_INTERFACE(127), NEIGHBOR_RECORD(128), BGPROUTING(129), ISISINTERFACE(130),
		MPLSCONFIGURATION(131), ROUTE_BUILDER(132), INTERFACE_CONFIGURATION(133), ASSET(134), ISIS(135),
		NETWORKELEMENTDUMP(136), HSS(137), PGW(138), QosConfiguration(139), MwIduPMReading(140),
		RanLogicalInterface(141), Board(142), Mask(143), Cloud(144), XDSL_SPLITTER(145), XDSL_BOX(146),
		COAX_CABLE_TYPE(147), OSP_PATHWAY(148), COAX_CABLE(149), FO_CABLE(150), COPPER_CABLE(151),
		COPPER_CABLE_TYPE(151), FIBER_DISTRIBUTION_FRAME(152), COPPER_DISTRIBUTION_FRAME(153), OSP_JUMPERING(154),
		NEConfiguration(155), ServiceAccount(156), Customer(157), HQ_CE_RELATION(158), CUSTOMER_NE_RELATION(159),
		SLA_NE_RELATION(160), BARCODE_BATCH(161), WAREHOUSE_ASSET(162), SERVICE_ACCOUNT_NE_RELATION(163),
		CUSTOM_NE_ASSOCIATION(164), ZONE_LIST(165), REGION(166), CONFIGURED_RING_NE_RELATION(167), CONFIGURED_RING(168),
		MPLS_DETAILS(169), DISTRIBUTION_FRAME(170), NETWORK_SERVICE_PROVISIONING(171), QINQ_MPLS_VLAN(172), DOT1Q(173),
		QINQ_P2PILL_VLAN(174), QINQ_CUSTOMER_VLAN(175), SERVICE_OUTER_VLAN(176), VENDOR_CONTACT_PERSON(177),
		VENDOR(178), SITE_WAREHOUSE_ASSOCIATION(179), WF_ASSET_MOVEMENT(180), WF_ASSET_MOVEMENT_ITEM(181),
		IP_MANAGEMENT(182), IPDATAV6(183), NGOOSS_IP_MANAGEMENT(184), ADSL(185), ILL(186), Public_Ip_Prefix(187),
		DHCP_IP(188), SUBSCRIBER(189), CUSTOMER_SERVICE_TRAIL(190), PORT_CONNECTION(191), EXCHANGE(192), REQUEST(193),
		MACADDRESSTABLERECORD(194), ADDITIONAL_INFO(195),gNodeB(196);

		@SuppressWarnings("unused")
		private int value;

		// the identifierMethod
		NeTypes(int value) {
			this.value = value;
		}

		public static NeTypes NeTypeValueOf(String type) {
			if (type == null)
				return null;
			for (NeTypes atype : NeTypes.values()) {
				if (type.compareToIgnoreCase(atype.toString()) == 0) {
					return atype;
				}
			}
			return null;
		}

		public String toString() {
			switch (this) {
			case ADM:
				return "Adm";
			case WDM:
				return "Wdm";
			case ATM:
				return "Atm Switch";
			case BSC_ROUTE:
				return "Bsc Route";
			case BSC:
				return "Bsc";
			case BTS_ROUTE:
				return "Bts Route";
			case BTS:
				return "Bts";
			case DDF:
				return "DDF";
			case DXX:
				return "DXX";
			case ETHERNETSWITCH:
				return "Ethernet Switch";
			case GGSN:
				return "GGSN";
			case GSM_CELL:
				return "2G Cell";
			case IDU:
				return "Idu";
			case Internal_Link:
				return "Internal Link";
			case MFS_ROUTE:
				return "Mfs Route";
			case MFS:
				return "Mfs";
			case MISC_ROUTE:
				return "Misc Route";
			case Misc_TrafficDestination:
				return "IT/Misc Traffic Destination";
			case Misc_Traffic:
				return "IT/Misc Traffic";
			case MSC:
				return "MSC";
			case MSS:
				return "MSS";
			case MGW:
				return "MGW";
			case NODEB_ROUTE:
				return "NodeB Route";
			case NODEB:
				return "NodeB";
			case NODE_SLOT:
				return "Physical Configuration";
			case ODF:
				return "ODF";
			case OPTICAL_LAMBDA:
				return "Optical Lambda";
			case PROVISIONED_CIRCUIT:
				return "Provisioned Circuit";
			case RNC_ROUTE:
				return "Rnc Route";
			case RNC:
				return "Rnc";
			case ROUTER:
				return "Router";
			case SGSN:
				return "Sgsn";
			case SITE:
				return "Site";
			case Smart_Extension:
				return "Smart Extension";
			case SYNC_ROUTE:
				return "Sync Route";
			case Sync_Traffic:
				return "Sync Traffic";
			case TRANSMISSION_LINK:
				return "Transmission Link";
			case TRAUBOARD:
				return "TRAU Board";
			case TRAU:
				return "TRAU";
			case TRIBUTARY:
				return "Tributary";
			case NODE_SLOT_INTERCONNECTION:
				return "Interconnection";
			case KLM:
				return "KLM";
			case TRAFFICMAPPING:
				return "Traffic Port Assignment";
			case SIGNALFLOW:
				return "Signal Flow";
			case CCINFORMATION:
				return "CC Information";
			case LAMBDAROUTE:
				return "Logical Lambda Route";
			case NETWORKELEMENT:
				return "Network Element";
			case TRX:
				return "Trx";
			case STATICROUTING:
				return "Static Routing Protocol";
			case OSPFROUTING:
				return "OSPF Routing Protocol";
			case VPN:
				return "VPN";
			case RSVP:
				return "RSVP";
			case IPDATA:
				return "IPDATA";
			case IPDATAV6:
				return "IPDATAV6";
			case VLAN:
				return "VLAN";
			case SUBINTERFACE:
				return "SUBINTERFACE";
			case LOOPBACKINTERFACE:
				return "Logical Interface";
			case VRF:
				return "VRF";
			case OSPF:
				return "OSPF";
			case HSRP:
				return "HSRP";
			case ISISROUTING:
				return "ISIS Routing Protocol";
			case Circuit_ROUTE:
				return "Circuit Route";
			case ATMSwitch:
				return "ATM-Switch";
			case RSVP_Destination:
				return "RSVP-Destination";
			case Sync_Traffic_Destination:
				return "Sync-Traffic-Destination";
			case CIRCUIT_TRAFFIC:
				return "Circuit Traffic";
			case DWDM:
				return "DWDM";
			case RAN_BS:
				return "SRAN-BS";
			case BATTERY:
				return "Battery";
			case GENERATOR:
				return "Generator";
			case IPVRFRECORD:
				return "IP VRF Record";
			case ROUTING_TABLE:
				return "Routing Table";
			case ACCESS_LIST:
				return "Access List";
			case IP_PREFIX_LIST:
				return "IP Prefix List";
			case ROUTE_MAP:
				return "Route Map";
			case MDF:
				return "MDF";
			case MDU:
				return "MDU";
			case MULTI_TECHNOLOGY_ACCESS:
				return "Multi technology Access";
			case ONT:
				return "Ont";
			case OPTICAL_SPLITTER:
				return "Optical Splitter";
			case ZONE:
				return "Zone";
			case COREELEMENT:
				return "CoreElement";
			case LAC:
				return "LAC";
			case RAC:
				return "RAC";
			case PCU_CARD:
				return "Pcu Card";
			case ThreeG_CELL:
				return "3G Cell";
			case ThreeGCarrier:
				return "3G Carrier";
			case GROUP:
				return "Group";
			case OPERATOR:
				return "Operator";
			case ENODEB:
				return "eNodeB";
			case MME:
				return "MME";
			case SGW:
				return "SGW";
			case SRanController:
				return "SRanController";
			case MW_CONFIG:
				return "MW Configuration";
			case LTE_CELL:
				return "4G Cell";
			case TAC:
				return "TAC";
			case SAC:
				return "SAC";
			case URA:
				return "URA";
			case INVENTORYNEIGHBOR:
				return "Cell Neighbor";
			case LambdaService:
				return "Lambda Service";
			case Circuit:
				return "Circuit";
			case LOGICALCIRCUIT:
				return "Tunnel";
			case NECONNECTION:
				return "Network Element Connection";
			case FOCABLE:
				return "FO Cable";
			case PW_CIRCUIT:
				return "PW Circuit";
			case AntennaSupport:
				return "Antenna Support";
			case RadioAntenna:
				return "Radio Antenna";
			case Repeater:
				return "Repeater";
			case Combiner:
				return "Combiner";
			case Splitter:
				return "Splitter";
			case TMA:
				return "TMA";
			case TMB:
				return "TMB";
			case Jumper:
				return "Jumper";
			case Feeder:
				return "Feeder";
			case AntennaArm:
				return "Antenna Arm";
			case PASSIVECATALOGCATEGORY:
				return "Passive Catalog Category";
			case PASSIVENODECATEGORY:
				return "Passive Node Category";
			case PASSIVECATALOG:
				return "Passive Catalog";
			case PASSIVENODE:
				return "Passive Node";
			case HLR:
				return "HLR";
			case CGP:
				return "CGP";
			case IPCLK:
				return "IPCLK";
			case ENODEB_ROUTE:
				return "ENodeB Route";
			case ALU_CIRCUIT:
				return "Alu Circuit";
			case PlannedNode:
				return "Planned Node";
			case LOS:
				return "LOS";
			case SERVICEINSTANCE_INTERFACE:
				return "Service Instance Interface";
			case NEIGHBOR_RECORD:
				return "Neighbor Record";
			case BGPROUTING:
				return "BGP Routing Protocol";
			case ISISINTERFACE:
				return "Isis interface configuration";
			case MPLSCONFIGURATION:
				return "MPLS Configuration";
			case ROUTE_BUILDER:
				return "Route Builder";
			case INTERFACE_CONFIGURATION:
				return "Interface Configuration";
			case ASSET:
				return "Asset";
			case ISIS:
				return "ISIS";
			case NETWORKELEMENTDUMP:
				return "Network Element Dump";
			case HSS:
				return "HSS";
			case PGW:
				return "PGW";
			case QosConfiguration:
				return "QosConfiguration";
			case MwIduPMReading:
				return "MW IDU PM Reading";
			case RanLogicalInterface:
				return "Ran Logical Interface";
			case Board:
				return "Board";
			case Mask:
				return "Mask";
			case Cloud:
				return "Cloud";
			case XDSL_SPLITTER:
				return "xDSL Splitter";
			case XDSL_BOX:
				return "xDSL Box";
			case COAX_CABLE_TYPE:
				return "COAX CABLE TYPE";
			case OSP_PATHWAY:
				return "Osp Pathway";
			case COPPER_CABLE:
				return "Copper Cable";
			case COAX_CABLE:
				return "Coax Cable";
			case FO_CABLE:
				return "Fo Cable";
			case COPPER_CABLE_TYPE:
				return "Copper Cable Type";
			case FIBER_DISTRIBUTION_FRAME:
				return "Fiber Distribution Frame";
			case COPPER_DISTRIBUTION_FRAME:
				return "Copper Distribution  Frame";
			case OSP_JUMPERING:
				return "OSP Jumpering";
			case NEConfiguration:
				return "Logical Configuration";
			case ServiceAccount:
				return "Service Account";
			case Customer:
				return "Customer";
			case HQ_CE_RELATION:
				return "HQ CE Relation";
			case CUSTOMER_NE_RELATION:
				return "Customer NE Relation";
			case SLA_NE_RELATION:
				return "SLA NE Relation";
			case BARCODE_BATCH:
				return "BARCODE_BATCH";
			case WAREHOUSE_ASSET:
				return "WAREHOUSE_ASSET";
			case SERVICE_ACCOUNT_NE_RELATION:
				return "Service Account Ne Relation";
			case CUSTOM_NE_ASSOCIATION:
				return "Custom Ne Association";
			case ZONE_LIST:
				return "Zone List";
			case REGION:
				return "Region";
			case CONFIGURED_RING_NE_RELATION:
				return "Configured Ring NE Relation";
			case CONFIGURED_RING:
				return "Configured Ring";
			case DISTRIBUTION_FRAME:
				return "Distribution Frame";
			case MPLS_DETAILS:
				return "Mpls Details";
			case NETWORK_SERVICE_PROVISIONING:
				return "Network Service Provisioning";
			case QINQ_MPLS_VLAN:
				return "QinQ Mpls Vlan";
			case DOT1Q:
				return "DOT1Q";
			case QINQ_CUSTOMER_VLAN:
				return "QINQ CUSTOMER VLAN";
			case SERVICE_OUTER_VLAN:
				return "SERVICE OUTER VLAN";
			case VENDOR_CONTACT_PERSON:
				return "Vendor Contact Person";
			case VENDOR:
				return "Vendor";
			case WF_ASSET_MOVEMENT:
				return "Wf Asset Movement";
			case IP_MANAGEMENT:
				return "IP Management";
			case NGOOSS_IP_MANAGEMENT:
				return "NGOOSS IP Management";
			case ADSL:
				return "ADSL";
			case ILL:
				return "ILL";
			case Public_Ip_Prefix:
				return "Public IP Prefix";
			case DHCP_IP:
				return "DHCP IP";
			case PORT_CONNECTION:
				return "Port Connection";
			case EXCHANGE:
				return "Exchange";
			case REQUEST:
				return "Request";
			case ADDITIONAL_INFO:
				return "Additional Info";
			default:
				break;
			}
			return super.toString();
		}
	}
}
