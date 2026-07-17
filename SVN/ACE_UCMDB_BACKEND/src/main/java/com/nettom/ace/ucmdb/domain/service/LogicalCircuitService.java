package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.TunnelWithoutPhysicalDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceTypeForCircuit;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.common.customer.Customer;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.ELineLogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalHop;
import com.nettom.ace.ucmdb.domain.model.logicalCircuit.QLogicalCircuit;
import com.nettom.ace.ucmdb.domain.model.network.Affinity;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvLogicalInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.version.LogicalCircuitRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class LogicalCircuitService extends UcmdbGenericEntityService<LogicalCircuit, String, LogicalCircuitRepository> {

	@Autowired
	private AffinityService affinityService;
	public Integer countByStartNodeIdOrEndNodeIdAndVersionId(String startNodeId, String endNodeId, String versionId) {
		return getRepository().countByStartNodeIdOrEndNodeIdAndVersionId(startNodeId, endNodeId, versionId);
	}

	public List<LogicalCircuit> findByStartNodeIdAndEndNodeIdAndVersionId(String startNodeId, String endNodeI,
			String versionId) {
		return getRepository().findByStartNodeIdAndEndNodeIdAndVersionId(startNodeId, endNodeI, versionId);
	}

	public void deleteRelatedLogicalCircuits(String nodeId, String versionId) throws UcmdbException {
		List<LogicalCircuit> circuits = findByStartNodeIdAndEndNodeIdAndVersionId(nodeId, nodeId, versionId);

		for (LogicalCircuit circuit : circuits) {
			if (circuit.getProtectedCircuitId() == null)
				deleteLogicalCircuit(circuit.getId(), false, false, versionId);
		}
	}

	public void deleteLogicalCircuit(String circuitId, boolean deleteTraffics, boolean deleteAssociatedVlans,
			String versionId) throws UcmdbException {

		LogicalCircuit logicalCircuit = findByVersionIdAndCircuitId(versionId, circuitId);

		checkDeleteLogicalCircuit(logicalCircuit, false, versionId);

		boolean isProtectionTunnel = false;
		String mainTunnelId = logicalCircuit.getId();
		if (logicalCircuit.getProtectedCircuitId() != null) {
			isProtectionTunnel = true;
			mainTunnelId = logicalCircuit.getProtectedCircuitId();
		}

		// To be completed later
	}

	public Map<String, List<Object>> checkDeleteLogicalCircuit(LogicalCircuit logicalCircuit, boolean withTrafficCheck, String versionId) throws UcmdbException {
		
		//VersionService versionService = NepServices.getVersionService();
		//Object=> ValidationErrorResult
		Map<String, List<Object>> problems = new LinkedHashMap<String, List<Object>>();
		// Tobe completed later
		return problems;
		
	}
	private LogicalCircuit findByVersionIdAndCircuitId(String versionId, String circuitId) {
		return getRepository().findByVersionIdAndId(versionId, circuitId);
	}


	public void deleteLogicalCircuitForInterface(String versionId, String interfaceId)
	{
		if(interfaceId == null)
			return;
		
		List<LogicalCircuit> list = findByStartNodeIdAndEndNodeIdAndVersionId(versionId, interfaceId,interfaceId);
		if(list == null || list.isEmpty())
			return;
		List<LogicalCircuit> circuits = new ArrayList<LogicalCircuit>(list);
		if(circuits != null)
		{
			for(LogicalCircuit oCircuit : circuits)
	            try
                {
	                deleteLogicalCircuit(oCircuit.getId(), true, false, versionId);
                }
                catch(UcmdbException e)
                {
                	getLogger().error(e.getMessage());
                	
                }
		}
	}

	public Collection<LogicalCircuit> getLogicalCircuitsPassingByNodeId(String versionId, String nodeId) {
 		return getRepository().getLogicalCircuitsPassingByNodeId(nodeId,versionId);
	}
	
	public List<TunnelWithoutPhysicalDto> fillLogicalCircuitRowWithoutPhysical(String versionId) {
		List<TunnelWithoutPhysicalDto> data = new ArrayList<TunnelWithoutPhysicalDto>();
		for (LogicalCircuit logicalCircuit : findByVersionId(versionId))
		{
			for (LogicalHop hop : UcmdbServiceProvider.getInstance().getLogicalHopService().findByLogicalCircuitId(logicalCircuit.getId()))
			{
				data.add(fillLogicalHopData(logicalCircuit, hop, versionId));
			}
		}
		
		return data;
	}
	
	private List<LogicalCircuit> findByVersionId(String versionId) {
		return getJPAQueryFactory().selectFrom(QLogicalCircuit.logicalCircuit)
				.where(QLogicalCircuit.logicalCircuit.versionId.eq(versionId)).fetch();
	}

	private TunnelWithoutPhysicalDto fillLogicalHopData(LogicalCircuit logicalCircuit, LogicalHop logicalHop, String versionId) {
		TunnelWithoutPhysicalDto data = new TunnelWithoutPhysicalDto();
		String protectionIdentifier = "";
		if(logicalCircuit.getProtectedCircuitId() != null)
		{
			LogicalCircuit protectionCircuit = getRepository().findById(logicalCircuit.getProtectedCircuitId()).orElse(null);
			protectionIdentifier = protectionCircuit == null ? "" : protectionCircuit.getIdentifier();
		}
		InvNodeInterface interface1 = null, interface2 = null;
		AbstractInterface logicalInterface1 = null;
		AbstractInterface logicalInterface2 = null;
		SubInterface subInterface1 = null, subInterface2 = null;
		String site1Name = "", site2Name = "", node1Name = "", node2Name = "", node1Type = "", node2Type = "", interface1Name = "", interface2Name = "", subinterfaceIndex1 = "", subinterfaceIndex2 = "";
		
		InvNode node1 = versionService.findByNodeIdAndNodeTypeAndVersionId(logicalHop.getNode1Id(), logicalHop.getNode1Type(), versionId);
		InvNode node2 = versionService.findByNodeIdAndNodeTypeAndVersionId(logicalHop.getNode2Id(), logicalHop.getNode2Type(), versionId);
		Customer customer=null;
		CircuitType serviceType=null;
		String siteComment=null;
		
		if(node1 != null)
		{
			site1Name = node1.getSiteObjectId();
			node1Name = node1.getName();
			node1Type = logicalHop.getNode1Type().toString();
		}
		
		if(node2 != null)
		{
			site2Name = node2.getSiteObjectId();
			node2Name = node2.getName();
			node2Type = logicalHop.getNode2Type().toString();
		}
		
		if(InterfaceTypeForCircuit.PHYSICALINTERFACE.equals(logicalHop.getInterface1Type()))
		{
//			interface1 = versionService.getNodeInterfaceBean(versionId,logicalHop.getInterface1Id());
			interface1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(logicalHop.getInterface1Id());
			interface1Name = interface1.getPortCaption();
		}
		if(InterfaceTypeForCircuit.PHYSICALINTERFACE.equals(logicalHop.getInterface2Type()))
		{
			interface2 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(logicalHop.getInterface2Id());
			interface2Name = interface2.getPortCaption();
		}
		
		if(InterfaceTypeForCircuit.LOGICALINTERFACE.equals(logicalHop.getInterface1Type()))
		{
//			logicalInterface1 = versionService.getLogicalInterfaceById(versionId,logicalHop.getInterface1Id());
			logicalInterface1 = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().loadById(logicalHop.getInterface1Id());
			interface1Name = logicalInterface1.getInterfaceName();
		}
		if(InterfaceTypeForCircuit.LOGICALINTERFACE.equals(logicalHop.getInterface2Type()))
		{
			logicalInterface2 = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().loadById(logicalHop.getInterface2Id());
			interface2Name = logicalInterface2.getInterfaceName();
		}
		
		if(InterfaceTypeForCircuit.MANAGEMENTINTERFACE.equals(logicalHop.getInterface1Type()))
		{
//			logicalInterface1 = versionService.getVirtualInterfaceById(versionId,logicalHop.getInterface1Id());
			logicalInterface1 = UcmdbServiceProvider.getInstance().getVirtualInterfaceService().loadById(logicalHop.getInterface1Id());
			interface1Name = logicalInterface1.getInterfaceName();
		}
		if(InterfaceTypeForCircuit.MANAGEMENTINTERFACE.equals(logicalHop.getInterface2Type()))
		{
			logicalInterface2 =  UcmdbServiceProvider.getInstance().getVirtualInterfaceService().loadById(logicalHop.getInterface2Id());
			interface2Name = logicalInterface2.getInterfaceName();
		}
		
		if(InterfaceTypeForCircuit.SUBINTERFACE.equals(logicalHop.getInterface1Type()))
		{
//			subInterface1 = subinterfacesMap.get(logicalHop.getInterface1Id());
			subInterface1 = UcmdbServiceProvider.getInstance().getSubInterfaceService().getRepository().findById(logicalHop.getInterface1Id()).orElse(null);
			if(subInterface1 != null && !subInterface1.isSecondaryIp())
			{
//				interface1 = versionService.getNodeInterfaceBean(versionId,subInterface1.getNodeInterfaceId());
				interface1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(subInterface1.getNodeInterfaceId());
				interface1Name = interface1.getPortCaption();
				subinterfaceIndex1 = subInterface1.getIndex() + "";
			}
			else
			{
				interface1 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().getRepository().findById(subInterface1.getNodeInterfaceId()).orElse(null);
				if(interface1 == null)
				{
					logicalInterface1 = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().loadById(subInterface1.getNodeInterfaceId());
					interface1Name = logicalInterface1.getInterfaceName();
				}
				else
					interface1Name = interface1.getPortCaption();
				subinterfaceIndex1 = "IP Secondary";
			}
		}
		if(InterfaceTypeForCircuit.SUBINTERFACE.equals(logicalHop.getInterface2Type()))
		{
			subInterface2 = UcmdbServiceProvider.getInstance().getSubInterfaceService().getRepository().findById(logicalHop.getInterface2Id()).orElse(null);
			if(subInterface2 != null && !subInterface2.isSecondaryIp())
			{
				interface2 = UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().loadById(subInterface2.getNodeInterfaceId());
				interface2Name = interface2.getPortCaption();
				subinterfaceIndex2 = subInterface2.getIndex() + "";
			}
			else
			{
				interface2 =  UcmdbServiceProvider.getInstance().getInvNodeInterfaceService().getRepository().findById(subInterface2.getNodeInterfaceId()).orElse(null);
				if(interface2 == null)
				{
					logicalInterface2 = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().loadById(subInterface2.getNodeInterfaceId());
					interface2Name = logicalInterface2.getInterfaceName();
				}
				else
					interface2Name = interface2.getPortCaption();
				subinterfaceIndex2 = "IP Secondary";
			}
		};
		if(logicalCircuit instanceof ELineLogicalCircuit){
			ELineLogicalCircuit eLineLogicalCircuit=(ELineLogicalCircuit)logicalCircuit;
			if(eLineLogicalCircuit.getCustomerId()!=null){
				customer = UcmdbServiceProvider.getInstance().getCustomerService().getRepository().findById(eLineLogicalCircuit.getCustomerId()).orElse(null);
//				customer=customerByIds.get(eLineLogicalCircuit.getCustomerId());
			}
			if(eLineLogicalCircuit.getServiceTypeId()!=null){
				serviceType = UcmdbServiceProvider.getInstance().getCircuitTypeServices().getRepository().findById(eLineLogicalCircuit.getServiceTypeId()).orElse(null);
//				serviceType=serviceTypesById.get(eLineLogicalCircuit.getServiceTypeId());
			}
			siteComment=eLineLogicalCircuit.getSiteComment();
		}
		
		Affinity affinity = logicalCircuit.getAffinity() != null ? affinityService.getRepository().findById(logicalCircuit.getAffinity()).orElse(null) : null;
		
		data.setLogicalCircuitName(logicalCircuit.getName());
		data.setLogicalHopSequence(logicalHop.getSequence());
		data.setNode1Name(node1Name);
		data.setNode2Name(node2Name);
		data.setNode1Type(node1Type);
		data.setNode2Type(node2Type);
		data.setSite1Name(site1Name);
		data.setSite2Name(site2Name);
		data.setInterface1Name(interface1Name);
		data.setInterface2Name(interface2Name);
		data.setSubinterfaceIndex1(subinterfaceIndex1);
		data.setSubinterfaceIndex2(subinterfaceIndex2);
		data.setTribDetails(logicalHop.getTribDetails());
		data.setLogicalCircuitIdentifier(logicalCircuit.getIdentifier());
		data.setLogicalCircuitDescription(logicalCircuit.getDescription());
		data.setTrafficType(logicalCircuit.getTrafficType() == null || logicalCircuit.getTrafficType() == TrafficType.UNKNOWN ? "" : logicalCircuit.getTrafficType().toString());
		data.setTrafficLoad(String.valueOf(logicalCircuit.getTrafficLoad()));
		data.setProtectionIdentifier(protectionIdentifier);
		data.setAffinityId(affinity != null ? affinity.getAffinityId() : null);
		data.setAffinityName(affinity != null ? affinity.getName() : null);
		data.setCustomerName(customer != null ? customer.getCustomerName() : "");
		data.setServiceTypeName(serviceType != null ? serviceType.getName() : "");
		data.setSiteComment(siteComment != null ? siteComment.toString() : "");
		return data;
//		list.add(objects);
	}
	
//	private Object fillLogicalCircuitRowWithPhysical(Collection<LogicalCircuit> circuits, String versionId) {
//
//		List<Object[]> list = new ArrayList<Object[]>();
////		DetailRouteModel detailRouteModel = null;
//		Object[] columns = null;
////		RoutingGraph routingGraph = possibleRouteService.fillRoutingGraphForLogicalCircuit(versionId);
////		RoutingDataManager routingDataManager = new RoutingDataManager(routingGraph, PossibleNodeType.Router, TrafficUtils.tsTrafficForE1);
////		IsisRouteProtocol isisRouteProtocol = new IsisRouteProtocol(routingDataManager);
////		Map<String, Route> routesByNodesAndInterfacesMap = new HashMap<String, Route>();
////		Map<String, SubInterface> subinterfacesMap = VersionUtil.toSubInterfaceMap(versionService.getSubinterfaces(versionId));
////		VersionService versnioService = NepServices.getVersionService();
//		for (LogicalCircuit logicalCircuit : circuits)
//		{
//			detailRouteModel = possibleRouteManager.getDetailRouteForLogicalCircuit(logicalCircuit, true, isisRouteProtocol, routesByNodesAndInterfacesMap, subinterfacesMap, versionId,null);
//			
//		}
//		return null;
//	}
	
//	public Object getDetailRouteForLogicalCircuit(LogicalCircuit logicalCircuit, boolean withReport, boolean checkExistingConnectivity, IsisRouteProtocol isisRouteProtocol, Map<String, Route> routesByNodesAndInterfacesMap,
//	        Map<String, SubInterface> subinterfacesMap, String versionId, List<Customer> customers) throws UcmdbException {
//		
//		List<Object[]> reportList = new ArrayList<Object[]>();
//		VersionService versionService = NepServices.getVersionService();
//		ReportTableModel reportTableModel = null;
//		DetailRouteModel detailRouteModel = null;
//		Map <String, Customer> customerByIds = new HashMap<>();
//		Map<String,AbstractCircuitType>serviceTypesById = new HashMap<>();
//		
//        try {
//        	if(customers==null)
//    		{
//    			customers=NepServices.getCustomerRelationService().getAllCustomers() ;
//    		}
//        	customerByIds = Customer.getCustomersById(customers);
//        	serviceTypesById=AbstractCircuitType.getAbstractCircuitTypeById(networkService.getCircuitType());
//		} catch (Exception e) {
//			customerByIds=new HashMap<String, Customer>();
//			serviceTypesById=new  HashMap<String, AbstractCircuitType>();
//			log.error("Error while loading Elines Customers/serviceTypesById "+e.getMessage());
//		}
//		if(logicalCircuit == null)
//			throw new NptException(I18nManager.getText("exception.logicalCircuit.notFound"));
//		
//		if(checkExistingConnectivity)
//		{
//			if(logicalCircuit.getId() != null)
//    		{
//    			detailRouteModel = versionService.getLogicalCircuitConnectivity(versionId,logicalCircuit.getId());
//    			if(detailRouteModel != null)
//    			{
//    				if(withReport)
//    				{
//    					for(int key : detailRouteModel.getTrLinksDetails().keySet())
//    					{
//    						Collection<DetailTrLink> links = detailRouteModel.getTrLinksDetails().get(key);
//    						int sequence = key + 1;
//    						for(DetailTrLink oLink : links)
//    						{
//    							reportList.add(buildLineReport(sequence, oLink, versionId, versionService));
//    						}
//    					}
//    					reportTableModel = buildCircuitReport(logicalCircuit, detailRouteModel.getTrLinksDetails(), reportList,customerByIds,serviceTypesById);
//    					detailRouteModel.setReportTableModel(reportTableModel);
//    				}
//    				return detailRouteModel;
//    			}
//    		}
//		}
//		detailRouteModel = new DetailRouteModel(null, reportTableModel);
//		
//		RoutingNetwork routingNetwork = trafficManager.getNetworkGraphManager().getRoutingNetwork(versionId);
//		Map<String, Site> routeSitesTreeMap = new HashMap<String, Site>();
//		if(subinterfacesMap == null)
//			subinterfacesMap = VersionUtil.toSubInterfaceMap(versionService.getSubinterfaces(versionId));
//		
//		
//		Map<Integer, List<DetailTrLink>> map = new TreeMap<Integer, List<DetailTrLink>>();
//		int i = 0;
//		if(logicalCircuit.getLogicalHops() != null && logicalCircuit.getLogicalHops().size() > 0)
//		{
//			for (LogicalHop logicalHop : logicalCircuit.getLogicalHops())
//			{
//				TelecomNodeBean<?> node1 = versionService.getTelecomNode(versionId,logicalHop.getNode1Id());
//				TelecomNodeBean<?> node2 = versionService.getTelecomNode(versionId,logicalHop.getNode2Id());
//				
//				
//				if(node1 == null || node2 == null)
//					throw new NptException(I18nManager.getText("exception.node.notFound"));
//				NodeInterfaceBean interface1 = null, interface2 = null;
//				AbstractInterface logicalInterface1 = null, logicalInterface2 = null;
//				SubInterface subInterface1 = null, subInterface2 = null;
//				if(InterfaceTypeForCircuit.PHYSICALINTERFACE.equals(logicalHop.getInterface1Type()))
//					interface1 = versionService.getNodeInterfaceBean(versionId,logicalHop.getInterface1Id());
//				if(InterfaceTypeForCircuit.PHYSICALINTERFACE.equals(logicalHop.getInterface2Type()))
//					interface2 = versionService.getNodeInterfaceBean(versionId,logicalHop.getInterface2Id());
//				
//				if(InterfaceTypeForCircuit.LOGICALINTERFACE.equals(logicalHop.getInterface1Type()))
//					logicalInterface1 = versionService.getLogicalInterfaceById(versionId,logicalHop.getInterface1Id());
//				if(InterfaceTypeForCircuit.LOGICALINTERFACE.equals(logicalHop.getInterface2Type()))
//					logicalInterface2 = versionService.getLogicalInterfaceById(versionId,logicalHop.getInterface2Id());
//				
//				if(InterfaceTypeForCircuit.MANAGEMENTINTERFACE.equals(logicalHop.getInterface1Type()))
//					logicalInterface1 = versionService.getVirtualInterfaceById(versionId,logicalHop.getInterface1Id());
//				if(InterfaceTypeForCircuit.MANAGEMENTINTERFACE.equals(logicalHop.getInterface2Type()))
//					logicalInterface2 = versionService.getVirtualInterfaceById(versionId,logicalHop.getInterface2Id());
//				
//				if(InterfaceTypeForCircuit.SUBINTERFACE.equals(logicalHop.getInterface1Type()))
//				{
//					subInterface1 = subinterfacesMap.get(logicalHop.getInterface1Id());
//					if(subInterface1 != null && !subInterface1.isSecondaryIp())
//					{
//						interface1 = versionService.getNodeInterfaceBean(versionId,subInterface1.getNodeInterfaceId());
//					}
//					else
//					{
//						interface1 = versionService.getNodeInterfaceBean(versionId,subInterface1.getNodeInterfaceId());
//						if(interface1 == null)
//							logicalInterface1 = versionService.getLogicalInterfaceById(versionId,subInterface1.getNodeInterfaceId());
//					}
//				}
//				if(InterfaceTypeForCircuit.SUBINTERFACE.equals(logicalHop.getInterface2Type()))
//				{
//					subInterface2 = subinterfacesMap.get(logicalHop.getInterface2Id());
//					if(subInterface2 != null && !subInterface2.isSecondaryIp())
//					{
//						interface2 = versionService.getNodeInterfaceBean(versionId,subInterface2.getNodeInterfaceId());
//					}
//					else
//					{
//						interface2 = versionService.getNodeInterfaceBean(versionId,subInterface2.getNodeInterfaceId());
//						if(interface2 == null)
//							logicalInterface2 = versionService.getLogicalInterfaceById(versionId,subInterface2.getNodeInterfaceId());
//					}
//				}
//				List<DetailTrLink> details = new ArrayList<DetailTrLink>();
//				if(interface1 != null && interface2 != null)
//					details = findConnectivityBetweenPhysicalInterfaces(interface1.getID_NPT(), interface2.getID_NPT(), subInterface1, subInterface2, reportList, routingNetwork, routeSitesTreeMap,
//					        logicalHop.getSequence(), isisRouteProtocol, routesByNodesAndInterfacesMap, versionId);
//				else if(logicalInterface1 != null && logicalInterface2 != null)
//					details = findConnectivityBetweenLogicalInterfaces(logicalInterface1, logicalInterface2, subInterface1, subInterface2, reportList, routingNetwork, routeSitesTreeMap,
//					        logicalHop.getSequence(), isisRouteProtocol, routesByNodesAndInterfacesMap, versionId);
//				else if(logicalInterface1 != null && interface2 != null)
//					details = findConnectivityBetweenLogicalAndPhysInterfaces(logicalInterface1, null, subInterface1, subInterface2, null, interface2, reportList, routingNetwork, routeSitesTreeMap,
//					        logicalHop.getSequence(), isisRouteProtocol, routesByNodesAndInterfacesMap, versionId);
//				else if(interface1 != null && logicalInterface2 != null)
//					details = findConnectivityBetweenLogicalAndPhysInterfaces(null, logicalInterface2, subInterface1, subInterface2, interface1, null, reportList, routingNetwork, routeSitesTreeMap,
//					        logicalHop.getSequence(), isisRouteProtocol, routesByNodesAndInterfacesMap, versionId);
//				map.put(i, details);
//				i++;
//			}
//		}
//		if(withReport)
//		{
//			reportTableModel = buildCircuitReport(logicalCircuit, map, reportList,customerByIds,serviceTypesById);
//		}
//		detailRouteModel.getTrLinksDetails().putAll(map);
//		detailRouteModel.setReportTableModel(reportTableModel);
//		
//		return detailRouteModel;
//	}
//	
	
	
}
