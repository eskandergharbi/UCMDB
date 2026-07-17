package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPVpnInstanceRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPVpnInstanceRecord;
import com.nettom.ace.ucmdb.domain.repository.version.BgpVpnInstanceRecordRepository;

@Service
public class BgpVpnInstanceRecordService
		extends UcmdbGenericEntityService<BGPVpnInstanceRecord, String, BgpVpnInstanceRecordRepository> {
	@Transactional
	public BGPVpnInstanceRecord saveBgpVpnInstanceRecord(BGPVpnInstanceRecord vpnInstanceRecord) {
		BGPVpnInstanceRecord vpnInstanceRecordToSave = null;
		if(vpnInstanceRecord.getId() == null) {
			vpnInstanceRecord.setId(getIdStatic());
			vpnInstanceRecordToSave = vpnInstanceRecord;
		}else {
			vpnInstanceRecordToSave = loadById(vpnInstanceRecord.getId());
			
			vpnInstanceRecordToSave.setRouteProtocol(vpnInstanceRecord.getRouteProtocol());;
			vpnInstanceRecordToSave.setProcessId(vpnInstanceRecord.getProcessId());
			vpnInstanceRecordToSave.setMed(vpnInstanceRecord.getMed());
			vpnInstanceRecordToSave.setRoutePolicy(vpnInstanceRecord.getRoutePolicy());
			vpnInstanceRecordToSave.setVpnInstanceId(vpnInstanceRecord.getVpnInstanceId());
		}
		return save(vpnInstanceRecordToSave);
	}
	
	@Transactional 
	public void deleteBgpVpnInstanceRecord(BGPVpnInstanceRecord vpnInstanceRecord) {
		deleteById(vpnInstanceRecord.getId());
	}

	public boolean isUsedByManyRecords(String bgpVpnInstanceId) {
		QBGPVpnInstanceRecord vpnInstanceRecord = QBGPVpnInstanceRecord.bGPVpnInstanceRecord;
		Long count = getJPAQueryFactory()
		        .select(vpnInstanceRecord.count())
		        .from(vpnInstanceRecord)
		        .where(vpnInstanceRecord.vpnInstanceId.eq(bgpVpnInstanceId))
		        .fetchOne();
		return count > 1;
	}
}
