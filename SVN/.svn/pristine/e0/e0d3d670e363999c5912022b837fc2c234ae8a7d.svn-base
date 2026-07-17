package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.HsrpRecord;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface.SubInterfaceRole;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.SubInterfaceRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class SubInterfaceService extends UcmdbGenericEntityService<SubInterface, String, SubInterfaceRepository>{
	
	@Autowired
	private IPDataService ipDataService;
	@Autowired
	private IPDataV6Service iPDataV6Service;
	@Autowired
	private OspfService ospfService;
	@Autowired
	private OspfRoutingProtocolService ospfRoutingProtocolService;
	@Autowired
	private OspfEntriesService ospfEntriesService;
	@Autowired
	private LogicalCircuitService logicalCircuitService;
	@Autowired
	private HsrpRecordService hsrpRecordService;
	@Autowired
	private VrfService vrfService;
	@Autowired
	private IsisInterfaceConfigurationService isisInterfaceConfigurationService;
	
	
	public void removeSubInterfaces(String nodeId, AbstractInterface interfaceNode, String versionId,PossibleNodeType nodeType) {
		Collection<SubInterface> subInteraces = interfaceNode.getSubInterfaces();

		for (SubInterface subInterface : subInteraces)
		{
			try
			{
				deleteIpInterfaceProtocolByInterfaceId(nodeId, subInterface.getId(), versionId,nodeType);
			}
			catch(UcmdbException e)
			{
				getLogger().error(e.getMessage());
			}
			
			if(subInterface.getIpdata() != null)
			{
				deleteIpNode(subInterface.getId(), versionId);
			}
			
			delete(subInterface);
			considerDeleteSubInterface(versionId, nodeId, subInterface);
			
			try{
				logicalCircuitService.deleteLogicalCircuitForInterface(versionId, subInterface.getId());
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public void considerDeleteSubInterface(String versionId, String nodeId, SubInterface subInterface) {
		considerDecomission(AuthenticationUtils.getUserName(), versionId, nodeId, subInterface);

	}
	
	public void considerDecomission(String username, String versionId, String nodeId, SubInterface subInterface) {
		versionService._considerDecomission(username, versionId, nodeId, subInterface);
	}
	public void deleteIpInterfaceProtocolByInterfaceId(String nodeId, String nepInterfaceId, String versionId,PossibleNodeType nodeType) throws UcmdbException {

		String errorMessage = "";
		Category cat = null;
		if(nodeId == null || nodeId.isEmpty())
		{
			errorMessage = UcmdbI18nManager.getText("exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}
		else
		{
			//TelecomNodeBean<?> telecomNode = versionService.getTelecomNode(versionId,nodeId);
			InvNode telecomNode = versionService.findByNodeIdAndNodeTypeAndVersionId(nodeId,nodeType,versionId);
			if(telecomNode == null)
			{
				errorMessage = UcmdbI18nManager.getText("exception.node.notFound");
				cat = Category.MISSING_NODE;
			}
		}
		
		if(nepInterfaceId == null || nepInterfaceId.isEmpty())
		{
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.ipInterfaceProtocol.nepInterfaceId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		}
		
		if(!errorMessage.isEmpty())
		{
			
			UcmdbException e = new UcmdbException(errorMessage);
			//e.setCat(cat);
			throw e;
		}
		
		try
		{
			List<HsrpRecord> records = hsrpRecordService.findByVersionIdAndNepInterfaceId(versionId, nepInterfaceId);
			for (HsrpRecord hsrpRecord : records)
			{
				hsrpRecordService.deleteHsrpRecord(nepInterfaceId, hsrpRecord.getHsrpGroup(), versionId);
			}
		}
		catch(UcmdbException e)
		{
			errorMessage += "\n" + e.getMessage();
			getLogger().error(e.getMessage());
		}
		
		try
		{
			vrfService.removeAllVrf(nepInterfaceId, versionId);
		}
		catch(UcmdbException e1)
		{
			errorMessage += "\n" + e1.getMessage();
			getLogger().error(e1.getMessage());
		}
		
		Ospf ospf = ospfService.findByNepInterfaceId(versionId,nepInterfaceId);
		
		  if(ospf != null) 
			  ospfService.deleteOspf(nodeId, nepInterfaceId,versionId,nodeType);
		 
		
		IsisInterfaceConfiguration isis = isisInterfaceConfigurationService.findByNodeIdAndVersionId(nodeId,nepInterfaceId);
		if(isis != null)
			isisInterfaceConfigurationService.delete(isis);
		
		if(!errorMessage.isEmpty())
			throw new UcmdbException(errorMessage);
	}
	
	public void deleteIpNode(String nodeId, String versionId) {
		
		Vector<IPData> listIPDataRelatedToNode = ipDataService.findByNodeIdAndVersionId(nodeId, versionId);
		for (int i = 0; i < listIPDataRelatedToNode.size(); i++)
		{
			String id = listIPDataRelatedToNode.get(i).getId();
			String ip = listIPDataRelatedToNode.get(i).getIpAddress();
			ipDataService.deleteIPAdressAndALLRelatedInfo(id, ip, versionId);
			
		}
		
	     List<IPDataV6> listIPV6DataRelatedToNode = iPDataV6Service.findByVersionIdAndId(versionId, nodeId);
			for (int i = 0; i < listIPV6DataRelatedToNode.size(); i++)
			{
				String id = listIPV6DataRelatedToNode.get(i).getId();
				String ip = listIPV6DataRelatedToNode.get(i).getIpAddress();
				deleteIPAdressV6AndALLRelatedInfo(id, ip, versionId);
				
			}
		
		Ospf ospf = ospfService.findByNepInterfaceId(versionId, nodeId);
		List<OspfRoutingProtocol> ospfRoutingProtocols = ospfRoutingProtocolService.findByRouterIdAndVersionId(nodeId,versionId);
		for (OspfRoutingProtocol ospfRoutingProtocol : ospfRoutingProtocols)
		{
			Set<OspfEntries> entries = new HashSet<OspfEntries>();
			List<OspfEntries> ospfEntries = ospfEntriesService.findByOspfIdAndVersionId(nodeId,versionId);
			for (OspfEntries entry : ospfEntries)
			{
				if(entry != null && entry.getOspfInterfaceId() != null && ospf != null && entry.getOspfInterfaceId().equals(ospf.getId()))
				{
					continue;
				}
				entries.add(entry);
			}
			//ospfRoutingProtocol.setEntries(entries);
			//getAddPersister().addOspfRoutingProtocol(ospfRoutingProtocol);
			//getVersionRegistry().getOspfRoutingProtocolRepository().load(versionId, ospfRoutingProtocol);
		}
	}
	
	public  void deleteIPAdressV6AndALLRelatedInfo(String ipId, String ipAddress, String versionId) {
		if(ipAddress == null || !iPDataV6Service.alreadyUsedIPV6(ipAddress, versionId))
			return;
		
		IPDataV6 ipData = versionService.getIpDataV6(versionId, ipId);
		if(ipData != null)
		{
			iPDataV6Service.deleteById(ipData.getIpAddress());
			ipData.setIpStatus(IPStatus.Free);
			ipData.setNodeId(null);
			ipData.setNetworkInterfaceName(null);
			ipData.setIndex(null);
			//TODO 	
			//VersionUpdateManager.getInstance().addIpInSameRange(versionId, ipData);
		}
	}

	public List<SubInterface> findByNodeInterfaceIdAndVersionId(String nodeInterfaceId, String versionId) {
		return getRepository().findByNodeInterfaceId(nodeInterfaceId);
	}
	
	public SubInterface findByIdAndVersionId(String id, String versionId) {
		return getRepository().findById(id).orElse(null);
	}
	public SubInterface getSubInterfaceByIndex(String versionId, InvNode telecomNode, String interfaceName,
			Integer subInterfaceIndex, SubInterfaceRole subInterfaceRole, String ip, String ipV6, String ipLinkLocal)
			throws UcmdbException {

		if (subInterfaceIndex == null) {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getText("ucmdb.exception.subInterfaceIndex.notNull"));
			e.setCat(Category.MUST_BE_NOT_NULL);
			throw e;
		}

		AbstractInterface abstractInterface = null;

//		try {
		// Searching for physical interface if exists
		NodeInterfaceBean nodeInterface =UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByName(versionId, telecomNode, interfaceName);
		if (nodeInterface != null && nodeInterface.getId() == null)
			nodeInterface = UcmdbServiceProvider.getInstance().getNodeInterfaceService().getNodeInterfaceByKey(telecomNode, nodeInterface.getKey());
		if (nodeInterface != null)
			abstractInterface = nodeInterface.getNodeInterface();
//		} catch (UcmdbException e) {
		// if a physical interface was not found we check for a logical interface
		abstractInterface =UcmdbServiceProvider.getInstance().getLogicalInterfaceService().getLogicalInterfaceByName(versionId, telecomNode, interfaceName);
//		}
		// if any interface was found we check for the subinterface
		if (abstractInterface != null) {
			for (SubInterface subI : findAnyMatching(QSubInterface.subInterface.nodeInterfaceId.eq(abstractInterface.getId()))) {
				IPData ipData = null;
				IPDataV6 ipDataV6 = null;
				IPDataV6 linkLocalAddress = null;

				if (subI.getIpdata() != null)
					ipData = UcmdbServiceProvider.getInstance().getIpDataService().loadById(subI.getIpdata());

				if (subI.getIpDataV6() != null)
					ipDataV6 = iPDataV6Service.loadById(subI.getIpDataV6());

				if (subI.getIpDataV6() != null)
					linkLocalAddress = iPDataV6Service.loadById(subI.getLinkLocalAddress());

				if (subI.getIndex() != null && subI.getIndex().equals(subInterfaceIndex)
						&& subI.getSubInterfaceRole() != SubInterfaceRole.SecondaryIp)
					return subI;
				else if (subI.getSubInterfaceRole() == SubInterfaceRole.SecondaryIp
						&& subInterfaceRole == SubInterfaceRole.SecondaryIp && ipData != null
						&& ipData.getIpAddress().equals(ip)
						|| (ipDataV6 != null && ipDataV6.getIpAddress().equals(ipV6) && linkLocalAddress != null
								&& linkLocalAddress.getIpAddress().equals(ipLinkLocal)))
					return subI;
			}
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.subInterface.notFoundforNode", subInterfaceIndex,
							interfaceName, telecomNode.toString()));
			e.setCat(Category.MISSING_INTERFACE);
			throw e;
		} else {
			UcmdbException e = new UcmdbException(
					UcmdbI18nManager.getTextParam("ucmdb.exception.interface.notFoundforNode", subInterfaceIndex,
							interfaceName, telecomNode.toString()));
			e.setCat(Category.MISSING_INTERFACE);
			throw e;
		}
	}

}
