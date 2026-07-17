package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCapacityPlanningInfo;
import com.nettom.ace.ucmdb.domain.repository.view.InvCapacityPlanningInfoRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCapacityPlanningInfoService extends UcmdbGenericEntityService<InvCapacityPlanningInfo, String, InvCapacityPlanningInfoRepository> {
	public void saveInvCapacityPlanningInfo(InvCapacityPlanningInfo entity) {
		entity.setId(getIdStatic());
		super.save(entity);
	}
}
