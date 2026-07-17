package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.NodeTrafficDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionMode;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.QCircuit;
import com.nettom.ace.ucmdb.domain.model.network.QCircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.QCircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.CircuitRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CircuitService extends UcmdbGenericEntityService<Circuit, String, CircuitRepository>{
	
	@Autowired
	private CircuitTrafficService circuitTrafficService;
	@Autowired
	private CircuitTrafficDestinationService circuitTrafficDestinationService;
	@Autowired
	private TrafficManager trafficManager;
	@Autowired
	protected VersionService versionService;
	
	public List<Circuit> findByVersionIdAndId(String versionId, String id) {
		return Arrays.asList(getRepository().findByVersionIdAndId(versionId,id));
	}
	
	public Circuit findByVersionIdAndElementId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId,id);
	}
	
	@ToBeImplemented(comment = "traffic unit part need to be revied, findByversionIdAndId should rreturn one element")
	public void deleteCircuit(String circuitId,Set<String> modifiedNodes, String versionId) throws UcmdbException {
		Circuit circuit = loadById(circuitId);
		
		if(circuit == null)
			return;
		
		for(Circuit o : findByVersionIdAndId(versionId,circuitId))
		{
			if(o.getBackToBack() != null && o.getBackToBack().contains(circuit.getGroupName()))
			{
				LinkedList<String> backCircuits = new LinkedList<String>(o.getBackToBackAsList());
				backCircuits.remove(circuit.getGroupName());
				o.setBackToBackFromList(backCircuits);
			}
		}
		
		modifiedNodes.add(circuit.getID_NPT());
		//vlanIdManager.deleteCircuitVlanId(circuit);
		//result.addTraffic(routingManager.deleteRoute(circuit, circuitId, versionId, true));
		UcmdbServiceProvider.getInstance().getElementAdditionalInfoService().deleteElementAdditionalInfo(circuit, versionId);
		delete(circuit);
	}
	
	public void deleteNodeCircuitForNode(String nodeId, String versionId,PossibleNodeType nodeType) throws UcmdbException {

		for (Circuit circuit : versionService.getCircuits(versionId))
		{
			if(circuit.getNodeId().equals(nodeId))
			{
				deleteCircuit(circuit.getID_NPT(), versionId);
			}
		}
		
		for (CircuitTrafficDestination destination : versionService.getCircuitTrafficDestinations(versionId))
		{
			if(destination.getNodeId().equals(nodeId))
			{
				circuitTrafficService.deleteCircuitTrafficDestination(destination.getID_NPT(), true, versionId);
			}
		}
	}
	@Transactional
	public void deleteNodeCircuitForNode(InvNode node, String versionId) throws UcmdbException {

		for (Circuit circuit : findAnyMatching(QCircuit.circuit.nodeId.eq(node.getId()).and(QCircuit.circuit.versionId.eq(versionId))))
		{
			if(circuit.getNodeId().equals(node.getId()))
			{
				deleteCircuit(circuit.getID_NPT(), versionId);
			}
		}
		
		for (CircuitTrafficDestination destination : circuitTrafficDestinationService.findAnyMatching(QCircuitTrafficDestination.circuitTrafficDestination.nodeId.eq(node.getId())))
		{
			if(destination.getNodeId().equals(node.getId()))
			{
				circuitTrafficDestinationService.deleteCircuitTrafficDestination(destination.getID_NPT(), true, versionId);
			}
		}
	}

	public void deleteCircuit(String id, String versionId) throws UcmdbException {
		Set<String> modifiedNodes = new HashSet<String>();
		deleteCircuit(id,modifiedNodes, versionId);
		trafficManager.redimensionNodes(modifiedNodes, versionId);
		//trafficManager.deleteTrafficRow(circuitId, versionId);
		//trafficManager.processAfterDimension(circuitId, versionId);
	}

	public Circuit findByProtectedId(String id) {
		return getRepository().findByProtectedId(id);
	}
	
	public Circuit getProtectionPiece(Circuit traffic) {
		if(traffic.getProtectedId() != null)
		{
			Circuit mainCircuit = getRepository().findById(traffic.getProtectedId()).orElse(null);
			return mainCircuit;
		}
		return null;
	}
	
	public boolean isCircuitProtectionPiece(Circuit traffic) {
		return getProtectionPiece(traffic) != null;
	}
	
	public List<Circuit> findMainTrafficsByGroup(String group){
		if (group == null)
			return new ArrayList<Circuit>();
		return getJPAQueryFactory().selectFrom(QCircuit.circuit)
			.where(QCircuit.circuit.protectedId.isNotNull().and(QCircuit.circuit.groupName.eq(group)))
			.fetch();
	}

	public List<NodeTrafficDto> getNodeTrafficData(List<PossibleNodeType> nodeTrafficTypes, Set<Node> nodes,
			String versionId) {
		
		List<NodeTrafficDto> data = new ArrayList<NodeTrafficDto>();
		
		if (nodeTrafficTypes.isEmpty() && nodes.isEmpty()) 
			return data;
		
		List<String> nodeids = nodes.stream().map(n->n.getId()).collect(Collectors.toList());
		
		List<Circuit> circuits = getJPAQueryFactory().selectFrom(QCircuit.circuit)
				.where(QCircuit.circuit.versionId.eq(versionId)
						.and(QCircuit.circuit.protectedId.isNull())
						.and(QCircuit.circuit.nodeType.in(nodeTrafficTypes))
						).fetch();	
		List<Circuit> finalCircuits = new ArrayList<Circuit>();
		
		if (!nodes.isEmpty()) {
			for (Circuit c: circuits) {
				if (nodeids.contains(c.getNodeId())) {
					finalCircuits.add(c);
				}
			}
		}
		else {
			finalCircuits = circuits;
		}
		
		Map<String, List<Circuit>> groupByGroup = finalCircuits.stream().filter(c->c.getGroupName()!=null).collect(Collectors.groupingBy(c -> c.getGroupName()));
		
		for (String group: groupByGroup.keySet()) {
			Circuit c  = groupByGroup.get(group).get(0);
			InvNode sourceNode = versionService.findByNodeIdAndNodeTypeAndVersionId(c.getNodeId(), c.getNodeType(), versionId);
			CircuitTrafficDestination destination = UcmdbServiceProvider.getInstance().getCircuitTrafficDestinationService()
					.getRepository().findById(c.getDestination()).orElse(null);
			
			InvNode destinationNode = null;
			if (destination != null) {
				destinationNode = versionService.findByNodeIdAndNodeTypeAndVersionId(destination.getNodeId(), destination.getNodeType(), versionId);
			}
			
			NodeTrafficDto n = new NodeTrafficDto();
			n.setGroupName(c.getGroupName());
			
			if(sourceNode != null)
				n.setSourceObjectId(sourceNode.getObjectId());
			n.setSourceType(c.getNodeType().toString());
			
			if (destination != null && destinationNode != null)
			{
				n.setSourceObjectId(destinationNode.getObjectId());
				n.setSourceType(destination.getNodeType().toString());
			}
			
			n.setUnit(getUnitByTransmissionMode(c.getTransmissionMode()));
			n.setTransmissionMode(c.getTransmissionMode() == TransmissionMode.ETHERNET ? c.getCapacity() : circuits.size());
			n.setDemandTrafficType(c.getDemandTrafficType() == null ? "" : c.getDemandTrafficType().toString());
			n.setBwRequirement(c.getBwRequirement() == null ? "" : c.getBwRequirement().toString());
			n.setVlan(c.getVlan() == null ? "" : c.getVlan());
			n.setOperator(c.getOperator() == null ? "" : c.getOperator());
			n.setBackToBack(c.getBackToBack() == null ? "" : c.getBackToBack());
			
			data.add(n);
		}
		
		return data;
	}
	
	public String getUnitByTransmissionMode(TransmissionMode transmissionMode) {
		
		if(transmissionMode.equals(TransmissionMode.E3))
			return CircuitTransMode.VC3.toString();
		else if(transmissionMode.equals(TransmissionMode.ETHERNET))
			return CircuitTransMode.MBPS.toString();
		else if(transmissionMode.equals(TransmissionMode.STM1))
			return CircuitTransMode.VC4.toString();
		else
			return TransmissionMode.E1.toString();
	}
	
	public List<Circuit> findByRouteContainingLevel1Link(String l1linkid) {
		return getJPAQueryFactory().selectFrom(QCircuit.circuit)
				.where(QCircuit.circuit.route.contains(l1linkid)).fetch();
	}
}
