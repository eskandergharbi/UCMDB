package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvPowerBudgeting;
import com.nettom.ace.ucmdb.domain.repository.InvPowerBudgetingRepository;

@Service
public class InvPowerBudgetingService extends UcmdbGenericEntityService<InvPowerBudgeting, String, InvPowerBudgetingRepository> {

	public InvPowerBudgeting findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId).orElse(null);
	}
}
