package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.NodeMappingOnLink;
import com.nettom.ace.ucmdb.domain.model.network.NodeMappingOnLink.TribType;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.VCNodeEntry;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BscPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.routeutils.TrafficUtils;
import com.nettom.ace.ucmdb.domain.model.npt.ExportRouteModel;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.utils.TrafficUnitComparator;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.service.network.TrafficUnitService;
import com.nettom.ace.ucmdb.domain.service.network.TransmissionLinkVcCfgService;
import com.nettom.ace.ucmdb.domain.service.view.InvPiecesService;
import com.nettom.ace.ucmdb.utils.MathematicalUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RoutingManager {
	
	@Autowired
	private BtsPieceService btsPieceService;
	
	@Autowired
	private InvPiecesService invPiecesService;
	
	@Autowired
	private TrafficUnitService trafficUnitService;
	
	@Autowired
	private TransmissionLinkVcCfgService transmissionLinkVcCfgService; 
	
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	
	public String filterProtectionRoute(String routes) {
		if(routes != null)
		{
			if(routes.length() == 0)
				return "";
			if(!routes.contains("|"))
				return "";
			
			String[] routesAr = routes.split(NptConstants.pipeForSplit);
			if(routesAr.length < 2)
				return routes;
			int mainIndex = 0, protectionIndex = 1;
			if(routesAr.length == 2)
			{
				String[] route1Links = routesAr[0].split(NptConstants.colon);
				String[] route2Links = routesAr[1].split(NptConstants.colon);
				//if(route2Links.length < route1Links.length)
				//{
				//	mainIndex = 1;
				//	protectionIndex = 0;
				//}
				return routesAr[mainIndex] + "|" + routesAr[protectionIndex] + "|";
			}
			int nbDifference = 0;
			// find the most different routes
			for (int i = 0; i < routesAr.length -1; i++)
			{
				String route1 = routesAr[i];
				String[] route1Links = route1.split(NptConstants.colon);
				for (int j = i+1; j < routesAr.length; j++)
				{
						String route2 = routesAr[j];
						String[] route1LinksTemp = route1Links;
						String[] route2Links = route2.split(NptConstants.colon);
						int diff = 0;
						if(route2Links.length > route1LinksTemp.length)
						{
							String[] tab = route2Links;
							route2Links = route1LinksTemp;
							route1LinksTemp = tab;
						}
						for (String l1 : route1LinksTemp)
						{
							boolean found = false;
							for (String l2 : route2Links)
							{
								if(l1.compareTo(l2) == 0)
								{
									found = true;
									break;
								}
							}
							if(!found)
								diff++;
						}
						if(diff != 0)
							if(diff > nbDifference)
							{
								nbDifference = diff;
								mainIndex = i;
								protectionIndex = j;
								if(route1Links.length > route2Links.length)
								{
									mainIndex = j;
									protectionIndex = i;
								}
							}
					
				}
			}
			// if no difference between routes
			if(nbDifference == 0)
				return routesAr[0] + "|";
			else
				return routesAr[mainIndex] + "|" + routesAr[protectionIndex] + "|";
		}
		return "";
	}

	public TreeMap<Integer, TreeMap<Integer, Level1Link>> getRouteLevel1Links(String routes, String versionId) {
		TreeMap<Integer, TreeMap<Integer, Level1Link>> l1linkMapByRoute = new TreeMap<Integer, TreeMap<Integer, Level1Link>>();
		final String colon = ":";
		final String pipeForSplit = "\\|";
		
		if(routes != null)
		{
			if(routes.length() == 0)
				return l1linkMapByRoute;
			if(!routes.contains("|"))
				return l1linkMapByRoute;
			
			String[] routesAr = routes.split(pipeForSplit);

			for (int routeCounter = 0; routeCounter < routesAr.length; routeCounter++)
			{
				// level1Links inside each route are separated with colon
				String[] l1LinkIDs = routesAr[routeCounter].split(colon);

				TreeMap<Integer, Level1Link> routeMap = new TreeMap<Integer, Level1Link>();
				for (int i = 0; i < l1LinkIDs.length; i++)
				{
					Level1Link l1Link = UcmdbServiceProvider.getInstance().getVersionService().getL1link(versionId,l1LinkIDs[i]);

					if(l1Link != null)
					{						
						routeMap.put(i, l1Link);
					}
				}

				l1linkMapByRoute.put(routeCounter, routeMap);

			}
		}
		return l1linkMapByRoute;
	}


	public ExportRouteModel getTrafficForRoute(TreeMap<Integer, TreeMap<Integer, Level1Link>> l1linkMapByRoute, String versionId) {
		
		ExportRouteModel exportRouteModel = new ExportRouteModel();
		exportRouteModel.setL1LinksForRouteMap(l1linkMapByRoute);
	
		int index = 0;
		for (TreeMap<Integer, Level1Link> route : l1linkMapByRoute.values())
		{
			Node<?> lastPassedNode = null;			
			
			for (Level1Link l1Link : route.values())
			{

				Node<?> fromNode = invPiecesService.getNodeFromNodePiece(l1Link.getNode1id());
				Node<?> toNode = invPiecesService.getNodeFromNodePiece(l1Link.getNode2id());
				if(lastPassedNode == null)
				{
					lastPassedNode = toNode;
					l1Link.setNodeFrom(fromNode);
					l1Link.setNodeTo(toNode);
				}
				else
				{
					if(fromNode != null)
					{
						if(fromNode.getID_NPT().compareTo(lastPassedNode.getId()) == 0)
						{
							// that's how it should be: used in direct
							// way
							l1Link.setNodeFrom(fromNode);
							l1Link.setNodeTo(toNode);
							lastPassedNode = l1Link.getNodeTo();
						}
						else
						{
							// should invert
							lastPassedNode = l1Link.getNodeFrom();
							l1Link.setNodeFrom(toNode);
							l1Link.setNodeTo(fromNode);
							String swap = l1Link.getNode1id();
							l1Link.setNode1id(l1Link.getNode2id());
							l1Link.setNode2id(swap);
						}
					}
				}
				
//				if (index == 0 || index == route.values().size() - 1) {
//					index++;
//					continue;
//				}
				
//				if (l1Link.getNodeFrom() == null && destination == null)
//					continue;
				List<TrafficUnit> traffics = trafficUnitService.findByLevel1Link(l1Link.getId());
			
				List<TransmissionLink> trLinks = new ArrayList<TransmissionLink>();
				for (TrafficUnit traffic : traffics) {
					if (traffic.getTransmissionLinkId() == null) continue;
					if (trLinks.stream().filter(tr->tr.getId().equals(traffic.getTransmissionLinkId())).collect(Collectors.toList()).size() > 0)
						continue;
					TransmissionLink trLink = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getRepository().findById(traffic.getTransmissionLinkId()).orElse(null);
					if (trLink != null)
						trLinks.add(trLink);
				}

				exportRouteModel.getTrafficsForLevel1Link().put(l1Link.getID_NPT(), traffics);
			
				exportRouteModel.getTrLinksForLevel1Link().put(l1Link.getID_NPT(),trLinks);
				
				index++;
			}
		}
		
		return exportRouteModel;
	}
	
	
	public Node getBtsRealNodeForExportRoute(Node node, String pieceId, String routeNodeId) {
		
		if(node != null)
			if(node instanceof Bts)
			{
				BtsPiece piece = btsPieceService.getRepository().findById(pieceId).orElse(null);
				if(piece != null)
					if(!routeNodeId.equals(piece.getId() + ""))
						return piece;
			}
		return node;
	}
	
	public ExportRouteModel getRoutingInfoForNode(Node trafficComponent, String versionId, boolean withTributaries) {
		
//		VersionService versionService = NepServices.getVersionService();
		
//		TelecomNodeBean<?> trafficComponent = (TelecomNodeBean<?>) networkService.getNptObject(componentId, versionId);
		if(trafficComponent == null)
			return null;
		
		String routes = filterProtectionRoute(trafficComponent.getRouteL1LinkIDsSeparatedwithColon());
		TreeMap<Integer, TreeMap<Integer, Level1Link>> l1linkMapByRoute = getRouteLevel1Links(routes, versionId);
		ExportRouteModel exportRouteModel = getTrafficForRoute(l1linkMapByRoute, versionId);
		if(withTributaries)
			updateRouteByTribInfo(trafficComponent, exportRouteModel, false, versionId);
		return exportRouteModel;
	}
	
	public void updateRouteByTribInfo(Node<?> trafficNode, ExportRouteModel exportRouteModel, boolean withOnlyRouteCable, String versionId) {
		
		for (TreeMap<Integer, Level1Link> route : exportRouteModel.getL1LinksForRouteMap().values())
		{
			for (Level1Link l1Link : route.values())
			{
				// List<TrafficUnitBean> traffics = new ArrayList<TrafficUnitBean>();
				Map<String, TransmissionLink> links = new HashMap<String, TransmissionLink>();
				List<TrafficUnit> l1LinkTraffics = exportRouteModel.getTrafficsForLevel1Link().get(l1Link.getID_NPT());
				Collections.sort(l1LinkTraffics, new TrafficUnitComparator());
				
				String smthToDisplay = "";
				String dupSuffixTrLink = "";
				boolean isE1CableLinks = false;
				for (TrafficUnit traffic : l1LinkTraffics)
				{
					if(traffic.getTransmissionLinkId() == null)
						continue;
					TransmissionLink link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getRepository()
							.findById(traffic.getTransmissionLinkId()).orElse(null);
					if(link == null)
						continue;
					if(link.isE1Cable())
						isE1CableLinks = true;
					dupSuffixTrLink = link.getDuplicationSuffix();
					
					InvTransmissionLinkType linkType = UcmdbServiceProvider.getInstance().getInvTransmissionLinkTypeService().loadById(link.getType());
					InvTransmissionLink invLink = UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().loadById(link.getId());
					
					String s= null;
					if(linkType.isDWDMLink())
					{
						smthToDisplay += traffic.getTrafficName() + " , ";
						// traffics.add(traffic);
						links.put(link.getID_NPT(), link);
					}
					else if((linkType.isSdhLink() && (s = getTrLinkVcs(link, linkType ,traffic, trafficNode)) != null) || (!linkType.isSdhLink() && getTrLinkE1(traffic, trafficNode)))
					{
						// traffics.add(traffic);
						links.put(link.getID_NPT(), link);
						if(traffic.getTrafficType() == TrafficType.E1)
						{
							smthToDisplay = smthToDisplay + TrafficUnit.getKLMTributary(invLink, linkType, traffic.getTributaryNumber()) + " " + dupSuffixTrLink + " , ";
						}
						else
						{
							if(traffic.getTrafficType() != TrafficType.SDH_ETH && link != null && linkType.isEthernet())
							{
								smthToDisplay = smthToDisplay + "ETH 1";
							}
							else if(traffic.getTrafficType() != TrafficType.SDH_ETH && link != null && !linkType.isInternalLink())
							{
								smthToDisplay = smthToDisplay + "ETH " + traffic.getTributaryNumber();
							}
							else
							{
								if(s == null)
								{
									smthToDisplay = traffic.getTrafficName();
									smthToDisplay = smthToDisplay + " (" + MathematicalUtils.Round(traffic.getCapacityMbps(), 2) + " Mbps)";
								}
								else
									smthToDisplay = s;
							}
						}
					}
					
				}
				if(smthToDisplay.isEmpty() && l1LinkTraffics.size()>0)
					smthToDisplay += l1LinkTraffics.iterator().next().getTrafficName();
				
				if(smthToDisplay.endsWith(" , "))
				{
					
					l1Link.setSmthToDisplay(smthToDisplay.substring(0, smthToDisplay.length() - 3));
				}
				else
					l1Link.setSmthToDisplay(smthToDisplay);
				
				if((trafficNode instanceof Bts) && (trafficNode.getNptName().toUpperCase().startsWith("U_")) && (!smthToDisplay.contains("PW")) && (!smthToDisplay.contains("ETH")))
					l1Link.setSmthToDisplay("IMA GRP: " + trafficNode.getNptName());
				if(withOnlyRouteCable && isE1CableLinks && links.size() > 0)
				{
					exportRouteModel.getTrLinksForLevel1Link().put(l1Link.getID_NPT(), new ArrayList<TransmissionLink>(links.values()));
				}
			}
		}
	}
	
	/**
	 * @param trlink
	 * @param tu
	 * @param telNode
	 * @return a string vcs created for the nodemappingonlink
	 * vcs = vc4:vc3 for vc3, STM + KLM for vc12, vc4: for vc4
	 */
	public String getTrLinkVcs(TransmissionLink trlink, InvTransmissionLinkType linkType, TrafficUnit tu, Node<?> telNode) {
		
		String vcs = "";
		List<NodeMappingOnLink> nodesMapping = getTrLinkVcsMapping(trlink, tu, telNode, linkType);
		if(nodesMapping == null)
			return null;
		for (NodeMappingOnLink nodeMap : nodesMapping)
		{
			if(nodeMap.getTribType() == TribType.VC3)
			{
				if(!vcs.isEmpty())
					vcs += " , ";
				
				vcs += nodeMap.getVc4();
				vcs += ":";
				vcs += nodeMap.getVc3();
			}
			else if(nodeMap.getTribType() == TribType.VC4)
			{
				if(!vcs.isEmpty())
					vcs += " , ";
				
				vcs += nodeMap.getVc4() + ":";
			}
			else if(nodeMap.getTribType() == TribType.VC12)
			{
				if(!vcs.isEmpty())
					vcs += " , ";
				vcs += nodeMap.getVc4() + TrafficUnit.getStm1Trib(nodeMap.getVc12());
			}
			else
				return nodeMap.getPdhTrib() + "";
		}
		if(vcs.isEmpty())
			vcs = null;
		
		return vcs;
	}
	
	/**
	 * @param trlink
	 * @param tu
	 * @param telNode
	 * @return List<NodeMappingOnLink> the tributaries allocated by the node, for each tributary we create a nodemappingonlink,
	 * if the tributary is VC4, the vc4 attribute is filling in nodemappingonlink
	 * if the tributary is VC3, the vc4, vc3 attributes are filling in nodemappingonlink
	 * if the tributary is VC12, the vc4, vc12 attributes are filling in nodemappingonlink
	 * 
	 */
	public List<NodeMappingOnLink> getTrLinkVcsMapping(TransmissionLink trlink, TrafficUnit tu, Node<?> telNode, InvTransmissionLinkType linkType) {
			
			TreeMap<Integer, VCNodeEntry> results = new TreeMap<Integer, VCNodeEntry>();
			
			if(trlink == null || !(linkType.isStm1Link() || linkType.isStmMoreThan1Link()))
				return null;
			List<NodeMappingOnLink> nodesMapping = new ArrayList<NodeMappingOnLink>();
			
			
			for (VCNodeEntry vc: transmissionLinkVcCfgService.getVcNodeMap(trlink.getId()).values())
				results.put(vc.getIndex(), vc);
			
			String lastStm1 = "";
			String lastVc3 = "";
			
			for (VCNodeEntry vc : results.values())
			{
				if(vc.getName().startsWith(VCNodeEntry.STM1_PREFIX))
					lastStm1 = vc.getName();
				
				else if(vc.getName().startsWith(VCNodeEntry.TUG_PREFIX))
					lastVc3 = vc.getName();
				
				if(isVcForTrafficNode(vc, tu, telNode)){
						NodeMappingOnLink nodeMapping = new NodeMappingOnLink(telNode.getID_NPT(), trlink.getID_NPT());
						nodesMapping.add(nodeMapping);
						if(vc.getName().equals(VCNodeEntry.VC3_PREFIX))
						{
							nodeMapping.setTribType(TribType.VC3);
							nodeMapping.setVc4(Long.valueOf(lastStm1.replace(VCNodeEntry.STM1_PREFIX, "")));
							nodeMapping.setVc3(Long.valueOf(lastVc3.replace(VCNodeEntry.TUG_PREFIX, "")));
						}
						
						else if(vc.getName().equals(VCNodeEntry.VC4_PREFIX))
						{
							nodeMapping.setTribType(TribType.VC4);
							nodeMapping.setVc4(Long.valueOf(lastStm1.replace(VCNodeEntry.STM1_PREFIX, "")));
						}
						else if(vc.getName().startsWith(VCNodeEntry.VC12_PREFIX))
						{
							nodeMapping.setTribType(TribType.VC12);
							nodeMapping.setVc4(Long.valueOf(lastStm1.replace(VCNodeEntry.STM1_PREFIX, "")));
							nodeMapping.setVc12((long)TrafficUnit.getRealTributary(Integer.parseInt(vc.getName().replace(VCNodeEntry.VC12_PREFIX, ""))));
						}
					}
			}
				
			// in case of congested SDH link there is no reserved VC12 for the congested traffic
			// so for E1 traffic check the time slots
			if(nodesMapping.size() == 0)
			{
				if(tu.getTrafficType() == TrafficType.E1)
				{
					for (int i = 1; i <= TrafficUtils.tsTrafficForE1; i++)
					{
						String ts = tu.timeSlot(i);
						
						if(ts != null)
						{
							if(ts.startsWith(telNode.getNptName() + "~"))
								{
								NodeMappingOnLink nodeLink = new NodeMappingOnLink(telNode.getID_NPT(), trlink.getID_NPT());
								nodeLink.setPdhTrib(tu.getTributaryNumber());
								nodeLink.setTribType(TribType.E1);
								nodesMapping.add(nodeLink);
								break;
								}
						}
						
					}
				}
			}
			
			if(nodesMapping.size() == 0)
				return null;
			
			return nodesMapping;
		}
	
	
	private boolean isVcForTrafficNode(VCNodeEntry vc, TrafficUnit tu, Node<?> telNode){
		if(vc.getTraffic() != null)
		{
			if(vc.getTraffic().contains(tu.getName()))
			{
				if(vc.getInfos() == null)
					return false;
				if(telNode != null)
				{
					boolean isForNode = false;
					
					for (String info : vc.getInfos())
					{
						if(info.startsWith(telNode.getNptName() + "#") || info.startsWith(telNode.getNptName() + NptConstants.SPARE_SUFFIX + "#") || info.equals(telNode.getNptName())
						        || info.equals(telNode.getNptName() + NptConstants.SPARE_SUFFIX))
						{
							isForNode = true;
							break;
						}
					}
					if(isForNode)
						return true;
				}
			}
		}
		return false;
	}
	
	public boolean getTrLinkE1(TrafficUnit tu, Node<?> telNode) {
		return getTrLinkE1Mapping(tu, telNode)!=null;
	}
	
/**
 * @param tu
 * @param telNode
 * @return List<NodeMappingOnLink> the tributaries allocated by the node, for each tributary we create a nodemappingonlink,
 * set the pdh trib for the node mapping on link by the nbre of tributary allocated on link
 * 
 */
	
	@ToBeImplemented
	public NodeMappingOnLink getTrLinkE1Mapping(TrafficUnit tu, Node<?> telNode) {
		// we have to figure out how we can fill the value getInfos()
		NodeMappingOnLink nodeLink = new NodeMappingOnLink(telNode.getID_NPT(), tu.getTransmissionLinkId());
//		if(tu.getInfos() != null)
//		{
//			String name = telNode.getNptName();
//			String spareName = name + NptConstants.SPARE_SUFFIX;
//			int n = name.length();
//			int k = NptConstants.SPARE_SUFFIX.length();
//			boolean ok = false;
//			if(tu.getInfos().contains(name) || tu.getInfos().contains(spareName)) {
//				ok = true;
//			}
//			if(!ok)
//			for (String info : tu.getInfos())
//			{
//				if(info.startsWith(name)) {
//					int l = info.length();
//					if(l > n) {
//						if(info.charAt(n) == '#')
//							ok = true;
//							break;
//					}
//					if(l > n + k) {
//						if(info.charAt(n + k) == '#') {
//							ok = true;
//							for(int i = n; i < n + k; i++) {
//								if(info.charAt(i) != NptConstants.SPARE_SUFFIX.charAt(i - n)) {
//									ok = false;
//									break;
//								}
//							}
//						}
//					}
//				}
//			}
//			if(ok) {
//				nodeLink.setPdhTrib(tu.getTributaryNumber());
//				nodeLink.setTribType(TribType.E1);
//				return nodeLink;				
//			}
//			return null;
//		}
//		
		return nodeLink;
	}
	
	public ExportRouteModel getRoutingInfoForNodeWithProtection(Node trafficComponent, String versionId, boolean withTributaries, boolean withOnlyRouteCable) {
		ExportRouteModel exportRouteModel = new ExportRouteModel();
		
		String protectionRoutes = "";

		Node<?> protectedNode = getProtectionNode(trafficComponent);
		
		if(protectedNode != null)
			if(protectedNode.getRouteL1LinkIDsSeparatedwithColon() != null)
				protectionRoutes = protectedNode.getRouteL1LinkIDsSeparatedwithColon();

		String routes = filterProtectionRoute(trafficComponent.getRouteL1LinkIDsSeparatedwithColon() + protectionRoutes);

		// multiple routes are separated with pipe
		if(routes != null)
		{
			TreeMap<Integer, TreeMap<Integer, Level1Link>> l1linkMapByRoute = getRouteLevel1Links(routes, versionId);

			exportRouteModel = getTrafficForRoute(l1linkMapByRoute, versionId);

			if(withTributaries)
				updateRouteByTribInfo(trafficComponent, exportRouteModel, withOnlyRouteCable, versionId);
		}
		return exportRouteModel;
	}
	
	private Node getProtectionNode(Node node) {
		// This method is not fully implemented
		if(node != null)
		{
			if (node instanceof BtsPiece)
				return null;
			else if (node instanceof BscPiece)
				return null;
//			else if (node instanceof MfsPiece)
//				return null;
			else if (node instanceof CircuitTraffic)
				return circuitTrafficService.getCircuitTrafficProtectionPiece(node.getId());
			else if (node instanceof Circuit)
				return null;
		}
		
		return null;
	}
	

	@ToBeImplemented
	public List<Route> getPieceRoute(TelecomNodeBean aPiece) {
		return getPieceRoute(aPiece, null);
	}
	
	@ToBeImplemented
	public List<Route> getPieceRoute(TelecomNodeBean aPiece, Map<PossibleNodeType, Map<String, TelecomNodeBean<?>>> protectionNodes) {
//		VersionService versionService = NepServices.getVersionService();
		String versionId = aPiece.getVersionId();
		List<Route> routes = new LinkedList<Route>();
//		ExportRouteModel exportRoute = getRoutingInfoForNodeWithProtection(aPiece.getID_NPT(), aPiece.getVersionId(), false, protectionNodes);
//		
//		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = exportRoute.getL1LinksForRouteMap();
//		Iterator<Entry<Integer, TreeMap<Integer, Level1Link>>> routeIter = routesTreeMap.entrySet().iterator();
//
//		while (routeIter.hasNext())
//		{
//
//			RouteBean route = new RouteBean();
//			TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap = routeIter.next().getValue();
//			Collection<Level1Link> myL1linksSet = oneRouteL1LinksTreeMap.values();
//			TelecomNodeBean node1 = null, node2 = null;
//			for (Level1Link aL1Link : myL1linksSet)
//			{
//				if(node2 == null)
//				{
//					node1 = getBtsRealNode(aL1Link.getFromComponent(), aL1Link.getNode1id(), aPiece.getID_NPT());
//					node2 = getBtsRealNode(aL1Link.getToComponent(), aL1Link.getNode2id(), aPiece.getID_NPT());
//				}
//				else
//				{
//					node1 = getBtsRealNode(aL1Link.getFromComponent(), aL1Link.getNode1id(), aPiece.getID_NPT());
//
//					if(node1.getNptName().equals(node2.getNptName()))
//					{
//						node2 = getBtsRealNode(aL1Link.getToComponent(), aL1Link.getNode2id(), aPiece.getID_NPT());
//					}
//					
//					else
//					{
//						node1 = getBtsRealNode(aL1Link.getToComponent(), aL1Link.getNode2id(), aPiece.getID_NPT());
//						node2 = getBtsRealNode(aL1Link.getFromComponent(), aL1Link.getNode1id(), aPiece.getID_NPT());
//					}
//				}
//				
//				//if(aL1Link.getFromComponent() instanceof WdmBean)
//				//System.out.println(node1.toString());
//				//if(aL1Link.getToComponent() instanceof WdmBean)
//				//System.out.println(node2.toString());
//				//if(node1 instanceof WdmBean || node2 instanceof WdmBean)
//				//	System.out.println();
//				List<TransmissionLink> trLinks = exportRoute.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
//
//				//for(TransmissionLinkBean link : trLinks)
//				//	if(link.getNode1() instanceof WdmBean && link.getNode2() instanceof WdmBean)
//				//		System.out.println();
//				HopBean hop = new HopBean(node1, node2, trLinks);
//
//				route.getRouteHops().add(hop);
//
//				//Performance issue: should not write too many strings.
//				//System.out.println(node1.toString() + " -> " + node2.toString());
//			}
//			route.setFirstNode(aPiece);
//
//			route.setLastNode(aPiece.getParentTelecomComponent());
//
//			routes.add(route);
//		}
//		if(routesTreeMap.size() < 2)
//		{
//			TelecomNodeBean aPieceProt = null;
//			if(aPiece instanceof BtsPiece)
//				aPieceProt = versionService.getBtsProtectionPiece(versionId,((BtsPiece) aPiece).getID_NPT());
//			else if(aPiece instanceof BscPiece)
//				aPieceProt = versionService.getBscProtectionPiece(versionId,((BscPiece) aPiece).getID_NPT());
//			else if(aPiece instanceof MfsPiece)
//				aPieceProt = versionService.getMfsProtectionPiece(versionId,((MfsPiece) aPiece).getID_NPT());
//			if(aPieceProt != null)
//			{
//				exportRoute = getRoutingInfoForNode(aPieceProt.getID_NPT(), aPiece.getVersionId(), false);
//				routesTreeMap = exportRoute.getL1LinksForRouteMap();
//				routeIter = routesTreeMap.entrySet().iterator();
//
//				if(routeIter.hasNext())
//				{
//					TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap = routeIter.next().getValue();
//					Collection<Level1Link> myL1linksSet = oneRouteL1LinksTreeMap.values();
//					
//					TelecomNodeBean<?> node1 = null, node2 = null;
//					RouteBean route = new RouteBean();
//					for (Level1Link aL1Link : myL1linksSet)
//					{
//						if(node2 == null)
//						{
//							node1 = getBtsRealNode(aL1Link.getFromComponent(), aL1Link.getNode1id(), aPiece.getID_NPT());
//							node2 = getBtsRealNode(aL1Link.getToComponent(), aL1Link.getNode2id(), aPiece.getID_NPT());
//						}
//						else
//						{
//							node1 = getBtsRealNode(aL1Link.getFromComponent(), aL1Link.getNode1id(), aPiece.getID_NPT());
//							if(node1.getNptName().equals(node2.getNptName()))
//							{
//								node2 = getBtsRealNode(aL1Link.getToComponent(), aL1Link.getNode2id(), aPiece.getID_NPT());
//							}
//							
//							else
//							{
//								node1 = getBtsRealNode(aL1Link.getToComponent(), aL1Link.getNode2id(), aPiece.getID_NPT());
//								node2 = getBtsRealNode(aL1Link.getFromComponent(), aL1Link.getNode1id(), aPiece.getID_NPT());
//							}
//						}
//						Collection<TransmissionLink> trLinks = exportRoute.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
//						HopBean hop = new HopBean(node1, node2, new ArrayList<TransmissionLink>());
//						hop.getHopLinks().addAll(trLinks);
//						route.getRouteHops().add(hop);
//					}
//					route.setFirstNode(aPieceProt);
//					route.setLastNode(aPiece.getParentTelecomComponent());
//					routes.add(route);
//				}
//			}
//		}
		return routes;
	}
	
	
}
