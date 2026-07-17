package com.nettom.ace.ucmdb.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.dto.BgpVpnDto;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPVpnInstance;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPVpnInstanceRecord;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.QBGPVpnInstance;
import com.nettom.ace.ucmdb.domain.repository.version.BgpVpnInstanceRepository;
import com.querydsl.core.BooleanBuilder;

@Service
public class BgpVpnInstanceService extends UcmdbGenericEntityService<BGPVpnInstance, String, BgpVpnInstanceRepository> {
	@Autowired
	BgpVpnInstanceRecordService bgpVpnInstanceRecordService;

	public void saveBgpVpnDTO(BgpVpnDto item) {
		BGPVpnInstance vpnInstance = new BGPVpnInstance();
		vpnInstance.setId(item.getVpnId());
		vpnInstance.setVpnName(item.getVpnName());
		vpnInstance.setPreference(item.getPreference());
		vpnInstance.setPreferenceValue(item.getPreferenceValue());
		vpnInstance.setDefaultRoute(item.getDefaultRoute());
		vpnInstance.setVpnFamilyId(item.getVpnFamilyId());

		vpnInstance = saveBgpVpnInstance(vpnInstance);

		BGPVpnInstanceRecord vpnRecord = new BGPVpnInstanceRecord();
		vpnRecord.setId(item.getVpnRecordId());
		vpnRecord.setRouteProtocol(item.getRouteProtocol());
		vpnRecord.setProcessId(item.getProcessId());
		vpnRecord.setMed(item.getMed());
		vpnRecord.setRoutePolicy(item.getRoutePolicy());
		vpnRecord.setVpnInstanceId(vpnInstance.getId());

		bgpVpnInstanceRecordService.saveBgpVpnInstanceRecord(vpnRecord);
	}

	@Transactional
	public BGPVpnInstance saveBgpVpnInstance(BGPVpnInstance vpnInstance) {
		BGPVpnInstance vpnInstanceToSave = findDuplicate(vpnInstance);
		if (vpnInstanceToSave != null)
			return vpnInstanceToSave;

		if (vpnInstance.getId() == null) {
			vpnInstance.setId(getIdStatic());
			vpnInstanceToSave = vpnInstance;
		} else {
			vpnInstanceToSave = loadById(vpnInstance.getId());

			vpnInstanceToSave.setVpnName(vpnInstance.getVpnName());
			vpnInstanceToSave.setPreference(vpnInstance.getPreference());
			vpnInstanceToSave.setPreferenceValue(vpnInstance.getPreferenceValue());
			vpnInstanceToSave.setDefaultRoute(vpnInstance.getDefaultRoute());
			vpnInstanceToSave.setVpnFamilyId(vpnInstance.getVpnFamilyId());
		}
		return save(vpnInstanceToSave);
	}

	@Transactional
	public void deleteBgpVpnInstance(String vpnInstanceId) {
		deleteById(vpnInstanceId);
	}

	public BGPVpnInstance findDuplicate(BGPVpnInstance item) {
		QBGPVpnInstance instance = QBGPVpnInstance.bGPVpnInstance;
		BooleanBuilder builder = new BooleanBuilder();

		builder.and(item.getVpnName() != null ? instance.vpnName.eq(item.getVpnName()) : instance.vpnName.isNull());
		builder.and(item.getPreference() != null ? instance.preference.eq(item.getPreference())
				: instance.preference.isNull());
		builder.and(item.getPreferenceValue() != null ? instance.preferenceValue.eq(item.getPreferenceValue())
				: instance.preferenceValue.isNull());
		builder.and(item.getDefaultRoute() != null ? instance.defaultRoute.eq(item.getDefaultRoute())
				: instance.defaultRoute.isNull());
		builder.and(item.getVpnFamilyId() != null ? instance.vpnFamilyId.eq(item.getVpnFamilyId())
				: instance.vpnFamilyId.isNull());

		return getJPAQueryFactory().selectFrom(instance).where(builder).fetchFirst();
	}
}
