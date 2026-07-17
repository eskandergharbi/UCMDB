package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.TrafficManagerDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.NodeBTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimTrafficNode;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.TransmissionArchitecture;
import com.nettom.ace.ucmdb.domain.model.network.Circuit;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.model.network.Level1Link;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.gsm.BtsPiece;
import com.nettom.ace.ucmdb.domain.model.network.gsm.MfsPiece;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VlanInterface;
import com.nettom.ace.ucmdb.domain.model.utils.VlanUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.service.view.InvPiecesService;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
public class TrafficManager {
	@Autowired
	private VersionService versionService;
	
	@Autowired
	private InvPiecesService invPiecesService;
	@ToBeImplemented
	public void checkDeleteRoute(NepObject entity, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public void deleteRoute(String id, PossibleNodeType bts, String versionId) {
		// TODO Auto-generated method stub

	}

	@ToBeImplemented
	public void redimensionNodes(Set<String> nodes, String versionId) {
		// TODO Auto-generated method stub
	}
	@ToBeImplemented
	public void deleteTrafficRow(InvNode invNode,String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public void processAfterDimension(InvNode invNode,String versionId) {
		// TODO Auto-generated method stub

	}
	
	@ToBeImplemented
	public void processAfterDimension(TrafficManagerDto trafficManagerDto,String versionId) {
		// TODO Auto-generated method stub

	}
	
	
	@ToBeImplemented
	public List<TelecomNodeBean> getDownstramNodes(Node piece,String versionId) {
		// TODO Auto-generated method stub
		return Collections.emptyList();
	}
//	@ToBeImplemented
//	public void deleteTrafficForNodes(List<InvNode> nodesToDeleteRoute, String versionId) throws UcmdbException{
//		// TODO Auto-generated method stub
//
//	}
	
	@ToBeImplemented
	public void deleteTrafficForNodes(Object nodesToDeleteRoute, String versionId) throws UcmdbException{
		// TODO Auto-generated method stub
		// Change Object type for nodestodeletedRoute when implemented

	}
	
	@ToBeImplemented
	public void deleteCircuitTraffic(String id, boolean isUnAssign, String versionId) throws UcmdbException{
		
	}

	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on traffic ")
	public List<TelecomNodeBean<?>> getNodesPassingByTrLink(TransmissionLink trLink) {

		List<TelecomNodeBean<?>> results = new ArrayList<TelecomNodeBean<?>>();

		/*	if(trLink.getTrafficUnitTreeMap() != null && trLink.getTrafficUnitTreeMap().size() != 0)
		{
			String versionId = trLink.getVersion();
			VersionService versionService = NepServices.getVersionService();

			// Delete the route
			Collection<DimNode> nodes = getTrafficNodesPassByTransmissionLink(trLink.getID_NPT(), trLink.getVersion());

			for (DimNode dimNode : nodes)
			{
				TelecomNodeBean node = (TelecomNodeBean) versionService.getIMTTypedObject(versionId,dimNode.getId(), TelecomNodeBean.class);
				results.add(node);
			}
		}*/

		return results;
	}
	public void deleteLevel1Link(Node node, String versionId) {
		// TODO Auto-generated method stub

	}

	@ToBeImplemented
	public void renameTrafficUnitForNode(String nodeId, String oldName, String newName, String versionId, boolean isDestination) {

	}
	@ToBeImplemented
	public String getParentId(String id_NPT, String versionId) {
		//TO BE IMPLEMENTED LATER // TODO Auto-generated method stub
		return null;
	}
	@ToBeImplemented
	public void deleteRoute(TelecomNodeBean nodet, String parentId, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public void updateNodeBTransmissionTechnology(String id_NPT, NodeBTransmissionTechnology oldTrTechno,
			NodeBTransmissionTechnology newTrTechno, TransmissionArchitecture newTrArch, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented
	public void editRoutePieces(TelecomNodeBean iduBean) {
		// fr idu cases
		/*
		 * Iterator<IduPiece> iduiter = iduBean.getPieces().iterator(); while
		 * (iduiter.hasNext()) { IduPiece idupiece = iduiter.next(); if(idupiece !=
		 * null) { String pieceObjId = idupiece.getObjectId() != null ?
		 * idupiece.getObjectId().replace(objectid, data[0]) : ""; if(pieceObjId != null
		 * && pieceObjId.length() > 100) { NptException e = new
		 * NptException(UcmdbI18nManager.getText("exception.idu.piece.name.less.characters"))
		 * ; e.setCat(Category.LESS_CHARACTTERS); throw e;
		 *
		 * } String pieceName = idupiece.getName() != null ?
		 * idupiece.getName().replace(name, data[1]) : ""; if(pieceName != null &&
		 * pieceName.length() > 100) { NptException e = new
		 * NptException(UcmdbI18nManager.getText("exception.idu.piece.id.less.characters"));
		 * e.setCat(Category.LESS_CHARACTTERS); throw e;
		 *
		 * } idupiece.setName(pieceName); idupiece.setObjectId(pieceObjId);
		 * VersionUpdateManager.getInstance().addNode(versionId, idupiece); } }
		 */

	}	
	// TODO: not finished, the logic if it is e1 cable is not finished
	// logic related to routing network is not implemented (or maybe should be thrown)
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on RB ")
	public Collection<DimNode> getTrafficNodesPassByTransmissionLink(String linkId,String versionId) {
		List<DimNode> result = new ArrayList<DimNode>();
		TransmissionLinkService trLinkService = UcmdbServiceProvider.getInstance().getTransmissionLinkService();
		TransmissionLink link = trLinkService.loadById(linkId);
		if (link != null) {
			for (Level1Link l1Link :UcmdbServiceProvider.getInstance().getTransmissionLinkService().getLevel1LinksByTrLinkId(versionId, link)) {
				
				List<BtsPiece> btsPieces = UcmdbServiceProvider.getInstance().getBtsPieceService().findByRouteContainingLevel1Link(l1Link.getId());
				for(BtsPiece p: btsPieces) {
					if (shouldAddNode(p, l1Link.getId())) {
						result.add(p);
					}
				}
				
				List<MfsPiece> mfsPieces = UcmdbServiceProvider.getInstance().getMfsPieceService().findByRouteContainingLevel1Link(l1Link.getId());
				for(MfsPiece p: mfsPieces) {
					if (shouldAddNode(p, l1Link.getId())) {
						result.add(p);
					}
				}
				
				List<Circuit> circuit = UcmdbServiceProvider.getInstance().getCircuitService().findByRouteContainingLevel1Link(l1Link.getId());
				for(Circuit p: circuit) {
					if (shouldAddNode(p, l1Link.getId())) {
						result.add(p);
					}
				}
				
				List<CircuitTraffic> circuitTraffic = UcmdbServiceProvider.getInstance().getCircuitTrafficService().findByRouteContainingLevel1Link(l1Link.getId());
				for(Circuit p: circuitTraffic) {
					if (shouldAddNode(p, l1Link.getId())) {
						result.add(p);
					}
				}
//				TelecomNodeBean<?> node1 = versionService.getTelecomNode(versionId, l1Link.getNode1id());
//				if(node1 != null)
//					result.add((DimNode) node1);
//				TelecomNodeBean<?> node2 = versionService.getTelecomNode(versionId, l1Link.getNode2id());
//				if(node2 != null)
//					result.add((DimNode) node2);
			}
//				// find the node on E1 cable, not on level1link
//				if (link.isE1Cable()) {
//					Set<DimNode> e1CableResult = new HashSet<DimNode>();
//					String nodeId = null, inverseNodeId = null;
//					Set<String> l1Links = null;
//
//					// E1 cable can hold only one trafficUnitBean.
//					// In case of E1 cable the trafficUnitTreeMap contains only one entry.
//					// In case of multiple trafficUnitBean this method should throw an Exception.
//					TreeMap<String, TrafficUnit> trafficMap = getTrafficUnitTreeMap(link);
//
//					if (trafficMap.size() != 1) {
//					    throw new UcmdbException("E1 cable must contain exactly one TrafficUnitBean. Found: " + trafficMap.size());
//					}
//
//					Map.Entry<String, TrafficUnit> entry = trafficMap.firstEntry();
//					nodeId = entry.getValue().getNodeId();
//					inverseNodeId = entry.getValue().getInverseNodeId();
//					l1Links = entry.getValue().getSharedL1LinkList();
//
//					if (inverseNodeId != null && nodeId != null) {
//						for (DimNode node : result) {
////							Set<Long> rows = routingNetwork.getTrafficForGroupId(node.getId());
////							if (rows != null) {
////								for (Long rowId : rows) {
////									TrafficCommunicationTableRow row = routingNetwork.getTrafficRow(rowId);
////									if (row != null && row.getPreviousTrafficNode() != null
////											&& row.getNextTrafficNode() != null
////											&& l1Links.containsAll(row.getRouteLinks())) {
////
////										if ((row.getPreviousTrafficNode().getId().equals(nodeId)
////												&& row.getNextTrafficNode().getId().equals(inverseNodeId))
////												|| (row.getPreviousTrafficNode().getId().equals(inverseNodeId)
////														&& row.getNextTrafficNode().getId().equals(nodeId))) {
////
////											e1CableResult.add(node);
////											break;
////										}
////									}
////								}
////							}
//						}
//					}
//					return e1CableResult;
//				}
		}
		return result;
	}
	
	public boolean shouldAddNode(DimTrafficNode trafficNode, String lvl1LinkId) {
		
		String allRouteStr = trafficNode.getRoute();
		
		if(allRouteStr != null)
		{
			if(!allRouteStr.isEmpty())
			{
				String[] routesStr = allRouteStr.split("\\|");
				
				for (int i = 0; i < routesStr.length; i++)
				{
					String oneRouteStr = routesStr[i];
					boolean addRoute = true;
					DimNode node1 = null, node2 = null;
					boolean found = false;
					
					String[] linkIds = oneRouteStr.split(":");
					
					
					for (int f = 0; f< linkIds.length; f++) {
						if(linkIds[f].equals(lvl1LinkId)) 
						{
							found = true;
							break;
						}
					}
					
					if (!found) continue;
					
					for (int j = 0; j < linkIds.length; j++)
					{
						String linkId = linkIds[j];
						
//						DimRouteLink link = routingNetwork.getLevel1LinkById(linkId);
						Level1Link link = UcmdbServiceProvider.getInstance().getLevel1LinkService().getRepository().findById(linkId).orElse(null);
						
						if(link != null)
						{
							if(node2 == null)
							{
								node1 = invPiecesService.getNodeFromNodePiece(link.getNode1id());
								node2 = invPiecesService.getNodeFromNodePiece(link.getNode2id());
							}
							
							else
							{
								node1 = invPiecesService.getNodeFromNodePiece(link.getNode1id());
								
								if(node1 == node2)
									node2 = invPiecesService.getNodeFromNodePiece(link.getNode2id());
								
								else
								{
									node1 = invPiecesService.getNodeFromNodePiece(link.getNode2id());
									node2 = invPiecesService.getNodeFromNodePiece(link.getNode1id());
								}
							}
							
							if(node1 == null || node2 == null)
							{
								addRoute = false;
								break;
							}
							
						}
						
						else
						{
							addRoute = false;
							break;
						}
					}
					if(addRoute)
						return true;
				}
			}
		}

		return false;
	}
	
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on traffic ")
	public Map<String, TrafficUnit>  deleteRoute(String id, String parentId, String versionId) {
		// TODO Auto-generated method stub
		return null;
	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on traffic ")
	public void removeTrafficUnits(String versionId, List<TrafficUnit> trafficToDelete) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on traffic ")
	public void checkTrLinkForCongestion(TransmissionLink trlink) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on traffic ")
	public void checkTrLinkTributaries(TransmissionLink trlink, String versionId) {
		// TODO Auto-generated method stub

	}
	@ToBeImplemented(by = "Nouha",comment = " RB related part, to be done once we work on traffic ")
	public void redimensionTrLinks(List<TransmissionLink> affectedTrLinks, String versionId) throws UcmdbException {
		// TODO Auto-generated method stub

	}
	
	public Float getLinkActualDemand(TransmissionLink transmissionLinkBean, String versionId)
	{
		Float interface1Value = new Float(0);
		if (transmissionLinkBean != null && transmissionLinkBean.getNodeInterface1Id() != null) {
			NodeInterface in = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getRepository().findById(transmissionLinkBean.getNodeInterface1Id()).orElse(null);
			interface1Value = getNodeInterfaceActualDemand(in, versionId);
		}
			

		Float interface2Value =  new Float(0);
		if (transmissionLinkBean != null && transmissionLinkBean.getNodeInterface2Id() != null) {
			NodeInterface in = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getRepository().findById(transmissionLinkBean.getNodeInterface2Id()).orElse(null);
			interface1Value = getNodeInterfaceActualDemand(in, versionId);
		}
			

		Float v = getActualDemandByMinOrMaxOrAvg(interface1Value, interface2Value);
		return v;
	}
	
	public Float getNodeInterfaceActualDemand(NodeInterface nodeInterfaceBean, String versionId)
	{
		Float value = nodeInterfaceBean.getActualDemandsMbps();
		if(value == null)
		{
			String portChannelId = nodeInterfaceBean.getPortChannelId();
			if(portChannelId != null)
			{
				LogicalInterface oLogicalInterface = UcmdbServiceProvider.getInstance().getLogicalInterfaceService().getRepository().findById(portChannelId).orElse(null);
				if(oLogicalInterface != null)
				{
					value = oLogicalInterface.getActualDemandsMbps();
				}
			}
		}
		if(value == null)
		{
			List<String> vlanIds = new ArrayList<String>();
			String vlanId = nodeInterfaceBean.getVlanId();
			if(vlanId != null)
			{
				vlanIds.add(vlanId);
			}
			vlanId = nodeInterfaceBean.getVlanSetTrunk();
			if(vlanId != null)
			{
				vlanIds.addAll(getVLanIdAndValnIdRangeTrunk(vlanId));
			}
			
			List<LogicalInterface> logicalInterfaces = UcmdbServiceProvider.getInstance().getVersionService().getLogicalInterfacesByNodeId(versionId,nodeInterfaceBean.getNodeId());
			for(LogicalInterface oLogicalInterface : logicalInterfaces)
			{
				if(oLogicalInterface instanceof VlanInterface)
				{
					if(vlanIds.contains(oLogicalInterface.getVlanId()) && oLogicalInterface.getActualDemandsMbps() != null)
					{
						value = oLogicalInterface.getActualDemandsMbps();
						break;
					}
				}
			}
		}
		return value;
	}
	
	public List<String> getVLanIdAndValnIdRangeTrunk(String vlanIdsTrunk) {
		
		List<String> results = new ArrayList<String>();
		if(vlanIdsTrunk != null)
			for(int vlan:VlanUtils.getInterfacesVlans(null, vlanIdsTrunk))
				results.add(vlan+"");
		return results;
	}
	
	public Float getActualDemandByMinOrMaxOrAvg(Float value1, Float value2)
	{
		if(value1 == null && value2 == null)
			return null;
		boolean isAvg = false, isMax = false;
		Float v = null;
//		isAvg = networkService.isActualDemandAvg();
		isAvg = true;
		if(!isAvg)
		{
//			isMax = networkService.isActualDemandMax();
			isMax = true;
		}
		if(value1 != null)
		{
			v = value1;
		}
		if(value2 != null)
		{
			v = value2;
		}
		if(value1 != null && value2 != null)
		{
			if(isAvg)
			{
				v = ((value1 + value2) / 2);
			}else if(isMax)
			{
				v = value1 > value2 ? value1 : value2;
			}else{
				v = value1 < value2 ? value1 : value2;
			}
		}
		return v;
	}

	// this method is partially implemented
	public float getTransmissionLinkCapacity(TransmissionLink trLink) {
//		TransmissionLinkCapacity linkCapacity = new TransmissionLinkCapacity();
		
		// capacity params
		InvTransmissionLinkType linkTypeBean = UcmdbServiceProvider.getInstance().getInvTransmissionLinkTypeService().loadById(trLink.getType());
		String techno = "";
		if(linkTypeBean != null)
			techno = linkTypeBean.getTransmissionTechnology().toString();
		boolean isPdh = TransmissionTechnology.PDH.toString().equals(techno);
//		boolean isHybrid = TransmissionTechnology.HYBRID.toString().equals(techno);
		
//		long maxE1Capacity = trLink.getTotalE1Links();
//		long usedE1Capacity = trLink.getUsedE1Links() - trLink.getUsedByETHTrafficUnitsTreeMap().size();
//		long defectiveE1Capacity = trLink.getDefectedTrafficUnitsTreeMap().size();
		
//		float maxMbpsCapacity ;
		float usedMbpsCapacity= UcmdbServiceProvider.getInstance().getTransmissionLinkService().getUsedMbpsCapacity(trLink, linkTypeBean);
//		float usedEthernetCapacity = trLink.getUsedEthernetCapacity();
		
		float capacity;
		if (linkTypeBean.isDWDM()){
//			maxMbpsCapacity =NepServices.getVersionService().getDwdmLinkCapacity(trLink.getVersion(),trLink);
//			capacity=maxMbpsCapacity;
//			usedMbpsCapacity = NepServices.getVersionService().getDWDMLinkUsedTraffic(trLink.getVersion(),trLink, false);
		}
//		else{
//			maxMbpsCapacity = trLink.getTotalMbpsCapacity();
//			capacity = trLink.getCapacity();
//		}
//		float freeMbps = maxMbpsCapacity - usedMbpsCapacity;
//		float freeEthernetCapacity = freeMbps;
		
//		long freeE1Capacity = Math.min(maxE1Capacity - usedE1Capacity - defectiveE1Capacity, freeMbps > 0 ? (long) (freeMbps / 2) : 0);
		
		
		if(isPdh)
		{
//			maxMbpsCapacity = 0;
			usedMbpsCapacity = UcmdbServiceProvider.getInstance().getTransmissionLinkService().getUsedEthernetCapacity(trLink);
//			freeMbps = maxMbpsCapacity - usedMbpsCapacity;
//			freeE1Capacity = maxE1Capacity - usedE1Capacity;
//			freeEthernetCapacity = 0;
		}
		
//		if(isHybrid && freeE1Capacity < 0)
//		{
//			freeEthernetCapacity += (-2*freeE1Capacity);
//		}
		
		if(linkTypeBean.isSdhLink())
		{
//			linkCapacity.setUsedVcs(vcCfgService.getUsedVCs(trLink.getID_NPT(), trLink.getVersion()));
//			linkCapacity.setConfiguredVcs(vcCfgService.getConfiguredVCs(trLink.getID_NPT(), trLink.getVersion()));
			
//			int defectedVc12 = 0, reservedVc12 = 0, defectedVc3 = 0, reservedVc3 = 0, defectedVc4 = 0, reservedVc4 = 0;
			
//			for (VCNodeEntry vcNodeEntry : trLink.getVcNodeMap().values())
//			{
//				if(vcNodeEntry.getName().startsWith(VCNodeEntry.VC12_PREFIX))
//				{
//					if(vcNodeEntry.getStatus() == TrafficUnitStatus.Defected)
//						defectedVc12++;
//					else if(vcNodeEntry.getStatus() == TrafficUnitStatus.Reserved)
//						reservedVc12++;
//				}
//				
//				else if(vcNodeEntry.getName().startsWith(VCNodeEntry.VC3_PREFIX))
//				{
//					if(vcNodeEntry.getStatus() == TrafficUnitStatus.Defected)
//						defectedVc3++;
//					else if(vcNodeEntry.getStatus() == TrafficUnitStatus.Reserved)
//						reservedVc3++;
//				}
//				
//				else if(vcNodeEntry.getName().startsWith(VCNodeEntry.VC4_PREFIX))
//				{
//					if(vcNodeEntry.getStatus() == TrafficUnitStatus.Defected)
//						defectedVc4++;
//					else if(vcNodeEntry.getStatus() == TrafficUnitStatus.Reserved)
//						reservedVc4++;
//				}
//			}
//			
//			linkCapacity.setDefectedVc12(defectedVc12);
//			linkCapacity.setDefectedVc3(defectedVc3);
//			linkCapacity.setDefectedVc4(defectedVc4);
//			linkCapacity.setReservedVc12(reservedVc12);
//			linkCapacity.setReservedVc3(reservedVc3);
//			linkCapacity.setReservedVc4(reservedVc4);
		}
		
//		linkCapacity.setCapacity(capacity);
//		linkCapacity.setDefectiveE1Capacity(defectiveE1Capacity);
//		linkCapacity.setFreeE1Capacity(freeE1Capacity);
//		linkCapacity.setFreeMbps(freeMbps);
//		linkCapacity.setMaxE1Capacity(maxE1Capacity);
//		linkCapacity.setMaxMbpsCapacity(maxMbpsCapacity);
//		linkCapacity.setUsedE1Capacity(usedE1Capacity);
//		linkCapacity.setUsedMbpsCapacity(usedMbpsCapacity);
//		linkCapacity.setUsedEthernetCapacity(usedEthernetCapacity);
//		linkCapacity.setFreeEthernetCapacity(freeEthernetCapacity);
		
		return usedMbpsCapacity;
	}
}
