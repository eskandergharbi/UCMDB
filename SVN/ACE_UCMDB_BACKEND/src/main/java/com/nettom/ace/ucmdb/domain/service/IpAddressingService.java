package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPDataV6;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPData;
import com.nettom.ace.ucmdb.domain.model.ipaddress.QIPDataV6;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.Ospf;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QIsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.neighboring.NeighborRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IpAddressingService {
	@Autowired
	private IPDataService ipDataService;
	
	@Autowired
	private IPDataV6Service ipDataV6Service;
	@Autowired
	private OspfEntriesService ospfEntriesService;

	@Autowired
	private NeighborRecordService neighborRecordService;
	
	public void deleteIpNode(String nodeId, String versionId) {
		List<IPData> listIPDataRelatedToNode = ipDataService
				.findAnyMatching(QIPData.iPData.nodeId.eq(nodeId).and(QIPData.iPData.versionId.eq(versionId)));
		for (int i = 0; i < listIPDataRelatedToNode.size(); i++) {
			String id = listIPDataRelatedToNode.get(i).getId();
			String ip = listIPDataRelatedToNode.get(i).getIpAddress();
			deleteIPAdressAndALLRelatedInfo(id, ip, versionId);

		}

		List<IPDataV6> listIPV6DataRelatedToNode = ipDataV6Service
				.findAnyMatching(QIPDataV6.iPDataV6.nodeId.eq(nodeId).and(QIPDataV6.iPDataV6.versionId.eq(versionId)));
		for (int i = 0; i < listIPV6DataRelatedToNode.size(); i++) {
			String id = listIPV6DataRelatedToNode.get(i).getId();
			String ip = listIPV6DataRelatedToNode.get(i).getIpAddress();
			deleteIPAdressV6AndALLRelatedInfo(id, ip, versionId);

		}

		Ospf ospf = UcmdbServiceProvider.getInstance().getVersionService().getOspfByNepInterfaceId(versionId, nodeId);
		List<OspfEntries> entries = new ArrayList<OspfEntries>();

		if (ospf != null) {
			entries = ospfEntriesService.findByOspfIdAndVersionId(ospf.getId(), versionId);
			for (OspfEntries entry : entries) {
				if (entry != null && entry.getOspfInterfaceId() != null && ospf != null
						&& entry.getOspfInterfaceId().equals(ospf.getId())) {
					ospfEntriesService.delete(entry);
				}

			}
		}
	}

	private void deleteIPAdressV6AndALLRelatedInfo(String id, String ipAddress, String versionId) {
		if(ipAddress == null)
			return;
		IPDataV6 ipData = ipDataV6Service.getRepository().findById(id).orElse(null);
		if(ipData != null)
		{
			ipData.setIpStatus(IPStatus.Free);
			ipData.setNodeId(null);
			ipData.setNetworkInterfaceName(null);
			ipData.setIndex(null);
			ipDataV6Service.save(ipData);
//			getAddPersister().addIpDataV6(ipData);
//			getVersionRegistry().getIPDataV6Repository().put(versionId, ipData.getIpAddress(), ipData);
			//TODO 	
			//VersionUpdateManager.getInstance().addIpInSameRange(versionId, ipData);
		}
		
	}

	private void deleteIPAdressAndALLRelatedInfo(String id, String ipAddress, String versionId) {
		if(ipAddress == null)
			return;
		
		IPData ipData = ipDataService.getRepository().findById(id).orElse(null);
		if(ipData != null)
		{
//			getVersionRegistry().getIPDataRepository().remove(versionId, ipData.getIpAddress());
			ipData.setIpStatus(IPStatus.Free);
			ipData.setNodeId(null);
			ipData.setNetworkInterfaceName(null);
			ipData.setIndex(null);
//			getAddPersister().addIpData(ipData);
//			getVersionRegistry().getIPDataRepository().put(versionId, ipData.getIpAddress(), ipData);
//			VersionUpdateManager.getInstance().addIpInSameRange(versionId, ipData);
			ipDataService.save(ipData);
			
			List<NeighborRecord> records = neighborRecordService.findByFarPortIpOrLocalPortIp(ipAddress, versionId);
	
			records.forEach( n -> neighborRecordService.delete(n)); 
			neighborRecordService.considerDeleteNeighborRecords(records);
		}

	}

	public void deleteIsisInterfaceConfiguration(String nepInterfaceId, String versionId) throws UcmdbException {
		IsisInterfaceConfiguration isis = UcmdbServiceProvider.getInstance().getIsisInterfaceConfigurationService()
				.findAnyMatching(QIsisInterfaceConfiguration.isisInterfaceConfiguration.nepInterfaceId.eq(nepInterfaceId)
				.and(QIsisInterfaceConfiguration.isisInterfaceConfiguration.versionId.eq(versionId)))
				.stream().findFirst().orElse(null);
				
		if(isis != null)
		{
			UcmdbServiceProvider.getInstance().getIsisInterfaceConfigurationService().delete(isis);
		}
	}
	
}
