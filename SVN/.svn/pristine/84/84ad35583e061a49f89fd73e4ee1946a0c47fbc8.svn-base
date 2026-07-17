package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.ValidationException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.DataStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RoutingProtocolType;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IPRoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.RoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.repository.version.RoutingTableRecordRepository;
import com.nettom.ace.ucmdb.domain.service.view.InvNetworkElementService;

@Service
public class RoutingTableRecordService extends UcmdbGenericEntityService<RoutingTableRecord, String, RoutingTableRecordRepository> {
	
	@Autowired
	InvNetworkElementService invNetworkElementService;
	@Autowired
	VpnService vpnService;
	

	public IPRoutingTableRecord saveRoutingTableRecord(IPRoutingTableRecord ipRoutingTableRecord, boolean isImporter) {

		ipRoutingTableRecord = validateRoutingTableRecord(ipRoutingTableRecord, isImporter);
		IPRoutingTableRecord tableRecordToSave = null;

		List<IPRoutingTableRecord> existingRecords = getRepository().findIpRoutingTableDuplicateRecords(
				ipRoutingTableRecord.getNodeId(), ipRoutingTableRecord.getVersionid(),
				ipRoutingTableRecord.getDestinationIP(), ipRoutingTableRecord.getMask(),
				ipRoutingTableRecord.getNextHopIP());

		if (ipRoutingTableRecord.getId() == null) { // new record

			if (!existingRecords.isEmpty()) {
				throw new ValidationException(DUPLICATE_ROUTING_TABLE);

			}

		} else {

			// Update
			// Deleting old record
			deleteById(ipRoutingTableRecord.getId());

		}

		if(isImporter && ipRoutingTableRecord.getId() != null && !ipRoutingTableRecord.getId().isEmpty())
		{
			tableRecordToSave = ipRoutingTableRecord;
		}

		
		if(tableRecordToSave == null) {
			tableRecordToSave = new IPRoutingTableRecord();
			tableRecordToSave.setId(getIdStatic());
		}
		tableRecordToSave.setDestinationIP(ipRoutingTableRecord.getDestinationIP());
		tableRecordToSave.setMask(ipRoutingTableRecord.getMask());
		tableRecordToSave.setRoutingProtocolType(ipRoutingTableRecord.getRoutingProtocolType());
		tableRecordToSave.setNodeId(ipRoutingTableRecord.getNodeId());
		tableRecordToSave.setNodeType(ipRoutingTableRecord.getNodeType());
		tableRecordToSave.setNextHopIP(ipRoutingTableRecord.getNextHopIP() == null ? "" : ipRoutingTableRecord.getNextHopIP());
		tableRecordToSave.setAdminCost(ipRoutingTableRecord.getAdminCost());
		tableRecordToSave.setMetric(ipRoutingTableRecord.getMetric());
		tableRecordToSave.setAge(ipRoutingTableRecord.getAge());
		tableRecordToSave.setDefaultGateway(ipRoutingTableRecord.isDefaultGateway());
		tableRecordToSave.setDescription(ipRoutingTableRecord.getDescription());
		// tableRecordToSave.setDestInterface(ipRoutingTableRecord.getDestIp());
		if (isImporter)
			tableRecordToSave.setRecordOrder(ipRoutingTableRecord.getRecordOrder());
		tableRecordToSave.setSrcInterface(ipRoutingTableRecord.getSrcInterface());
		tableRecordToSave.setStatus(ipRoutingTableRecord.getStatus());
		tableRecordToSave.setVersionid(ipRoutingTableRecord.getVersionid());
		
		return (IPRoutingTableRecord) save(tableRecordToSave);
	}

	
	public IPRoutingTableRecord saveIpVrfRecord(IpVrfRecord ipVrfRecord, boolean isImporter) {

		ipVrfRecord = (IpVrfRecord) validateRoutingTableRecord(ipVrfRecord, isImporter);
		IpVrfRecord tableRecordToSave = null;

		List<IpVrfRecord> existingRecords = getRepository().findIpVrfDuplicateRecords(
				ipVrfRecord.getNodeId(), ipVrfRecord.getVersionid(),
				ipVrfRecord.getDestinationIP(), ipVrfRecord.getMask(),
				ipVrfRecord.getNextHopIP(),ipVrfRecord.getVpnId());

		if (ipVrfRecord.getId() == null) { // new record

			if (!existingRecords.isEmpty()) {
				throw new ValidationException(DUPLICATE_ROUTING_TABLE);

			}

		} else {

			// Update
			// Deleting old record
			deleteById(ipVrfRecord.getId());

		}

		if(isImporter && ipVrfRecord.getId() != null && !ipVrfRecord.getId().isEmpty())
		{
			tableRecordToSave = ipVrfRecord;
		}
		if(tableRecordToSave == null) {
			tableRecordToSave = new IpVrfRecord();
			tableRecordToSave.setId(getIdStatic());
		}
		tableRecordToSave.setVpnId(ipVrfRecord.getVpnId());
		tableRecordToSave.setDestinationIP(ipVrfRecord.getDestinationIP());
		tableRecordToSave.setMask(ipVrfRecord.getMask());
		tableRecordToSave.setRoutingProtocolType(ipVrfRecord.getRoutingProtocolType());
		tableRecordToSave.setNodeId(ipVrfRecord.getNodeId());
		tableRecordToSave.setNodeType(ipVrfRecord.getNodeType());
		tableRecordToSave.setNextHopIP(ipVrfRecord.getNextHopIP() == null ? "" : ipVrfRecord.getNextHopIP());
		tableRecordToSave.setAdminCost(ipVrfRecord.getAdminCost());
		tableRecordToSave.setMetric(ipVrfRecord.getMetric());
		tableRecordToSave.setAge(ipVrfRecord.getAge());
		tableRecordToSave.setDefaultGateway(ipVrfRecord.isDefaultGateway());
		tableRecordToSave.setDescription(ipVrfRecord.getDescription());
		// tableRecordToSave.setDestInterface(ipRoutingTableRecord.getDestIp());
		if (isImporter)
			tableRecordToSave.setRecordOrder(ipVrfRecord.getRecordOrder());
		tableRecordToSave.setSrcInterface(ipVrfRecord.getSrcInterface());
		tableRecordToSave.setStatus(ipVrfRecord.getStatus());
		tableRecordToSave.setVersionid(ipVrfRecord.getVersionid());

		return (IPRoutingTableRecord) save(tableRecordToSave);
	}

	
	private IPRoutingTableRecord validateRoutingTableRecord(IPRoutingTableRecord ipRoutingTableRecord,boolean isImporter) {
		InvNetworkElement node = null;
		try {
			node = invNetworkElementService.loadById(ipRoutingTableRecord.getNodeId());
		}catch (Exception e) {
			e.printStackTrace();
		}

		if (node == null) {
			throw new ValidationException("ucmdb.exception.mplsService.node.not.found");
		}

		if (ipRoutingTableRecord instanceof IpVrfRecord) {
			if (((IpVrfRecord) ipRoutingTableRecord).getVpnId() == null
					|| ((IpVrfRecord) ipRoutingTableRecord).getVpnId().isEmpty())
				throw new ValidationException("exception.mplsService.missing.vrf");
			Vpn vpnBean = getVpnById(((IpVrfRecord) ipRoutingTableRecord).getVpnId(),
					ipRoutingTableRecord.getVersionid(), versionService);
			if (vpnBean == null)
				throw new ValidationException("exception.mplsService.missing.vrf");
		}
		if (ipRoutingTableRecord.getRoutingProtocolType() == null) {
			if (node.getNodeType().equals(PossibleNodeType.Router)) {
				// throw new
				// NptException(UcmdbI18nManager.getTextParam("exception.mplsService.missing.routing.protocol",
				// node.getNptName()));
				throw new ValidationException("exception.mplsService.missing.routing.protocol");
			} else {
				if (ipRoutingTableRecord.getDestinationIP() == null || ipRoutingTableRecord.getMask() == null
						|| ipRoutingTableRecord.getDestinationIP().isEmpty() || ipRoutingTableRecord.getMask().isEmpty()
						|| ipRoutingTableRecord.getDestinationIP().equals("0.0.0.0")
						|| ipRoutingTableRecord.getMask().equals("0.0.0.0")) {
					ipRoutingTableRecord.setDestinationIP("0.0.0.0");
					ipRoutingTableRecord.setMask("0.0.0.0");
					ipRoutingTableRecord.setRoutingProtocolType(RoutingProtocolType.CANDIDATEDEFAULT);
				} else
					ipRoutingTableRecord.setRoutingProtocolType(RoutingProtocolType.STATICPROTOCOL);
			}
		}

		if (ipRoutingTableRecord.getRoutingProtocolType().equals(RoutingProtocolType.CANDIDATEDEFAULT)
				&& ((ipRoutingTableRecord.getDestinationIP() != null
						&& !ipRoutingTableRecord.getDestinationIP().isEmpty()
						&& !ipRoutingTableRecord.getDestinationIP().equals("0.0.0.0"))
						|| (ipRoutingTableRecord.getMask() != null && !ipRoutingTableRecord.getMask().isEmpty()
								&& !ipRoutingTableRecord.getMask().equals("0.0.0.0")))) {
			throw new ValidationException(
					"exception.mplsService.ipRoutingTable.default.gateway.doesnt.have.network.and.mask");
		}
		if (ipRoutingTableRecord.getDestinationIP() == null || ipRoutingTableRecord.getMask() == null
				|| ipRoutingTableRecord.getDestinationIP().isEmpty()
				|| ipRoutingTableRecord.getMask().isEmpty() && !ipRoutingTableRecord.getRoutingProtocolType()
						.equals(RoutingProtocolType.CANDIDATEDEFAULT)) {
			throw new ValidationException("exception.mplsService.ipRoutingTable.missing.ipdata");
		}
		if ((ipRoutingTableRecord.getNextHopIP() == null || ipRoutingTableRecord.getNextHopIP().equals("0.0.0.0"))
				&& !ipRoutingTableRecord.isDCRecord()) {
			throw new ValidationException("exception.mplsService.ipRoutingTable.missing.ipdata");
		}

		return ipRoutingTableRecord;
	}

	private Vpn getVpnById(String vpnId, String versionId, VersionService versionService) {
		Vpn vpn = vpnService.findByVersionIdAndVpnId(versionId, vpnId);

		if (vpn == null) {
			// log.debug(UcmdbI18nManager.getText("exception.vpn.notFound"));
			throw new ValidationException("exception.vpn.notFound");
		}

		return vpn;
	}
	
	
	public void deleteRoutingTableRecords(String nodeId,List<RoutingTableRecord> routingTableRecords,boolean isImporter) {
		
        nodeId = routingTableRecords.get(0).getNodeId();
        
		InvNetworkElement node = null;
		
		try {
				node = invNetworkElementService.loadById(nodeId);
		}catch (Exception e) {
			e.printStackTrace();
		}

		if (node == null) {
			throw new ValidationException("ucmdb.exception.mplsService.node.not.found");
		}
		
		if(!isImporter) {
		 			
			for (RoutingTableRecord record : routingTableRecords) {
				deleteById(record.getId());
			}
		}else {
			deleteRoutingTableRecordsByNodeIdAndStatus(nodeId,DataStatus.VALID);
		}
	}

	public void deleteIpVrfRecords(String nodeId, List<IpVrfRecord> ipVrfRecords, boolean isImporter) {
		nodeId = ipVrfRecords.get(0).getNodeId();
		InvNetworkElement node = null;
		try {
			node = invNetworkElementService.loadById(nodeId);
		} catch (Exception e) {
			e.printStackTrace();
		}

		if (node == null) {
			throw new ValidationException("ucmdb.exception.mplsService.node.not.found");
		}
		
		if(!isImporter) {
 			
			for (IpVrfRecord record : ipVrfRecords) {
				deleteById(record.getId());
			}
		}else {
			deleteVrfRecordsByNodeIdAndStatus(nodeId,DataStatus.VALID);
		}
	}

	private void deleteVrfRecordsByNodeIdAndStatus(String nodeId, DataStatus status) {
		getRepository().deleteVrfRecordsByNodeIdAndStatus(nodeId,status);
		
	}


	private void deleteRoutingTableRecordsByNodeIdAndStatus(String nodeId, DataStatus status) {
		getRepository().deleteRoutingTableRecordsByNodeIdAndStatus(nodeId,status);
		
	}


	public List<RoutingTableRecord> findByVersionidAndNodeId(String versionid, String nodeId) {
		return getRepository().findByVersionidAndNodeId(versionid, nodeId);
	}
	
	

}
