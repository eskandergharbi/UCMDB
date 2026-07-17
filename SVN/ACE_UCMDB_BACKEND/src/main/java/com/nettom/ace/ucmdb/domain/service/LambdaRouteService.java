package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import javax.persistence.EntityNotFoundException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypePort;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute.LambdaMode;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaService;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.version.LambdaRouteRepository;
import com.nettom.ace.ucmdb.domain.service.dwdm.lambda.LambdaServiceService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class LambdaRouteService extends UcmdbGenericEntityService<LambdaRoute, String, LambdaRouteRepository> {

	@Autowired
	private LambdaServiceService lambdaServiceService;

	@Autowired
	private TrafficManager trafficManager;

	@Autowired
	private LambdaRouteHopService lambdaRouteHopService;
	
	public List<LambdaRoute> findByStartNodeIdAndEndNodeIdAndVersionId(String startNodeId, String endNodeId,
			String versionId) {

		return getRepository().findByStartNodeIdAndEndNodeIdAndVersionId(startNodeId, endNodeId, versionId);
	}

	public LambdaRoute loadByIdAndVersionId(String id, String versionId) {
		if (StringUtils.isAnyBlank(id, versionId)) {
			return null;
		}

		return getRepository().findByIdAndVersionId(id, versionId).orElseThrow(EntityNotFoundException::new);
	}

	public Collection<LambdaRoute> getStartingOrEndingLambdaRoutes(String id_NPT, String versionId) {
		// should be reviewed
		List<LambdaRoute> lambdaRoutes = findAnyMatching(QLambdaRoute.lambdaRoute.versionId.eq(versionId));
		Set<LambdaRoute> routes = new HashSet<LambdaRoute>();
		for (LambdaRoute lambdaRoute : lambdaRoutes) {
			if (lambdaRoute.getEndNodeId().equals(id_NPT) || lambdaRoute.getStartNodeId().equals(id_NPT)) {
				routes.add(lambdaRoute);
			} else {
				// LambdaRouteHop
			}

		}
		return routes;
	}
	@Transactional
    public void deleteLambdaRoute(LambdaRoute lambdaRoute, String versionId) throws UcmdbException {
        deleteLambdaRoute(lambdaRoute, versionId, false);
    }
	
	@Transactional
    public void deleteLambdaRoute(String id, String versionId, boolean forceDelete) throws UcmdbException {
        deleteLambdaRoute(loadById(id), versionId, false);
    }
	@Transactional
	public void deleteLambdaRoute(LambdaRoute lambdaRoute, String versionId, boolean forceDelete) throws UcmdbException {
		Map<String, LambdaService> services = new HashMap<>();

		for (LambdaService lambdaService : lambdaServiceService.findContainingLambdaRoute(lambdaRoute.getId()))
		{
			if(!forceDelete)
				lambdaServiceService.checkDeleteLambdaService(lambdaService, versionId);
			services.put(lambdaService.getId(), lambdaService);
		}

		for (LambdaService service : services.values())
		{
			if(forceDelete)
			{
				lambdaServiceService.deleteLambdaServiceTraffics(service, versionId);
			}
			lambdaServiceService.deleteLambdaService(service, versionId);
		}

		deleteLambdaRouteInternal(lambdaRoute, versionId);
	}

	private void deleteLambdaRouteInternal(LambdaRoute lambdaRoute, String versionId) throws UcmdbException {

		if(lambdaRoute != null)
		{
			List<LambdaRouteHop> hops = UcmdbServiceProvider.getInstance().getLambdaRouteHopService().findByLambdaRouteId(lambdaRoute.getId());

			for (LambdaRouteHop hop : hops)
			{
				TransmissionLink link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getHopLink(versionId,hop);
				if(link != null)
				{
					if(!UcmdbServiceProvider.getInstance().getTransmissionLinkService().getLevel1LinksByTrLinkId(versionId, link).isEmpty())
						throw new UcmdbException("The link " + link.getNptName() + " holds traffic.\n the provisionned route can't be deleted.");
				}
			}

			for (LambdaRouteHop hop : hops)
			{
				UcmdbServiceProvider.getInstance().getLambdaRouteHopService().delete(hop);
			}

			checkLambdaCongestion(lambdaRoute);

			delete(lambdaRoute);
		}
		else
			throw new UcmdbException("Object does not exist anymore");
	}
	
	public void checkLambdaCongestion(LambdaRoute lambdaRoute) {
		
		if(lambdaRoute == null)
			return;
		for (LambdaRouteHop hop : UcmdbServiceProvider.getInstance().getLambdaRouteHopService().findByLambdaRouteId(lambdaRoute.getId()))
		{
			TransmissionLink link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getHopLink(lambdaRoute.getVersionId(),hop);
			if(link != null)
				trafficManager.checkTrLinkForCongestion(link);
			
		}

	}

	@Transactional
	public LambdaRoute saveLambdaRoute(LambdaRoute clientRoute, String versionId) throws UcmdbException {

		if (clientRoute == null) {
			throw new EntityNotFoundException("Lambda Route cannot be null");
		}

		LambdaRoute route = loadByIdAndVersionId(clientRoute.getId(), versionId);
		boolean isNewRoute = route == null;

		if (isNewRoute) {
			route = new LambdaRoute();
			route.setId(getIdStatic());
		}

		validateNameUniqueness(route, clientRoute.getName(), versionId);

		if (!isNewRoute) {
			validateRouteModificationRules(route, clientRoute);
			List<LambdaService> services = findServicesUsingRoute(route.getId(), versionId);
			validateServiceConstraints(route, clientRoute, services);
		}

		validateTransponderConflicts(route, clientRoute, versionId, isNewRoute);

		updateRouteProperties(route, clientRoute, versionId);

		if (!isNewRoute) {
			deleteOldHopsBatch(route.getId());
		}

		if (clientRoute.getLambdaHops() != null && !clientRoute.getLambdaHops().isEmpty()) {
			List<LambdaRouteHop> newHops = createHopsFromClient(clientRoute.getLambdaHops(), route.getId());
			lambdaRouteHopService.saveAll(newHops);
		}

		save(route);
		checkLambdaCongestion(route);

		return route;
	}

	private void updateRouteProperties(LambdaRoute route, LambdaRoute clientRoute, String versionId) {
		route.setEndNodeId(clientRoute.getEndNodeId());
		route.setLambda(clientRoute.getLambda());
		route.setFrequency(clientRoute.getFrequency());
		route.setName(clientRoute.getName());
		route.setStartNodeId(clientRoute.getStartNodeId());
		route.setStartLineInterface(clientRoute.getStartLineInterface());
		route.setEndLineInterface(clientRoute.getEndLineInterface());
		route.setMode(clientRoute.getMode());
		route.setVersionId(versionId);
	}

	private void validateTransponderConflicts(LambdaRoute route, LambdaRoute clientRoute,
											   String versionId, boolean isNewRoute) throws UcmdbException {

		boolean checkStart = isNewRoute ||
			!route.getStartNodeId().equals(clientRoute.getStartNodeId()) ||
			!route.getStartLineInterface().equals(clientRoute.getStartLineInterface());

		boolean checkEnd = isNewRoute ||
			!route.getEndNodeId().equals(clientRoute.getEndNodeId()) ||
			!route.getEndLineInterface().equals(clientRoute.getEndLineInterface());

		if (checkStart) {
			checkTransponderConflicts(route.getId(), clientRoute.getStartNodeId(),
									  clientRoute.getStartLineInterface(), versionId);
		}

		if (checkEnd) {
			checkTransponderConflicts(route.getId(), clientRoute.getEndNodeId(),
									  clientRoute.getEndLineInterface(), versionId);
		}
	}

	private void checkTransponderConflicts(String excludeLambdaId, String nodeId,
										   String interfaceKey, String versionId) throws UcmdbException {
		checkIfTransponderUsedByLambda(excludeLambdaId, nodeId, interfaceKey, versionId);
		checkIfTransponderUsedByService(nodeId, interfaceKey, versionId);
	}

	private void validateNameUniqueness(LambdaRoute route, String newName, String versionId) throws UcmdbException {
		if (StringUtils.isBlank(newName)) {
			throw new UcmdbException("LambdaRoute name cannot be null or empty");
		}

		if (newName.equals(route.getName())) {
			return;
		}

		String routeId = route.getId() != null ? route.getId() : "";
		boolean nameExists = getRepository().existsByNameAndVersionIdAndIdNot(newName, versionId, routeId);

		if (nameExists) {
			throw new UcmdbException("LambdaRoute name must be unique. Name '" + newName + "' already exists");
		}
	}

	private void validateRouteModificationRules(LambdaRoute route, LambdaRoute clientRoute) throws UcmdbException {
		if (route.getStartNodeId() == null || route.getEndNodeId() == null) {
			return;
		}

		if (!route.getStartNodeId().equals(clientRoute.getStartNodeId()) ||
				!route.getEndNodeId().equals(clientRoute.getEndNodeId())) {
			throw new UcmdbException("Lambda start/end node cannot be modified");
		}
	}

	private List<LambdaService> findServicesUsingRoute(String lambdaId, String versionId) {
		if (StringUtils.isBlank(lambdaId)) {
			return new ArrayList<>();
		}

		return lambdaServiceService.findContainingLambdaRoute(lambdaId);
	}

	private void validateServiceConstraints(LambdaRoute route, LambdaRoute clientRoute, List<LambdaService> services) throws UcmdbException {
		if (services.isEmpty()) {
			return;
		}

		if (route.getStartLineInterface() == null || route.getEndLineInterface() == null) {
			return;
		}

		if (!route.getStartLineInterface().equals(clientRoute.getStartLineInterface()) ||
				!route.getEndLineInterface().equals(clientRoute.getEndLineInterface())) {
			throw new UcmdbException("Lambda has services, line interfaces cannot be modified");
		}
	}

	private void checkIfTransponderUsedByLambda(String excludeLambdaId, String nodeId,
												String interfaceKey, String versionId) throws UcmdbException {

		if (StringUtils.isAnyBlank(nodeId, interfaceKey, versionId)) {
			return;
		}

		QLambdaRoute qRoute = QLambdaRoute.lambdaRoute;

		List<LambdaRoute> conflictingRoutes = findAnyMatching(
				qRoute.versionId.eq(versionId)
						.and(excludeLambdaId != null ? qRoute.id.ne(excludeLambdaId) : qRoute.id.isNotNull())
						.and(
								qRoute.startNodeId.eq(nodeId).and(qRoute.startLineInterface.eq(interfaceKey))
										.or(qRoute.endNodeId.eq(nodeId).and(qRoute.endLineInterface.eq(interfaceKey)))
						)
		);

		if (!conflictingRoutes.isEmpty()) {
			throw new UcmdbException("Line interface used by another lambda: " + conflictingRoutes.get(0).getName());
		}
	}

	private void checkIfTransponderUsedByService(String nodeId, String interfaceKey, String versionId) throws UcmdbException {

		if (StringUtils.isAnyBlank(nodeId, interfaceKey, versionId)) {
			return;
		}

		QLambdaService qService = QLambdaService.lambdaService;

		List<LambdaService> conflictingServices = lambdaServiceService.findAnyMatching(
				qService.versionId.eq(versionId)
						.and(
								qService.startNodeId.eq(nodeId).and(qService.startInterLine.eq(interfaceKey))
										.or(qService.endNodeId.eq(nodeId).and(qService.endInterLine.eq(interfaceKey)))
						)
		);

		if (!conflictingServices.isEmpty()) {
			throw new UcmdbException("Line interface used as intermediate line for service: " + conflictingServices.get(0).getName());
		}
	}

	private List<LambdaRouteHop> createHopsFromClient(Collection<LambdaRouteHop> clientHops, String lambdaRouteId) {
		List<LambdaRouteHop> newHops = new ArrayList<>();
		int index = 1;

		for (LambdaRouteHop clientHop : clientHops) {
			LambdaRouteHop hop = new LambdaRouteHop();
			hop.setId(UUID.randomUUID().toString());
			hop.setIndexOnRoute(index++);
			hop.setInterface1Key(clientHop.getInterface1Key());
			hop.setInterface2Key(clientHop.getInterface2Key());
			hop.setNode1Id(clientHop.getNode1Id());
			hop.setNode2Id(clientHop.getNode2Id());
			hop.setIsHopLink(clientHop.getIsHopLink());
			hop.setLambdaRouteId(lambdaRouteId);
			hop.setIsHopDefected(clientHop.getIsHopDefected());
			hop.setDirection(clientHop.getDirection());
			hop.setLambdaPossibilityId(clientHop.getLambdaPossibilityId());
			newHops.add(hop);
		}

		return newHops;
	}

	private void deleteOldHopsBatch(String lambdaRouteId) {
		if (StringUtils.isBlank(lambdaRouteId)) {
			return;
		}

		lambdaRouteHopService.deleteByLambdaRouteId(lambdaRouteId);
	}		
	

	public Float getFrequencyForInterface(InvNodeInterface interfaceBean, String versionId) {
		if (interfaceBean != null) {
			if (interfaceBean.getModelIdentifier().carryLambda()) {
				Float frequency = null;

				if (!UcmdbServiceProvider.getInstance().getInvNodeInterfaceService()
						.hasLambdaFrequency(interfaceBean.getNodeId(), versionId))
					return null;
				frequency = interfaceBean.getFrequency();

				if (frequency != null)
					return frequency;
                int index = interfaceBean.getInterfaceIndex();

                InvBoard board = UcmdbServiceProvider.getInstance().getInvBoardService()
                        .findByIdAndVersionId(interfaceBean.getBoardId(), versionId);

                if (board != null) {
                    for (BoardTypePort port : UcmdbServiceProvider.getInstance().getBoardTypePortService()
                            .findAnyMatching(
                                    QBoardTypePort.boardTypePort.boardTypeId.eq(board.getBoardTypeCode()))) {
                        if (String.valueOf(index).equals(port.getIndex()))
                            return Float.parseFloat(port.getPortFrequency());
                    }
                }
                return frequency;
			}
		}
		return null;
	}
	
	public boolean updateLambdaRouteHop(LambdaRoute lambdaRoute, String versionId, TransmissionLink trlink) throws UcmdbException {
		boolean modified = false;
		for (LambdaRouteHop lambdaRouteHop : lambdaRoute.getLambdaHops())
		{
			if(lambdaRouteHop.getIsHopLink())
			{
				if(((lambdaRouteHop.getInterface1Key().equals(trlink.getNodeInterface1Id()) && lambdaRouteHop.getInterface2Key().equals(trlink.getNodeInterface2Id()) && (lambdaRouteHop
				        .getNode1Id().equals(trlink.getID_NPT()) && lambdaRouteHop.getNode2Id().equals(trlink.getID_NPT())))
				        || ((lambdaRouteHop.getInterface1Key().equals(trlink.getNodeInterface2Id()) && lambdaRouteHop.getInterface2Key().equals(trlink.getNodeInterface1Id()) && (lambdaRouteHop
				                .getNode1Id().equals(trlink.getID_NPT()) && lambdaRouteHop.getNode2Id().equals(trlink.getID_NPT()))))))
				{
					modified = true;
					lambdaRouteHop.setIsHopDefected(true);
					//getDeletePersister().removeLambdaRouteHop(lambdaRouteHop.getId());
					//getAddPersister().addLambdaRouteHop(lambdaRouteHop);
					UcmdbServiceProvider.getInstance().getLambdaRouteHopService().delete(lambdaRouteHop);
				}
			}
		}
		if(modified)
			save(lambdaRoute);
		return modified;
	}
	
	public void updateLambdaRouteMode(LambdaRoute lambdaRoute, String versionId) throws UcmdbException {
		if(lambdaRoute != null)
		{
			checkLambdaRouteMode(lambdaRoute);
			removeLambdaRoute(lambdaRoute.getId());
			//getAddPersister().addLambdaRoute(lambdaRoute);
			//VersionUpdateManager.getInstance().addLambdaRoute(versionId, lambdaRoute);
			
		}
	}
	
	private void removeLambdaRoute(String id) {
		LambdaRoute aLambdaRoute = null;
		if(id != null) aLambdaRoute = loadById(id);
		if(aLambdaRoute != null)
		{
			if(aLambdaRoute.getLambdaHops() != null)
			{
				for (LambdaRouteHop hop : aLambdaRoute.getLambdaHops())
				{
					//removeLambdaRouteHop(hop.getId());
					UcmdbServiceProvider.getInstance().getLambdaRouteHopService().delete(hop);
				}
			}
		}
	}
	public void checkLambdaRouteMode(LambdaRoute lambdaRoute) throws UcmdbException {
		boolean isTrLink = false;
		boolean isSignalFlow = false;
		if(lambdaRoute != null)
		{
			for (LambdaRouteHop lambdaHop : lambdaRoute.getLambdaHops())
			{
				if(lambdaHop.getIsHopLink() && lambdaHop.getIsHopDefected())
				{
					{
						isTrLink = true;
					}
				}
				else if(lambdaHop.getIsHopDefected() && !lambdaHop.getIsHopLink())
				{
					isSignalFlow = true;
				}
			}
			if(isTrLink && isSignalFlow)
			{
				lambdaRoute.setMode(LambdaMode.MAINTENANCE_TRLINK_SIGNALFLOW);
			}
			else if(isTrLink && !isSignalFlow)
			{
				lambdaRoute.setMode(LambdaMode.MAINTENANCE_TRLINK);
			}
			else if(!isTrLink && isSignalFlow)
			{
				lambdaRoute.setMode(LambdaMode.MAINTENANCE_SIGNALFLOW);
			}
			else
			{
				lambdaRoute.setMode(LambdaMode.COMPLETE);
			}
		}
	}

	public Map<String, Set<LambdaRoute>> getLambdaRoutesBySignalFlows(String versionId, String nodeId) {
		// TODO remove this method slow performance
		Map<String, Set<LambdaRoute>> lambdasByFlows = new LinkedHashMap<String, Set<LambdaRoute>>();
		
//		Collection<LambdaRoute> provisions = getLambdaRoutes(versionId);
		
//		for (LambdaRoute provision : provisions)
//		{
		Set<String> passedInterfaces = new HashSet<String>();
		for (LambdaRouteHop hop : UcmdbServiceProvider.getInstance().getLambdaRouteHopService().findByNodeId(nodeId))
		{
//			if(hop.getNode1Id().equals(hop.getNode2Id()) && hop.getNode1Id().equals(nodeId))
//			{
//			Wdm wdm1 = getWdm(versionId, hop.getNode1Id());
//			NodeInterfaceBean interface1Bean = getPhyInfoService().getNodeInterfaceByKey(wdm1, hop.getInterface1Key());
//			NodeInterfaceBean interface2Bean = getPhyInfoService().getNodeInterfaceByKey(wdm1, hop.getInterface2Key());
			InvNodeInterface interface1Bean = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(hop.getNode1Id(),hop.getInterface1Key());
			InvNodeInterface interface2Bean = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(hop.getNode2Id(),hop.getInterface2Key());
			
			if(interface1Bean == null || interface2Bean == null)
				continue;
			if(passedInterfaces.contains(interface1Bean.getId() + "-" + interface2Bean.getId()) || passedInterfaces.contains(interface2Bean.getId() + "-" + interface2Bean.getId()))
				continue;
			passedInterfaces.add(interface1Bean.getId() + "-" + interface2Bean.getId());
			boolean addFlow = true;
			
			if(addFlow)
			{
				StringBuffer stringBuffer = new StringBuffer();
				stringBuffer.append(interface1Bean.getKey());
				stringBuffer.append("-");
				stringBuffer.append(interface2Bean.getKey());
				
				if(!lambdasByFlows.containsKey(stringBuffer.toString()))
					lambdasByFlows.put(stringBuffer.toString(), new LinkedHashSet<LambdaRoute>());
				
				lambdasByFlows.get(stringBuffer.toString()).add(loadById(hop.getLambdaRouteId()));
			}
//			}
		}
//		}
		
		return lambdasByFlows;
	}



}
