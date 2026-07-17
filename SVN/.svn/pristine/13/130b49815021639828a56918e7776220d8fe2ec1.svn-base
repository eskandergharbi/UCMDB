package com.nettom.ace.ucmdb.domain.manager;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.domain.service.dwdm.OspConnectionService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Component
public class ConnectionAndPortsManager {
	@Autowired
	private VersionService versionService;
	@Autowired
	private OspConnectionService ospConnectionService;
	
	boolean autoAssignCabinetAndMagazine = false;
	
	public void deleteSubscriberConnectivity(String ndeId, String versionId) throws UcmdbException{
 		Collection<OspConnection> connections = versionService.getOspConnectionByNode1OrNode2( ndeId,versionId);
		
		if(connections != null && !connections.isEmpty())
		try
		{
			ospConnectionService.deleteOspConnections(connections.stream().map(OspConnection::getId).collect(Collectors.toSet()),false, versionId);
		}catch(UcmdbException e)
		{
			throw new UcmdbException("Node can't be deleted because it is used in service trails");
		}
		
	}
	
	@ToBeImplemented(comment = "autoAssignCabinetandMagazine is always false so for now the method is unimplemented, if this value will change implement it")
	public void connectBoardToDdf(NodeBoard nodeBoardToAdd, InvNetworkElement telecomNode) {
		if(!autoAssignCabinetAndMagazine)
			return;
		
		
//		VersionService versionService = NepServices.getVersionService();
		
//		GsmDfd ddf = versionService.getdfdonSite(node.getVersionId(), node.getSite().getID_NPT());
		GsmDfd ddf = UcmdbServiceProvider.getInstance().getGsmDfdService().findBySiteAndVersionId(telecomNode.getSiteId(), telecomNode.getVersionId());
		
		if(ddf == null)
			return;
		
		// get node interfaces to connect to DDF
		List<NodeInterfaceBean> mapInterfaces = new ArrayList<NodeInterfaceBean>();
		
		for (NodeInterfaceBean nodeInterface : UcmdbServiceProvider.getInstance().getNodeBoardService().buildNodeInterfacesMap(nodeBoardToAdd, telecomNode.getId()).values())
		{
			if(nodeInterface.getInterfaceType() == NodeInterfaceType.E1 || nodeInterface.getInterfaceType() == NodeInterfaceType.STM1 || nodeInterface.getInterfaceType().isEthernetElectrical() || nodeInterface.getInterfaceType() == NodeInterfaceType.POS || nodeInterface.getInterfaceType() == NodeInterfaceType.CPOS)
			{
//				nodeInterface.setNode(telecomNode);
				mapInterfaces.add(nodeInterface);
			}
		}
		
		Collections.sort(mapInterfaces);
		
		// get available DDF ports
//		List<DdfPort> ddfFreePorts = getFreeDdfPorts(ddf);
//		
//		List<DdfPort> freeE1Ports = new ArrayList<DdfPort>();
//		List<DdfPort> freeSTM1Ports = new ArrayList<DdfPort>();
//		List<DdfPort> freeETHPorts = new ArrayList<DdfPort>();
//		
//		for (DdfPort ddPort : ddfFreePorts)
//		{
//			if(ddPort.getMagazine().getPortType() == NodeInterfaceType.E1)
//				freeE1Ports.add(ddPort);
//			else if((ddPort.getMagazine().getPortType() == NodeInterfaceType.STM1) || (ddPort.getMagazine().getPortType() == NodeInterfaceType.POS))
//				freeSTM1Ports.add(ddPort);
//			else if(ddPort.getMagazine().getPortType().isEthernetElectrical())
//				freeETHPorts.add(ddPort);
//		}
//		
//		Collections.sort(freeE1Ports);
//		Collections.sort(freeSTM1Ports);
//		Collections.sort(freeETHPorts);
//		
//		// assign interfaces to ddf ports
//		for (NodeInterfaceBean nodeInterface : mapInterfaces)
//		{
//			DdfPort port = null;
//			
//			if(nodeInterface.getInterfaceType() == NodeInterfaceType.E1)
//				port = getDdfFreePort(freeE1Ports, NodeInterfaceType.E1, ddf);
//			else if(nodeInterface.getInterfaceType() == NodeInterfaceType.STM1)
//				port = getDdfFreePort(freeSTM1Ports, NodeInterfaceType.STM1, ddf);
//			else if(nodeInterface.getInterfaceType() == NodeInterfaceType.POS)
//				port = getDdfFreePort(freeSTM1Ports, NodeInterfaceType.POS, ddf);
//			else if(nodeInterface.getInterfaceType().isEthernetElectrical())
//				port = getDdfFreePort(freeETHPorts, NodeInterfaceType.ETH, ddf);
//			
//			if(port != null)
//			{
//				port.setNodeId(node.getID_NPT());
//				port.setNodeType(node.getNeType().toString());
//				port.setNodeInterface(nodeInterface.getKey());
//				
//				port.getMagazine().getPorts().add(port);
//				
//				getAddPersister().addDdfPort(port);
//			}
//		}
		
	}
}
