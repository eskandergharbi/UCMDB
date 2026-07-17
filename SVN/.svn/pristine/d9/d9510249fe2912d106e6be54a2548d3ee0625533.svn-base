package com.nettom.ace.ucmdb.domain.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.DdfPort;
import com.nettom.ace.ucmdb.domain.model.ddf.Magazine;
import com.nettom.ace.ucmdb.domain.model.ddf.QDdfCabinet;
import com.nettom.ace.ucmdb.domain.model.ddf.QDdfPort;
import com.nettom.ace.ucmdb.domain.model.ddf.QMagazine;
import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmDfd;
import com.nettom.ace.ucmdb.domain.model.network.gsm.QGsmDfd;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.DdfCabinetRepository;
@Service
public class DdfCabinetService extends FollowedEntityService<DdfCabinet,String,DdfCabinetRepository> {
@Autowired
private GsmDfdService gsmDfdservice;
@Autowired
private DdfPortService ddfPortService;
@Autowired
private MagazineService magazineService;
@Autowired
private NodeInterfaceService nodeInterfaceService;
	public void deleteDdfCabinet(String id, String id_NPT, String versionId) {
		// TODO Auto-generated method stub

	}
	public void disconnectBoardFromDdf(NodeBoard nodeBoard,InvNode node) {
		
		
		GsmDfd ddf = gsmDfdservice.findAnyMatching(QGsmDfd.gsmDfd.site.eq(node.getSiteId())
				.and(QGsmDfd.gsmDfd.versionId.eq(node.getVersionId()))).stream().findFirst().orElse(null);
		
		if(ddf == null)
			return;
		
		
		if(nodeBoard != null ) {
			List<NodeInterface> nodeInterfaces = nodeInterfaceService.findAnyMatching(
					QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())
					.and(QNodeInterface.nodeInterface.versionId.eq(node.getVersionId()))
					
					
					);
			// get node interfaces to connect to DDF
			Set<String> mapInterfaces = new HashSet<String>();
			
		for (NodeInterface nodeInterface : nodeInterfaces)
		{
			if(nodeInterface.getInterfaceType() == NodeInterfaceType.E1 || nodeInterface.getInterfaceType() == NodeInterfaceType.STM1 || nodeInterface.getInterfaceType().isEthernetElectrical() || nodeInterface.getInterfaceType() == NodeInterfaceType.POS || nodeInterface.getInterfaceType() == NodeInterfaceType.CPOS)
			{
				//nodeInterface.setNode(node);
				mapInterfaces.add(nodeInterfaceService.getKey(nodeInterface));
			}
		}
		List<DdfCabinet> ddfCabinets = findAnyMatching(QDdfCabinet.ddfCabinet.ddfId.eq(ddf.getId()));
		for (DdfCabinet cabinet : ddfCabinets)
		{
			List<Magazine> magazines = magazineService.findAnyMatching(QMagazine.magazine.cabinet.eq(cabinet.getId()));
			for (Magazine m : magazines)
			{
				/*if(m instanceof DdfMagazine)
				{
					DdfMagazine magazine = (DdfMagazine) m;*/
				List<DdfPort> ddfPorts = ddfPortService.findAnyMatching(QDdfPort.ddfPort.magazine.eq(m.getId()));
					for (DdfPort port : ddfPorts)
					{
						if(port.getNodeId() != null && port.getNodeId().equals(node.getId()) && port.getNodeInterface() != null && mapInterfaces.contains(port.getNodeInterface()))
						{
							port.setNodeType(null);
							port.setNodeId(null);
							port.setNodeInterface(null);
							
							ddfPortService.save(port);
						}
					}
				//}
			}
			}
		}
	}
	public List<DdfCabinet> findByDdfId(String id) {
		return getRepository().findByDdfId(id);
	}
}
