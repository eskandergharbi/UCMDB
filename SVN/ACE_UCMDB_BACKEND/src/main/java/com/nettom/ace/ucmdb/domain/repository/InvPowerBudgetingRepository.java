package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvPowerBudgeting;

public interface InvPowerBudgetingRepository extends UcmdbAbstractEntityRepository<InvPowerBudgeting, String> {
	Optional<InvPowerBudgeting> findByObjectIdAndVersionId(String objectId, String versionId);
}
