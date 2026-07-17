//package com.nettom.ace.ucmdb.utils;
//
//import java.util.Collection;
//import java.util.HashMap;
//import java.util.Map;
//
//import com.nettom.ace.ucmdb.domain.model.UserTypes.BscTrafficType;
//import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
//import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
//import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;
//import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
//import com.nettom.ace.ucmdb.domain.model.network.Circuit;
//import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
//import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
//import com.nettom.ace.ucmdb.domain.model.network.gsm.BscPiece;
//import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
//import com.nettom.ace.ucmdb.domain.model.network.gsm.TrauBoard;
//import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
//
//public class TrafficUtils {
//	/** serialVersionUID */
//	private static final long serialVersionUID = 1L;
//	
////	private static final Log log = LogFactory.getLog(TrafficUtils.class);
//	// the standard values for TS and E1 bandwidth
//	public static int tsBandWidth = 64;
//	public static int tsTrafficForE1 = 31;
//	public static int e1BandWidth = 2048;
//	
//	/**
//	 * @param ts
//	 * @return the Kbps value equal to the parameter TS
//	 */
//	public static float convertFromTSToKbps(Long ts) {
//		// return (float) ts*tsBandWidth;
//		if(ts == 0)
//			return 0;
//		return (float) ts * e1BandWidth / tsTrafficForE1;
//	}
//
//	public static Map<String, Float> getNodeTraffic(DimTrafficNode node) {
//		Map<String, Float> traffics = new HashMap<String, Float>();
//		if(node instanceof BtsPiece)
//		{
//			BtsPiece piece = (BtsPiece) node;
//			if(piece.isTdm())
//			{
//				if(piece.getReqNbPcmChan4thisNodeBSFAlloc() != null)
//				{
//					traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(piece.getReqNbPcmChan4thisNodeBSFAlloc()));
//				}
//			}
//			else if(piece.isEthernet())
//			{
//				if(piece.getMbpsCapacity() != null)
//				{
//					traffics.put(UserDemandsTrafficTypes.REALTIME.toString(), piece.getMbpsCapacity() * 1024);
//				}
//			}
//		}
////		else if(node instanceof BscPiece)
////		{
////			BscPiece piece = (BscPiece) node;
////			long nbPcmChanReq = 0l;
////			if(piece.getTrafficType() == BscTrafficType.AtermuxCS)
////			{
////				Collection<TrauBoard> trauBoards = routingNetwork.getTrauBoradsByBsc(piece);
////				for (TrauBoard tb : trauBoards)
////				{
////					if(tb.getAterCsReqNbPcmChanBSFAlloc() != null)
////						nbPcmChanReq += tb.getAterCsReqNbPcmChanBSFAlloc();
////				}
////			}
////			
////			else if(piece.getTrafficType() == BscTrafficType.AtermuxPS)
////			{
////				if(piece.getAterPsGbReqNbPcmChanBSFAlloc() != null)
////					nbPcmChanReq = piece.getAterPsGbReqNbPcmChanBSFAlloc();
////			}
////			traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(nbPcmChanReq));
////		}
////		
////		else if(node instanceof MfsPiece)
////		{
////			MfsPiece piece = (MfsPiece) node;
////			if(piece.getGbReqNbPcmChanBeforeSFAlloc() != null)
////			{
////				traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(piece.getGbReqNbPcmChanBeforeSFAlloc()));
////			}
////		}
//		else if(node instanceof Rsvp)
//		{
//			Rsvp piece = (Rsvp) node;
//			traffics.put(piece.getFlowType().toString(), piece.getFlowLoad() * 1024);
//		}
//		else if(node instanceof CircuitTraffic)
//		{
//			CircuitTraffic piece = (CircuitTraffic) node;
//			
//			if(piece.getTrafficType() == TrafficType.E1)
//			{
//				traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31));
//			}
//			else
//				traffics.put(UserDemandsTrafficTypes.PRIORITY.toString(), piece.getCapacity() * 1024);
//		}
//		else if(node instanceof Circuit)
//		{
//			Circuit piece = (Circuit) node;
//			
//			if(piece.getTransmissionMode().equals(TransmissionMode.E1))
//			{
//				traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31));
//			}
//			else if(piece.getTransmissionMode().equals(TransmissionMode.ETHERNET))
//			{
//				traffics.put(piece.getDemandTrafficType().toString(), piece.getCapacity() * 1024);
//			}
//			else
//				traffics.put(UserDemandsTrafficTypes.CONTROL.toString(), piece.getCapacity() * 1024);
//		}
//		return traffics;
//	}
//
//	public static Float getNodeActualDemand(DimTrafficNode trafficNode) {
//		if(trafficNode == null)
//			return null;
//		
//		if(trafficNode instanceof CircuitTraffic)
//		{
//			CircuitTraffic oCircuit = (CircuitTraffic) trafficNode;
//			return oCircuit.getActualDemandsMbps();
//		}
//		else if(trafficNode instanceof Circuit)
//		{
//			Circuit oCircuit = (Circuit) trafficNode;
//			return oCircuit.getActualDemandsMbps();
//		}
//		else if(trafficNode instanceof BtsPiece)
//		{
//			BtsPiece oCircuit = (BtsPiece) trafficNode;
//			return oCircuit.getActualDemandsMbps();
//		}
//		return null;
//	}
//	
////	/**
////	 * @param node
////	 * @param trafficType
////	 * @param routingNetwork
////	 * @return the traffic value for the traffic node converted to Kbps
////	 */
////	public static float getNodeTraffic(DimTrafficNode node, UserDemandsTrafficTypes trafficType, RoutingNetwork routingNetwork) {
////		if(node instanceof BtsPiece)
////		{
////			BtsPiece piece = (BtsPiece) node;
////			if(piece.isTdm())
////			{
////				if(piece.getReqNbPcmChan4thisNodeBSFAlloc() != null)
////				{
////					return convertFromTSToKbps(piece.getReqNbPcmChan4thisNodeBSFAlloc());
////				}
////			}
////			else if(piece.isEthernet())
////			{
////				if(piece.getMbpsCapacity() != null)
////				{
////					return piece.getMbpsCapacity() * 1024;
////				}
////			}
////		}
////		else if(node instanceof BscPiece)
////		{
////			BscPiece piece = (BscPiece) node;
////			long nbPcmChanReq = 0l;
////			if(piece.getTrafficType() == BscTrafficType.AtermuxCS)
////			{
////				Collection<TrauBoard> trauBoards = routingNetwork.getTrauBoradsByBsc(piece);
////				for (TrauBoard tb : trauBoards)
////				{
////					if(tb.getAterCsReqNbPcmChanBSFAlloc() != null)
////						nbPcmChanReq += tb.getAterCsReqNbPcmChanBSFAlloc();
////				}
////			}
////			
////			else if(piece.getTrafficType() == BscTrafficType.AtermuxPS)
////			{
////				if(piece.getAterPsGbReqNbPcmChanBSFAlloc() != null)
////					nbPcmChanReq = piece.getAterPsGbReqNbPcmChanBSFAlloc();
////			}
////			
////			return convertFromTSToKbps(nbPcmChanReq);
////		}
////		
////		else if(node instanceof MfsPiece)
////		{
////			MfsPiece piece = (MfsPiece) node;
////			if(piece.getGbReqNbPcmChanBeforeSFAlloc() != null)
////			{
////				return convertFromTSToKbps(piece.getGbReqNbPcmChanBeforeSFAlloc());
////			}
////		}
////		else if(node instanceof Rsvp)
////		{
////			Rsvp piece = (Rsvp) node;
////			return piece.getFlowLoad() * 1024;
////		}
////		else if(node instanceof CircuitTraffic)
////		{
////			CircuitTraffic piece = (CircuitTraffic) node;
////			if(piece.getTrafficType() == TrafficType.E1)
////			{
////				return convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31);
////			}
////			else
////				return piece.getCapacity() * 1024;
////		}
////		else if(node instanceof Circuit)
////		{
////			Circuit piece = (Circuit) node;
////			if(piece.getTransmissionMode() == TransmissionMode.E1)
////			{
////				return convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31);
////			}
////			else
////				return piece.getCapacity() * 1024;
////		}
////		return 0;
////	}
////	
////	/**
////	 * @param trafficNodeId
////	 * @param routingNetwork
////	 * @return the traffic value for each traffic type on traffic node
////	 */
////	public static Map<String, Float> getNodeTraffic(String trafficNodeId, RoutingNetwork routingNetwork) {
////		DimTrafficNode trafficNode = routingNetwork.getTrafficNodeMap().get(trafficNodeId);
////		if(trafficNode != null)
////			return getNodeTraffic(trafficNode, routingNetwork);
////		return null;
////	}
////	
////	/**
////	 * @param node
////	 * @param routingNetwork
////	 * @return the traffic value for each traffic type on traffic node
////	 */
////	public static Map<String, Float> getNodeTraffic(DimTrafficNode node, RoutingNetwork routingNetwork) {
////		Map<String, Float> traffics = new HashMap<String, Float>();
////		if(node instanceof BtsPiece)
////		{
////			BtsPiece piece = (BtsPiece) node;
////			if(piece.isTdm())
////			{
////				if(piece.getReqNbPcmChan4thisNodeBSFAlloc() != null)
////				{
////					traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(piece.getReqNbPcmChan4thisNodeBSFAlloc()));
////				}
////			}
////			else if(piece.isEthernet())
////			{
////				if(piece.getMbpsCapacity() != null)
////				{
////					traffics.put(UserDemandsTrafficTypes.REALTIME.toString(), piece.getMbpsCapacity() * 1024);
////				}
////			}
////		}
////		else if(node instanceof BscPiece)
////		{
////			BscPiece piece = (BscPiece) node;
////			long nbPcmChanReq = 0l;
////			if(piece.getTrafficType() == BscTrafficType.AtermuxCS)
////			{
////				Collection<TrauBoard> trauBoards = routingNetwork.getTrauBoradsByBsc(piece);
////				for (TrauBoard tb : trauBoards)
////				{
////					if(tb.getAterCsReqNbPcmChanBSFAlloc() != null)
////						nbPcmChanReq += tb.getAterCsReqNbPcmChanBSFAlloc();
////				}
////			}
////			
////			else if(piece.getTrafficType() == BscTrafficType.AtermuxPS)
////			{
////				if(piece.getAterPsGbReqNbPcmChanBSFAlloc() != null)
////					nbPcmChanReq = piece.getAterPsGbReqNbPcmChanBSFAlloc();
////			}
////			traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(nbPcmChanReq));
////		}
////		
////		else if(node instanceof MfsPiece)
////		{
////			MfsPiece piece = (MfsPiece) node;
////			if(piece.getGbReqNbPcmChanBeforeSFAlloc() != null)
////			{
////				traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(piece.getGbReqNbPcmChanBeforeSFAlloc()));
////			}
////		}
////		else if(node instanceof Rsvp)
////		{
////			Rsvp piece = (Rsvp) node;
////			traffics.put(piece.getFlowType().toString(), piece.getFlowLoad() * 1024);
////		}
////		else if(node instanceof CircuitTraffic)
////		{
////			CircuitTraffic piece = (CircuitTraffic) node;
////			
////			if(piece.getTrafficType() == TrafficType.E1)
////			{
////				traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31));
////			}
////			else
////				traffics.put(UserDemandsTrafficTypes.PRIORITY.toString(), piece.getCapacity() * 1024);
////		}
////		else if(node instanceof Circuit)
////		{
////			Circuit piece = (Circuit) node;
////			
////			if(piece.getTransmissionMode().equals(TransmissionMode.E1))
////			{
////				traffics.put(UserDemandsTrafficTypes.BTS_TRAFFIC.toString(), convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31));
////			}
////			else if(piece.getTransmissionMode().equals(TransmissionMode.ETHERNET))
////			{
////				traffics.put(piece.getDemandTrafficType().toString(), piece.getCapacity() * 1024);
////			}
////			else
////				traffics.put(UserDemandsTrafficTypes.CONTROL.toString(), piece.getCapacity() * 1024);
////		}
////		return traffics;
////	}
////	
////	/**
////	 * The mpls route is a route that is filled when loading server from database, this route is not saved and is a part from the Node Route (BtsPiece...), this part is from Router(Csg) to
////	 * Router(Masg), as showing the function return List<List<String>>, the list contain one list in case of only main route and two list in case of main and protection
////	 * 
////	 * @param nodeTraffic
////	 * @return
////	 */
////	public static List<List<String>> getMplsRouteNodes(DimTrafficNode nodeTraffic) {
////		if(nodeTraffic != null)
////		{
////			String mplsRoutes = nodeTraffic.getMplsNodeRoute();
////			if(mplsRoutes != null)
////			{
////				if(mplsRoutes.contains("|"))
////				{
////					List<List<String>> routesList = new ArrayList<List<String>>();
////					String[] routes = mplsRoutes.split("\\|");
////					for (String route : routes)
////					{
////						if(!route.contains(":"))
////							continue;
////						List<String> ids = new ArrayList<String>();
////						String[] nodes = route.split(":");
////						for (int i = 0; i < nodes.length; i++)
////						{
////							String nodeString = nodes[i];
////							ids.add(nodeString);
////						}
////						routesList.add(ids);
////					}
////					return routesList;
////				}
////			}
////		}
////		return null;
////	}
////	
////	/**
////	 * @param mplsRoutes
////	 * @param node
////	 * @return if node is into the MPLS route check if the node is found between the nodes of the MPLS nodes, and isn't the last one. As the last one in route identifies where the MPLS route is
////	 *         stopped
////	 */
////	public static boolean intoNodeMpls(List<List<String>> mplsRoutes, DimNode node) {
////		if(mplsRoutes == null)
////			return false;
////		for (List<String> route : mplsRoutes)
////		{
////			int i = 0;
////			for (String nodeId : route)
////			{
////				if(nodeId.equals(node.getId()) && i != (route.size() - 1))
////					return true;
////				i++;
////			}
////		}
////		return false;
////	}
////	
////	/**
////	 * @param node
////	 * @param routingNetwork
////	 * @return true if the node parent has a type supporting the LSP layer
////	 */
////	public static boolean isLspNode(DimNode node, RoutingNetwork routingNetwork) {
////		if(node != null)
////		{
////			if(node instanceof RouterPiece)
////			{
////				RouterPiece routerPiece = (RouterPiece) node;
////				if(routerPiece.getRouter() != null)
////					if(routerPiece.getRouter().getType() != null)
////					{
////						RouterType routerType = routingNetwork.getRouterType(routerPiece.getRouter().getType().getId());
////						if(routerType != null)
////						{
////							if(routerType.getSupportedProtocols() != null)
////							{
////								for (SupportedProtocol protocol : routerType.getSupportedProtocols())
////									if(protocol.getSupportedProtocol() != null)
////										if(protocol.getSupportedProtocol() == SupportedProtocols.LSP_AWARE)
////											return true;
////							}
////						}
////					}
////			}
////			else if(node instanceof EthernetSwitchPiece)
////			{
////				EthernetSwitchPiece ethPiece = (EthernetSwitchPiece) node;
////				if(ethPiece.getEthernetSwitch() != null)
////					if(ethPiece.getEthernetSwitch().getType() != null)
////					{
////						EthernetSwitchType ethType = routingNetwork.getEthSwitchType(ethPiece.getEthernetSwitch().getType().getId());
////						if(ethType != null)
////						{
////							if(ethType.getSupportedProtocols() != null)
////							{
////								for (SupportedProtocol protocol : ethType.getSupportedProtocols())
////									if(protocol.getSupportedProtocol() != null)
////										if(protocol.getSupportedProtocol() == SupportedProtocols.LSP_AWARE)
////											return true;
////							}
////						}
////					}
////			}
////			else if(node instanceof Router)
////			{
////				Router router = (Router) node;
////				if(router.getType() != null)
////				{
////					RouterType routerType = routingNetwork.getRouterType(router.getType().getId());
////					if(routerType != null)
////					{
////						if(routerType.getSupportedProtocols() != null)
////						{
////							for (SupportedProtocol protocol : routerType.getSupportedProtocols())
////								if(protocol.getSupportedProtocol() != null)
////									if(protocol.getSupportedProtocol() == SupportedProtocols.LSP_AWARE)
////										return true;
////						}
////					}
////				}
////			}
////			else if(node instanceof EthernetSwitch)
////			{
////				EthernetSwitch eth = (EthernetSwitch) node;
////				if(eth.getType() != null)
////				{
////					EthernetSwitchType ethType = routingNetwork.getEthSwitchType(eth.getType().getId());
////					if(ethType != null)
////					{
////						if(ethType.getSupportedProtocols() != null)
////						{
////							for (SupportedProtocol protocol : ethType.getSupportedProtocols())
////								if(protocol.getSupportedProtocol() != null)
////									if(protocol.getSupportedProtocol() == SupportedProtocols.LSP_AWARE)
////										return true;
////						}
////					}
////				}
////			}
////		}
////		return false;
////	}
////	
////	/**
////	 * @param node
////	 * @return true if the node parent or the node has the PW feature enabled
////	 */
////	public static boolean isPwNode(DimNode node) {
////		if(node != null)
////		{
////			if(node instanceof RouterPiece)
////			{
////				RouterPiece routerPiece = (RouterPiece) node;
////				if(routerPiece.getRouter() != null)
////					if(routerPiece.getRouter().getEnablePW())
////						return true;
////			}
////			else if(node instanceof EthernetSwitchPiece)
////			{
////				EthernetSwitchPiece ethPiece = (EthernetSwitchPiece) node;
////				if(ethPiece.getEthernetSwitch() != null)
////					if(ethPiece.getEthernetSwitch().getEnablePW())
////						return true;
////			}
////			else if(node instanceof AdmPiece)
////			{
////				AdmPiece admPiece = (AdmPiece) node;
////				if(admPiece.getAdm() != null)
////					if(admPiece.getAdm().getEnablePW())
////						return true;
////			}
////			else if(node instanceof IduPiece)
////			{
////				IduPiece iduPiece = (IduPiece) node;
////				if(iduPiece.getIdu() != null)
////					if(iduPiece.getIdu().getEnablePW())
////						return true;
////			}
////			else if(node instanceof AtmSwitchPiece)
////			{
////				AtmSwitchPiece atmPiece = (AtmSwitchPiece) node;
////				if(atmPiece.getAtmSwitch() != null)
////					if(atmPiece.getAtmSwitch().getEnablePW())
////						return true;
////			}
////			else if(node instanceof Router)
////			{
////				Router router = (Router) node;
////				if(router.getEnablePW())
////					return true;
////			}
////			else if(node instanceof EthernetSwitch)
////			{
////				EthernetSwitch eth = (EthernetSwitch) node;
////				if(eth.getEnablePW())
////					return true;
////			}
////			else if(node instanceof AtmSwitch)
////			{
////				AtmSwitch atm = (AtmSwitch) node;
////				if(atm.getEnablePW())
////					return true;
////			}
////			else if(node instanceof Idu)
////			{
////				Idu idu = (Idu) node;
////				if(idu.getEnablePW())
////					return true;
////			}
////			else if(node instanceof Adm)
////			{
////				Adm adm = (Adm) node;
////				if(adm.getEnablePW())
////					return true;
////			}
////			else if(node instanceof ONT || node instanceof OntPiece)
////			{
////				return true;
////			}
////			else if(node instanceof XDSLSplitter || node instanceof XDSLSplitterPiece)
////			{
////				return true;
////			}
////		}
////		return false;
////	}
////	
////	/**
////	 * @param dimTraffic
////	 * @param intoLsp
////	 * @param intoPw
////	 * @param routingNetwork
////	 * @return the transport for traffic type of the traffic node with/without Lsp or PW
////	 */
////	public static TransportMode getTransportMode(DimTraffic dimTraffic, boolean intoLsp, boolean intoPw, RoutingNetwork routingNetwork) {
////		DimNode parentTrafficNode = routingNetwork.getNodesMap().get(dimTraffic.getTrafficNodeId());
////		DimTrafficNode dimTrafficNode = routingNetwork.getTrafficNodeMap().get(dimTraffic.getGroupId());
////		return getTransportMode(dimTrafficNode, parentTrafficNode, dimTraffic.getTrafficType(), intoLsp, intoPw, routingNetwork);
////		
////	}
////	
////	/**
////	 * @param dimTrafficNode
////	 * @param parentTrafficNode
////	 * @param trafficType
////	 * @param intoLsp
////	 * @param intoPw
////	 * @param routingNetwork
////	 * @return the transport mode with or without LSP or PW
////	 */
////	public static TransportMode getTransportMode(DimTrafficNode dimTrafficNode, DimNode parentTrafficNode, UserDemandsTrafficTypes trafficType, boolean intoLsp, boolean intoPw,
////	        RoutingNetwork routingNetwork) {
////		
////		if(parentTrafficNode != null)
////		{
////			if(intoPw && !intoLsp)
////				return TransportMode.ETH;
////			
////			if(dimTrafficNode instanceof BtsPiece && ((BtsPiece) dimTrafficNode).getTrafficType() == UserDemandsTrafficTypes.REALTIME)
////			
////			{
////				return TransportMode.ETH;
////			}
////			else if(parentTrafficNode instanceof NodeB)
////			{
////				NodeB nodeB = (NodeB) parentTrafficNode;
////				
////				NodeBTransmissionTechnology techno = NodeBTransmissionTechnology.ATM_Ethernet;
////				if(nodeB.getType() != null)
////				{
////					NodeBType nodeBType = routingNetwork.getNodeBTypeMap().get(nodeB.getType().getId());
////					if(nodeBType != null)
////						if(nodeBType.getNodeBTransmissionTechnology() != null)
////							techno = nodeBType.getNodeBTransmissionTechnology();
////				}
////				if(techno == NodeBTransmissionTechnology.ATM_Ethernet)
////				{
////					if(trafficType == UserDemandsTrafficTypes.REALTIME)
////						techno = NodeBTransmissionTechnology.ATM;
////					else
////						techno = NodeBTransmissionTechnology.Ethernet;
////				}
////				if(techno == NodeBTransmissionTechnology.ATM && !intoLsp)
////					return TransportMode.ATM;
////				else
////					return TransportMode.ETH;
////			}
////			else if(parentTrafficNode instanceof CircuitTraffic)
////			{
////				CircuitTraffic traffic = (CircuitTraffic) parentTrafficNode;
////				if(traffic.getTrafficType() != null)
////					if(traffic.getTrafficType() == UserTypes.TrafficType.ETH)
////					{
////						return TransportMode.ETH;
////					}
////			}
////			else if(parentTrafficNode instanceof Circuit)
////			{
////				Circuit traffic = (Circuit) parentTrafficNode;
////				if(traffic.getTransmissionMode() != null)
////					if(traffic.getTransmissionMode() == TransmissionMode.E1)
////					{
////						return TransportMode.ATM;
////					}
////				return TransportMode.ETH;
////			}
////			else if(parentTrafficNode instanceof Rsvp)
////			{
////				return TransportMode.ETH;
////			}
////			else if(parentTrafficNode instanceof Rnc)
////				return TransportMode.ETH;
////			else if(!(parentTrafficNode instanceof NodeB) & !(parentTrafficNode instanceof MiscTraffic) && intoLsp)
////				return TransportMode.ETH;
////		}
////		return TransportMode.ATM;
////	}
////	
////	/**
////	 * @param trLinkId
////	 * @param routingNetwork
////	 * @return the Link Ethernet transport mode return MLPPP if the link doesn't support the Ethernet mode and can convert from Ethernet to MLPPP. return SDH_ETH for SDH link return ETHernet for other
////	 *         cases
////	 */
////	public static TransportMode getLinkTransportMode(String trLinkId, RoutingNetwork routingNetwork) {
////		
////		TransportMode transportModeOnLink = TransportMode.MLPPP;
////		if(trLinkId == null)
////			return transportModeOnLink;
////		DimLink trLink = routingNetwork.getLinksMap().get(trLinkId);
////		if(trLink != null && trLink.getType() != null)
////		{
////			DimLinkType trLinkType = routingNetwork.getTransmissionLinkType(trLink.getType().getId());
////			
////			if(trLinkType != null)
////			{
////				boolean ethToMlppp = false;
////				if(trLink.getEthToMLppp() != null)
////					ethToMlppp = trLink.getEthToMLppp();
////				else if(trLinkType.getEthToMLppp() != null)
////					ethToMlppp = trLinkType.getEthToMLppp();
////				if(trLinkType.getTransmissionTechnology() == TransmissionTechnology.SDH)
////					transportModeOnLink = TransportMode.SDH_ETH;
////				else if(trLinkType.getTransmissionTechnology() == TransmissionTechnology.PDH || trLinkType.getTransmissionMode() == TransmissionMode.E1)
////				{
////					if(ethToMlppp)
////						transportModeOnLink = TransportMode.MLPPP;
////				}
////				else if(trLinkType.getTransmissionMode() != null && trLinkType.getTransmissionMode().hasEthernetRole())
////					transportModeOnLink = TransportMode.ETH;
////				else if(trLinkType.getTransmissionTechnology() == TransmissionTechnology.DWDM || trLinkType.getTransmissionTechnology() == TransmissionTechnology.CWDM)
////					transportModeOnLink = TransportMode.ETH;
////			}
////		}
////		return transportModeOnLink;
////	}
////	
////	/**
////	 * @param capacityKbps
////	 * @return the number of PCM channels equivalent to the capacity KBPS 1E1 = 2048(e1 bandwidth) and 1E1 = 31TS(ts for E1) the value is rounding up
////	 */
////	public static int convertFromKbpsToPcmChann(float capacityKbps) {
////		
////		if(capacityKbps == 0)
////			return 0;
////		/*
////		 * int xFactor = (int) Math.floor(capacityKbps / (tsBandWidth * tsTrafficForE1)); return (int) Math.ceil(capacityKbps / tsBandWidth) - xFactor;
////		 */
////		float pcmChanDecimal = capacityKbps * tsTrafficForE1 / e1BandWidth;
////		int pcmChan = Float.valueOf(pcmChanDecimal).intValue();
////		float round = pcmChanDecimal - pcmChan;
////		if(round == 0)
////			return pcmChan;
////		else
////			return pcmChan + 1;
////	}
////	
////	/**
////	 * @param linkId
////	 * @param network
////	 * @return the transmission link KBPS capacity if link is SDH, capacity = (number of E1 *155/63)*1024; 1STM = 63E1 and 1STM = 155Kbps(kbps->Mbps, *1024) if link is PDH, capacity = number of
////	 *         E1*2048 If link is hybrid or Ethernet, capacity = Mbps capacity
////	 */
////	public static float getTrLinkKbCapacity(String linkId, RoutingNetwork network) {
////		Map<String, DimLinkType> linkTypes = network.getLinkTypesMap();
////		
////		float capacityKb = 0;
////		DimLink trLink = network.getLinksMap().get(linkId);
////		if(linkId != null)
////		{
////			if(trLink != null)
////			{
////				if(trLink.getType() != null)
////				{
////					DimLinkType type = linkTypes.get(trLink.getType().getId());
////					if(type != null && type.getTransmissionMode() != null)
////					{
////						if(type.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH)
////							capacityKb = (trLink.getMaxE1Capacity() * 155 / 63) * 1024;
////						else if(type.getTransmissionMode().hasEthernetRole())
////							capacityKb = trLink.getCapacity() * 1024;
////						else
////							capacityKb = trLink.getMaxE1Capacity() * e1BandWidth;
////					}
////				}
////			}
////		}
////		return capacityKb;
////		
////	}
////	
////	/**
////	 * @param linkId
////	 * @param network
////	 * @return the link E1 capacity Find the link type and return the link type E1 capacity
////	 */
////	public static long getTrLinkE1Capacity(String linkId, RoutingNetwork network) {
////		long trLinkE1capacity = 0;
////		
////		if(linkId != null)
////		{
////			DimLink trLink = network.getLinksMap().get(linkId);
////			if(trLink != null)
////			{
////				
////				if(trLink.getType() != null)
////				{
////					DimLinkType type = network.getTransmissionLinkType(trLink.getType().getId());
////					
////					if(type != null)
////						if(trLink.getMaxE1Capacity() != null)
////							trLinkE1capacity = trLink.getMaxE1Capacity();
////				}
////			}
////		}
////		return trLinkE1capacity;
////	}
////	
////	/**
////	 * @param parentNode
////	 * @param pieceId
////	 * @param routingNetwork
////	 * @return the traffic node having route passing through the pieceId This method is used for searching the bts pieces dropped into the pieceId(bts piece id) find the level1link going from or to
////	 *         the btsPieceId, then find the bts pieces using these level1link other then the pieceId
////	 */
////	public static Set<DimTrafficNode> getDropInsertNodes(String parentNode, String pieceId, RoutingNetwork routingNetwork) {
////		/*
////		 * Set<DimTrafficNode> dropInsertNodes = new HashSet<DimTrafficNode>(); Map<String, Set<TrafficCommunicationTableRow>> trafficRows =
////		 * routingNetwork.getTrafficCommunicationTable().getNodeTrafficRows(parentNode); if(trafficRows != null) { for (Set<TrafficCommunicationTableRow> rowsSet : trafficRows.values()) { for
////		 * (TrafficCommunicationTableRow row : rowsSet) { if(row.getDropInsertInto() != null) if(row.getDropInsertInto().equals(pieceId)) { DimTrafficNode node = (DimTrafficNode)
////		 * routingNetwork.searchNode(row.getDimTraffic().getGroupId()); if(node != null) dropInsertNodes.add(node); } } } }
////		 */
////		List<Level1Link> links = routingNetwork.getNodeLevel1Links(pieceId);
////		Map<String, DimTrafficNode> nodes = new HashMap<String, DimTrafficNode>();
////		if(links != null)
////		{
////			for (Level1Link link : links)
////			{
////				Set<DimNode> nodesOnLink = routingNetwork.getL1LinkNodeMap().get(link.getId());
////				if(nodesOnLink != null)
////				{
////					for (DimNode node : nodesOnLink)
////					{
////						if(node.getId().compareTo(pieceId) != 0)
////							if(node instanceof BtsPiece)
////								nodes.put(node.getId(), (BtsPiece) node);
////					}
////				}
////			}
////		}
////		return new HashSet<DimTrafficNode>(nodes.values());
////	}
////	
////	/**
////	 * @param pieceId
////	 * @param routingNetwork
////	 * @return true if the pieceId (BTS piece Id) drop its traffic into another BTS piece Find all traffic rows for pieceId, find the row which drop traffic then return the dropped node
////	 */
////	public static DimTrafficNode isBtsDropInsertIntoOther(String pieceId, RoutingNetwork routingNetwork) {
////		Set<Long> trafficRows = routingNetwork.getTrafficForGroupId(pieceId);
////		if(trafficRows != null)
////		{
////			for (Long id : trafficRows)
////			{
////				TrafficCommunicationTableRow row = routingNetwork.getTrafficRow(id);
////				if(row != null)
////				{
////					if(row.getDropInsertInto() != null)
////					{
////						return routingNetwork.getTrafficNodeMap().get(row.getDropInsertInto());
////					}
////				}
////			}
////		}
////		return null;
////	}
////	
////	/**
////	 * @param parentNode
////	 * @param pieceId
////	 * @param routingNetwork
////	 * @return the total number of PCM channels going from the BTS piece find all rows having the DimNode equals to the parent Node => all nodes going through the parent node(pieces + dropped insert
////	 *         nodes) Each row has the group id equals to piece id (row for the piece id) or has the dropped insert node equals to piece(traffic node drops its traffic in this node), it is taken as
////	 *         piece traffic The total is converted from kbps to PCM channels and returned
////	 */
////	public static long getBtsPieceUpNbPcmChannels(String parentNode, String pieceId, RoutingNetwork routingNetwork) {
////		float totalCapacity = 0;
////		try
////		{
////			Map<String, Set<TrafficCommunicationTableRow>> trafficRows = routingNetwork.getTrafficCommunicationTable().getNodeTrafficRows(parentNode);
////			if(trafficRows != null)
////			{
////				for (Set<TrafficCommunicationTableRow> rowsSet : trafficRows.values())
////				{
////					for (TrafficCommunicationTableRow row : rowsSet)
////					{
////						DimTraffic dimTraffic = row.getDimTraffic();
////						if(dimTraffic != null)
////						{
////							if(row.getDropInsertInto() != null)
////								if(row.getDropInsertInto().equals(pieceId))
////								{
////									
////									DimTrafficNode node = (DimTrafficNode) routingNetwork.searchNode(dimTraffic.getGroupId());
////									if(node != null)
////										totalCapacity += dimTraffic.getTraffic();
////									
////								}
////							if(dimTraffic.getGroupId().equals(pieceId))
////								totalCapacity += dimTraffic.getTraffic();
////						}
////					}
////				}
////			}
////		}
////		catch(Exception e)
////		{
////			log.error(e);
////		}
////		return convertFromKbpsToPcmChann(totalCapacity);
////	}
////	
////	/**
////	 * @param parentNode
////	 * @param pieceId
////	 * @param routingNetwork
////	 * @return the traffic node dropped its traffic into the piece. We find all rows going through the parent Node, then return the traffic node having the dropped into equals to piece Id
////	 */
////	public static DimTrafficNode getDroppedNodeIntoBts(String parentNode, String pieceId, RoutingNetwork routingNetwork) {
////		Map<String, Set<TrafficCommunicationTableRow>> trafficRows = routingNetwork.getTrafficCommunicationTable().getNodeTrafficRows(parentNode);
////		if(trafficRows != null)
////		{
////			for (Set<TrafficCommunicationTableRow> rowsSet : trafficRows.values())
////			{
////				for (TrafficCommunicationTableRow row : rowsSet)
////				{
////					if(row.getDropInsertInto() != null)
////						if(row.getDropInsertInto().equals(pieceId))
////						{
////							DimTraffic dimTraffic = row.getDimTraffic();
////							if(dimTraffic != null)
////								return (DimTrafficNode) routingNetwork.searchNode(dimTraffic.getGroupId());
////						}
////				}
////			}
////		}
////		return null;
////	}
////	
////	/**
////	 * @param pieceId
////	 * @param routingNetwork
////	 * @return all the traffic nodes going through the piece id We find the piece parent, we find all rows for parent. Each row has the level1link going from the piece, its traffic node is added to
////	 *         the return values.
////	 */
////	public static Set<DimNode> getDownStreamNodes(String pieceId, RoutingNetwork routingNetwork) {
////		Set<DimNode> nodes = new HashSet<DimNode>();
////		DimNode parentNode = routingNetwork.findNodeParent(pieceId);
////		if(parentNode != null)
////		{
////			Map<String, Set<TrafficCommunicationTableRow>> trafficRows = routingNetwork.getTrafficCommunicationTable().getNodeTrafficRows(parentNode.getId());
////			if(trafficRows != null)
////			{
////				for (Set<TrafficCommunicationTableRow> rowsSet : trafficRows.values())
////				{
////					for (TrafficCommunicationTableRow row : rowsSet)
////					{
////						if(row.getPieces().contains(pieceId))
////						{
////							DimTraffic dimTraffic = row.getDimTraffic();
////							if(dimTraffic != null)
////							{
////								DimNode node = routingNetwork.searchNode(dimTraffic.getGroupId());
////								if(node != null)
////									nodes.add(node);
////							}
////						}
////					}
////				}
////			}
////		}
////		return nodes;
////	}
////	
////	/**
////	 * @param pieceId
////	 * @param routingNetwork
////	 * @return the total capacity in KBPS for all traffic nodes going through the pieceId. Find node parent then all traffic rows having the level1link going from the piece. After that, we calculate
////	 *         the total traffic of rows.
////	 */
////	public static float getTrafficForNode(String pieceId, RoutingNetwork routingNetwork) {
////		float traffic = 0;
////		DimNode parentNode = routingNetwork.findNodeParent(pieceId);
////		if(parentNode != null)
////		{
////			Map<String, Set<TrafficCommunicationTableRow>> trafficRows = routingNetwork.getTrafficCommunicationTable().getNodeTrafficRows(parentNode.getId());
////			if(trafficRows != null)
////			{
////				for (Set<TrafficCommunicationTableRow> rowsSet : trafficRows.values())
////				{
////					for (TrafficCommunicationTableRow row : rowsSet)
////					{
////						if(row.getPieces().contains(pieceId))
////						{
////							DimTraffic dimTraffic = row.getDimTraffic();
////							if(dimTraffic != null)
////							{
////								traffic += dimTraffic.getTraffic();
////								if(dimTraffic.getClassifiedTraffic() != null)
////									traffic += dimTraffic.getClassifiedTraffic();
////							}
////						}
////					}
////				}
////			}
////		}
////		return traffic;
////	}
////	
////	/**
////	 * @param trLinkId
////	 * @param network
////	 * @return the updated E1 traffic units for the link. Find the link E1 capacity, find the free tributary on link Searching the link E1 traffic unit with no tributaries number or having the
////	 *         tributary number greater than the E1 capacity and update their tributary number from the free tributaries.
////	 */
////	public static Collection<TrafficUnit> checkTributaries(String trLinkId, RoutingNetwork network) {
////		
////		DimLink trLink = network.getLinksMap().get(trLinkId);
////		
////		List<Long> freeTribsOnTrLink = getFreeTributariesOnTransmissionLink(trLink, network);
////		long e1Capacity = getTrLinkE1Capacity(trLink.getId(), network);
////		
////		Set<TrafficUnit> updatedTraffics = new HashSet<TrafficUnit>();
////		
////		for (TrafficUnit tu : network.getTrafficByTransmissionLink(trLinkId))
////		{
////			if(tu.getTrafficType() == TrafficType.E1)
////			{
////				if(tu.getTributaryNumber() != null)
////				{
////					if(tu.getTributaryNumber() == 0)
////					{
////						if(freeTribsOnTrLink.size() > 0)
////						{
////							tu.setTributaryNumber(freeTribsOnTrLink.get(0));
////							freeTribsOnTrLink.remove(0);
////							network.getTrafficsWithNoTrib().remove(tu.getId());
////							
////							updatedTraffics.add(tu);
////						}
////					}
////					
////					else if(tu.getTributaryNumber() > e1Capacity)
////					{
////						tu.setTributaryNumber(0L);
////						network.getTrafficsWithNoTrib().put(tu.getId(), tu);
////						
////						updatedTraffics.add(tu);
////					}
////				}
////			}
////		}
////		
////		return updatedTraffics;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @param nodeId
////	 * @return the tributary number not used by traffic on link Find the link E1 capacity, set all tributary from 1 to E1 capacity as available tributary then filter them by the elimination of used
////	 *         tributary by the traffic unit links
////	 */
////	public static List<Long> getFreeTributariesOnTransmissionLink(DimLink trLink, RoutingNetwork network) {
////		List<Long> freeTribs = new LinkedList<Long>();
////		if(trLink == null)
////			return freeTribs;
////		long trLinkE1capacity = getTrLinkE1Capacity(trLink.getId(), network);
////		
////		for (int i = 1; i <= trLinkE1capacity; i++)
////			freeTribs.add(Long.valueOf(i));
////		
////		if(trLink != null)
////		{
////			for (TrafficUnit tfUnit : network.getTrafficByTransmissionLink(trLink.getId()))
////			{
////				if(tfUnit.getTrafficType() == UserTypes.TrafficType.E1)
////					if(tfUnit.getTributaryNumber() != null)
////						freeTribs.remove(tfUnit.getTributaryNumber());
////			}
////		}
////		
////		return freeTribs;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return the number of free E1 on link Find link E1 capacity, then eliminate the number of used E1 on link from the E1 traffic units created on link
////	 */
////	public static Long getFreeE1CapacityOnTransmissionLink(TransmissionLink trLink, RoutingNetwork network) {
////		long trLinkE1capacity = getTrLinkE1Capacity(trLink.getId(), network);
////		long usedCapacity = 0l;
////		if(trLink != null)
////		{
////			for (TrafficUnit tfUnit : network.getTrafficByTransmissionLink(trLink.getId().toString()))
////			{
////				if(tfUnit.getTrafficType() == UserTypes.TrafficType.E1)
////					usedCapacity++;
////			}
////		}
////		
////		return trLinkE1capacity - usedCapacity;
////		
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return the number of used E1s on link and its equal to the number of E1 traffic units created on link
////	 */
////	public static Long getUsedE1CapacityOnTransmissionLink(TransmissionLink trLink, RoutingNetwork network) {
////		long usedCapacity = 0l;
////		if(trLink != null)
////		{
////			for (TrafficUnit tfUnit : network.getTrafficByTransmissionLink(trLink.getId().toString()))
////			{
////				if(tfUnit.getTrafficType() == UserTypes.TrafficType.E1)
////					usedCapacity++;
////			}
////		}
////		
////		return usedCapacity;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return the total kbps used on link. Find all the traffic units created on link then add their capacity
////	 */
////	public static float getUsedKbOnTransmissionLink(DimLink trLink, RoutingNetwork network) {
////		Map<String, Map<String, TrafficUnit>> trLinkTrafficUnitMapping = network.getTrLinkTrafficUnitMapping();
////		
////		float usedKb = 0;
////		if(trLink != null)
////		{
////			if(trLinkTrafficUnitMapping != null)
////			{
////				Map<String, TrafficUnit> item = trLinkTrafficUnitMapping.get(trLink.getId());
////				if(item != null)
////					for (TrafficUnit trafUnit : item.values())
////					{
////						usedKb = usedKb + trafUnit.getCapacity();
////						
////					}
////			}
////		}
////		return usedKb;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return the number of KBPS free on link Finding the link capacity in kbps: if link is SDH, capacity = (number of E1 *155/63)*1024; 1STM = 63E1 and 1STM = 155Kbps(kbps->Mbps, *1024) if link is
////	 *         PDH, capacity = number of E1*2048 If link is hybrid or Ethernet, capacity = Mbps capacity Then finding the traffic units created on link and eliminate their capacity from the total
////	 *         capacity
////	 */
////	public static float getFreeKbOnTransmissionLink(DimLink trLink, RoutingNetwork network) {
////		Map<String, DimLinkType> linkTypes = network.getLinkTypesMap();
////		Map<String, Map<String, TrafficUnit>> trLinkTrafficUnitMapping = network.getTrLinkTrafficUnitMapping();
////		
////		float freeKb = 0;
////		if(trLink != null)
////		{
////			if(trLink.getType() != null)
////			{
////				DimLinkType type = linkTypes.get(trLink.getType().getId());
////				
////				if(type != null && type.getTransmissionMode() != null)
////				{
////					if(type.getTransmissionTechnology() == UserTypes.TransmissionTechnology.SDH)
////						freeKb = (trLink.getMaxE1Capacity() * 155 / 63) * 1024;
////					else if(type.getTransmissionMode().hasEthernetRole())
////						freeKb = trLink.getCapacity() * 1024;
////					else
////						freeKb = trLink.getMaxE1Capacity() * e1BandWidth;
////					if(trLinkTrafficUnitMapping != null)
////					{
////						Map<String, TrafficUnit> item = trLinkTrafficUnitMapping.get(trLink.getId());
////						if(item != null)
////							for (TrafficUnit trafUnit : item.values())
////							{
////								{
////									freeKb = freeKb - trafUnit.getCapacity();
////								}
////							}
////					}
////				}
////			}
////		}
////		return freeKb;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return true if the number of total E1 capacity is less than the used E1 on link
////	 */
////	public static boolean isCongestedE1(TransmissionLink trLink, RoutingNetwork network) {
////		boolean congested = false;
////		long freeE1Capacity = getFreeE1CapacityOnTransmissionLink(trLink, network);
////		if(freeE1Capacity < 0)
////			congested = true;
////		return congested;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return true if the number of used Kbps on link is greater than the capacity kbps on link
////	 */
////	public static boolean isCongestedEth(TransmissionLink trLink, RoutingNetwork network) {
////		boolean congested = false;
////		float freeEthCapacity = getFreeKbOnTransmissionLink(trLink, network);
////		if(freeEthCapacity < 0)
////			congested = true;
////		return congested;
////	}
////	
////	/**
////	 * @param trLink
////	 * @param network
////	 * @return true if the link has congestion on E1 or congestion on Ethernet E1 capacity / Kbps capacity is greater than the E1 capacity / total kbps capacity
////	 */
////	public static boolean isCongested(TransmissionLink trLink, RoutingNetwork network) {
////		boolean congested = false;
////		if(isCongestedE1(trLink, network))
////			congested = true;
////		if(isCongestedEth(trLink, network))
////			congested = true;
////		return congested;
////	}
////	
////	/**
////	 * @param trafficNodeId
////	 * @param routingNetwork
////	 * @return the actual demands for the traffic node
////	 */
////	public static Float getNodeActualDemand(String trafficNodeId, RoutingNetwork routingNetwork) {
////		DimTrafficNode trafficNode = routingNetwork.getTrafficNodeMap().get(trafficNodeId);
////		if(trafficNode == null)
////			return null;
////		
////		if(trafficNode instanceof CircuitTraffic)
////		{
////			CircuitTraffic oCircuit = (CircuitTraffic) trafficNode;
////			return oCircuit.getActualDemandsMbps();
////		}
////		else if(trafficNode instanceof Circuit)
////		{
////			Circuit oCircuit = (Circuit) trafficNode;
////			return oCircuit.getActualDemandsMbps();
////		}
////		else if(trafficNode instanceof BtsPiece)
////		{
////			BtsPiece oCircuit = (BtsPiece) trafficNode;
////			return oCircuit.getActualDemandsMbps();
////		}
////		return null;
////	}
//}
