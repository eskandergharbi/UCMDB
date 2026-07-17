package com.nettom.ace.ucmdb.domain.service;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsDto;
import com.nettom.ace.ucmdb.domain.dto.CircuitTrafficDetailsPageDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfPort;
import com.nettom.ace.ucmdb.domain.model.dto.TrafficCommunicationTableRow;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.E1Cable;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.ProvisionnedCircuit;
import com.nettom.ace.ucmdb.domain.model.network.QCircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Route;
import com.nettom.ace.ucmdb.domain.model.network.RouteHop;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QBtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.routeutils.TrafficUtils;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.npt.ExportRouteModel;
import com.nettom.ace.ucmdb.domain.model.service.model.DetailTrLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.version.CircuitTrafficRepository;
import com.nettom.ace.ucmdb.domain.service.network.TrafficUnitService;
import com.nettom.ace.ucmdb.domain.service.view.InvPiecesService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CircuitTrafficService extends UcmdbGenericEntityService<CircuitTraffic, String,CircuitTrafficRepository>{

	@Autowired
	private CircuitTrafficDestinationService circuitTrafficDestinationService; 
	
	@Autowired
	private ProvisionnedCircuitService provisionnedCircuitService;
	
	@Autowired
	private InvPiecesService invPiecesService;
	
	@Autowired
	private TrafficManager trafficManager;
//	@Autowired
//	private TransmissionLinkService transmissionLinkService;
	
	public List<CircuitTraffic> findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id,versionId);
	}

	public CircuitTraffic findByVersionIdAndId(String versionId, String id) {
		
		return getRepository().findByVersionIdAndId(versionId,id);
	}
	
	
	
	@ToBeImplemented(comment = "Not all parts of this are implemented")
	public void deleteCircuitTraffic(CircuitTraffic circuitBean, boolean isUnAssign, String versionId) throws UcmdbException {
//		Set<String> modifiedNodes = new HashSet<String>();
		// TODO add when implementing trafficManager
		//		TrafficDimensionResult result = new TrafficDimensionResult();
		
//		deleteCircuitTraffic(circuitTraffic, isUnAssign, versionId);
		
		
		// TODO redimension
//		result.addTraffic(trafficManager.redimensionNodes(modifiedNodes, versionId, result.getTrafficRows(), result.getTrafficRowsToDelete()));
//		result.addTraffic(trafficManager.deleteTrafficRow(result.getTrafficRowsToDelete(), versionId));
//		trafficManager.processAfterDimension(result, versionId);
		
		
//		String methodName = "deleteCircuitTraffic";
//		long begTime = System.currentTimeMillis();
//		log.info("Start calling " + methodName + "." + " circuitId: '" + id + "', versionId: '" + versionId + "'");
		
//		VersionService regionService = NepServices.getVersionService();
		String regionId = versionId;
//		CircuitTraffic circuitBean = regionService.getCircuitTrafficById(regionId,id);
		
		if(circuitBean == null)
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		
		List<ProvisionnedCircuit> circuitsToAddOrUpdate = new ArrayList<ProvisionnedCircuit>();
		List<ProvisionnedCircuit> circuitsToDelete = provisionnedCircuitService.findByCircuitTrafficId(circuitBean.getID_NPT());
		
		// boolean provisionedCircuitFound = false;
		
//		for (ProvisionnedCircuit provisionnedCircuit : regionService.getProvisionedCircuits(regionId))
//		{
//			if(provisionnedCircuit.getCircuitTrafficId() != null && provisionnedCircuit.getCircuitTrafficId().equals(circuitBean.getID_NPT()))
//			{
//				// provisionedCircuitFound = true;
//				
//				// if(isUnAssign)
//				// circuitsToAddOrUpdate.add(provisionnedCircuit);
//				// else
//				circuitsToDelete.add(provisionnedCircuit);
//			}
//		}
		
		
//		if(isUnAssign /* && !provisionedCircuitFound */)
//		{
//			List<ProvisionnedCircuit> circuits = getCurrentRouteCircuits(circuitBean, circuitBean.getName(), versionId, true);
//			
//			if(circuits != null)
//			{
//				boolean isMain = true;
//				
//				for (ProvisionnedCircuit circuit : circuits)
//				{
//					circuit.setDescription(circuitBean.getDescription());
//					circuit.setName(circuitBean.getName() + ((circuits.size() == 1) ? "" : isMain ? "" : "_Spare"));
//					if(circuit.getDescription() == null)
//						circuit.setDescription(circuit.getName());
//					circuit.setVersionId(versionId);
//					circuit.setTransmissionMode(circuitBean.getTransmissionMode());
//					if(circuit.getProvisionnedHops().size() > 0)
//					{
//						ProvisionnedHop firstHop = ((LinkedList<ProvisionnedHop>) circuit.getProvisionnedHops()).getFirst();
//						ProvisionnedHop lastHop = ((LinkedList<ProvisionnedHop>) circuit.getProvisionnedHops()).getLast();
//						
//						firstHop.setTribNode1(circuitBean.getInTribDetail());
//						firstHop.setCcNode1(circuitBean.getInInterface() + firstHop.getCcNode1());
//						
//						lastHop.setNode2OutTrib(circuitBean.getOutTribDetail());
//						lastHop.setCcNode2(lastHop.getCcNode2() + circuitBean.getOutInterface());
//					}
//					circuitsToAddOrUpdate.add(circuit);
//					
//					isMain = false;
//				}
//			}
//		}
		
		CircuitTraffic protectionCircuit = getCircuitTrafficProtectionPiece(circuitBean.getID_NPT());
		
//		deleteCircuitTrafficRoute(circuitBean, versionId);
		
		if(circuitBean.getCollectionSiteParam() != null)
//			getDeletePersister().addEricssonIduLogicalSiteParam(circuitBean.getCollectionSiteParam());
			UcmdbServiceProvider.getInstance().getEricssonIduLogicalSiteParamService().deleteById(circuitBean.getCollectionSiteParam());
		
		if(circuitBean.getTerminationSiteParam() != null)
//			getDeletePersister().addEricssonIduLogicalSiteParam(circuitBean.getTerminationSiteParam());
			UcmdbServiceProvider.getInstance().getEricssonIduLogicalSiteParamService().deleteById(circuitBean.getTerminationSiteParam());
		
		// TODO add if needed
//		if(circuitBean.getEricssonIduIntermediateLinks() != null)
//			for (EricssonIduIntermediateLink ericssonIduIntermediateLink : circuitBean.getEricssonIduIntermediateLinks())
//				getDeletePersister().addEricssonIduIntermediateLink(ericssonIduIntermediateLink);
		
//		VersionUpdateManager.getInstance().removeNode(versionId, circuitBean);
		delete(circuitBean);
		
//		if(circuitBean.getCircuitRevisions() != null)
//			for(CircuitRevision circuitRevision : circuitBean.getCircuitRevisions())
//			{
//				getAddPersister().removeCircuitRevision(circuitRevision.getId());
//				getDeletePersister().addCircuitRevision(circuitRevision);
//			}
//		
//		getVersionRegistry().getCircuitTrafficRepository().remove(versionId, circuitBean);
//		getAddPersister().removeCircuitTraffic(circuitBean.getID_NPT());
//		getDeletePersister().addCircuitTraffic(circuitBean);
		
		if(protectionCircuit != null)
		{
//			VersionUpdateManager.getInstance().removeNode(versionId, protectionCircuit);
//			getVersionRegistry().getCircuitTrafficRepository().remove(versionId, protectionCircuit);
//			getAddPersister().removeCircuitTraffic(protectionCircuit.getID_NPT());
//			getDeletePersister().addCircuitTraffic(protectionCircuit);
			delete(protectionCircuit);
		}
//		for (ProvisionnedCircuit provisionnedCircuit : circuitsToAddOrUpdate)
//		{
//			provisionnedCircuit.setCircuitTrafficId(null);
//			
//			if(isUnAssign)
//			{
//				VersionUpdateManager.getInstance().addProvisionnedCircuit(versionId, provisionnedCircuit);
//				getAddPersister().addProvisionnedCircuit(provisionnedCircuit);
//			}
//		}
		
		for (ProvisionnedCircuit provisionnedCircuit : circuitsToDelete)
			provisionnedCircuitService.delete(provisionnedCircuit);
		
	}
	
	public void deleteCircuitAndCircuitDestForNode(InvNode invNetworkElement) throws UcmdbException {

		/*to be completed later => [deleteCircuitTraffics(circuitsToDelete, false, invNetworkElement.getVersionId())
		 * 	and deleteCircuitTrafficDestination(destination.getID_NPT(), true,invNetworkElement.getVersionId());]
		*/
		Set<String> circuitsToDelete = new HashSet<String>();
		List<CircuitTraffic> circuitTraffics = findByIdAndVersionId(invNetworkElement.getId(),invNetworkElement.getVersionId());
		
		for (CircuitTraffic circuit : circuitTraffics)
			if (invNetworkElement.getId().equals(circuit.getNodeId())
					|| (circuit.getDestination() != null && invNetworkElement.getId().equals(circuit.getDestination())))
				circuitsToDelete.add(circuit.getID_NPT());

		if (circuitsToDelete.size() > 0) {
			try {
				deleteCircuitTraffics(circuitsToDelete, false, invNetworkElement.getVersionId());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

		List<CircuitTrafficDestination> circuitTrafficDestinations = circuitTrafficDestinationService.findByIdAndNodeType(invNetworkElement.getId(), invNetworkElement.getNodeType());
		for (CircuitTrafficDestination destination : circuitTrafficDestinations) {
			if (destination.getNodeId().equals(invNetworkElement.getId())) {
				deleteCircuitTrafficDestination(destination.getID_NPT(), true,invNetworkElement.getVersionId());
			}
		}
	}
	public void deleteCircuit(String id, String versionId) throws UcmdbException {

	}
	public void deleteCircuitTrafficDestination(String id, boolean forceDelete, String versionId) throws UcmdbException {
		
		String methodName = "deleteCircuitDest";
		long begTime = System.currentTimeMillis();
		//log.info("Start calling " + methodName + "." + " rsvpDestId: '" + id + "', regionId: '" + versionId + "'");
		
		String regionId = versionId;
		CircuitTrafficDestination circuitDest = circuitTrafficDestinationService.findByVersionIdAndId(regionId,id);
	
		if(circuitDest != null)
		{
			List<CircuitTraffic> circuits = deleteParentCircuitDestination(id, regionId);
			if(!forceDelete && circuits.size() > 1)
				return;
			
			List<Circuit> nodeCircuits = deleteParentNodeCircuitDestination(id, regionId);
			if(!forceDelete && nodeCircuits.size() > 1)
				return;
			
			for (CircuitTraffic circuitTraffic : circuits)
			{
				deleteCircuitTraffic(circuitTraffic.getID_NPT(), true, versionId);
				// circuitTraffic.setDestination(null);
				// VersionUpdateManager.getInstance().addNode(versionId, circuitTraffic.getCircuitTraffic());
			}
			
			for (Circuit circuitTraffic : nodeCircuits)
			{
				deleteCircuit(circuitTraffic.getID_NPT(), versionId);
			}
			
			// to be complete later => Level1Link model
		}
		else
		{
			//log.info("End of calling " + methodName + " executionTime=\"" + (System.currentTimeMillis() - begTime) + "\" milliseconds ");
			throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		}
	}
	
	private List<Circuit> deleteParentNodeCircuitDestination(String destId, String regionId) throws UcmdbException {
		List<Circuit> circuits = new ArrayList<Circuit>();
		List<Circuit> circuitsBean = UcmdbServiceProvider.getInstance().getCircuitService().findByVersionIdAndId(regionId,destId);
		for (Circuit circuit : circuitsBean)
		{

			// sould replaced by fetch from db
			if(circuit.getParentTelecomComponent() != null)
				if(circuit.getParentTelecomComponent().equals(destId))
				{
					circuits.add(circuit);
				}
		}
		return circuits;
	}
	private List<CircuitTraffic> deleteParentCircuitDestination(String destId, String regionId) throws UcmdbException {
		List<CircuitTraffic> circuits = new ArrayList<CircuitTraffic>();
		
		for (CircuitTraffic circuit : findByIdAndVersionId(destId, regionId))
		{

			// sould replaced by fetch from db
			if(circuit.getParentTelecomComponent() != null)
				if(circuit.getParentTelecomComponent().equals(destId))
				{
					circuits.add(circuit);
				}
		}
		return circuits;
	}
	public void deleteCircuitTraffics(Set<String> circuitsIds, boolean isUnAssign, String versionId) {

		// to be completed later
		
		StringBuffer sb = new StringBuffer();

		Set<String> modifiedNodes = new HashSet<String>();
		// TrafficDimensionResult result = new TrafficDimensionResult();
		CircuitTraffic circuitTraffic = null;

		for (String circuitId : circuitsIds) {
			try {
				deleteCircuitTraffic(circuitId, isUnAssign, versionId, modifiedNodes);

			} catch (Exception e) {
				e.printStackTrace();
				sb.append("Could not unassign circuit: "
						+ findByVersionIdAndId(versionId, circuitId));
				sb.append("\n");
			}
		}

		try {
			// re-dimension
			/*
			 * result.addTraffic(trafficManager.redimensionNodes(modifiedNodes, versionId,
			 * result.getTrafficRows(), result.getTrafficRowsToDelete()));
			 * result.addTraffic(trafficManager.deleteTrafficRow(result.
			 * getTrafficRowsToDelete(), versionId));
			 * trafficManager.processAfterDimension(result, versionId);
			 */
		} catch (Exception e) {
			sb.append(e.getMessage());
		}
	}
	
	public void deleteCircuitTraffic(String id, boolean isUnAssign, String versionId) throws UcmdbException {
		
	}

	public void deleteCircuitTraffic(String id, boolean isUnAssign, String versionId, Set<String> modifiedNodes) throws UcmdbException {
		String methodName = "deleteCircuitTraffic";
		long begTime = System.currentTimeMillis();
		//log.info("Start calling " + methodName + "." + " circuitId: '" + id + "', versionId: '" + versionId + "'");
		
		 String regionId = versionId; 
		 CircuitTraffic circuitBean = findByVersionIdAndId(regionId,id); 
		 if(circuitBean == null) 
			 throw new UcmdbException(UcmdbI18nManager.getText("exception.object.does.not.exist"));
		
		//List<ProvisionnedCircuit> circuitsToAddOrUpdate = new ArrayList<ProvisionnedCircuit>();
		 // to be done later
		
	}

	public CircuitTraffic findByVersionIdAndObjectId(String versionId, String objectId){
		return getRepository().findByVersionIdAndObjectId(versionId, objectId).orElse(null);
	}

	public List<CircuitTraffic> getCircuitMainTraffics(String versionId) {		
		return getJPAQueryFactory().selectFrom(QCircuitTraffic.circuitTraffic)
				.where(QCircuitTraffic.circuitTraffic.versionId.eq(versionId)
						.and(QCircuitTraffic.circuitTraffic.protectedId.isNull())
						).fetch();
	}
	

	
	public ExportRouteModel getOldRoute(CircuitTraffic selectedNode, String trafficName, String versionId) {
		
//		String componentId = null;
//		
//		componentId = selectedNode.getID_NPT();
//		
//		ExportRouteModel routeModel = getRoutingInfoForNodeWithProtection(componentId, versionId, true, null);
//		
//		return routeModel;
		return null;
	}
	
	public CircuitTraffic getCircuitTrafficProtectionPiece(String id) {		
		return getRepository().findFirstByProtectedId(id);
	}
	
	private void deleteCircuitTrafficRoute(CircuitTraffic id, String versionId) throws UcmdbException {
				
//		modifiedNodes.add(id);
//		result.addTraffic(routingManager.deleteRoute(circuitBean, id, versionId, true));
		
	}

	
	public List<CircuitTrafficDetailsPageDto> getRouteDetailsTable(CircuitTraffic node, boolean inverseRoute, String versionId) {
		ExportRouteModel exportRouteModel = UcmdbServiceProvider.getInstance().getRoutingkManager().getRoutingInfoForNodeWithProtection(node, versionId, true, true);
		List<CircuitTrafficDetailsPageDto> detailRouteModelList = getRouteDetailsTable(node, exportRouteModel, versionId, inverseRoute);
		return detailRouteModelList;
	}
	
	
	public Circuit getCircuitProtectionPiece(String id) {	
		return UcmdbServiceProvider.getInstance().getCircuitService().findByProtectedId(id);
	}
	
	
	
	private List<CircuitTrafficDetailsPageDto> getRouteDetailsTable(CircuitTraffic node, ExportRouteModel exportRouteModel, String versionId, boolean inverseRoute) {
		List<CircuitTrafficDetailsPageDto> reports = new ArrayList<>();
		TreeMap<Integer, TreeMap<Integer, Level1Link>> routesTreeMap = exportRouteModel.getL1LinksForRouteMap();
		String sourcePiece = null;
		
		
		for (TreeMap<Integer, Level1Link> oneRouteL1LinksTreeMap : routesTreeMap.values())
		{	
			Map<Integer, List<DetailTrLink>> trLinkDetails = new HashMap<Integer, List<DetailTrLink>>();
			CircuitTrafficDetailsPageDto circuitTrafficDetailsPageDto = new CircuitTrafficDetailsPageDto();
			Node<?> firstComponent = null;
			Node<?> lastComponent = null;
			int rowCounter = 0;
			
//			Object[][] rowData = new Object[oneRouteL1LinksTreeMap.size()][16];
			List<CircuitTrafficDetailsDto> rowData = new ArrayList<>();
			
			Route route = new Route();
			LinkedList<RouteHop> hops = new LinkedList<RouteHop>();
			route.setHops(hops);
			
			Map<Integer, Level1Link> nmap = oneRouteL1LinksTreeMap;
			
			sourcePiece = nmap.get(0).getNptView().getNode1id();
			
			if(inverseRoute)
			{
				nmap = oneRouteL1LinksTreeMap.descendingMap();
			}
			
			for (Level1Link aL1Link : nmap.values())
			{
				CircuitTrafficDetailsDto details = new CircuitTrafficDetailsDto();
				Node<?> fromNode = invPiecesService.getNodeFromNodePiece(aL1Link.getNode1id());
				Node<?> toNode = invPiecesService.getNodeFromNodePiece(aL1Link.getNode2id());
				if(fromNode != null && toNode != null)
				{
					
					if(fromNode.getId().compareTo(toNode.getId()) != 0)
					{// not same node
						
						if(inverseRoute)
						{
							Node<?> swap = fromNode;
							fromNode = toNode;
							toNode = fromNode;
						}
						
						if(node != null && node instanceof CircuitTraffic)
							if(fromNode instanceof CircuitTraffic || toNode instanceof CircuitTrafficDestination)
								continue;
						List<TransmissionLink> trLinks = exportRouteModel.getTrLinksForLevel1Link().get(aL1Link.getID_NPT());
						
						String trLinkId = "";
						for (TransmissionLink trLink : trLinks)
							trLinkId += trLink.getObjectId() + " | ";
						
						if(trLinkId.length() > 0)
							trLinkId = trLinkId.substring(0, trLinkId.length() - 3);
						
						details.setLinkId(trLinkId);
						
						String fromComponentLable = (fromNode == null) ? "--------" : fromNode.getName();
						String toComponentLable = (toNode == null) ? "--------" : toNode.getName();
						
						Node<?> fromComponent = fromNode;
						Node<?> toComponent = toNode;
						
//						if(fromNode instanceof CircuitTraffic)
//						{
//							fromComponent = versionService.getTelecomNodeByCircuitTrafficid(versionId,fromNode.getID_NPT());
//							
//							if(rowCounter == 0)
//								firstComponent = fromComponent;
//							
//							fromComponentLable = fromComponent.getNptName();
//						}
						
						if(fromNode instanceof Circuit)
						{							
							if(rowCounter == 0)
								firstComponent = fromComponent;
							
							fromComponentLable = fromComponent.getName();
						}
						
						if(toNode instanceof Circuit)
						{
//							Circuit oCircuit = (Circuit) toNode;
							toComponent = versionService.findNodeByVersionIdAndNodeId(versionId,((Circuit)toNode).getNodeId());
							
							if(rowCounter == 0)
								lastComponent = toComponent;
							
							toComponentLable = toComponent.getName();
						}
						
						
//						if(toNode instanceof CircuitTrafficDestination)
//						{
//							toComponent = versionService.getTelecomNode(versionId,((CircuitTrafficDestination) toNode).getNodeId());
//							
//							if(rowCounter == oneRouteL1LinksTreeMap.size() - 1)
//								lastComponent = toComponent;
//							
//							toComponentLable = toComponent.getNptName();
//						}
//						
						if(fromNode instanceof CircuitTrafficDestination)
						{
//							fromComponent = versionService.getTelecomNode(versionId,((CircuitTrafficDestination) fromNode).getNodeId());
							fromComponent = versionService.findNodeByVersionIdAndNodeId(versionId, ((CircuitTrafficDestination) fromNode).getNodeId());
							
							if(rowCounter == oneRouteL1LinksTreeMap.size() - 1)
								firstComponent = fromComponent;
							
							fromComponentLable = fromComponent.getName();
						}
						
						details.setNode1(fromComponentLable); 
						details.setNode2(toComponentLable);
						details.setSite1(UcmdbServiceProvider.getInstance().getSiteService().loadById(fromComponent.getSite()).getName());
						details.setSite2(UcmdbServiceProvider.getInstance().getSiteService().loadById(toComponent.getSite()).getName());
						
						List<TransmissionLink> linksHop = new ArrayList<TransmissionLink>();
						
						RouteHop routeHop = new RouteHop();
						routeHop.setFromNode(fromNode);
						routeHop.setToNode(toNode);
						routeHop.setTransmissionLinks(linksHop);
						
						hops.add(routeHop);
						
						String linkName = "";
						
						if(trLinks.size() > 0)
						{
							for (TransmissionLink trLink : trLinks)
							{
								if(trLinks.get(0).getNptView() instanceof E1Cable)
								{
									linkName += trLink.getLinkName() + " | ";
									
								}
								linksHop.add(trLink.getNptView());
								
//								String trib = getRealTributaries(aL1Link.getSmthToDisplay(), trLink);
//								routeHop.setTributariesDetails(trib);
							}
							
							if(trLinks.get(0).getNptView() instanceof E1Cable)
								linkName = linkName.substring(0, linkName.lastIndexOf(" | "));
						}
						if(linkName.isEmpty())
							linkName = (trLinks.size() == 0) ? "--------" : trLinks.get(0).getLinkName();
						
						details.setTrLink(linkName);
//						rowData[rowCounter][5] = linkName;
//						rowData[rowCounter][6] = aL1Link.getSmthToDisplay();
						details.setTributary(aL1Link.getSmthToDisplay());
						
						Set<String> slots1 = new HashSet<String>();
						Set<String> slots2 = new HashSet<String>();
						Set<String> boardType1 = new HashSet<String>();
						Set<String> boardType2 = new HashSet<String>();
						Set<String> interfaces1 = new HashSet<String>(), interfaces2 = new HashSet<String>(), ddfPort1 = new HashSet<String>(), ddfPort2 = new HashSet<String>();
						
						for (TransmissionLink aTrLink : trLinks)
						{
							// Fill Slot 1 and Slot 2
							if(aTrLink != null)
							{								InvNodeInterface nodeInterface1 = null;
								InvNodeInterface nodeInterface2 = null;
								if (aTrLink.getNodeInterface1Id() != null)
								nodeInterface1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(aTrLink.getNodeInterface1Id());
								
								if (aTrLink.getNodeInterface2Id() != null)
								nodeInterface2 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(aTrLink.getNodeInterface2Id());
								
								if(nodeInterface1 != null && nodeInterface2 != null)
								{
									NodeBoard board1 = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterface1.getBoardId());
									NodeBoard board2 = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterface1.getBoardId());
									
									BoardType bType1 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(board1.getBoardTypeCode());
									BoardType bType2 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(board2.getBoardTypeCode());
									NodeSlot slot1 = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(board1.getSlotId());
									
									if(slot1.getNodeId().equals(fromComponent.getID_NPT()))
									{
										
										interfaces1.add(nodeInterface1.getPortCaption());
										interfaces2.add(nodeInterface2.getPortCaption());
										fillSlotsList(board1, slots1, nodeInterface1);
										fillSlotsList(board2, slots2, nodeInterface2);
									
										boardType1.add(bType1.getBoardTypeCode());
										boardType2.add(bType2.getBoardTypeCode());
										
										ddfPort1.add(getConnectedDdfPort(nodeInterface1, versionId));
										ddfPort2.add(getConnectedDdfPort(nodeInterface2, versionId));
									}
									else
									{
										interfaces2.add(nodeInterface1.getPortCaption());
										interfaces1.add(nodeInterface2.getPortCaption());
										fillSlotsList(board1, slots2, nodeInterface1);
										fillSlotsList(board2, slots1, nodeInterface2);
										boardType2.add(bType1.getBoardTypeCode());
										boardType1.add(bType2.getBoardTypeCode());
									}
								}
							}
						}
//						
						details.setSlot1(collectionToString(slots1));
						details.setSlot2(collectionToString(slots2));
						// Fill Board 1 and Board 2
						
						details.setBoard1(collectionToString(boardType1));
						details.setBoard2(collectionToString(boardType2));
						
						// Fill Interfaces
						details.setInterface1(collectionToString(interfaces1));
						details.setInterface2(collectionToString(interfaces2));
						
						// Fill DDF connection interfaces
						details.setDdfPort1(collectionToString(ddfPort1));
						details.setDdfPort2(collectionToString(ddfPort2));
						
						details.setHopType(fromComponent.getSite().equals(toComponent.getSite()) ? "Internal" : "External");
						
						rowCounter++;
						
						rowData.add(details);
					}
				}
			}
				
//			if(srcComponent instanceof CircuitTraffic)
//			{
			CircuitTraffic circuitTraffic = node;
			
			String inDdfPort = null;
			
			if(firstComponent != null && circuitTraffic.getInInterface() != null && !circuitTraffic.getInInterface().isEmpty())
			{
				InvNodeInterface interface1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(circuitTraffic.getInInterface());
				NodeBoard board1 = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(interface1.getBoardId());
				BoardType bType1 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(board1.getBoardTypeCode());
				
				List<BoardTypePort> btypeports = UcmdbServiceProvider.getInstance().getBoardTypePortService().findByBoardTypeCode(bType1.getId());
			
				for (BoardTypePort b: btypeports) {
					if (b.getPortIndex() == interface1.getInterfaceIndex()) {
						inDdfPort = getConnectedDdfPort(interface1, versionId);
					}
				}
				
			}
			
			String outDdfPort = null;
//			
			if(firstComponent != null && circuitTraffic.getInInterface() != null && !circuitTraffic.getOutInterface().isEmpty())
			{
				InvNodeInterface interface1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(circuitTraffic.getOutInterface());
				NodeBoard board1 = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(interface1.getBoardId());
				BoardType bType1 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(board1.getBoardTypeCode());
				
				List<BoardTypePort> btypeports = UcmdbServiceProvider.getInstance().getBoardTypePortService().findByBoardTypeCode(bType1.getId());
			
				for (BoardTypePort b: btypeports) {
					if (b.getPortIndex() == interface1.getInterfaceIndex()) {
						outDdfPort = getConnectedDdfPort(interface1, versionId);
					}
				}
			}
			
			
			if(sourcePiece != null)
			{
				Set<String> ids = new HashSet<>();
				ids.add(sourcePiece);
				Circuit circuitBean = UcmdbServiceProvider.getInstance().getCircuitService().getRepository().findById(sourcePiece).orElse(null);
				List<Circuit> circuits = new ArrayList<Circuit>();
				if(circuitBean != null)	{				
					circuits = UcmdbServiceProvider.getInstance().getCircuitService().findMainTrafficsByGroup(circuitBean.getGroupName());
					circuits.add(circuitBean);
				}
//				RoutingNetwork routingNetwork = networkGraphManager.getRoutingNetwork(versionId);
				float v = 0f;
				for(Circuit c : circuits)
				{
					Map<String, Float> traffic = TrafficUtils.getNodeTraffic(c);
					for (Float value : traffic.values())
						v += value;
				}
				
//				Float v = getNodeTraffic(node);
				circuitTrafficDetailsPageDto.setPlannedDemand(v / 1024);
				circuitTrafficDetailsPageDto.setActualDemand(TrafficUtils.getNodeActualDemand(circuitBean));
			}
			
			
			int index = 0;
			for (RouteHop hop: hops) {
				trLinkDetails.putAll(
						getDetailHopTrLink(hop, index, versionId)
					);
					
					index++;
			}
			
			circuitTrafficDetailsPageDto.setInDdfPort(inDdfPort);
			circuitTrafficDetailsPageDto.setOutDdfPort(outDdfPort);
			circuitTrafficDetailsPageDto.setTrLinkDetails(trLinkDetails);
			circuitTrafficDetailsPageDto.setTrafficDetails(rowData);
			circuitTrafficDetailsPageDto.setRoute(route);
			reports.add(circuitTrafficDetailsPageDto);
		}
		return reports;
		
	}
	
	private String collectionToString(Collection<?> collection) {
		
		StringBuilder result = new StringBuilder();
		
		for (Object o : collection)
		{
			result.append(o.toString());
			result.append("|");
		}
		
		if(result.length() > 0)
			result.setLength(result.length() - 1);
		
		return result.toString();
		
	}
	
	private void fillSlotsList(NodeBoard board1, Set<String> slots1, InvNodeInterface nodeInterface1) {
		if(board1.getProtectionBoardId() != null)
		{
			InvBoard protectionboard = UcmdbServiceProvider.getInstance().getInvBoardService().getRepository().findById(board1.getProtectionBoardId()).orElse(null);
			if(board1.getXpicBoardId() != null)
			{
				InvBoard xpicboard = UcmdbServiceProvider.getInstance().getInvBoardService().getRepository().findById(board1.getXpicBoardId()).orElse(null);
				
				if(xpicboard != null) {
					InvBoard xpicprotection = UcmdbServiceProvider.getInstance().getInvBoardService().getRepository().findById(xpicboard.getProtectionBoardId()).orElse(null);
					slots1.add(nodeInterface1.getSlotIndex() + "+" + protectionboard.getSlotIndex() + " XPIC " + xpicboard.getSlotIndex() + "+"
					        + xpicprotection.getSlotIndex());
				}
				else
					slots1.add(nodeInterface1.getSlotIndex() + "+" + protectionboard.getSlotIndex() + " XPIC " + xpicboard.getSlotIndex());
			}
			else
				slots1.add(nodeInterface1.getSlotIndex() + "+" + protectionboard.getSlotIndex());
		}
		else
		{
			if(board1.getXpicBoardId() != null)
			{
				InvBoard xpicboard = UcmdbServiceProvider.getInstance().getInvBoardService().getRepository().findById(board1.getXpicBoardId()).orElse(null);
				if(xpicboard.getProtectionBoardId() != null) {
					InvBoard xpicprotection = UcmdbServiceProvider.getInstance().getInvBoardService().getRepository().findById(xpicboard.getProtectionBoardId()).orElse(null);
					slots1.add(nodeInterface1.getSlotIndex() + " XPIC " + xpicboard.getSlotIndex() + "+" + xpicprotection.getSlotIndex());
				}
					
				else
					slots1.add(nodeInterface1.getSlotIndex() + " XPIC " + xpicboard.getSlotIndex());
			}
			else
				slots1.add(nodeInterface1.getSlotIndex() + "");
		}
	}
	
	private Map<Integer, List<DetailTrLink>> getDetailHopTrLink(RouteHop routeHop, int index, String versionId) {
		
		String dfdPort = "";
		Map<Integer, List<DetailTrLink>> map = new HashMap<Integer, List<DetailTrLink>>();
		
		Node<?> node1 = getNodeId(routeHop.getFromNode());
		Node<?> node2 = getNodeId(routeHop.getToNode());
//		NptObject<?> node1 = (NptObject<?>) versionService.getIMTTypedObject(versionId, id, NptObject.class);
//		NptObject<?> node2 = (NptObject<?>) versionService.getIMTTypedObject(versionId, getNodeId(routeHop.getToNode()), NptObject.class);
		
		boolean isServiceHop = false;
		List<DetailTrLink> detailTrLinks = new ArrayList<DetailTrLink>();
		if(routeHop.getTransmissionLinks().size() > 0)
		{
			for (int i = 0; i < routeHop.getTransmissionLinks().size(); i++)
			{
				DetailTrLink detailTrLink = new DetailTrLink();
				detailTrLink.setNode1(node1);
				detailTrLink.setNode2(node2);
				
				TransmissionLink trLink = routeHop.getTransmissionLinks().get(i);
//				Object trObject = versionService.getIMTObject(versionId, trLink.getId());
//				if(trObject == null && fackingLinks != null)
//					trObject = fackingLinks.get(trLink.getId());
				
//				InvNodeInterface inter1 = null;
//				InvNodeInterface inter2 = null;
							
				InvNodeInterface inter1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().getRepository().findById(trLink.getNodeInterface1Id()).orElse(null);
				InvNodeInterface inter2 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().getRepository().findById(trLink.getNodeInterface2Id()).orElse(null);
				
				detailTrLink.setTrLinkLabel(getTrLinkLable(trLink, versionId));
				detailTrLink.setTrLinkId(trLink.getID_NPT());
				
//				else
//				{
//					// fill service route to display on GIS
//					LambdaService lambdaService = fillServiceRoute(newHops, trLink.getId(), routeSitesTreeMap, routingNetwork, versionId, versionService);
//					if(lambdaService != null)
//					{
//						isServiceHop = true;
//						inter1 = versionService.getNodeInterfaceBean(versionId, trLink.getNodeInterface1Id());
//						inter2 = versionService.getNodeInterfaceBean(versionId, trLink.getNodeInterface2Id());
//						
//						detailTrLink.setTrLinkLabel(possibleRouteManager.getTrLinkLable(lambdaService, null, trObject, routeSitesTreeMap, versionId, versionService));
//					}
//					else
//					{
//						LogicalCircuit logicalCircuit = versionService.getLogicalCircuitById(versionId, trLink.getId());
//						if(logicalCircuit != null)
//						{
//							Object[] hops = logicalCircuit.getLogicalHops().toArray();
//							LogicalHop hop1 = (LogicalHop) hops[0];
//							LogicalHop hop2 = (LogicalHop) hops[hops.length - 1];
//							Object interfaceName = versionService.getNodeInterfaceBean(versionId, hop1.getInterface1Id());
//							if(interfaceName == null)
//								interfaceName = versionService.getManagementInterface1ByNodeId(versionId, hop1.getNode1Id());
//							if(interfaceName == null)
//								interfaceName = versionService.getLogicalInterfaceById(versionId, hop1.getInterface1Id());
//							if(interfaceName != null)
//								detailTrLink.setInterface1(interfaceName.toString());
//							
//							interfaceName = versionService.getNodeInterfaceBean(versionId, hop2.getInterface2Id());
//							if(interfaceName == null)
//								interfaceName = versionService.getManagementInterface1ByNodeId(versionId, hop2.getNode2Id());
//							if(interfaceName == null)
//								interfaceName = versionService.getLogicalInterfaceById(versionId, hop2.getInterface2Id());
//							if(interfaceName != null)
//								detailTrLink.setInterface2(interfaceName.toString());
//							
//							// fillLogicalCircuitRoute(newHops, trLink.getId(), routeSitesTreeMap, routingNetwork, versionService);
//							detailTrLink.setTrLinkLabel(possibleRouteManager.getTrLinkLable(null, logicalCircuit, trObject, routeSitesTreeMap, versionId, versionService));
//						}
//					}
//				}
				
				if(inter1 != null && inter2 != null)
				{
//					fillTelPhyInfo(inter1.getNode(), versionId, versionService);
//					fillTelPhyInfo(inter2.getNode(), versionId, versionService);
					if(inter1.getNodeId().equals(node1.getId()))
					{
						detailTrLink.setInterface1(inter1.getPortCaption());
						dfdPort = getConnectedDdfPort(inter1,versionId);
						if(!dfdPort.isEmpty())
						{
							detailTrLink.setDfdPort1(dfdPort);
						}
						
						detailTrLink.setInterface2(inter2.getPortCaption());
						dfdPort = getConnectedDdfPort(inter2, versionId);
						if(!dfdPort.isEmpty())
						{
							detailTrLink.setDfdPort2(dfdPort);
						}
					}
					else
					{
//						detailTrLink.setInterface1(NepServices.getPhyInfoService().getPortCaption(inter2.getNode(), inter2));
						detailTrLink.setInterface1(inter2.getPortCaption());
						
						dfdPort = getConnectedDdfPort(inter2, versionId);
						if(!dfdPort.isEmpty())
						{
							detailTrLink.setDfdPort2(dfdPort);
						}
						
						detailTrLink.setInterface2(inter1.getPortCaption());
//						detailTrLink.setInterface2(NepServices.getPhyInfoService().getPortCaption(inter1.getNode(), inter1));
						dfdPort = getConnectedDdfPort(inter1, versionId);
						if(!dfdPort.isEmpty())
						{
							detailTrLink.setDfdPort1(dfdPort);
						}
					}
//					if(isIpRoute)
//					{
//						if(inter1.getNode().getID_NPT().equals(id))
//							detailTrLink = prepareIpTrLinkDetails(detailTrLink, inter1, inter2, routeHop.getRoutingTableRecord(), ipStartEndList, i, lastIndex, versionId, versionService);
//						else
//							detailTrLink = prepareIpTrLinkDetails(detailTrLink, inter2, inter1, routeHop.getRoutingTableRecord(), ipStartEndList, i, lastIndex, versionId, versionService);
//					}
				}
				detailTrLinks.add(detailTrLink);
			}
		}
		else
		{
			DetailTrLink detailTrLink = new DetailTrLink();
			detailTrLink.setNode1(node1);
			detailTrLink.setNode2(node2);
			detailTrLink.setInterface1("Port 1");
			detailTrLink.setInterface2("Port 2");
			detailTrLink.setTrLinkLabel("  Cloud  ");
			
			detailTrLinks.add(detailTrLink);
		}
		map.put(index, detailTrLinks);
		
//		if(!isServiceHop)
//		{
//			RouteHop newRouteHop = new RouteHop((Node) node1.getNptView(), (Node) node2.getNptView(), routeHop.getTransmissionLinks(), null);
//			newHops.add(newRouteHop);
//		}
		
		return map;
	}
	
	private Node getNodeId(Node node) {
		String id = node.getId();
		if(node instanceof BtsPiece)
			UcmdbServiceProvider.getInstance().getBtsService().loadById(((BtsPiece) node).getBts());
		else if(node instanceof CircuitTraffic) {
			id = ((CircuitTraffic) node).getNodeId();
			node = versionService.findNodeByVersionIdAndNodeId(node.getVersionId(), id);
		}
		else if(node instanceof CircuitTrafficDestination) {
			id = ((CircuitTrafficDestination) node).getNodeId();
			node = versionService.findNodeByVersionIdAndNodeId(node.getVersionId(), id);
		}
		else if(node instanceof Circuit) {
			id = ((Circuit) node).getNodeId();
			node = versionService.findNodeByVersionIdAndNodeId(node.getVersionId(), id);
		}
		return node;
	}
	
	
	public String getTrLinkLable (TransmissionLink link, String versionId) {
		String trName = "";
		String linkTypeName = "";
								
		trName = link.getObjectId();
		
		InvTransmissionLinkType type = UcmdbServiceProvider.getInstance().getInvTransmissionLinkTypeService().getRepository().findById(link.getType()).orElse(null);
		
		if(type != null)
		{
			String mediumType = "___";
			if(type.getMediumType() != null)
				mediumType = type.getMediumType().name();
			String trTechno = "___";
			if(type.getTransmissionTechnology() != null)
				trTechno = type.getTransmissionTechnology().toString();
			linkTypeName = mediumType + " - " + trTechno;
		}
		else
			linkTypeName = "-------";
		
		String actualDemand = null;
		String plannedDemand = null;
		String plannedDemandPercentage = null;
//		if(networkService.isActualDemandDisplay())
//		{
			actualDemand = "Actual demand : Not available";
			Float v = trafficManager.getLinkActualDemand(link, versionId);
			if(v != null)
				actualDemand = "Actual demand :" + v;
			
			float usedMbpsCapacity = 0f;
			
//			if(trObject.getTrafficUnitTreeMap() != null)
			usedMbpsCapacity = trafficManager.getTransmissionLinkCapacity(link);
//			usedMbpsCapacity = trafficManager.getTransmissionLinkCapacity(link).getUsedMbpsCapacity();
			plannedDemand = "Planned demand :" + usedMbpsCapacity;
			if(link.getCapacity() != null)
			{
				
				DecimalFormat df = new DecimalFormat("#.#");
				df.setRoundingMode(RoundingMode.CEILING);
				float percentageNumber = usedMbpsCapacity*100/link.getCapacity();
				String percentage ;
				if(percentageNumber < 100)
				 percentage = df.format(usedMbpsCapacity*100/link.getCapacity());
				else 
					percentage = "= > 100";
				
				plannedDemandPercentage ="Planned Demand% :" + percentage;
			}
//		}
		
		trName = generateLinkName(trName, linkTypeName, actualDemand, plannedDemand,plannedDemandPercentage);
		
		return trName;
	}
	
	public String generateLinkName(String name, String type, String actualDemand, String planndDemand,String plannedDemandPercentage)
	{
		String table = name;
		if(type != null)
			table += "||" + type;
		if(actualDemand != null)
			table += "||" + actualDemand;
		if(planndDemand != null)
			table += "||" + planndDemand;
		if(plannedDemandPercentage != null)
			table += "||" + plannedDemandPercentage;
		return table;
	}

	
	public Float getNodeTraffic(CircuitTraffic piece) {
		
		
		if(piece.getTrafficType() == TrafficType.E1)
			return  convertFromTSToKbps(Float.valueOf(piece.getCapacity()).longValue() * 31);
		else
			return  piece.getCapacity() * 1024;
	}
	
	public static float convertFromTSToKbps(Long ts) {
		int tsTrafficForE1 = 31;
		int e1BandWidth = 2048;
		// return (float) ts*tsBandWidth;
		if(ts == 0)
			return 0;
		return (float) ts * e1BandWidth / tsTrafficForE1;
	}

	
	public CircuitTraffic getProtectionPiece(CircuitTraffic traffic) {
		if(traffic.getProtectedId() != null)
		{
			CircuitTraffic mainCircuit = getRepository().findById(traffic.getProtectedId()).orElse(null);
			return mainCircuit;
		}
		return null;
	}
	
	public boolean isCircuitProtectionPiece(CircuitTraffic traffic) {
		return getProtectionPiece(traffic) != null;
	}
	
	private String getConnectedDdfPort(InvNodeInterface nodeInterface1, String versionId) {
		
		if(nodeInterface1.getNodeId() != null)
		{
//			VersionService versionService = NepServices.getVersionService();
//			String versionId = nodeInterface1.getNodeId().getVersionId();
			GsmDfd ddfOnsite = UcmdbServiceProvider.getInstance().getGsmDfdService().findBySiteAndVersionId(nodeInterface1.getSiteId(), nodeInterface1.getVersionId());
			
			if (ddfOnsite == null) return "";
			
			List<DdfCabinet> ddfCabinets = UcmdbServiceProvider.getInstance().getDdfCabinetService().findByDdfId(ddfOnsite.getId());
//			
			for (DdfCabinet ddfCabinet : ddfCabinets)
			{
				for (DdfPort port : UcmdbServiceProvider.getInstance().getDdfPortService().getByCabinet(ddfCabinet.getId()))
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
	
	public List<CircuitTraffic> findByRouteContainingLevel1Link(String l1linkid) {
		return getJPAQueryFactory().selectFrom(QCircuitTraffic.circuitTraffic)
				.where(QCircuitTraffic.circuitTraffic.route.contains(l1linkid)).fetch();
	}
}




























