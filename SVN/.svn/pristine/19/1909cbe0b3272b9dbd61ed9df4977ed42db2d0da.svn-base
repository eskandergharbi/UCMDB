package com.nettom.ace.ucmdb.domain.service.dwdm.lambda;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaService;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlowRole;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvCircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.dwdm.lambda.LambdaServiceRepository;
import com.nettom.ace.ucmdb.domain.service.TrafficManager;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LambdaServiceService extends UcmdbGenericEntityService<LambdaService, String, LambdaServiceRepository> {
	@Autowired
	private LambdaServiceRepository lambdaServiceRepository;
	
	@Autowired
	private TrafficManager trafficManager;
	
	public List<LambdaService> findByVersionId(String versionId) {
		return lambdaServiceRepository.findByVersionId(versionId);
	}
	
	public List<LambdaService> findByStartNodeIdOrEndNodeIdAndVersionId(String start, String end, String versionId){
		return getJPAQueryFactory().select(QLambdaService.lambdaService).from(QLambdaService.lambdaService)
				.where(QLambdaService.lambdaService.versionId.eq(versionId)
						.and(QLambdaService.lambdaService.startNodeId.eq(start).or(QLambdaService.lambdaService.endNodeId.eq(end))))
				.fetch();
	}
	
	
	public List<LambdaService> findByStartNodeIdAndStartInterfaceIdOrEndNodeIdAndEndInterfaceId(String interfaceId, String nodeId){
		return getJPAQueryFactory().selectFrom(QLambdaService.lambdaService)
				.where((QLambdaService.lambdaService.startNodeId.eq(nodeId)
						.and(QLambdaService.lambdaService.startNodeId.eq(interfaceId)))
					.or(QLambdaService.lambdaService.startNodeId.eq(nodeId).and(QLambdaService.lambdaService.endNodeId.eq(interfaceId))))
				.fetch();
	}
	
	public List<LambdaService> findContainingLambdaRoute(String lambdarouteid) {
		return getJPAQueryFactory().selectFrom(QLambdaService.lambdaService)
				.where(QLambdaService.lambdaService.lambdaRouteIds.contains(":" + lambdarouteid + ":")
						.or(QLambdaService.lambdaService.lambdaRouteIds.startsWith(lambdarouteid))
						.or(QLambdaService.lambdaService.lambdaRouteIds.endsWith(lambdarouteid)))
				.fetch();
	}
	
	
	public void checkDeleteLambdaService(LambdaService lambdaService, String versionId) throws UcmdbException {
		if(lambdaService != null)
		{
			if(lambdaService.getDroppedService() != null)
				throw new UcmdbException("The service " + lambdaService.getName() + "is dropped into this lambda!");
			LambdaService route = lambdaService;
			while (route != null)
			{
				Map<String, InvNode> trafficMap = getLogicalRouteTraffic(lambdaService, versionId);
				StringBuilder resMessage = new StringBuilder();
				StringBuilder message = new StringBuilder();
				for (InvNode tn : trafficMap.values())
					message.append(tn.getName()).append("\n");
				if(!trafficMap.isEmpty())
				{
					resMessage.append(UcmdbI18nManager.getTextParam("exception.following.nodes.willLose.routes", message.toString()));
					throw new UcmdbException(resMessage.toString());
				}
				route = getLinkedService(route);
			}
		}
	}
	
	private LambdaService getLinkedService(LambdaService route) {
		return getRepository().findFirstByDroppedService(route.getId());
	}
	
	public void deleteLambdaServiceTraffics(LambdaService service, String versionId)
	{
		removeDroppedService(service, versionId);
		
		//delete traffics
		Map<String, InvNode> traffics = getLogicalRouteTraffic(service, versionId);
		try
		{
			trafficManager.deleteTrafficForNodes(new ArrayList<>(traffics.values()), versionId);
		}
		catch(UcmdbException e)
		{
			getLogger().error(e.toString());
		}
		
		// delete circuit traffic with route deleted
		for (InvNode node : traffics.values())
		{
			if(node instanceof InvCircuitTraffic)
			{
				try
				{
					trafficManager.deleteCircuitTraffic(node.getId(), false, versionId);
				}
				catch(UcmdbException e)
				{
					getLogger().error(e.toString());
				}
			}
		}
	}
	
	
	private void removeDroppedService(LambdaService lambdaService, String versionId)
	{
		if(lambdaService != null)
		{
			if(lambdaService.getDroppedService() != null)
			{
//				LambdaService droppedService = versionService.getLambdaService(versionId, lambdaService.getDroppedService());
//				if(droppedService != null)
//				{
					// droppedService.setLinkedService(null);
					// getAddPersister().addLambdaService(droppedService);
					// VersionUpdateManager.getInstance().addLambdaService(versionId, droppedService);
//				}
				
				lambdaService.setDroppedService(null);
				save(lambdaService);
			}
			
			LambdaService linkedService = getLinkedService(lambdaService);
			if(linkedService!= null)
			{
//				LambdaService linkedService = lambdaService.getLinkedService();
				linkedService.setDroppedService(null);
				save(linkedService);
				
				// lambdaService.setLinkedService(null);
				// getAddPersister().addLambdaService(lambdaService);
				// VersionUpdateManager.getInstance().addLambdaService(versionId, lambdaService);
			}
		}
	}
	
	public Map<String, InvNode> getLogicalRouteTraffic(LambdaService lambdaService, String versionId) {
		Map<String, InvNode> trafficMap = new HashMap<String, InvNode>();
		Set<String> trLinks = new HashSet<String>();
//		VersionService versionService = NepServices.getVersionService();
		
//		InvNode nodeStart = UcmdbServiceProvider.getInstance().getInvNetworkElementService().findByVersionIdAndId(versionId, lambdaService.getStartNodeId()).toInvNode();
//		InvNode nodeStart = versionService.getTelecomNode(versionId,lambdaService.getStartNodeId());
		
		InvNodeInterface interfaceBean =  UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(lambdaService.getStartNodeId(), lambdaService.getStartInterface());
//		NodeInterface interfaceBean = getSavedInterface(nodeStart, lambdaService.getStartInterface(), versionService);
		
		if(interfaceBean != null && interfaceBean.hasConnection())
			trLinks.add(interfaceBean.getFirstLinkId());
		
		
//		TelecomNodeBean<?> nodeEnd = versionService.getTelecomNode(versionId,lambdaService.getEndNodeId());
//		interfaceBean = getSavedInterface(nodeEnd, lambdaService.getEndInterface(), versionService);
		interfaceBean =  UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(lambdaService.getEndNodeId(), lambdaService.getEndInterface());
		
		if(interfaceBean != null && interfaceBean.hasConnection())
			trLinks.add(interfaceBean.getFirstLinkId());

		Map<String, Integer> nodesOccurence = new HashMap<String, Integer>();
		for (String linkId : trLinks)
		{
			Collection<DimNode> nodes = trafficManager.getTrafficNodesPassByTransmissionLink(linkId, versionId);
			for (DimNode node : nodes)
			{
				Integer nbOccurence = nodesOccurence.get(node.getId());
				if(nbOccurence == null)
					nbOccurence = 0;
				nbOccurence++;
				nodesOccurence.put(node.getId(), nbOccurence);
			}
		}
		for (String id : nodesOccurence.keySet())
		{
			if(nodesOccurence.get(id).equals(trLinks.size()))
			{
//				Object node = networkService.getNptObject(id, versionId);
				InvNetworkElement node = UcmdbServiceProvider.getInstance().getInvNetworkElementService().findByVersionIdAndId(versionId, id);
				if(node != null)
					trafficMap.put(id, node.toInvNode());
			}
		}
		return trafficMap;
	}

	public void deleteLambdaService(LambdaService lambdaService, String versionId) {
		Map<String, LambdaService> routes = new HashMap<String, LambdaService>();

		Set<String> lambdaIdSet = new HashSet<String>();
		
		String startNodeId=lambdaService.getStartNodeId();
		String endNodeId=lambdaService.getEndNodeId();
		
		String startInterface=lambdaService.getStartInterface();
		String endInterface=lambdaService.getEndInterface();
		
		LinkedList<LambdaRoute> lambdaRoutes = new LinkedList<LambdaRoute>();
		if(lambdaService.getLambdaRoutes()!=null)
		for (String lambdaId : lambdaService.getLambdaRoutes())
		{
			LambdaRoute rt = UcmdbServiceProvider.getInstance().getLambdaRouteService().getRepository()
					.findById(lambdaId).orElse(null);
			if(rt!=null)
				lambdaRoutes.add(rt);
		}
		
		LambdaService route = lambdaService;
		while (route != null)
		{
			routes.put(route.getId(), route);
			LambdaService route2 = getLinkedService(route);
			if(route2 != null)
			{
				String node1Id = route.getEndNodeId();
				String node2Id = route2.getStartNodeId();
				if(node1Id.equals(node2Id))
					UcmdbServiceProvider.getInstance().getSignalFlowService().deleteSignalFlow(node1Id, route.getEndInterface(), route2.getStartInterface(), versionId);
				else
				{
					node2Id = route2.getEndNodeId();
					if(node1Id.equals(node2Id))
						UcmdbServiceProvider.getInstance().getSignalFlowService().deleteSignalFlow(node1Id, route.getEndInterface(), route2.getEndInterface(), versionId);
				}
			}
			route = route2;
		}
		
		for (LambdaService rt : routes.values())
		{
			delete(rt);
			lambdaIdSet.addAll(rt.getLambdaRoutes());
		}
		for (String lambdaId : lambdaIdSet)
		{
			LambdaRoute lambdaRoute =UcmdbServiceProvider.getInstance().getLambdaRouteService().getRepository()
					.findById(lambdaId).orElse(null);
			
			if (lambdaRoute != null)
				UcmdbServiceProvider.getInstance().getLambdaRouteService().checkLambdaCongestion(lambdaRoute);
		}
		
		switchProtectionServiceToMainService(startInterface, endInterface,startNodeId, endNodeId,lambdaRoutes, versionId);
		
	}
	
	private boolean switchProtectionServiceToMainService(String startInterface,String endInterface,String startNodeId,String endNodeId,LinkedList<LambdaRoute> lambdaRoutes,String versionId) {
		if(startNodeId.isEmpty() || endNodeId.isEmpty() || startNodeId.isEmpty() || endNodeId.isEmpty() || lambdaRoutes!=null) return false; 

		
			Wdm startWdmBean = versionService.getWdm(versionId,startNodeId);
			Wdm endWdmBean = versionService.getWdm(versionId,endNodeId);
			

			InvNodeInterface startClientInterface=UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(startWdmBean.getId(), startInterface);
			InvNodeInterface endClientInterface=UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(endWdmBean.getId(), endInterface);
			
			if(startClientInterface == null || endClientInterface == null)
				return false;

			Map<String, SignalFlow> startSignalFlows = UcmdbServiceProvider.getInstance().getSignalFlowService().findAllByNodeIdAndVersionId(startWdmBean.getId(), versionId);
			Map<String, SignalFlow> endSignalFlows = UcmdbServiceProvider.getInstance().getSignalFlowService().findAllByNodeIdAndVersionId(endWdmBean.getId(), versionId);
			
			SignalFlow mainStartSignalFlow = null;
			SignalFlow mainEndSignalFlow=null;
			SignalFlow protectionStartSignalFlow = null;
			SignalFlow protectionEndSignalFlow=null;
			
			for (Map.Entry<String, SignalFlow> entry : startSignalFlows.entrySet())
			{
				SignalFlow flow = entry.getValue();
				if((flow.getInterface1Id().equals(startClientInterface.getId()) || flow.getInterface2Id().equals(startClientInterface.getId())) && flow.getSignalFlowRole() == SignalFlowRole.Main)
				{
					mainStartSignalFlow = flow;
				}
				if((flow.getInterface1Id().equals(startClientInterface.getId()) || flow.getInterface2Id().equals(startClientInterface.getId())) && flow.getSignalFlowRole() == SignalFlowRole.Protection)
				{
					protectionStartSignalFlow = flow;
				}
			}
			
			
			for (Map.Entry<String, SignalFlow> entry : endSignalFlows.entrySet())
			{
				SignalFlow flow = entry.getValue();
				if((flow.getInterface1Id().equals(endClientInterface.getId()) || flow.getInterface2Id().equals(endClientInterface.getId())) && flow.getSignalFlowRole() == SignalFlowRole.Main)
				{
					mainEndSignalFlow = flow;
				}
				if((flow.getInterface1Id().equals(endClientInterface.getId()) || flow.getInterface2Id().equals(endClientInterface.getId())) && flow.getSignalFlowRole() == SignalFlowRole.Protection)
				{
					protectionEndSignalFlow = flow;
				}
			}
			
			//main Serice
			if(mainStartSignalFlow!=null && mainEndSignalFlow!=null){

				for (Map.Entry<String, SignalFlow> entry : startSignalFlows.entrySet())
				{
					SignalFlow flow=entry.getValue();
					if((flow.getInterface1Id().equals(startClientInterface.getId()) || flow.getInterface2Id().equals(startClientInterface.getId())) && flow.getSignalFlowRole()==SignalFlowRole.Protection){
						protectionStartSignalFlow=flow;
						break;
					}
				}
				
				for (Map.Entry<String, SignalFlow> entry : endSignalFlows.entrySet())
				{
					SignalFlow flow=entry.getValue();
					if((flow.getInterface1Id().equals(endClientInterface.getId()) || flow.getInterface2Id().equals(endClientInterface.getId())) && flow.getSignalFlowRole()==SignalFlowRole.Protection){
						protectionEndSignalFlow=flow;
						break;
					}
				}
				
				if(protectionStartSignalFlow!=null && protectionEndSignalFlow!=null){
					List<LambdaService> lambdaServices = null;

					if((UcmdbServiceProvider.getInstance().getNodeInterfaceService().isLambdaClient(startClientInterface.getId()) || 
							NodeInterfaceType.fromString(startClientInterface.getInterfaceType()).isTranceiver()))
						
						lambdaServices = findByStartNodeIdOrEndNodeIdAndVersionId(mainStartSignalFlow.getNodeId(), startClientInterface.getKey(), versionId);
					
					if(lambdaServices!=null &&  lambdaServices.size()==1){
        				protectionEndSignalFlow.setSignalFlowRole(SignalFlowRole.Main);
        				protectionStartSignalFlow.setSignalFlowRole(SignalFlowRole.Main);
        				mainStartSignalFlow.setSignalFlowRole(SignalFlowRole.Protection);
        				mainStartSignalFlow.setSignalFlowRole(SignalFlowRole.Protection);

        				
        				UcmdbServiceProvider.getInstance().getSignalFlowService().save(protectionStartSignalFlow);
        				UcmdbServiceProvider.getInstance().getSignalFlowService().save(protectionEndSignalFlow);
        				UcmdbServiceProvider.getInstance().getSignalFlowService().save(mainStartSignalFlow);
        				UcmdbServiceProvider.getInstance().getSignalFlowService().save(mainEndSignalFlow);
        				

        				return true;
					}
				}
			}
			
//		}
		return false;
	}

    @Transactional
    public void deleteLambdaService(String id, String versionId, boolean forceDelete) throws UcmdbException {
        LambdaService lambdaService = getRepository().findByIdAndVersionId(id, versionId).orElseThrow(EntityNotFoundException::new);
        if (!forceDelete) {
            checkDeleteLambdaService(lambdaService, versionId);
        } else {
            deleteLambdaServiceTraffics(lambdaService, versionId);
        }
        deleteLambdaService(lambdaService, versionId);
    }

	@Transactional
	public void renameService(String serviceId, String newName, String versionId) throws UcmdbException {
		if (newName == null || newName.trim().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.lambda.service.name.empty"));
		}

		LambdaService service = getRepository().findByIdAndVersionId(serviceId, versionId)
				.orElseThrow(() -> new UcmdbException(UcmdbI18nManager.getText("exception.lambda.service.not.found")));

		boolean checkName = !service.getName().equals(newName);

        if (checkName) {
			validateServiceName(newName, versionId);
		}

		service.setName(newName);
		save(service);
	}

	private void validateServiceName(String name, String versionId) throws UcmdbException {
		QLambdaService qService = QLambdaService.lambdaService;

		boolean exists = getJPAQueryFactory()
				.selectFrom(qService)
				.where(qService.name.eq(name)
					.and(qService.versionId.eq(versionId)))
				.fetchFirst() != null;

		if (exists) {
			throw new UcmdbException(UcmdbI18nManager.getText("exception.lambda.service.name.exists"));
		}
	} 
	
	 @Transactional
		public LambdaService saveServiceFromExistingLambda(
				String serviceId,
				String name,
				List<String> lambdaRouteIds,
				String startNodeId,
				String endNodeId,
				String startClientInterface,
				String startLineInterface,
				String endClientInterface,
				String endLineInterface,
				String droppedServiceId,
				String versionId) throws UcmdbException {

			if (name == null || name.trim().isEmpty()) {
				throw new UcmdbException(UcmdbI18nManager.getText("exception.lambda.service.name.empty"));
			}

			if (lambdaRouteIds == null || lambdaRouteIds.isEmpty()) {
				throw new UcmdbException(UcmdbI18nManager.getText("exception.lambda.route.required"));
			}

			LambdaService existingService = serviceId != null ? loadById(serviceId) : null;
			boolean isEdit = existingService != null;

			if (droppedServiceId != null) {
				LambdaService droppedService = loadById(droppedServiceId);
				if (droppedService == null) {
					throw new UcmdbException(UcmdbI18nManager.getText("exception.dropped.service.not.found"));
				}
				name = droppedService.getName();
			} else {
				boolean checkName = !isEdit || !existingService.getName().equals(name);
				if (checkName) {
					validateServiceName(name, versionId);
				}
			}

			LinkedList<LambdaRoute> lambdaRoutes = loadAndValidateLambdaRoutes(lambdaRouteIds);
			Map<String, Map<String, String>> signalFlowConnections = validateLambdaConnections(startNodeId, lambdaRoutes);

			LambdaService service = isEdit ? existingService : new LambdaService();
			if (!isEdit) {
				service.setId(java.util.UUID.randomUUID().toString());
			}

			createIntermediateSignalFlows(signalFlowConnections, versionId);

			LambdaRoute firstRoute = lambdaRoutes.getFirst();
			service.setName(name);
			service.setLambda(firstRoute.getLambda());
			service.setVersionId(versionId);
			service.setStartNodeId(startNodeId);
			service.setEndNodeId(endNodeId);
			service.setStartInterface(startClientInterface);
			service.setEndInterface(endClientInterface);
			service.setStartInterLine(startLineInterface);
			service.setEndInterLine(endLineInterface);
			service.setLambdaRouteIds(buildLambdaRouteIdsString(lambdaRoutes));
			service.setDroppedService(droppedServiceId);

			save(service);

			if (droppedServiceId != null) {
				createDroppedServiceSignalFlow(service, droppedServiceId, versionId);
			}

			checkLambdaCongestion(lambdaRoutes);

			return service;
		}

		private LinkedList<LambdaRoute> loadAndValidateLambdaRoutes(List<String> lambdaRouteIds) throws UcmdbException {
			LinkedList<LambdaRoute> routes = new LinkedList<>();

			for (String routeId : lambdaRouteIds) {
				LambdaRoute route = UcmdbServiceProvider.getInstance()
						.getLambdaRouteService()
						.loadById(routeId);
				if (route == null) {
					throw new UcmdbException(UcmdbI18nManager.getText("exception.lambda.route.deleted"));
				}
				routes.add(route);
			}

			return routes;
		}

		private Map<String, Map<String, String>> validateLambdaConnections(
				String firstNodeId,
				LinkedList<LambdaRoute> routes) throws UcmdbException {

			Map<String, Map<String, String>> flows = new HashMap<>();
			String lastNodeId = firstNodeId;
			String lastLineInterface = null;

			for (LambdaRoute route : routes) {
				String currentLineInterface;
				String nextLineInterface;
				String nextNodeId;

				if (route.getStartNodeId().equals(lastNodeId)) {
					nextLineInterface = route.getEndLineInterface();
					nextNodeId = route.getEndNodeId();
					currentLineInterface = route.getStartLineInterface();
				} else if (route.getEndNodeId().equals(lastNodeId)) {
					currentLineInterface = route.getEndLineInterface();
					nextNodeId = route.getStartNodeId();
					nextLineInterface = route.getStartLineInterface();
				} else {
					throw new UcmdbException(UcmdbI18nManager.getText("exception.lambda.routes.corrupted"));
				}

				if (lastLineInterface != null) {
					Map<String, String> nodeFlows = flows.computeIfAbsent(lastNodeId, k -> new HashMap<>());
					nodeFlows.put(lastLineInterface, currentLineInterface);
				}

				lastLineInterface = nextLineInterface;
				lastNodeId = nextNodeId;
			}

			return flows;
		}

		private void createIntermediateSignalFlows(
				Map<String, Map<String, String>> signalFlowConnections,
				String versionId) {

			for (Map.Entry<String, Map<String, String>> nodeEntry : signalFlowConnections.entrySet()) {
				String nodeId = nodeEntry.getKey();
				Wdm wdm = versionService.getWdm(versionId, nodeId);

				if (wdm == null) {
					continue;
				}

				for (Map.Entry<String, String> flowEntry : nodeEntry.getValue().entrySet()) {
					String interface1Key = flowEntry.getKey();
					String interface2Key = flowEntry.getValue();

					InvNodeInterface iface1 = UcmdbServiceProvider.getInstance()
							.getInvNodeInterfaceService()
							.findByNodeIdAndNodeIndex(nodeId, interface1Key);
					InvNodeInterface iface2 = UcmdbServiceProvider.getInstance()
							.getInvNodeInterfaceService()
							.findByNodeIdAndNodeIndex(nodeId, interface2Key);

					if (iface1 != null && iface2 != null) {
						createSignalFlowIfNotExists(wdm, iface1, iface2);
					}
				}
			}
		}

		private void createSignalFlowIfNotExists(
				Wdm wdm,
				InvNodeInterface interface1,
				InvNodeInterface interface2) {

			if (interface1.getId() == null || interface2.getId() == null) {
				return;
			}

			Map<String, SignalFlow> existingFlows = UcmdbServiceProvider.getInstance()
					.getSignalFlowService()
					.findAllByNodeIdAndVersionId(wdm.getId(), wdm.getVersionId());

			boolean flowExists = existingFlows.values().stream()
					.anyMatch(flow ->
							(flow.getInterface1Id().equals(interface1.getId()) && flow.getInterface2Id().equals(interface2.getId()))
							|| (flow.getInterface2Id().equals(interface1.getId()) && flow.getInterface1Id().equals(interface2.getId())));

			if (flowExists) {
				return;
			}

			SignalFlow newFlow = new SignalFlow(java.util.UUID.randomUUID().toString());
			newFlow.setDescription(interface1.getKey() + "_" + interface2.getKey());
			newFlow.setInterface1Id(interface1.getId());
			newFlow.setInterface2Id(interface2.getId());
			newFlow.setNodeId(wdm.getId());
			newFlow.setVersionId(wdm.getVersionId());
			newFlow.setSignalFlowRole(SignalFlowRole.Main);

			UcmdbServiceProvider.getInstance().getSignalFlowService().save(newFlow);
		}

		private String buildLambdaRouteIdsString(LinkedList<LambdaRoute> routes) {
			StringBuilder sb = new StringBuilder();
			for (LambdaRoute route : routes) {
				sb.append(route.getId()).append(":");
			}
			return sb.toString();
		}

		private void createDroppedServiceSignalFlow(
				LambdaService newService,
				String droppedServiceId,
				String versionId) {

			LambdaService droppedService = loadById(droppedServiceId);
			if (droppedService == null) {
				return;
			}

			Wdm node = versionService.getWdm(versionId, newService.getStartNodeId());
			if (node == null) {
				return;
			}

			InvNodeInterface lastInterface = UcmdbServiceProvider.getInstance()
					.getInvNodeInterfaceService()
					.findByNodeIdAndNodeIndex(node.getId(), droppedService.getEndInterface());
			InvNodeInterface startInterface = UcmdbServiceProvider.getInstance()
					.getInvNodeInterfaceService()
					.findByNodeIdAndNodeIndex(node.getId(), newService.getStartInterface());

			if (lastInterface == null || startInterface == null) {
				return;
			}

			SignalFlow flow = new SignalFlow(java.util.UUID.randomUUID().toString());
			flow.setDescription(lastInterface.getKey() + "_" + startInterface.getKey());
			flow.setInterface1Id(lastInterface.getId());
			flow.setInterface2Id(startInterface.getId());
			flow.setNodeId(node.getId());
			flow.setVersionId(versionId);

			UcmdbServiceProvider.getInstance().getSignalFlowService().save(flow);
		}

		private void checkLambdaCongestion(LinkedList<LambdaRoute> lambdaRoutes) {
			for (LambdaRoute route : lambdaRoutes) {
				UcmdbServiceProvider.getInstance()
						.getLambdaRouteService()
						.checkLambdaCongestion(route);
			}
		}


}
