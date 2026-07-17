package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.IPRoutingTableRecord;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvValidRoutingTable;
import com.nettom.ace.ucmdb.domain.repository.view.InvValidRoutingTableRepository;
import com.nettom.ace.ucmdb.domain.service.RoutingTableRecordService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvValidRoutingTableService extends UcmdbGenericEntityService<InvValidRoutingTable, String, InvValidRoutingTableRepository> {
	@Autowired
	RoutingTableRecordService routingTableRecordService;

	@Override
	public InvValidRoutingTable save(InvValidRoutingTable invValidRoutingTable) {
		IPRoutingTableRecord ipRoutingTableRecord = routingTableRecordService.saveRoutingTableRecord(invValidRoutingTable.toIPRoutingTableRecord(), false);
		return invValidRoutingTable.fromIPRoutingTableRecord(ipRoutingTableRecord);
	}
	
	@Override
	public void delete(InvValidRoutingTable invValidRoutingTable) {
		routingTableRecordService.deleteRoutingTableRecords(invValidRoutingTable.getNodeId(),Arrays.asList(invValidRoutingTable.toIPRoutingTableRecord()),false);
	}
}
