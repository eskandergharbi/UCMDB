package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.BoardLogicalRole;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.DTypeBoardType;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaService;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo.TelecomNodePhyInfoDTO;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlowRole;
import com.nettom.ace.ucmdb.domain.model.preferences.SignalFlowPossibility;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.version.SignalFlowRepository;
import com.nettom.ace.ucmdb.domain.service.view.InvNodeInterfaceService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SignalFlowService extends UcmdbGenericEntityService<SignalFlow, String, SignalFlowRepository> {

	@Autowired
	private LambdaRouteService lambdaRouteService;
	
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	
	@Autowired
	private InvNodeInterfaceService invNodeInterfaceService;
	

	public Map<String, SignalFlow> findAllByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findAllByNodeIdAndVersionId(nodeId, versionId).stream()
				.collect(Collectors.toMap(SignalFlow::getId, obj -> obj));
	
//		return getJPAQueryFactory().selectFrom(QSignalFlow.signalFlow).where(QSignalFlow.signalFlow.nodeId.eq(nodeId)
//				.and(QSignalFlow.signalFlow.versionId.eq(versionId))).fetch().stream().collect(Collectors.toMap(SignalFlow::getId, obj -> obj));
	}
	
	public void deleteSignalFlow(String nodeId, String interface1Key, String interface2Key, String versionId) {
		Wdm wdm = UcmdbServiceProvider.getInstance().getWdmService().loadById(nodeId);
		if(wdm != null)
		{
//			NodeInterfaceBean interface1 = getPhyInfoService().getNodeInterfaceByKey(wdm, interface1Key);
//			NodeInterfaceBean interface2 = getPhyInfoService().getNodeInterfaceByKey(wdm, interface2Key);
			InvNodeInterface interface1 = invNodeInterfaceService.findByNodeIdAndNodeIndex(nodeId, interface1Key);
			InvNodeInterface interface2 = invNodeInterfaceService.findByNodeIdAndNodeIndex(nodeId, interface2Key);
			
			if(interface1 != null && interface2 != null)
			{
				if(interface1.getId() != null && interface2.getId() != null)
				{
					Map<String, SignalFlow> signalFlows  = findAllByNodeIdAndVersionId(nodeId, versionId);
					for (SignalFlow flow : signalFlows.values())
					{
						if((flow.getInterface1Id().equals(interface1.getId()) && flow.getInterface2Id().equals(interface2.getId()))
						        || (flow.getInterface2Id().equals(interface1.getId()) && flow.getInterface1Id().equals(interface2.getId())))
						{
							delete(flow);
							break;
						}
					}
				}
			}
		}
	}
	
	@ToBeImplemented
	public void saveSignalFlows(InvWdm clientNode, TelecomNodePhyInfoDTO newPhyInfoImpl, String versionId) throws UcmdbException {
		// TODO Auto-generated method stub
	
//	VersionService versionService = NepServices.getVersionService();
	
	LinkedList<LambdaService> autoDeducedServices = null;
	
//	Wdm wdmServerInstance = versionService.getWdm(versionId,wdmClientInstance.getID_NPT());
	Wdm telNode = UcmdbServiceProvider.getInstance().getWdmService().loadById(clientNode.getId());
	
	StringBuffer sb = new StringBuffer();
	
	if(telNode != null)
	{
//		telNode = wdmServerInstance;
		
//		Map<String, SignalFlow> oldFlows = new HashMap<String, SignalFlow>(wdmServerInstance.getSignalFlows());
		
		Map<String, SignalFlow> oldFlows = findAllByNodeIdAndVersionId(telNode.getID_NPT(), versionId);
		Map<String, SignalFlow> newFlows = newPhyInfoImpl.getSignalFlows();
		
		Collection<SignalFlow> signalFlowUsedByServices = getSignalFlowsForLambdas(versionId, telNode.getID_NPT(), false);
		
		Set<String> usedFlowskeys = new HashSet<String>();
		Set<String> newFlowskeys = new HashSet<String>();
		
		for (SignalFlow flow : signalFlowUsedByServices)
		{
			usedFlowskeys.add(flow.getInterface1Id() + "-" + flow.getInterface2Id());
			usedFlowskeys.add(flow.getInterface2Id() + "-" + flow.getInterface1Id());
		}
		
		for(SignalFlow newSignalFlow:newFlows.values()){
			newFlowskeys.add(newSignalFlow.getInterface1Id() + "-" + newSignalFlow.getInterface2Id());
			newFlowskeys.add(newSignalFlow.getInterface2Id() + "-" + newSignalFlow.getInterface1Id());
		}
		
		// delete the removed one
		Set<String> flowsToDelete = new HashSet<String>();
		for(Map.Entry<String, SignalFlow> entry : oldFlows.entrySet())
		{
			String key=entry.getKey();				
//			NodeInterfaceBean int1 = versionService.getNodeInterfaceBean(versionId,oldFlows.get(key).getInterface1Id());
//			NodeInterfaceBean int2 = versionService.getNodeInterfaceBean(versionId,oldFlows.get(key).getInterface2Id());
			
			NodeInterface int1 = nodeInterfaceService.loadById(oldFlows.get(key).getInterface1Id());
			NodeInterface int2 = nodeInterfaceService.loadById(oldFlows.get(key).getInterface2Id());
			
			// check if the signal flow is not used by services
			if(int1 != null && int2 != null)
			if(!newFlowskeys.contains(int1.getId() + "-" + int2.getId()) && !newFlowskeys.contains(int2.getId() + "-" + int1.getId()))
			{
					String k1 = nodeInterfaceService.getKey(int1);
					String k2 = nodeInterfaceService.getKey(int2);
					if(!usedFlowskeys.contains(k1 + "-" + k2))
					{
						flowsToDelete.add(key);
						SignalFlow flow = oldFlows.get(key);
						
						deleteSignalFlow(telNode.getID_NPT(), k1, k2, versionId);
//						dwdmDimensionManager.deleteSignalFlow(flow.getNodeId(), int1.getKey(), int2.getKey(), versionId, versionService);
//						wdmServerInstance.getSignalFlows().remove(key);
//						VersionUpdateManager.getInstance().deleteSignalFlow(telNode.getVersionId(), flow);
					}
					else
					{
						sb.append("Could not delete Signal Flow: " + int1.getDescription() + " " + int2.getDescription() + ": it's used by services\n");
					}
			}
		}
		
		oldFlows = findAllByNodeIdAndVersionId(telNode.getID_NPT(), versionId);
		// prepares the signal flows
		Map<String, List<SignalFlow>> interfacesSignalFlows = getInterfacesSignalFlow(telNode, oldFlows);
		// save The new ones
		for (String key : newFlows.keySet())
		{
			if(!oldFlows.containsKey(key))
			{
				SignalFlow flow = newFlows.get(key);
				String flowNode = telNode.getObjectId();
				String interfaceId1Str = flow.getInterface1Id();
				String interfaceId2Str = flow.getInterface2Id();
				
				flow.setId(getIdStatic());
				
//				NodeInterfaceBean nodeInterface1 = getNodeInterface(flow.getInterface1Id(), telNode);
//				NodeInterfaceBean nodeInterface2 = getNodeInterface(flow.getInterface2Id(), telNode);
				
				NodeInterface nodeInterface1 = nodeInterfaceService.loadById(flow.getInterface1Id());
				NodeInterface nodeInterface2 = nodeInterfaceService.loadById(flow.getInterface2Id());
				
				if(nodeInterface1 != null && nodeInterface2 != null)
				{
					String k1 = nodeInterfaceService.getKey(nodeInterface1);
					String k2 = nodeInterfaceService.getKey(nodeInterface2);
					// try to add the signal flow
					boolean addSignalFlow = true;
					
					boolean interfacesOnDiffrentBoard = nodeInterface1.getNodeBoardId() != nodeInterface2.getNodeBoardId();
					
					// if on different board check if it's allowed to add the signal flow
					// between 2 interfaces on different board
					boolean isClientFlow = nodeInterfaceService.isClientLineSignalFlow(nodeInterface1, nodeInterface2);
					
					if(interfacesOnDiffrentBoard)
					{
						if(isClientFlow) {
							addSignalFlow = checkClientLineSFOnDifferentBoard(nodeInterface1, nodeInterface2, interfacesSignalFlows, telNode, sb);
							if(!addSignalFlow)
								sb.append("Could not save Signal Flow: : Boards are not on the same line\n");
						}
						else
							addSignalFlow = true;
					}
					else if(!isClientFlow) {
						addSignalFlow = false;
						sb.append("Could not save Signal Flow: " + k1 + "-" + k2 + "Reason: It is not a Client flow\n");
					}
					
					if(isSignalFlowExist(new ArrayList<SignalFlow>(oldFlows.values()), nodeInterface1, nodeInterface2, versionId)) {
						addSignalFlow = false;
//						ErrorHandler.getInstance().addImportAddedInfo("Signal Flow with NodeId: "+telNode.getObjectId()+", OUT: "+nodeInterface1.getKey()+", IN: "+nodeInterface2.getKey()+" already exists.",
//						        NeTypes.SIGNALFLOW, "", Category.DUPLICATED, "");
					}
					
					if(addSignalFlow)
					{
//						if(nodeInterface1.getId() == null)
//							flow.setInterface1Id(nodeInterfaceService.createNewNodeInterface(nodeInterface1, null, versionId).getId());
//						else
//							flow.setInterface1Id(nodeInterface1.getId());
//						
//						if(nodeInterface2.getId() == null)
//							flow.setInterface2Id(nodeInterfaceService.createNewNodeInterface(nodeInterface2, null, versionId).getId());
//						else
//							flow.setInterface2Id(nodeInterface2.getId());
						
//						flow.setInterface1Id(nodeInterface1.getId());
//						flow.setInterface2Id(nodeInterface2.getId());
						
						// if interface1 and interface2 are found and are on different boards: add signal flow from board to another one.
						if(!nodeInterface1.getNodeBoardId().equals(nodeInterface2.getNodeBoardId()))
						{
							// add the signal flow to the first interface
							List<SignalFlow> port1SignalFlows = interfacesSignalFlows.get(k1);
							
							if(port1SignalFlows == null)
							{
								port1SignalFlows = new ArrayList<SignalFlow>();
								interfacesSignalFlows.put(k1, port1SignalFlows);
							}
							
							port1SignalFlows.add(flow);
							
							// add the signal flow to the second interface
							List<SignalFlow> port2SignalFlows = interfacesSignalFlows.get(k2);
							
							if(port2SignalFlows == null)
							{
								port2SignalFlows = new ArrayList<SignalFlow>();
								interfacesSignalFlows.put(k2, port2SignalFlows);
							}
							
//							Map<String, SignalFlowPossibility> allowedSignalFlowPossibilities = fillPossibilities(nodeInterface1);
//							
//							String srcFamilyId = nodeInterface1.getBoardBean().getBoardTypeCode().getFamilyId();
//							String destFamilyId = nodeInterface2.getBoardBean().getBoardTypeCode().getFamilyId();
//							
//							SignalFlowPossibility SignalFlowPossibility = checkFamilyMatchingAllowed(srcFamilyId, destFamilyId, nodeInterface1.getInterfaceType().getPortType(), nodeInterface2
//							        .getInterfaceType().getPortType(), allowedSignalFlowPossibilities);
//							
//							if(SignalFlowPossibility != null)
//								flow.setPossibilityId(SignalFlowPossibility.getId());
//							
//							port2SignalFlows.add(flow);
						}
//						if(data != null)
//							data.getAddedFlows().put(key, flow.getId());
//						dwdmDimensionManager.addSignalFlow(flow, versionId);
//						if(flow.getSignalFlowRole() == SignalFlowRole.Main && autoDeduceService)
//							autoDeducedServices = createProtectionService(flow, versionId);
//						else if(flow.getSignalFlowRole() == SignalFlowRole.Protection)
//						{
//							SignalFlow mainSignalFlow = null;
//							Wdm wdmBean = versionService.getWdm(versionId,flow.getNodeId());
//							Map<String, SignalFlow> signalFlows = wdmBean.getSignalFlows();
//							for (Map.Entry<String, SignalFlow> entry : signalFlows.entrySet())
//							{
//								SignalFlow flow2 = entry.getValue();
//								if((flow2.getInterface1Id().equals(flow.getInterface1Id()) || flow2.getInterface1Id().equals(flow.getInterface2Id())
//								        || flow2.getInterface2Id().equals(flow.getInterface1Id()) || flow2.getInterface2Id().equals(flow.getInterface2Id()))
//								        && flow2.getSignalFlowRole() == SignalFlowRole.Main)
//								{
//									NodeInterfaceBean interface1Bean=versionService.getNodeInterfaceBean(versionId,flow2.getInterface1Id());
//									NodeInterfaceBean interface2Bean=versionService.getNodeInterfaceBean(versionId,flow2.getInterface1Id());
//									
//									if(interface1Bean != null && interface2Bean != null)
//									{
//										if(interface1Bean.isLambdaClient() || (interface1Bean.getInterfaceType() != null && interface1Bean.getInterfaceType().isTranceiver())
//										        || interface2Bean.isLambdaClient() || (interface2Bean.getInterfaceType() != null && interface2Bean.getInterfaceType().isTranceiver()))
//										{
//											mainSignalFlow = flow2;
//											if(autoDeduceService)
//												autoDeducedServices = createProtectionService(mainSignalFlow, versionId);
//											break;
//										}
//									}
//								}
//							}
//							
//						}
//						
//						ErrorHandler.getInstance().addImportAddedInfo(I18nManager.getTextParam("error.handler.signalFlow.nodeId.successfullyAdded", flowNode, interfaceId1Str, interfaceId2Str),
//						        NeTypes.SIGNALFLOW, "", Category.SUCCESSFULLY_ADDED, "");
					}
					// TODO
					// else
					// sb.append("Could not save Signal Flow: " + nodeInterface1 + "-" + nodeInterface2 + ": rules not respected\n");
					
				}else if(nodeInterface1 == null) {
					sb.append("Could not import Sginal Flow having interface 1:" + flow.getInterface1Id()
					+ ", interface 2: " + flow.getInterface2Id() + " WDM: " + telNode.getName() + ". Reason: Cold not find interface 1");
				}
				else if(nodeInterface2 == null) {
					sb.append("Could not import Sginal Flow having interface 1:" + flow.getInterface1Id()
					+ ", interface 2: " + flow.getInterface2Id() + " WDM: " + telNode.getName() + ". Reason: Cold not find interface 2");
				}
			}
//			else {
//				String nodeinterface1Key = "";
//				String nodeinterfaceK2ey = "";
//				SignalFlow newFlow = newFlows.get(key);
//				if(newFlow!= null) {
//					NodeInterfaceBean nodeInterface1 = getNodeInterface(newFlow.getInterface1Id(), telNode);
//					NodeInterfaceBean nodeInterface2 = getNodeInterface(newFlow.getInterface2Id(), telNode);
//					nodeinterface1Key = nodeInterface1!= null ? nodeInterface1.getKey() : "";
//					nodeinterfaceK2ey = nodeInterface2!= null ? nodeInterface2.getKey() : "";
//				}
//
//				ErrorHandler.getInstance().addImportAddedInfo("Signal Flow with NodeId: "+wdmServerInstance.getObjectId()+", interface 1: "+nodeinterface1Key+", interface 2: "+nodeinterfaceK2ey+" already exists.",
//				        NeTypes.SIGNALFLOW, "", Category.SUCCESSFULLY_ADDED, "");
//			}
		}
	}
	else {
//		for (SignalFlow signalFlow : telNode.getSignalFlows().values()) {
//			sb.append("Could not import Sginal Flow having interface 1:" + signalFlow.getInterface1Id()
//					+ ", interface 2: " + signalFlow.getInterface2Id() + " WDM: " + telNode.getName() + " not found!");
//		}
	}
//		throw new NptException("WDM " + wdmClientInstance.getName() + " not found!");
	
	if(sb.length() > 0)
		throw new UcmdbException(sb.toString());
	
//	return autoDeducedServices;

	}
@ToBeImplemented
	public void deleteByNode(InvWdm node) {
		// TODO Auto-generated method stub

	}

	//	public SignalFlow checkAndCreateSignalFlows(Wdm node, InvNodeInterface clientInterface, boolean autoDeduceService,
	//			InvNodeInterface lineInterface, SignalFlowRole signalFlowRole) throws UcmdbException {
	//		if (clientInterface.getId() != null && lineInterface.getId() != null) {
	//			for (SignalFlow flow : findAnyMatching(QSignalFlow.signalFlow.nodeId.eq(node.getId())
	//					.and(QSignalFlow.signalFlow.versionId.eq(node.getVersionId())))) {
	//				if ((flow.getInterface1Id().equals(clientInterface.getId())
	//						&& flow.getInterface2Id().equals(lineInterface.getId()))
	//						|| (flow.getInterface2Id().equals(clientInterface.getId())
	//								&& flow.getInterface1Id().equals(lineInterface.getId())))
	//					return null;
	//			}
	//		}
	//		SignalFlow newSignalFlow = new SignalFlow();
	//		newSignalFlow.setId(getIdStatic());
	////		newSignalFlow.setDescription(clientInterface.getKey() + "-" + lineInterface.getKey());
	////		newSignalFlow.setInterface1Id(clientInterface.getKey());
	//		newSignalFlow.setInterface2Id(lineInterface.getNodeIndex());
	//		newSignalFlow.setVersionId(node.getVersionId());
	//		newSignalFlow.setNodeId(node.getID_NPT());
	//		newSignalFlow.setSignalFlowRole(signalFlowRole);
	//		Wdm wdm = node.copy();
	////		wdm.setSignalFlows(new HashMap<String, SignalFlow>());
	////		wdm.getSignalFlows().putAll(node.getSignalFlows());
	////		wdm.getSignalFlows().put(newSignalFlow.getId(), newSignalFlow);
	//		saveSignalFlows(wdm, node.getVersionId(), autoDeduceService, null);
	//
	//		return newSignalFlow;
	//	}
	//
	//	public LinkedList<LambdaService> listPossibleProtectionServices(LambdaService mainService, String versionId)
	//			throws UcmdbException {
	//
	//		if (mainService == null)
	//			return null;
	//
	//		String startNodeId = null;
	//		String endNodeId = null;
	//
	//		NodeInterfaceBean startInterface = null;
	//		NodeInterfaceBean endInterface = null;
	//
	//		startNodeId = mainService.getStartNodeId();
	//		endNodeId = mainService.getEndNodeId();
	//
	//		if (startNodeId != null && endNodeId != null) {
	//			Wdm startWdmBean = versionService.getWdm(versionId, startNodeId);
	//
	//			Wdm endWdmBean = versionService.getWdm(versionId, endNodeId);
	//
	//			if (startWdmBean != null && endWdmBean != null) {
	//				if (mainService.getStartInterface() != null)
	//					startInterface = getPhyInfoService().getNodeInterfaceByKey(startWdmBean,
	//							mainService.getStartInterface());
	//
	//				if (mainService.getEndInterface() != null)
	//					endInterface = getPhyInfoService().getNodeInterfaceByKey(endWdmBean, mainService.getEndInterface());
	//
	//				Map<String, SignalFlow> startSignalFlows = startWdmBean.getSignalFlows();
	//
	//				Map<String, SignalFlow> endSignalFlows = endWdmBean.getSignalFlows();
	//
	//				// Get protection Flow
	//
	//				SignalFlow mainStartSignalFlow = null;
	//				SignalFlow protectedStartSignalFlow = null;
	//
	//				for (Map.Entry<String, SignalFlow> entry : startSignalFlows.entrySet()) {
	//					SignalFlow flow = entry.getValue();
	//					if ((flow.getInterface1Id().equals(startInterface.getId())
	//							|| flow.getInterface2Id().equals(startInterface.getId()))
	//							&& flow.getSignalFlowRole() == SignalFlowRole.Main) {
	//						mainStartSignalFlow = flow;
	//					}
	//					if ((flow.getInterface1Id().equals(startInterface.getId())
	//							|| flow.getInterface2Id().equals(startInterface.getId()))
	//							&& flow.getSignalFlowRole() == SignalFlowRole.Protection) {
	//						protectedStartSignalFlow = flow;
	//					}
	//				}
	//
	//				SignalFlow mainEndSignalFlow = null;
	//				SignalFlow protectedEndSignalFlow = null;
	//
	//				for (Map.Entry<String, SignalFlow> entry : endSignalFlows.entrySet()) {
	//					SignalFlow flow = entry.getValue();
	//
	//					if ((flow.getInterface1Id().equals(endInterface.getId())
	//							|| flow.getInterface2Id().equals(endInterface.getId()))
	//							&& flow.getSignalFlowRole() == SignalFlowRole.Main) {
	//						mainEndSignalFlow = flow;
	//					}
	//					if ((flow.getInterface1Id().equals(endInterface.getId())
	//							|| flow.getInterface2Id().equals(endInterface.getId()))
	//							&& flow.getSignalFlowRole() == SignalFlowRole.Protection) {
	//						protectedEndSignalFlow = flow;
	//					}
	//				}
	//
	//				if (mainStartSignalFlow != null && mainEndSignalFlow != null && protectedStartSignalFlow != null
	//						&& protectedEndSignalFlow != null) {
	//					InvNodeInterface interfaceStartLine = null;
	//					InvNodeInterface interfaceEndLine = null;
	//					InvNodeInterface interfaceStartClient = null;
	//					InvNodeInterface interfaceEndClient = null;
	//
	//					InvNodeInterface interfaceStart1 = versionService.getInvNodeInterface(versionId,
	//							protectedStartSignalFlow.getInterface1Id());
	//					InvNodeInterface interfaceStart2 = versionService.getInvNodeInterface(versionId,
	//							protectedStartSignalFlow.getInterface2Id());
	//
	//					InvNodeInterface interfaceEnd1 = versionService.getInvNodeInterface(versionId,
	//							protectedEndSignalFlow.getInterface1Id());
	//					InvNodeInterface interfaceEnd2 = versionService.getInvNodeInterface(versionId,
	//							protectedEndSignalFlow.getInterface2Id());
	//
	//					if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaLine(interfaceStart1,
	//							versionId)) {
	//						interfaceStartLine = interfaceStart1;
	//					} else if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaLine(interfaceStart2,
	//							versionId)) {
	//						interfaceStartLine = interfaceStart2;
	//					}
	//
	//					if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaClient(interfaceStart1,
	//							versionId) || interfaceStart1.getModelIdentifier().isTranceiver()) {
	//						interfaceStartClient = interfaceStart1;
	//					} else if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaClient(interfaceStart2,
	//							versionId) || interfaceStart2.getModelIdentifier().isTranceiver()) {
	//						interfaceStartClient = interfaceStart2;
	//					}
	//
	//					if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaLine(interfaceEnd1,
	//							versionId)) {
	//						interfaceEndLine = interfaceEnd1;
	//					} else if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaLine(interfaceEnd2,
	//							versionId)) {
	//						interfaceEndLine = interfaceEnd2;
	//					}
	//
	//					if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaClient(interfaceEnd1,
	//							versionId) || interfaceEnd1.getModelIdentifier().isTranceiver()) {
	//						interfaceEndClient = interfaceEnd1;
	//					} else if (UcmdbServiceProvider.getInstance().getInvTransmissionLinkService().isLambdaClient(interfaceEnd2,
	//							versionId) || interfaceEnd2.getModelIdentifier().isTranceiver()) {
	//						interfaceEndClient = interfaceStart2;
	//					}
	//
	//					// Get Services Chain
	//
	//					if (interfaceStartClient != null && interfaceEndClient != null && interfaceStartLine != null
	//							&& interfaceEndLine != null) {
	//						List<LinkedList<LambdaRoute>> LambdasChains = autoDeduceLambdaManager
	//								.getPossibleLambdasChain(startNodeId, endNodeId, versionId);
	//
	//						if (LambdasChains != null && LambdasChains.size() != 0) {
	//							LinkedList<LambdaService> fakeServices = new LinkedList<LambdaService>();
	//							int count = 1;
	//							for (LinkedList<LambdaRoute> service : LambdasChains) {
	//								LambdaService fakeService = new LambdaService();
	//
	//								LinkedList<LambdaRouteHop> hops = dwdmDimensionManager.getServiceHops(startNodeId,
	//										service, LambdaDirection.Main);
	//
	//								LambdaRouteHop firstHop = hops.getFirst();
	//								LambdaRouteHop lastHop = hops.getLast();
	//
	//								String startLineId = firstHop.getInterface1Key();
	//								String flowNodeId = firstHop.getNode1Id();
	//
	//								String endLineId = lastHop.getInterface2Key();
	//								String lastNodeId = lastHop.getNode2Id();
	//
	//								StringBuffer lambdasIds = new StringBuffer();
	//
	//								for (LambdaRoute route : service) {
	//									lambdasIds.append(route.getId());
	//									lambdasIds.append(":");
	//								}
	//								if (startLineId.equals(interfaceStartLine.getNodeIndex()) && startNodeId.equals(flowNodeId)
	//										&& lastNodeId.equals(endNodeId)
	//										&& endLineId.equals(interfaceEndLine.getNodeIndex())) {
	//									fakeService.setName(mainService.getName() + "_Spare");
	//
	//									fakeService.setStartInterface(startInterface.getKey());
	//									fakeService.setStartNodeId(startInterface.getNode().getId());
	//
	//									fakeService.setEndInterface(endInterface.getKey());
	//									fakeService.setEndNodeId(endInterface.getNode().getId());
	//
	//									fakeService.setLambdaRouteIds(lambdasIds.toString());
	//									fakeService.setVersionId(versionId);
	//									fakeServices.add(fakeService);
	//									fakeService.setId(count + "");
	//									count++;
	//								}
	//							}
	//
	//							return fakeServices;
	//							// LinkedList<String> lambdas = new LinkedList<String>();
	//							//
	//							// LinkedList<LambdaRoute> lambdaRoutes = LambdasChains.get(0);
	//							// for(LambdaRoute route : lambdaRoutes)
	//							// lambdas.add(route.getId());
	//							// dwdmService.createService(mainService.getName() + "_Spare", startInterface,
	//							// lambdas, endInterface, null, null, null, null, null, false, versionId);
	//						}
	//					}
	//
	//				}
	//			}
	//		}
	//
	//		return null;
	//	}
	//
	//	public void validateSignalFlowType(LambdaService service, String versionId) throws UcmdbException {
	//
	//		Wdm startWdmBean = versionService.getWdm(versionId, service.getStartNodeId());
	//		Wdm endWdmBean = versionService.getWdm(versionId, service.getEndNodeId());
	//		if (startWdmBean != null && endWdmBean != null) {
	//			LinkedList<LambdaRoute> lambdaRoutes = new LinkedList<LambdaRoute>();
	//			if (service.getLambdaRoutes() != null) {
	//				for (String id : service.getLambdaRoutes()) {
	//					LambdaRoute route = versionService.getLambdaRoute(versionId, id);
	//
	//					if (route != null) {
	//						lambdaRoutes.add(route);
	//					}
	//				}
	//				LinkedList<LambdaRouteHop> hops = dwdmDimensionManager.getServiceHops(service.getStartNodeId(),
	//						lambdaRoutes, LambdaDirection.Main);
	//				if (hops != null) {
	//					Map<String, SignalFlow> startSignalFlows = startWdmBean.getSignalFlows();
	//					Map<String, SignalFlow> endSignalFlows = endWdmBean.getSignalFlows();
	//					SignalFlow mainStartSignalFlow = null;
	//					SignalFlow mainEndSignalFlow = null;
	//
	//					if (startSignalFlows != null && endSignalFlows != null) {
	//						InvNodeInterface startClientInterface = getPhyInfoService().getNodeInterfaceByKey(startWdmBean,
	//								service.getStartInterface());
	//						InvNodeInterface endClientInterface = getPhyInfoService().getNodeInterfaceByKey(endWdmBean,
	//								service.getEndInterface());
	//
	//						if (startClientInterface != null && endClientInterface != null) {
	//							String startLineKey = hops.getFirst().getInterface1Key();
	//							String endLineKey = hops.getLast().getInterface2Key();
	//
	//							InvNodeInterface startLineInterfaceBean = getPhyInfoService()
	//									.getNodeInterfaceByKey(startWdmBean, startLineKey);
	//							InvNodeInterface endLineInterfaceBean = getPhyInfoService()
	//									.getNodeInterfaceByKey(endWdmBean, endLineKey);
	//
	//							if (startLineInterfaceBean != null && endLineInterfaceBean != null) {
	//								for (Map.Entry<String, SignalFlow> entry : startSignalFlows.entrySet()) {
	//									SignalFlow flow = entry.getValue();
	//									if ((flow.getInterface1Id().equals(startClientInterface.getId())
	//											&& flow.getInterface2Id().equals(startLineInterfaceBean.getId())
	//											&& flow.getSignalFlowRole() == SignalFlowRole.Main)
	//											|| (flow.getInterface1Id().equals(startLineInterfaceBean.getId())
	//													&& flow.getInterface2Id().equals(startClientInterface.getId())
	//													&& flow.getSignalFlowRole() == SignalFlowRole.Main)) {
	//										mainStartSignalFlow = flow;
	//									}
	//								}
	//
	//								for (Map.Entry<String, SignalFlow> entry : endSignalFlows.entrySet()) {
	//									SignalFlow flow = entry.getValue();
	//									if ((flow.getInterface1Id().equals(endClientInterface.getId())
	//											&& flow.getInterface2Id().equals(endLineInterfaceBean.getId())
	//											&& flow.getSignalFlowRole() == SignalFlowRole.Main)
	//											|| (flow.getInterface1Id().equals(endLineInterfaceBean.getId())
	//													&& flow.getInterface2Id().equals(endClientInterface.getId())
	//													&& flow.getSignalFlowRole() == SignalFlowRole.Main)) {
	//										mainEndSignalFlow = flow;
	//									}
	//								}
	//
	//								if (mainStartSignalFlow == null || mainEndSignalFlow == null)
	//									throw new UcmdbException(
	//											"error while creating service, one of the client line interfaces is reserved for service protection");
	//							}
	//						}
	//					}
	//				}
	//			}
	//		}
	//	}

public List<SignalFlow> getSignalFlowsForLambdas(String versionId, String nodeId, boolean notSavedOnly) {
	List<SignalFlow> result = new ArrayList<SignalFlow>();
	List<LambdaRoute> provisions = lambdaRouteService.findAnyMatching(QLambdaRoute.lambdaRoute.versionId.eq(versionId)) ;//getLambdaRoutes(versionId);
	for (LambdaRoute provision : provisions)
	{
		Set<String> passedInterfaces = new HashSet<String>();
		for (LambdaRouteHop hop : UcmdbServiceProvider.getInstance().getLambdaRouteHopService().findByLambdaRouteId(provision.getId()))
		{
			if(hop.getNode1Id().equals(hop.getNode2Id()) && hop.getNode1Id().equals(nodeId))
			{
//				Wdm wdm1 = getWdm(versionId, hop.getNode1Id());
				Wdm wdm1 = UcmdbServiceProvider.getInstance().getWdmService().loadById(hop.getNode1Id());
				
//				NodeInterfaceBean interface1Bean = getPhyInfoService().getNodeInterfaceByKey(wdm1, hop.getInterface1Key());
//				NodeInterfaceBean interface2Bean = getPhyInfoService().getNodeInterfaceByKey(wdm1, hop.getInterface2Key());
				
				InvNodeInterface interface1Bean = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(wdm1.getID_NPT(), hop.getInterface1Key());
				InvNodeInterface interface2Bean = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().findByNodeIdAndNodeIndex(wdm1.getID_NPT(), hop.getInterface2Key());
				
				if(passedInterfaces.contains(interface1Bean.getId() + "-" + interface2Bean.getId()) || passedInterfaces.contains(interface2Bean.getId() + "-" + interface2Bean.getId()))
					continue;
				passedInterfaces.add(interface1Bean.getId() + "-" + interface2Bean.getId());
				boolean addFlow = true;
				if(notSavedOnly)
				{
					if(UcmdbServiceProvider.getInstance().getNodeInterfaceService().isLambdaClient(interface1Bean.getId()) &&
							UcmdbServiceProvider.getInstance().getNodeInterfaceService().isLambdaLine(interface2Bean.getId()))
						addFlow = false;
					if(UcmdbServiceProvider.getInstance().getNodeInterfaceService().isLambdaClient(interface2Bean.getId()) &&
							UcmdbServiceProvider.getInstance().getNodeInterfaceService().isLambdaLine(interface1Bean.getId()))
						addFlow = false;
					if(!interface1Bean.getBoardId().equals(interface2Bean.getBoardId()))
						addFlow = false;
				}
				if(addFlow)
				{
					SignalFlow signalFlow = new SignalFlow();
					signalFlow.setNodeId(nodeId);
					signalFlow.setInterface1Id(interface1Bean.getKey());
					signalFlow.setInterface2Id(interface2Bean.getKey());
					signalFlow.setDescription(provision.getName());
					result.add(signalFlow);
				}
			}
		}
	}
	
	for (LambdaService lambdaService : UcmdbServiceProvider.getInstance().getLambdaServiceService().findAnyMatching(QLambdaService.lambdaService.versionId.eq(versionId)))
	{
		LinkedList<String> lambdaRoutes = lambdaService.getLambdaRoutes();
		if(!notSavedOnly)
		{
			addServiceLambdasFlow(versionId, nodeId, lambdaRoutes, lambdaService, result);
		}
		if(lambdaService.getStartNodeId().equals(nodeId))
		{
//			LambdaRoute route = getLambdaRoute(versionId, lambdaRoutes.getFirst());
			LambdaRoute route = lambdaRouteService.loadById(lambdaRoutes.getFirst());
			if(lambdaService.getStartInterLine() == null || lambdaService.getStartInterClient() == null)
			{
				if(!notSavedOnly)
				{
					String startKey = lambdaService.getStartInterface();
					String startLine = route.getStartNodeId().equals(nodeId) ? route.getStartLineInterface() : route.getEndLineInterface();
					SignalFlow signalFlow = new SignalFlow();
					signalFlow.setNodeId(nodeId);
					signalFlow.setInterface1Id(startKey);
					signalFlow.setInterface2Id(startLine);
					signalFlow.setDescription(route.getName());
					result.add(signalFlow);
				}
			}
			else
			{
				if(!notSavedOnly)
				{
					String startKey = lambdaService.getStartInterface();
					String startLine = lambdaService.getStartInterLine();
					SignalFlow signalFlow = new SignalFlow();
					signalFlow.setNodeId(nodeId);
					signalFlow.setInterface1Id(startKey);
					signalFlow.setInterface2Id(startLine);
					signalFlow.setDescription(route.getName());
					result.add(signalFlow);
					
					startKey = lambdaService.getStartInterClient();
					startLine = route.getStartLineInterface();
					SignalFlow signalFlow2 = new SignalFlow();
					signalFlow2.setNodeId(nodeId);
					signalFlow2.setInterface1Id(startKey);
					signalFlow2.setInterface2Id(startLine);
					signalFlow2.setDescription(route.getName());
					result.add(signalFlow2);
				}
				
				String startKey = lambdaService.getStartInterLine();
				String startLine = lambdaService.getStartInterClient();
				SignalFlow signalFlow = new SignalFlow();
				signalFlow.setNodeId(nodeId);
				signalFlow.setInterface1Id(startKey);
				signalFlow.setInterface2Id(startLine);
				signalFlow.setDescription(route.getName());
				result.add(signalFlow);
			}
			
		}
		if(lambdaService.getEndNodeId().equals(nodeId))
		{
//			LambdaRoute route = getLambdaRoute(versionId, lambdaRoutes.getLast());
			LambdaRoute route = lambdaRouteService.loadById(lambdaRoutes.getLast());
			if(lambdaService.getEndInterLine() == null || lambdaService.getEndInterClient() == null)
			{
				if(!notSavedOnly)
				{
					String endKey = lambdaService.getEndInterface();
					String endLine = route.getEndNodeId().equals(nodeId) ? route.getEndLineInterface() : route.getStartLineInterface();
					SignalFlow signalFlow = new SignalFlow();
					signalFlow.setNodeId(nodeId);
					signalFlow.setInterface1Id(endKey);
					signalFlow.setInterface2Id(endLine);
					signalFlow.setDescription(route.getName());
					result.add(signalFlow);
				}
			}
			else
			{
				if(!notSavedOnly)
				{
					String startKey = lambdaService.getEndInterface();
					String startLine = lambdaService.getEndInterLine();
					SignalFlow signalFlow = new SignalFlow();
					signalFlow.setNodeId(nodeId);
					signalFlow.setInterface1Id(startKey);
					signalFlow.setInterface2Id(startLine);
					signalFlow.setDescription(route.getName());
					result.add(signalFlow);
					
					startKey = lambdaService.getEndInterClient();
					startLine = route.getEndLineInterface();
					SignalFlow signalFlow2 = new SignalFlow();
					signalFlow2.setNodeId(nodeId);
					signalFlow2.setInterface1Id(startKey);
					signalFlow2.setInterface2Id(startLine);
					signalFlow2.setDescription(route.getName());
					result.add(signalFlow2);
				}
				
				String startKey = lambdaService.getEndInterLine();
				String startLine = lambdaService.getEndInterClient();
				SignalFlow signalFlow = new SignalFlow();
				signalFlow.setNodeId(nodeId);
				signalFlow.setInterface1Id(startKey);
				signalFlow.setInterface2Id(startLine);
				signalFlow.setDescription(route.getName());
				result.add(signalFlow);
			}
		}
	}
	
	return result;
}

private void addServiceLambdasFlow(String versionId, String nodeId, LinkedList<String> lambdaRoutes, LambdaService lambdaService, Collection<SignalFlow> result) {
	LambdaRoute lastLambda = null;
	String lastNodeId = lambdaService.getStartNodeId();
	for (String lambdaId : lambdaRoutes)
	{
//		LambdaRoute route = getLambdaRoute(versionId, lambdaId);
		LambdaRoute route = UcmdbServiceProvider.getInstance().getLambdaRouteService().loadById(lambdaId);
		if(lastLambda != null)
		{
			String interface1 = lastLambda.getStartNodeId().equals(lastNodeId) ? lastLambda.getStartLineInterface() : lastLambda.getEndLineInterface();
			String interface2 = route.getStartNodeId().equals(lastNodeId) ? route.getStartLineInterface() : route.getEndLineInterface();
			SignalFlow signalFlow = new SignalFlow();
			signalFlow.setNodeId(nodeId);
			signalFlow.setInterface1Id(interface1);
			signalFlow.setInterface2Id(interface2);
			signalFlow.setDescription(lambdaService.getName());
			result.add(signalFlow);
		}
		lastLambda = route;
		if(lastLambda.getStartNodeId().equals(lastNodeId))
			lastNodeId = lastLambda.getStartNodeId();
		else
			lastNodeId = lastLambda.getEndNodeId();
	}
}

public Map<String, List<SignalFlow>> getInterfacesSignalFlow(Wdm wdm, Map<String, SignalFlow> wdmFlows) {
	
	Collection<NodeInterface> wdmInterfaces = nodeInterfaceService.findByTelecomNodeIdAndVersionId(wdm.getID_NPT(), wdm.getVersionId());
	
	// map of interface key with corresponding signal flows
	Map<String, List<SignalFlow>> interfacesSignalFlows = new HashMap<String, List<SignalFlow>>();
	
	for (SignalFlow flow : wdmFlows.values())
	{
		NodeInterface interface1 = null;
		NodeInterface interface2 = null;
		
		// get the NodeInterfaceBean 1&2 for signal flow
		for (NodeInterface port : wdmInterfaces)
		{
			if(flow.getInterface1Id().equals(port.getId()) && interface1 == null)
				interface1 = port;
			
			else if(flow.getInterface2Id().equals(port.getId()) && interface2 == null)
				interface2 = port;
			
			if(interface1 != null && interface2 != null)
				break;
		}
		
		// if interface1 and interface2 are found and are on different boards: add signal flow from board to another one.
		if(interface1 != null && interface2 != null && (interface1.getNodeBoardId() != interface2.getNodeBoardId()))
		{
			// add the signal flow to the first interface
			List<SignalFlow> port1SignalFlows = interfacesSignalFlows.get(nodeInterfaceService.getKey(interface1));
			
			if(port1SignalFlows == null)
			{
				port1SignalFlows = new ArrayList<SignalFlow>();
				interfacesSignalFlows.put(nodeInterfaceService.getKey(interface1), port1SignalFlows);
			}
			
			port1SignalFlows.add(flow);
			
			// add the signal flow to the second interface
			List<SignalFlow> port2SignalFlows = interfacesSignalFlows.get(nodeInterfaceService.getKey(interface2));
			
			if(port2SignalFlows == null)
			{
				port2SignalFlows = new ArrayList<SignalFlow>();
				interfacesSignalFlows.put(nodeInterfaceService.getKey(interface2), port2SignalFlows);
			}
			
			port2SignalFlows.add(flow);
		}
	}
	
	return interfacesSignalFlows;
}


private boolean checkClientLineSFOnDifferentBoard(NodeInterface nodeInterface1, NodeInterface nodeInterface2, Map<String, List<SignalFlow>> interfacesSignalFlows,
        Wdm telNode, StringBuffer sb) {
	
	NodeBoard board1 = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterface1.getNodeBoardId());
	NodeBoard board2 = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterface2.getNodeBoardId());
	
	BoardType type1 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(board1.getBoardTypeCode()); 
	BoardType type2 = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(board2.getBoardTypeCode()); 
	
//	Collection<BoardBean> boardsBean = getPhyInfoService().getBoards(telNode);
	List<NodeBoard> boardsBean = UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardsByNodeId(telNode.getID_NPT(), telNode.getVersionId());
	
	boolean hasCrossConnectRole = false;
	for (NodeBoard boardBean : boardsBean)
	{
		BoardType type = UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(boardBean.getBoardTypeCode()); 
//		if(boardBean.getLogicalRole() == BoardLogicalRole.CrossConnect)
		if (type.getDtype().equals(DTypeBoardType.CrossConnectBoardType))
		{
			hasCrossConnectRole = true;
		}
	}
	
//	if(((board1.isTributary() && board2.isLine()) || (board1.isLine() && board2.isTributary())) && hasCrossConnectRole)
//		return true;
	
	if ((type1.getDtype().equals(DTypeBoardType.TributaryBoardType) && type2.getDtype().equals(DTypeBoardType.LineBoardType))
			|| type2.getDtype().equals(DTypeBoardType.TributaryBoardType) && type1.getDtype().equals(DTypeBoardType.LineBoardType) && hasCrossConnectRole)
	
	if(board1.getMergedBoardId() != null && board2.getMergedBoardId() != null)
		if((board1.getMergedBoardId().equals(board2.getId()) && board2.getMergedBoardId().equals(board1.getId())))
			return true;
	
	return false;
}

	private boolean isSignalFlowExist(List<SignalFlow> flows, NodeInterface interface1, NodeInterface interface2, String versionId) {
	
	//	VersionService versionService = NepServices.getVersionService();
		
		if(interface1.getId() != null && interface2.getId() != null)
		{
			for (SignalFlow flow : flows)
			{
	//			NodeInterfaceBean i1 = versionService.getNodeInterfaceBean(versionId,flow.getInterface1Id());
	//			NodeInterfaceBean i2 = versionService.getNodeInterfaceBean(versionId,flow.getInterface2Id());
				String i1 = flow.getInterface1Id();
				String i2 = flow.getInterface2Id();
				
				if(i1 != null && i2 != null)
				{
					if((i1.equals(interface1.getId()) && i2.equals(interface2.getId())) || ((i1.equals(interface2.getId()) && i2.equals(interface1.getId()))))
						return true;
				}
			}
		}
		
		return false;
	}

	private Map<String, SignalFlowPossibility> fillPossibilities(NodeInterface nodeInterfaceBean) {
	
//		if(nodeInterfaceBean != null)
//		{
//			String familyId = null;
//			
//			NodeBoard board = UcmdbServiceProvider.getInstance().getNodeBoardService().loadById(nodeInterfaceBean.getNodeBoardId());
//			
//			if(board != null)
//			{
//				BoardType type = board.getBoardTypeCode();
//				
//				if(type != null)
//				{
//					familyId = type.getFamilyId();
//					
//					if(familyId != null)
//					{
//						NodeInterfaceType interfaceType = nodeInterfaceBean.getInterfaceType();
//						
//						if(interfaceType != null)
//						{
//							PortType portType = interfaceType.getPortType();
//							
//							if(portType != null)
//								return networkService.getSignalFlowPossibilityByNodeInterface(portType, familyId);
//						}
//					}
//				}
//			}
//		}
		return null;
	}

}
