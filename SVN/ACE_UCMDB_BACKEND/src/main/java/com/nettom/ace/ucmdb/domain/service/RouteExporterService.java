package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.MfsRouteExportDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportBtsDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitDto;
import com.nettom.ace.ucmdb.domain.dto.RouteExportCircuitTrafficDto;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfPort;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;
import com.nettom.ace.ucmdb.domain.model.mpls.cloud.Cloud;
import com.nettom.ace.ucmdb.domain.model.network.Adm;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.MiscTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Msc;
import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.ONT;
import com.nettom.ace.ucmdb.domain.model.network.Odf;
import com.nettom.ace.ucmdb.domain.model.network.OpticalSplitter;
import com.nettom.ace.ucmdb.domain.model.network.Sgsn;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.SmartExtension;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.XDSLBox;
import com.nettom.ace.ucmdb.domain.model.network.XDSLSplitter;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bsc;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Dxx;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Mfs;
import com.nettom.ace.ucmdb.domain.model.network.gsm.MfsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Trau;
import com.nettom.ace.ucmdb.domain.model.network.threeg.AtmSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.EthernetSwitch;
import com.nettom.ace.ucmdb.domain.model.network.threeg.NodeB;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Rnc;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.npt.ExportRouteModel;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeInterfaceService;
import com.nettom.ace.ucmdb.domain.service.view.InvPiecesService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class RouteExporterService {
	
	@Autowired
	private BtsPieceService btsPieceService;
	
	@Autowired
	private BTSService btsService;
	
	@Autowired
	private RoutingManager routingManager;
	
	@Autowired
	private InvPiecesService invPiecesService;
	
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	
	@Autowired
	private GsmDfdService gsmDfdService;
	
	@Autowired
	private DdfCabinetService ddfCabinetService;
	
	@Autowired
	private DdfPortService ddfPortService;
	
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	
	@Autowired
	private CircuitService circuitService;
	
	@Autowired
	private CircuitTrafficDestinationService circuitTrafficDestinationService;
	
	@Autowired
	private MfsPieceService mfsPieceService;
	
	@Autowired
	private MfsService mfsService;
	
	public List<RouteExportBtsDto> getAllBtsExportedRouteTable(List<Bts> realBtss, String versionId, Boolean withTributaries, Boolean withConfiguration) {
		
//		VersionService versionService = NepServices.getVersionService();
		
//		HashMap<String, BtsPiece> btsProtectionMap = new HashMap<String, BtsPiece>();
		
//		btsPieceService.findby
//		for (BtsPiece aPiece : versionService.getBtsPieces(versionId))
//		{
//			btsProtectionMap.put(aPiece.getID_NPT(), versionService.getBtsMainProtectedPiece(versionId,aPiece.getID_NPT()));
//		}
		List<RouteExportBtsDto> rowData = new ArrayList<>();
//		TreeMap<String, Bts> btssSortedByName = new TreeMap<String, Bts>();
//		for (Bts aNodeB : versionService.getRealBtss(versionId))
//		{
//			btssSortedByName.put(aNodeB.getName(), aNodeB);
//		}
		for (Bts aBts : realBtss)
		{
			for (BtsPiece aPiece : btsPieceService.findByBts(aBts.getId()))
			{
				List<RouteExportBtsDto> data = getBtsPieceExportedRoute(aBts, aPiece, versionId, withTributaries, withConfiguration);
				rowData.addAll(data);
			}
		}
//		int tableCounter = rowData.size();
//		int exceededColumns = 0;
//		if(withTributaries)
//			exceededColumns++;
//		if(withConfiguration)
//			exceededColumns += 4;
//		ReportColumn[] columnNames = getColumnNamesForNode(NptConstants.BTS, withTributaries, withConfiguration, exceededColumns);
//		Object[][] realData = new Object[tableCounter][10 + exceededColumns];
//		for (int rowIndex = 0; rowIndex < tableCounter; rowIndex++)
//		{
//			realData[rowIndex] = rowData.get(rowIndex);
//			
//		}
//		ReportTableModel report = new ReportTableModel(columnNames, realData, rowData.size() == 0);
		return rowData;
	}
	
	
	public List<RouteExportBtsDto> getBtsPieceExportedRoute(Bts aBts, BtsPiece aPiece, String versionId, boolean withTributaries, boolean withConfiguration) {
		
//		log.info(" getBtsPieceExportedRoute .. "+pieceId + " bts id .. "+ btsId);
		List<RouteExportBtsDto> rowData = new ArrayList<>();
		
//		VersionService versionService = NepServices.getVersionService();
		
//		Bts aBts = versionService.getBts(versionId,btsId);
//		BtsPiece aPiece = NepServices.getVersionService().getBtsPiece(versionId,pieceId);
		
		if(btsPieceService.isProtectedPiece(aPiece))
			return rowData;
		
//		ExportRouteModel exportRoute = routingManager.getRoutingInfoForNode(aPiece.getID_NPT(), versionId, withTributaries);
		
//		String routes = routingManager.filterProtectionRoute(aPiece.getRouteL1LinkIDsSeparatedwithColon());
//		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = routingManager.getRouteLevel1Links(routes, versionId);
		ExportRouteModel exportRoute = routingManager.getRoutingInfoForNode(aPiece, versionId, withTributaries);
		
		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = exportRoute.getL1LinksForRouteMap();
		
		
		if(routesTreeMap.size() < 2)
		{
			// in case of protection by piece
//			BtsPiece aPieceProt = NepServices.getVersionService().getBtsProtectionPiece(versionId,aPiece.getID_NPT());
			BtsPiece aPieceProt = btsPieceService.findProtectedPiece(aPiece);
			if(aPieceProt != null)
			{
//				ExportRouteModel exportRouteProtection = routingManager.getRoutingInfoForNode(aPieceProt.getID_NPT(), versionId, withTributaries);
//				TreeMap<Integer, TreeMap<Integer, Level1Link>> protectionPieceRoutesMap = exportRouteProtection.getL1LinksForRouteMap();
				
				ExportRouteModel exportRouteProtection  = routingManager.getRoutingInfoForNode(aPieceProt, versionId, withTributaries);
				TreeMap<Integer, TreeMap<Integer, Level1Link>> protectionPieceRoutesMap =  exportRouteProtection.getL1LinksForRouteMap();
//				ExportRouteModel exportRouteProtection = routingManager.getTrafficForRoute(protectionPieceRoutesMap, versionId);
				
				// get only the first route as per the old behavior
				if(protectionPieceRoutesMap.size() > 0)
					routesTreeMap.put(2, protectionPieceRoutesMap.values().iterator().next());
			}
		}
		
		Iterator<Entry<Integer, TreeMap<Integer, Level1Link>>> routeIter = routesTreeMap.entrySet().iterator();
		
		boolean firstRoute = true;
		
		while (routeIter.hasNext())
		{
			TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap = routeIter.next().getValue();
			Set myL1linksSet = oneRouteL1LinksTreeMap.entrySet();
			Iterator l1LinksIterator = myL1linksSet.iterator();
			Node<?> node1 = null, node2 = null;
			Node telNode1 = null;
			
			String node1Type = null, node2Type = null;
			while (l1LinksIterator.hasNext())
			{
//				List<String> table = new ArrayList<String>();
				RouteExportBtsDto routeExportBtsDto = new RouteExportBtsDto();
				
				Map.Entry me = (Map.Entry) l1LinksIterator.next();
				Level1Link aL1Link = (Level1Link) me.getValue();
				
				Node<?> fromComponent = invPiecesService.getNodeFromNodePiece(aL1Link.getNode1id());
				Node<?> toComponent = invPiecesService.getNodeFromNodePiece(aL1Link.getNode2id());
				
				
				if(fromComponent==null || toComponent==null||  fromComponent.equals(toComponent))
					continue;
				
				if(node2 == null)
				{
					node1 = routingManager.getBtsRealNodeForExportRoute(fromComponent, aL1Link.getNode1id(), aPiece.getID_NPT());
					node2 = routingManager.getBtsRealNodeForExportRoute(toComponent, aL1Link.getNode2id(), aPiece.getID_NPT());
					node1Type = fromComponent.getNeType().toString();
					node2Type = toComponent.getNeType().toString();
					telNode1 = fromComponent;
				}
				
				else
				{
					node1 = routingManager.getBtsRealNodeForExportRoute(fromComponent, aL1Link.getNode1id(), aPiece.getID_NPT());
					node1Type = node1.getNeType().toString();
					if(node1.compareTo(node2) == 0)
					{
						node2 = routingManager.getBtsRealNodeForExportRoute(toComponent, aL1Link.getNode2id(), aPiece.getID_NPT());
						node2Type = node2.getNeType().toString();
						telNode1 = fromComponent;
					}
					
					else
					{
						node1 = routingManager.getBtsRealNodeForExportRoute(toComponent, aL1Link.getNode2id(), aPiece.getID_NPT());
						node2 = routingManager.getBtsRealNodeForExportRoute(fromComponent, aL1Link.getNode1id(), aPiece.getID_NPT());
						node1Type = node1.getNeType().toString();
						node2Type = node2.getNeType().toString();
						telNode1 = toComponent;
					}
				}
				if(node1==null || node2==null)
					continue ;
				routeExportBtsDto.setBtsObjectId(aBts.getObjectId());
				routeExportBtsDto.setRouteObjectId(aPiece.getObjectId());
				routeExportBtsDto.setNodeFromDefType(node1Type);
				routeExportBtsDto.setNodeFromObjectId(node1.getObjectId());
				routeExportBtsDto.setNodeFromName(node1.getNptName());
				
				routeExportBtsDto.setNodeToDefType(node2Type);
				routeExportBtsDto.setNodeToObjectId(node2.getObjectId());
				routeExportBtsDto.setNodeToName(node2.getNptName());
				
				Site site1 = UcmdbServiceProvider.getInstance().getSiteService().loadById(node1.getSite()); 
				Site site2 = UcmdbServiceProvider.getInstance().getSiteService().loadById(node2.getSite()); 
				
				routeExportBtsDto.setSiteFromObjectId(site1.getObjectId());
				routeExportBtsDto.setSiteFromName(site1.getName());
				routeExportBtsDto.setSiteToObjectId(site2.getObjectId());
				routeExportBtsDto.setSiteToName(node2.getName());
//				table.add(getTrLinksForL1Link(aL1Link, exportRoute));
				routeExportBtsDto.setTrLinkObjectId(getTrLinksForL1Link(aL1Link, exportRoute));
				routeExportBtsDto.setTrafficType(aPiece.getTrafficType().getDescriptionForBts());
				routeExportBtsDto.setAllocatedPool((firstRoute == true ? aPiece.getTrafficType() == UserDemandsTrafficTypes.BTS_TRAFFIC ? aPiece.getReqNbPcmChan4thisNodeBSFAlloc() : aPiece.getMbpsCapacity() : 0) + "");
				routeExportBtsDto.setRouteSpec((firstRoute == true ? "MAIN" : "SPARE"));
				routeExportBtsDto.setValn(aPiece.getVlan() == null ? "" : aPiece.getVlan() + "");
				
				if(withTributaries)
					routeExportBtsDto.setTributary(aL1Link.getSmthToDisplay());
				
				if(withConfiguration )
				{
				InvNodeInterface nodeInt1, nodeInt2;
				String nodeInterface1 = "", nodeInterface2 = "", connectedDdfPort1 = "", connectedDdfPort2 = "";
				Collection<TransmissionLink> links = exportRoute.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
				if(links != null && links.size() > 0)
				{
					for (TransmissionLink link : links)
					{
						if(link.getNode1Id().equals(telNode1.getID_NPT()))
						{
							nodeInt1 = link.getNodeInterface1Id() == null ? null : invNodeInterfaceService.getRepository().findById(link.getNodeInterface1Id()).orElse(null);
							nodeInt2 = link.getNodeInterface2Id() == null ? null : invNodeInterfaceService.getRepository().findById(link.getNodeInterface2Id()).orElse(null);
							nodeInterface1 += nodeInt1 == null ? "" : nodeInt1.getPortCaption() + "|";
							nodeInterface2 += nodeInt2 == null ? "" : nodeInt2.getPortCaption() + "|";
							
							String ddfPort1 = getConnectedDdfPort(nodeInt1, versionId);
							if(!ddfPort1.isEmpty())
								connectedDdfPort1 += ddfPort1 + "|";
							
							String ddfPort2 = getConnectedDdfPort(nodeInt2, versionId);
							if(!ddfPort2.isEmpty())
								connectedDdfPort2 += ddfPort2 + "|";
						}
						else
						{
							nodeInt1 = link.getNodeInterface1Id() == null ? null : invNodeInterfaceService.getRepository().findById(link.getNodeInterface1Id()).orElse(null);
							nodeInt2 = link.getNodeInterface2Id() == null ? null : invNodeInterfaceService.getRepository().findById(link.getNodeInterface2Id()).orElse(null);
							nodeInterface2 += nodeInt1 == null ? "" : nodeInt1.getPortCaption() + "|";
							nodeInterface1 += nodeInt2 == null ? "" : nodeInt2.getPortCaption() + "|";
							
							String ddfPort2 = getConnectedDdfPort(nodeInt1, versionId);
							if(!ddfPort2.isEmpty())
								connectedDdfPort1 += ddfPort2 + "|";
							
							String ddfPort1 = getConnectedDdfPort(nodeInt2, versionId);
							if(!ddfPort1.isEmpty())
								connectedDdfPort2 += ddfPort1 + "|";
						}
					}
					
					if(!nodeInterface1.isEmpty())
						nodeInterface1 = nodeInterface1.substring(0, nodeInterface1.lastIndexOf("|"));
					if(!nodeInterface2.isEmpty())
						nodeInterface2 = nodeInterface2.substring(0, nodeInterface2.lastIndexOf("|"));
					if(!connectedDdfPort1.isEmpty())
						connectedDdfPort1 = connectedDdfPort1.substring(0, connectedDdfPort1.lastIndexOf("|"));
					if(!connectedDdfPort2.isEmpty())
						connectedDdfPort2 = connectedDdfPort2.substring(0, connectedDdfPort2.lastIndexOf("|"));
					}
//					
//					table.add(nodeInterface1);
//					table.add(nodeInterface2);
//					table.add(connectedDdfPort1);
//					table.add(connectedDdfPort2);
					routeExportBtsDto.setInterface1(nodeInterface1);
					routeExportBtsDto.setInterface2(nodeInterface2);
					routeExportBtsDto.setDdfPort1(connectedDdfPort1);
					routeExportBtsDto.setDdfPort2(connectedDdfPort2);
					
				}
				
//				if(networkService.isActualDemandDisplay())
//				{
				routeExportBtsDto.setActualDemand(aPiece.getActualDemandsMbps() == null ? "" : aPiece.getActualDemandsMbps() + "");
//				}
//				
//				table.add(dnGeneratorManager.generateDnName(node1));
//				table.add(dnGeneratorManager.generateDnName(node2));
				
//				table.add(node1.getSite().equals(node2.getSite()) ? "Internal" : "External");
//				
				routeExportBtsDto.setHopType(node1.getSite().equals(node2.getSite()) ? "Internal" : "External");
//				rowData.add((String[]) table.toArray(new String[table.size()]));
				rowData.add(routeExportBtsDto);
			}
			firstRoute = false;
		}
		
		return rowData;
	}
	
	
	public List<RouteExportCircuitTrafficDto> getAllCircuitTrafficExportedRoute(List<CircuitTraffic> circuitTraffics, String versionId, boolean withTributaries, boolean withConfiguration) {
		
//		VersionService versionService = NepServices.getVersionService();
//		List<Object[]> rowData = new ArrayList<Object[]>();
		
		List<RouteExportCircuitTrafficDto> data = new ArrayList<>();
		
		for (CircuitTraffic aCircuit : circuitTraffics)
		{
			if(circuitTrafficService.isCircuitProtectionPiece(aCircuit))
				continue;
			
			data.addAll(getCircuitExportedRoute(aCircuit, versionId, withTributaries, withConfiguration));
//			rowData.addAll(data);
		}
//		int tableCounter = rowData.size();
//		int exceededColumns = 0;
//		if(withTributaries)
//			exceededColumns++;
//		if(withConfiguration)
//			exceededColumns += 4;
//		ReportColumn[] columnNames = getColumnNamesForNode(NptConstants.Circuit_Traffic, withTributaries, withConfiguration, exceededColumns);
//		Object[][] realData = new Object[tableCounter][15 + exceededColumns];
//		for (int rowIndex = 0; rowIndex < tableCounter; rowIndex++)
//		{
//			realData[rowIndex] = rowData.get(rowIndex);
//			
//		}
//		ReportTableModel report = new ReportTableModel(columnNames, realData, rowData.size() == 0);
		return data;
	}
	
public List<RouteExportCircuitTrafficDto> getCircuitExportedRoute(CircuitTraffic circuit, String versionId, boolean withTributaries, boolean withConfiguration) {
		
//		List<Object[]> rowData = new ArrayList<Object[]>();
//		VersionService versionService = NepServices.getVersionService();
//		CircuitTraffic circuit = versionService.getCircuitTrafficById(versionId,circuitId);
		
		CircuitTransMode mode = null;
		
		float capacity = 1;
		
		if(circuit.getTransmissionMode() == TransmissionMode.E1 && circuit.isTdm())
		{
			mode = CircuitTransMode.E1;
		}
		else if(circuit.getTransmissionMode() == TransmissionMode.E1)
		{
			mode = CircuitTransMode.VC12;
		}
		else if(circuit.getTransmissionMode() == TransmissionMode.STM1)
		{
			mode = CircuitTransMode.VC4;
		}
		else if(circuit.getTransmissionMode() == TransmissionMode.E3)
		{
			mode = CircuitTransMode.VC3;
		}
		else if(circuit.getTransmissionMode() == TransmissionMode.ETHERNET)
		{
			mode = CircuitTransMode.MBPS;
//			if(circuit.getCapacity() != null)
				capacity = circuit.getCapacity();
		}
		
		ExportRouteModel exportRoute = routingManager.getRoutingInfoForNode(circuit, versionId, withTributaries);
		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = exportRoute.getL1LinksForRouteMap();
		
		if(routesTreeMap.size() < 2)
		{
			// in case of protection by piece
			CircuitTraffic protectionPiece = circuitTrafficService.getProtectionPiece(circuit);
			if(protectionPiece != null)
			{
				ExportRouteModel exportRouteProtection = routingManager.getRoutingInfoForNode(protectionPiece, versionId, withTributaries);
				TreeMap<Integer, TreeMap<Integer, Level1Link>> protectionPieceRoutesMap = exportRouteProtection.getL1LinksForRouteMap();
				
				// get only the first route as per the old behavior
				if(protectionPieceRoutesMap.size() > 0)
					routesTreeMap.put(2, protectionPieceRoutesMap.values().iterator().next());
			}
		}
		
		Iterator<Entry<Integer, TreeMap<Integer, Level1Link>>> routeIter = routesTreeMap.entrySet().iterator();
		
		List<RouteExportCircuitTrafficDto> data = new ArrayList<>();
		
		boolean firstRoute = true;
		
		while (routeIter.hasNext())
		{
			TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap = routeIter.next().getValue();
			Set myL1linksSet = oneRouteL1LinksTreeMap.entrySet();
			Iterator l1LinksIterator = myL1linksSet.iterator();
			Node<?> node1 = null, node2 = null;
			String node1Type = null, node2Type = null;
			
			while (l1LinksIterator.hasNext())
			{
				RouteExportCircuitTrafficDto row = new RouteExportCircuitTrafficDto();
				List<String> table = new ArrayList<String>();
				Map.Entry me = (Map.Entry) l1LinksIterator.next();
				Level1Link aL1Link = (Level1Link) me.getValue();
				
				Node<?> fromComponent = invPiecesService.getNodeFromNodePiece(aL1Link.getNode1id());
				Node<?> toComponent = invPiecesService.getNodeFromNodePiece(aL1Link.getNode2id());
				
				
				if(fromComponent==null || toComponent==null||  fromComponent.equals(toComponent))
					continue;
				
				
//				TelecomNodeBean<?> fromComponent = aL1Link.getFromComponent();
//				TelecomNodeBean<?> toComponent = aL1Link.getToComponent();
				if(fromComponent instanceof CircuitTraffic)
					fromComponent = UcmdbServiceProvider.getInstance().getVersionService().findNodeByVersionIdAndNodeId(versionId,((CircuitTraffic) fromComponent).getNodeId());
				if(toComponent instanceof CircuitTrafficDestination)
					toComponent =  UcmdbServiceProvider.getInstance().getVersionService().findNodeByVersionIdAndNodeId(versionId,((CircuitTrafficDestination) toComponent).getNodeId());
				
				
				if(node2 == null)
				{
					node1 = fromComponent;
					node2 = toComponent;
					node1Type = node1.getNeType().toString();
					node2Type = node2.getNeType().toString();
				}
				else
				{
					node1 = fromComponent;
					node1Type = node1.getNeType().toString();
					if(node1.compareTo(node2) == 0)
					{
						node2 = toComponent;
						node2Type = node2.getNeType().toString();
					}
					else
					{
						node1 = toComponent;
						node2 = fromComponent;
						node1Type = node1.getNeType().toString();
						node2Type = node2.getNeType().toString();
						
					}
				}
				if(node1.equals(node2) && node1Type.equals(node2Type))
					if(fromComponent instanceof CircuitTraffic || toComponent instanceof CircuitTrafficDestination)
						continue;
				
				// boolean spare = NepServices.getVersionService().isMiscProtectionPiece(miscId);
				row.setCircuitName((circuit.getGroupName() == null || circuit.getGroupName().isEmpty()) ? circuit.getObjectId() : circuit.getGroupName());
				row.setDescription(circuit.getDescription() == null ? "" : circuit.getDescription());
				row.setInInterface(circuit.getInInterface() == null ? "" : circuit.getInInterface());
				row.setOutInterface(circuit.getOutInterface() == null ? "" : circuit.getOutInterface());
				row.setInTrib(circuit.getInTribDetail() == null ? "" : circuit.getInTribDetail());
				row.setOutTrib(circuit.getOutTribDetail() == null ? "" : circuit.getOutTribDetail());
				row.setType(circuit.getCircuitType() == null ? "" : circuit.getCircuitType().toString());
				row.setTrafficType(mode == null ? "" : mode.toString());
				row.setCapacity(capacity + "");
				row.setNodeFromDefType(node1Type);
				row.setNodeFromObjectId(node1.getObjectId());
				row.setNodeFromName(node1.getNptName());
				
				row.setNodeToDefType(node2Type);
				row.setNodeToObjectId(node2.getObjectId());
				row.setNodeToName(node2.getNptName());
				
				Site site1 = UcmdbServiceProvider.getInstance().getSiteService().loadById(node1.getSite()); 
				Site site2 = UcmdbServiceProvider.getInstance().getSiteService().loadById(node2.getSite()); 
				
				row.setSiteFromObjectId(site1.getObjectId());
				row.setSiteFromName(site1.getName());
				row.setSiteToObjectId(site2.getObjectId());
				row.setSiteToName(node2.getName());
//				table.add(getTrLinksForL1Link(aL1Link, exportRoute));
				row.setTrLinkObjectId(getTrLinksForL1Link(aL1Link, exportRoute));
				row.setHopType(firstRoute ? "MAIN" : "SPARE");
				
				if(withTributaries)
					row.setTributary(aL1Link.getSmthToDisplay());
				
				if(withConfiguration)
				{
					Collection<TransmissionLink> links = exportRoute.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
					if(links != null && links.size() > 0)
					{
						TransmissionLink aTrLink = links.iterator().next();
						
						InvNodeInterface nodeInt1 = aTrLink.getNodeInterface1Id() == null ? null : invNodeInterfaceService.getRepository().findById(aTrLink.getNodeInterface1Id()).orElse(null);
						InvNodeInterface nodeInt2 = aTrLink.getNodeInterface2Id() == null ? null : invNodeInterfaceService.getRepository().findById(aTrLink.getNodeInterface2Id()).orElse(null);
						String interface1 = nodeInt1 == null ? "" : nodeInt1.getPortCaption();
						String interface2 = nodeInt2 == null ? "" : nodeInt2.getPortCaption();
						
						if(nodeInt1.getNodeId().equals(node2.getId()))
						{
							String tmp = interface1;
							interface1 = interface2;
							interface2 = tmp;
						}
						row.setInterface1(interface1);
						row.setInterface2(interface2);
					}
				}
				
//				if(networkService.isActualDemandDisplay())
//				{
				row.setActualDemand(circuit.getActualDemandsMbps() == null ? "" : circuit.getActualDemandsMbps() + "");
//				}
				
//				table.add(dnGeneratorManager.generateDnName(node1));
//				table.add(dnGeneratorManager.generateDnName(node2));
				row.setHopType(node1.getSite().equals(node2.getSite()) ? "Internal" : "External");
				
//				rowData.add((String[]) table.toArray(new String[table.size()]));
				data.add(row);
			}
			
			firstRoute = false;
		}
		
		return data;
		
//		return rowData;
	}
	
	private String getTrLinksForL1Link(Level1Link l1LinkBean, ExportRouteModel routeModel) {
		String row = "";
		Collection<TransmissionLink> links = routeModel.getTrLinksForLevel1Link().get(l1LinkBean.getID_NPT());
		if(links != null)
		{
			for (TransmissionLink trLinkBean : links)
				row += trLinkBean.getObjectId() + "|";
			if(!row.isEmpty())
				row = row.substring(0, row.lastIndexOf("|"));
		}
		return row;
	}
	
	private String getConnectedDdfPort(InvNodeInterface nodeInterface1, String versionId) {
		
		if(nodeInterface1.getNodeId() != null)
		{
//			VersionService versionService = NepServices.getVersionService();
//			String versionId = nodeInterface1.getNodeId().getVersionId();
			GsmDfd ddfOnsite = gsmDfdService.findBySiteAndVersionId(nodeInterface1.getSiteId(), nodeInterface1.getVersionId());
			
			if (ddfOnsite == null) return "";
			
			List<DdfCabinet> ddfCabinets = ddfCabinetService.findByDdfId(ddfOnsite.getId());
//			
			for (DdfCabinet ddfCabinet : ddfCabinets)
			{
				for (DdfPort port : ddfPortService.getByCabinet(ddfCabinet.getId()))
				{
					if(port.getNodeId() != null && port.getNodeInterface() != null)
					{
						if(port.getNodeId().equals(nodeInterface1.getId()) && port.getNodeInterface().equals(nodeInterface1.getKey()))
						{
							return ddfCabinet.getName() + " " + port.getKey();
						}
					}
				}
			}
		}
		
		return "";
	}
	
	
	public List<RouteExportCircuitDto> getAllNodeCircuitExportedRouteTable(List<Circuit> mainCircuits,PossibleNodeType nodeType, String versionId, boolean withTributaries, boolean withConfiguration) {
		
		if(nodeType == null)
			return null;
//		VersionService versionService = NepServices.getVersionService();
		
		List<RouteExportCircuitDto> rowData = new ArrayList<>();
		Map<String, List<Circuit>> groupCircuits = new HashMap<String, List<Circuit>>();
		for (Circuit circuitBean : mainCircuits)
		{
			if(!circuitBean.getNodeType().equals(nodeType))
				continue;
			List<Circuit> circuits = groupCircuits.get(circuitBean.getGroupName());
			if(circuits == null)
			{
				circuits = new ArrayList<Circuit>();
				groupCircuits.put(circuitBean.getGroupName(), circuits);
			}
			circuits.add(circuitBean);
		}
		for (String groupName : groupCircuits.keySet())
		{
			List<Circuit> circuits = groupCircuits.get(groupName);
			Collections.sort(circuits, new Comparator<Circuit>() {
				
				@Override
				public int compare(Circuit o1, Circuit o2) {
					return o1.getName().compareTo(o2.getName());
				}
			});
			
			for (Circuit oCircuitBean : circuits)
			{
				List<RouteExportCircuitDto> data = new ArrayList<>();
				if(oCircuitBean.getNodeType() == nodeType)
					data = getNodeCircuitExportedRoute(oCircuitBean, versionId, false, withTributaries, withConfiguration);
				else {
					CircuitTrafficDestination destination = circuitTrafficDestinationService.getRepository().findById(oCircuitBean.getDestination()).orElse(null);
					if(destination != null && destination.getNodeType() == nodeType)
						data = getNodeCircuitExportedRoute(oCircuitBean, versionId, true, withTributaries, withConfiguration);
				}
				rowData.addAll(data);
			}
		}
		
//		int tableCounter = rowData.size();
//		int exceededColumns = 0;
//		if(withTributaries)
//			exceededColumns++;
//		if(withConfiguration)
//			exceededColumns += 2;
//		ReportColumn[] columnNames = getColumnNamesForNode(NptConstants.Circuit, withTributaries, withConfiguration, exceededColumns);
//		Object[][] realData = new Object[tableCounter][8 + exceededColumns];
//		for (int rowIndex = 0; rowIndex < tableCounter; rowIndex++)
//		{
//			realData[rowIndex] = rowData.get(rowIndex);
//			
//		}
//		ReportTableModel report = new ReportTableModel(columnNames, realData, rowData.size() == 0);
		return rowData;
	}
	
	public List<RouteExportCircuitDto> getNodeCircuitExportedRoute(Circuit oCircuitBean, String versionId, boolean inverseRoute, boolean withTributaries, boolean withConfiguration) {
		
//		List<Object[]> rowData = new ArrayList<Object[]>();
//		VersionService versionService = NepServices.getVersionService();
//		Circuit oCircuitBean = versionService.getCircuitsById(versionId,circuitId);
//		if(oCircuitBean!=null)
//			log.info(" getNodeCircuitExportedRoute :: "+oCircuitBean.getName());
		ExportRouteModel exportRoute = routingManager.getRoutingInfoForNode(oCircuitBean, versionId, withTributaries);
		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = exportRoute.getL1LinksForRouteMap();
		
		if(routesTreeMap.size() < 2)
		{
			// in case of protection by piece
			Circuit protectionPiece = circuitService.getProtectionPiece(oCircuitBean);
			if(protectionPiece != null)
			{
				ExportRouteModel exportRouteProtection = routingManager.getRoutingInfoForNode(protectionPiece, versionId, withTributaries);
				TreeMap<Integer, TreeMap<Integer, Level1Link>> protectionPieceRoutesMap = exportRouteProtection.getL1LinksForRouteMap();
				
				// get only the first route as per the old behavior
				if(protectionPieceRoutesMap.size() > 0)
					routesTreeMap.put(2, protectionPieceRoutesMap.values().iterator().next());
			}
		}
		
		Iterator<Entry<Integer, TreeMap<Integer, Level1Link>>> routeIter = routesTreeMap.entrySet().iterator();
		boolean firstRoute = true;
		Node<?> parentNode = UcmdbServiceProvider.getInstance().getVersionService().findNodeByVersionIdAndNodeId(versionId,oCircuitBean.getNodeId());
		List<RouteExportCircuitDto> data = new ArrayList<RouteExportCircuitDto>();
		
		while (routeIter.hasNext())
		{
			TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap = routeIter.next().getValue();
			
			Map<Integer, Level1Link> oMap = oneRouteL1LinksTreeMap;
			
			if(inverseRoute)
				oMap = oneRouteL1LinksTreeMap.descendingMap();
			
			Set myL1linksSet = oMap.entrySet();
			Iterator l1LinksIterator = myL1linksSet.iterator();
			Node<?> node1 = null, node2 = null;
			String node1Type = null, node2Type = null;
		
			
			while (l1LinksIterator.hasNext())
			{
				RouteExportCircuitDto row = new RouteExportCircuitDto();
				List<Object> table = new ArrayList<Object>();
				Map.Entry me = (Map.Entry) l1LinksIterator.next();
				Level1Link aL1Link = (Level1Link) me.getValue();
				 
				Node<?> fromComponent = invPiecesService.getNodeFromNodePiece(aL1Link.getNode1id());
				Node<?> toComponent = invPiecesService.getNodeFromNodePiece(aL1Link.getNode2id());
				
				if(fromComponent==null || toComponent==null||  fromComponent.equals(toComponent))
					continue;
				
				if(fromComponent instanceof Circuit)
					fromComponent = UcmdbServiceProvider.getInstance().getVersionService().findNodeByNodeIdAndNodeTypeAndVersionId(((Circuit) fromComponent).getNodeId(), 
																			((Circuit) fromComponent).getNodeType(), versionId);
				if(toComponent instanceof CircuitTrafficDestination)
					toComponent =  UcmdbServiceProvider.getInstance().getVersionService().findNodeByNodeIdAndNodeTypeAndVersionId(((CircuitTrafficDestination) toComponent).getNodeId(), 
							((CircuitTrafficDestination) toComponent).getNodeType(), versionId);
				if(inverseRoute)
				{
					Node tmp = fromComponent;
					fromComponent = toComponent;
					toComponent = fromComponent;
					
//					if(toComponent instanceof Circuit)
//						toComponent = versionService.getTelecomNode(versionId,((Circuit) toComponent).getNodeId());
//					if(fromComponent instanceof CircuitTrafficDestination)
//						fromComponent = versionService.getTelecomNode(versionId,((CircuitTrafficDestination) fromComponent).getNodeId());
				}
				
				if(node2 == null)
				{
					if(fromComponent==null || toComponent==null)
						continue ;
					
					node1 = fromComponent;
					node2 = toComponent;
					if(fromComponent!=null)
					node1Type = fromComponent.getNeType().toString();
					if(toComponent!=null)
					node2Type = toComponent.getNeType().toString();
				}
				
				else
				{
					node1 = fromComponent;
					if(fromComponent!=null)
					node1Type = fromComponent.getNeType().toString();
					
					if(node1.compareTo(node2) == 0)
					{
						node2 = toComponent;
						if(toComponent!=null)
						node2Type = toComponent.getNeType().toString();
					}
					else
					{
						node1 = toComponent;
						node2 = fromComponent;
						if(toComponent!=null)
						node1Type = toComponent.getNeType().toString();
						if(fromComponent!=null)
						node2Type = fromComponent.getNeType().toString();
					}
				}
				
				if(node1==null || node2==null)
					continue ;
				
				row.setTrafficObjectId(oCircuitBean.getObjectId());
				row.setNodeFromDefType(node1Type);
				row.setNodeFromObjectId(node1.getObjectId());
				row.setNodeFromName(node1.getNptName());
				
				row.setNodeToDefType(node2Type);
				row.setNodeToObjectId(node2.getObjectId());
				row.setNodeToName(node2.getNptName());
				
				Site site1 = UcmdbServiceProvider.getInstance().getSiteService().loadById(node1.getSite()); 
				Site site2 = UcmdbServiceProvider.getInstance().getSiteService().loadById(node2.getSite()); 
				
				row.setSiteFromObjectId(site1.getObjectId());
				row.setSiteFromName(site1.getName());
				row.setSiteToObjectId(site2.getObjectId());
				row.setSiteToName(node2.getName());
//				table.add(getTrLinksForL1Link(aL1Link, exportRoute));
				row.setTrLinkObjectId(getTrLinksForL1Link(aL1Link, exportRoute));
				row.setHopType(firstRoute ? "MAIN" : "SPARE");

				row.setGroupName(oCircuitBean.getGroupName());
				row.setRouteId(getRouteId(oCircuitBean, parentNode, row.getHopType()));
				row.setAllocatedPool(oCircuitBean.getCapacityInMbps() == null ? "" : oCircuitBean.getCapacityInMbps().toString());//TODO capacity (todo from nep)
				row.setTrafficType(oCircuitBean.getDemandTrafficType() == null ? "" : oCircuitBean.getDemandTrafficType().toString());
				row.setNodeObjectId((parentNode != null) ?parentNode.getObjectId() : "");
				row.setBackToBack(oCircuitBean.getBackToBack() == null ? "" : oCircuitBean.getBackToBack());
				if(withTributaries)
					row.setTributary(aL1Link.getSmthToDisplay());
				
				if(withConfiguration)
				{
					Collection<TransmissionLink> links = exportRoute.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
					if(links != null && links.size() > 0)
					{
						TransmissionLink aTrLink = links.iterator().next();
						
						InvNodeInterface nodeInt1 = aTrLink.getNodeInterface1Id() == null ? null : invNodeInterfaceService.getRepository().findById(aTrLink.getNodeInterface1Id()).orElse(null);
						InvNodeInterface nodeInt2 = aTrLink.getNodeInterface2Id() == null ? null : invNodeInterfaceService.getRepository().findById(aTrLink.getNodeInterface2Id()).orElse(null);
						String interface1 = nodeInt1 == null ? "" : nodeInt1.getPortCaption();
						String interface2 = nodeInt2 == null ? "" : nodeInt2.getPortCaption();
						
						if(nodeInt1.getNodeId().equals(node2.getId()))
						{
							String tmp = interface1;
							interface1 = interface2;
							interface2 = tmp;
						}
						
						row.setInterface1(interface1);
						row.setInterface2(interface2);
					}
				}
//				if(networkService.isActualDemandDisplay())
//				{
				row.setActualDemand(oCircuitBean.getActualDemandsMbps() == null ? "" : oCircuitBean.getActualDemandsMbps() + "");
//				}
				
//				table.add(dnGeneratorManager.generateDnName(node1));
//				table.add(dnGeneratorManager.generateDnName(node2));
				row.setHopType(node1.getSite().equals(node2.getSite()) ? "Internal" : "External");
				
//				rowData.add((Object[]) table.toArray(new Object[table.size()]));
				data.add(row);
			}
			
			firstRoute = false;
		}
		
		return data;
	
	}
	
	private String getRouteId(Circuit circuit, Node<?> parentNode, String routeSpec) {
		if(parentNode == null) return "";
		
		String routeId = parentNode.getObjectId();
		if(routeId != null && circuit.getDemandTrafficType() != null && circuit.getDemandTrafficType() != UserDemandsTrafficTypes.BTS_TRAFFIC)
		{
			routeId += " | " + circuit.getDemandTrafficType().toString();
		}
		routeId += "_" + routeSpec;
		return routeId;
	}

	
	public List<RouteExportBtsDto> getBtsExportedRouteByTrLink(List<DimNode> nodes, String versionId, boolean withTributaries, boolean withConfiguration) {
		
		List<RouteExportBtsDto> data  = new ArrayList<RouteExportBtsDto>();
		for (DimNode node : nodes)
		{
			if (!(node instanceof BtsPiece))
				continue;
			
			BtsPiece piece = (BtsPiece) node;
			Bts aBts = btsService.loadById(piece.getBts());
			if(aBts != null)
			{
				data.addAll(getBtsPieceExportedRoute(aBts, piece, versionId, withTributaries, withConfiguration));
			}
			
		}
		
		return data;
	}
	
	public List<MfsRouteExportDto> getMfsExportedRouteByTrLink(List<DimNode> nodes, String versionId, boolean withTributaries, boolean withConfiguration) {
		
//		VersionService versionService = NepServices.getVersionService();
//		HashMap<String, MfsPiece> mfsProtectionMap = new HashMap<String, MfsPiece>();
//		for (MfsPiece aPiece : versionService.getMfsPieces(versionId))
//		{
//			mfsProtectionMap.put(aPiece.getID_NPT(), versionService.getMfsMainProtectedPiece(versionId,aPiece.getID_NPT()));
//		}
		
		List<MfsRouteExportDto> rowData = new ArrayList<>();
		
		for (DimNode node : nodes)
		{
			
//			MfsPiece aPiece = versionService.getMfsPiece(versionId,nodeId + "");
			
//			if(aPiece == null)
//				continue;
			
			if (!(node instanceof MfsPiece))
				continue;
			
			MfsPiece piece = (MfsPiece) node;
//			Mfs aMfs = versionService.getMfsByPiece(versionId,aPiece.getID_NPT());
			Mfs aMfs = UcmdbServiceProvider.getInstance().getMfsService().loadById(piece.getMfs());
			
			if(aMfs != null)
			{
				List<MfsRouteExportDto> data = getMfsPieceExportedRoute(aMfs,piece, versionId, withTributaries, withConfiguration);
				rowData.addAll(data);
			}
		}

		return rowData;
	}
	
	public List<MfsRouteExportDto> getMfsPieceExportedRoute(Mfs aMfs, MfsPiece aPiece, String versionId, boolean withTributaries, boolean withConfiguration) {

		List<MfsRouteExportDto> data = new ArrayList<MfsRouteExportDto>();

		if(mfsPieceService.getMfsMainProtectedPiece(aPiece) != null)
			return data;
		
		ExportRouteModel exportRoute = routingManager.getRoutingInfoForNode(aPiece, versionId, withTributaries);
		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = exportRoute.getL1LinksForRouteMap();
		
		if(routesTreeMap.size() < 2)
		{
			// in case of protection by piece
			MfsPiece protectionPiece = mfsPieceService.getMfsMainProtectedPiece(aPiece);
			if(protectionPiece != null)
			{
				ExportRouteModel exportRouteProtection = routingManager.getRoutingInfoForNode(protectionPiece, versionId, withTributaries);
				TreeMap<Integer, TreeMap<Integer, Level1Link>> protectionPieceRoutesMap = exportRouteProtection.getL1LinksForRouteMap();
				
				// get only the first route as per the old behavior
				if(protectionPieceRoutesMap.size() > 0)
					routesTreeMap.put(2, protectionPieceRoutesMap.values().iterator().next());
			}
		}
		
		Iterator<Entry<Integer, TreeMap<Integer, Level1Link>>> routeIter = routesTreeMap.entrySet().iterator();
		boolean firstRoute = true;
		while (routeIter.hasNext())
		{
			TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap = routeIter.next().getValue();
			Set myL1linksSet = oneRouteL1LinksTreeMap.entrySet();
			Iterator l1LinksIterator = myL1linksSet.iterator();
			String node1 = null, node2 = null;
			Node<?> telNode1 = null;
			String node1Type = null, node2Type = null;
		
			while (l1LinksIterator.hasNext())
			{
				Map.Entry me = (Map.Entry) l1LinksIterator.next();
				Level1Link aL1Link = (Level1Link) me.getValue();
				
				if(node2 == null)
				{
					node1 = aL1Link.getNodeFrom().getObjectId();
					telNode1 = aL1Link.getNodeFrom();
					node2 = aL1Link.getNodeTo().getObjectId();
					node1Type = aL1Link.getNodeFrom().getNeType().toString();
					node2Type = aL1Link.getNodeTo().getNeType().toString();
				}
				
				else
				{
					node1 =  aL1Link.getNodeFrom().getObjectId();
					telNode1 = aL1Link.getNodeFrom();
					node1Type = aL1Link.getNodeFrom().getNeType().toString();
					if(node1.compareTo(node2) == 0)
					{
						node2 = aL1Link.getNodeTo().getObjectId();
						node2Type = aL1Link.getNodeTo().getNeType().toString();
					}
					
					else
					{
						node1 = aL1Link.getNodeTo().getObjectId();
						telNode1 = aL1Link.getNodeTo();
						node2 = aL1Link.getNodeFrom().getObjectId();
						node1Type = aL1Link.getNodeTo().getNeType().toString();
						node2Type = aL1Link.getNodeFrom().getNeType().toString();
					}
				}
				
				MfsRouteExportDto row = new MfsRouteExportDto();
				
				row.setMfsObjectId(aMfs.getObjectId());
				row.setPieceObjectId(aPiece.getObjectId());
				row.setNode1Type(node1Type);
				row.setNode1(node1);
				row.setNode2Type(node2Type);
				row.setNode2(node2);
				row.setTrLinks(getTrLinksForL1Link(aL1Link, exportRoute));
				
				String parent = "";
				if(aPiece.getSgsn() != null)
				{
					Sgsn sgsn = UcmdbServiceProvider.getInstance().getSgsnService().loadById(aPiece.getSgsn());
					parent = sgsn.getObjectId();
					
				}
				row.setParentSgsnObjectId(parent);
				row.setNbPcmBeforeSfAlloc((firstRoute == true ? (aPiece.getGbReqNbPcmChanBeforeSFAlloc() == null ? 0 : aPiece.getGbReqNbPcmChanBeforeSFAlloc()) : 0) + "");
				row.setRouteType((firstRoute == true ? "MAIN" : "SPARE"));
				
				if(withTributaries)
					row.setTributariesDisplay(aL1Link.getSmthToDisplay());
				
				if(withConfiguration)
				{
					String nodeInterface1 = "", nodeInterface2 = "";
					Collection<TransmissionLink> links = exportRoute.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
					if(links != null && links.size() > 0)
					{
						TransmissionLink aTrLink = links.iterator().next();
						InvNodeInterface int1 = invNodeInterfaceService.getRepository().findById(aTrLink.getNodeInterface1Id()).orElse(null);
						InvNodeInterface int2 = invNodeInterfaceService.getRepository().findById(aTrLink.getNodeInterface2Id()).orElse(null);
						
						if(aTrLink.getNode1Id().equals(telNode1.getID_NPT()))
						{
							nodeInterface1 = int1 == null ? "" : int1.getPortCaption();
							nodeInterface2 = int2 == null ? "" : int2.getPortCaption();
						}
						else
						{
							nodeInterface2 = int1 == null ? "" : int1.getPortCaption();
							nodeInterface1 = int2 == null ? "" : int2.getPortCaption();
						}
					}
					row.setNodeInterface1(nodeInterface1);
					row.setNodeInterface2(nodeInterface2);
				}
				
//				table.add(dnGeneratorManager.generateDnName(telNode1));
//				table.add(dnGeneratorManager.generateDnName(aL1Link.getToComponent()));
				
				data.add(row);
			}
			
			firstRoute = false;
		}
		
		return data;
	}

	public List<RouteExportCircuitTrafficDto> getCircuitExportedRouteByTrLink(List<DimNode> nodes, String versionId, boolean withTributaries, boolean withConfiguration) {
		List<RouteExportCircuitTrafficDto> rowData = new ArrayList<>();
		
		for (DimNode node : nodes)
		{
			
			if (!(node instanceof CircuitTraffic)) continue;
			List<RouteExportCircuitTrafficDto> data = getCircuitExportedRoute((CircuitTraffic)node, versionId, withTributaries, withConfiguration);
			rowData.addAll(data);
		}
		return rowData;
	}

	public List<RouteExportCircuitDto>  getNodeCircuitExportedRouteByTrLink(List<DimNode> nodes, String versionId, boolean withTributaries, boolean withConfiguration) {
		
		List<RouteExportCircuitDto> rowData = new ArrayList<RouteExportCircuitDto>();
		for (DimNode node : nodes)
		{
			if(!(node instanceof Circuit)) continue;
			
			List<RouteExportCircuitDto> data = getNodeCircuitExportedRoute((Circuit) node, versionId, false, withTributaries, withConfiguration);
			rowData.addAll(data);
		}
		
		return rowData;
	}
}
