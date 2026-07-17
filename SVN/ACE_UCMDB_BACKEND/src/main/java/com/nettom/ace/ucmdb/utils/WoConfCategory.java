package com.nettom.ace.ucmdb.utils;

public enum WoConfCategory {

	general(0),categories(1),boards(2), shelves(3),physicalInterfaces(4),subInterfaces(5),links(6),decomissionedLinks(7),virtualInterfaces(8),vpn(9),staticRoutingRecords(10),
	ospf(11),isis(12),bgpMainConfig(13),bgpUnicast(14),bgpVPN(15),bgpVPNV4(16),bgpVPLS(17),neighborRecords(18),bgpRouteReflectorClients(19),lambdaRoutes(20),signalFlowRecords(21),
	lambdaServices(22),mplsMainConfiguration(23),mplsLDP(24),mplsExplicitPath(25),routePolicy(26),routeMap(27),basicAccessList(28),standardAccessList(29),advancedAccessList(30),extendedAccessList(31),
	eLine(32),provisioning(33),passiveElements(34),qosConfiguration(35);
	
	private int value;
	
	WoConfCategory(int value) {
		this.value = value;
	}
	
	// the identifierMethod
	public int toInt() {
		return value;
	}
	
	// the valueOfMethod
	public static WoConfCategory fromInt(int value) {
		switch (value)
		{
		case 0:
			return general;
		case 1:
			return categories;
		case 2:
			return boards;
		case 3:
			return shelves;
		case 4:
			return physicalInterfaces;
		case 5:
			return subInterfaces;
		case 6:
			return links;
		case 7:
			return decomissionedLinks;
		case 8:
			return virtualInterfaces;
		case 9:
			return vpn;
		case 10:
			return staticRoutingRecords;
		case 11:
			return ospf;
		case 12:
			return isis;
		case 13:
			return bgpMainConfig;
		case 14:
			return bgpUnicast;
		case 15:
			return bgpVPN;
		case 16:
			return bgpVPNV4;
		case 17 :
			return bgpVPLS;
		case 18:
			return neighborRecords;
		case 19:
			return bgpRouteReflectorClients;
		case 20:
			return lambdaRoutes;
		case 21 :
			return signalFlowRecords;
		case 22 :
			return lambdaServices;
		case 23 :
			return mplsMainConfiguration;
		case 24 :
			return mplsLDP;
		case 25:
			return mplsExplicitPath;
		case 26:
			return routePolicy;
		case 27:
			return routeMap;
		case 28:
			return basicAccessList;
		case 29 :
			return standardAccessList;
		case 30:
			return advancedAccessList;
		case 31 :
			return extendedAccessList;
		case 32:
			return eLine;
		case 33:
			return provisioning;
		case 34:
			return passiveElements;
		case 35:
			return qosConfiguration;
			default:
				return general;
		}
	}
	
	public String toString() {

		switch (this)
		{
		case  general:
			return "General";
		case categories:
			return "Categories";
		case boards:
			return "Boards";
		case shelves:
			return "Shelves";
		case physicalInterfaces:
			return "Physical Interfaces";
		case subInterfaces:
			return "SubInterfaces";
		case links:
			return "Links";
		case decomissionedLinks:
			return "Decomissioned Links";
		case virtualInterfaces:
			return "Virtual Interfaces";
		case vpn:
			return "VPN";
		case staticRoutingRecords :
			return "Static Routing Records";
		case ospf:
			return "OSPF";
		case isis:
			return "ISIS";
		case bgpMainConfig:
			return "BGP Main Config";
		case bgpUnicast:
			return "BGP Unicast";
		case bgpVPN:
			return "BGP VPN";
		case bgpVPNV4:
			return "BGP VPNV4";
		case bgpVPLS:
			return "BGP VPLS"; 
		case neighborRecords:
			return "Neighbor Records";
		case bgpRouteReflectorClients:
			return "BGP Route Reflector Clients";
		case lambdaRoutes:
			return "Lambda Routes";
		case signalFlowRecords:
			return "Signal Flow Records";
		case lambdaServices:
			return "Lambda Services";
		case mplsMainConfiguration:	
			return "MPLS main configuration";
		case mplsLDP:
			return "MPLS LDP";
		case mplsExplicitPath:
			return "MPLS Explicit-Path";
		case routePolicy:
			return "Route Policy";
		case routeMap:
			return "Route Map";
		case basicAccessList:
			return "Basic Access List";
		case standardAccessList:
			return "Standard Access List";
		case advancedAccessList:
			return "Advanced Access List";
		case extendedAccessList:
			return "Extended Access List";
		case eLine:
			return "E-Line";
		case provisioning:
			return "Provisioning";
		case passiveElements:
			return "Passive Elements";
		case qosConfiguration:
			return "QOS configuration";

		default:
			return "General";

		}
	}
}
