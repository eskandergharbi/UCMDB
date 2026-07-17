package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.view.InvNetworkElementRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvNetworkElementService
		extends UcmdbGenericEntityService<InvNetworkElement, String, InvNetworkElementRepository> {

	public Map<PossibleNodeType, Set<InvNode>> findNodeByVersionIdAndInstanceId(String versionId, String instanceId) {
		List<InvNode> invNodes = getRepository().findNodeByVersionIdAndInstanceId(versionId, instanceId);
		return invNodes.stream().collect(Collectors.groupingBy(InvNode::getNodeType, Collectors.toSet()));

	}

	public List<InvNetworkElement> findNEByThreeGLacId(String lacId) {
		return getRepository().findNEByThreeGLacId(lacId);
	}

	public List<InvNetworkElement> findNEByThreeGCellRacId(String racId) {
		return getRepository().findNEByThreeGCellRacId(racId);
	}

	public List<InvNetworkElement> findNEByGsmLacId(String lacId) {
		return getRepository().findNEByGsmCellLacId(lacId);
	}

	public List<InvNetworkElement> findNEByGsmCellRacId(String racId) {
		return getRepository().findNEByGsmCellRacId(racId);
	}

	public InvNetworkElement findByObjectIdAndNodeType(String neObjectId, PossibleNodeType nodeType, String versionId) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.objectId.eq(neObjectId)
				.and(QInvNetworkElement.invNetworkElement.nodeType.eq(nodeType)
						.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)))).stream().findFirst()
								.orElse(null);
	}

	public InvNode findInvNodeByNodeInterfaceId(String versionId, String id) {
		InvNetworkElement networkElement = getJPAQueryFactory().select(QInvNetworkElement.invNetworkElement)
				.from(QInvNetworkElement.invNetworkElement).innerJoin(QInvNodeInterface.invNodeInterface)
				.on(QInvNodeInterface.invNodeInterface.nodeId.eq(QInvNetworkElement.invNetworkElement.id))
				.where(QInvNodeInterface.invNodeInterface.id.eq(id)).fetchFirst();

		if (networkElement != null)
			return networkElement.toInvNode();
		else
			return null;
	}

//	public List<InvNetworkElement> findByNetStatusName(Collection<String> netStatusNames){
//		return findAnyMatching(QInvNetworkElement.invNetworkElement.netStatusName.in(netStatusNames));
//	}

	public long countByNetStatusNames(Collection<String> netStatusNames, PossibleNodeType type) {
		return getJPAQueryFactory().select(QInvNetworkElement.invNetworkElement.count())
				.from(QInvNetworkElement.invNetworkElement).where(QInvNetworkElement.invNetworkElement.netStatusName
						.in(netStatusNames).and(QInvNetworkElement.invNetworkElement.nodeType.eq(type)))
				.fetchOne();
	}

	public List<InvNetworkElement> findByNetStatusName(String netStatusName) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.netStatusName.eq(netStatusName));
	}

	public InvNetworkElement findByVersionIdAndId(String versionId, String nodeId) {
		return getJPAQueryFactory().select(QInvNetworkElement.invNetworkElement)
				.from(QInvNetworkElement.invNetworkElement).where(QInvNetworkElement.invNetworkElement.id.eq(nodeId)
						.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)))
				.fetchFirst();
	}

	public InvNetworkElement findNodeByVersionIdAndName(String versionId, String parentName) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.nodeName.equalsIgnoreCase(parentName))).stream().findFirst()
						.orElseGet(null);
	}
	
	public InvNetworkElement findNodeByVersionIdAndObjectId(String versionId, String objectId) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.objectId.eq(objectId))).stream().findFirst()
						.orElse(null);
	}

	public List<InvNetworkElement> findNodeByVersionIdAndNodeType(String versionId, PossibleNodeType node1Type) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.nodeType.eq(node1Type)));
	}
	
	public InvNetworkElement findNodeByVersionIdAndNodeTypeAndName(String versionId, PossibleNodeType node1Type,
			String name) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.nodeName.eq(name)
				.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))
				.and(QInvNetworkElement.invNetworkElement.nodeType.eq(node1Type)))
				.stream().findFirst().orElse(null);
	}


	public InvNetworkElement findByNameOrObjectId(String device_name_v) {
		InvNetworkElement res = findAnyMatching(QInvNetworkElement.invNetworkElement.objectId.eq(device_name_v))
				.stream().findFirst().orElse(null);
		if (res == null)
			return findAnyMatching(QInvNetworkElement.invNetworkElement.nodeName.eq(device_name_v)).stream().findFirst()
					.orElse(null);
		return res;
	}

	public InvNetworkElement findByName(String device_name_v, String versionId) {
		return findAnyMatching(QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
				.and(QInvNetworkElement.invNetworkElement.nodeName.eq(device_name_v))).stream().findFirst()
						.orElse(null);

	}

	public String getTypeCategoryByNodeName(String device, String versionId) throws UcmdbException {
		String deviceType = null;
		try {
			if (device != null && !device.trim().isEmpty()) {
				InvNetworkElement node = findByName(device, versionId);
				if (node != null && node.getTypeCategory() != null)
					deviceType = node.getTypeCategory().toString();
			}
		} catch (Exception e) {

		}
		return deviceType;
	}

	public String getTid(String nodeId, String nodeName, String subno, String activePortKey, String versionId) throws UcmdbException {
						InvNetworkElement ne = findAnyMatching(
								QInvNetworkElement.invNetworkElement.nodeName.equalsIgnoreCase(nodeName)
								.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))).stream().findFirst().orElse(null);
						NodeInterfaceBean nodeInterfaceBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
							.getNodeInterfaceByKey(ne,activePortKey);
						return UcmdbServiceProvider.getInstance().getCommandInstanceService().getTid(nodeId, nodeName, subno,
								nodeInterfaceBean, versionId);
	}
	
	
					
	public String getObjectIdByNodeName(String nodeName, String versionId) throws UcmdbException {
		String objectId = null;
		try
		{
			if(nodeName != null && !nodeName.trim().isEmpty())
			{
		InvNetworkElement node = findAnyMatching(
				QInvNetworkElement.invNetworkElement.nodeName.equalsIgnoreCase(nodeName)
				.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))).stream().findFirst().orElse(null);
		if(node != null && node.getTypeCategory() != null)
			objectId = node.getObjectId();
	}
}
catch(Exception e)
{
	//log.error(e.getMessage(), e);
}
		
	
	return objectId;
}

	public String getBoardType(String activeNodeName, String activePortKey,String versionId) throws UcmdbException{
		try 
		{
		
			
			InvNetworkElement node = findAnyMatching(
					QInvNetworkElement.invNetworkElement.nodeName.equalsIgnoreCase(activeNodeName)
					.and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))).stream().findFirst().orElse(null);
			
			if(node==null)
				throw new UcmdbException("Node with name :" + activeNodeName + ", not found!");
			
			NodeInterfaceBean port = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.getNodeInterfaceByKey(node,activePortKey);
			
			if(port==null)
				throw new UcmdbException("Port : " + activePortKey + " not found on node: "+activeNodeName);
			
			String boardTypeId= port.getBoardBean().getBoardType();
				if(boardTypeId!=null) {
					return UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(boardTypeId).getBoardTypeCode();
				}
			return null;
		}catch (UcmdbException e) {
			//log.error(e.getMessage(), e);
			throw e;
		}
		
	}
	
	public List<InvNetworkElement> findBySiteIdAndVersionId(String siteId, String versionId){
		QInvNetworkElement ne = QInvNetworkElement.invNetworkElement;
		return findAnyMatching(ne.siteId.eq(siteId).and(ne.versionId.eq(versionId)));
	}
public InvNetworkElement findFirstByNameOrObjectId(String versionId,String... values) {
		
		for (String value : values)
		{
			if(value != null)
			{
				InvNetworkElement result = findByName(value,versionId);
				
				if(result == null)
					result = findAnyMatching(
							QInvNetworkElement.invNetworkElement.versionId.eq(versionId)
							.and(QInvNetworkElement.invNetworkElement.objectId.eq(value)))
					.stream().findFirst().orElse(null);
				
				if(result != null)
					return result;
			}
		}
		
		return null;
	}
}