package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvVrfRoutingTable;
import com.nettom.ace.ucmdb.domain.repository.view.InvVrfRoutingTableRepository;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvVrfRoutingTableService extends UcmdbGenericEntityService<InvVrfRoutingTable, String, InvVrfRoutingTableRepository> {
	
	@Autowired
	RoutingTableRecordService routingTableRecordService;
	
	@Override
	public InvVrfRoutingTable save(InvVrfRoutingTable invVrfRoutingTable) {
		IpVrfRecord ipVrfRecord = (IpVrfRecord) routingTableRecordService.saveIpVrfRecord(invVrfRoutingTable.toIpVrfRecord(), false);
		return invVrfRoutingTable.fromIpVrfRecord(ipVrfRecord);
	}
	
	@Override
	public void delete(InvVrfRoutingTable invVrfRoutingTable) {
		routingTableRecordService.deleteIpVrfRecords(invVrfRoutingTable.getNodeId(),Arrays.asList(invVrfRoutingTable.toIpVrfRecord()),false);
	}
	
}
