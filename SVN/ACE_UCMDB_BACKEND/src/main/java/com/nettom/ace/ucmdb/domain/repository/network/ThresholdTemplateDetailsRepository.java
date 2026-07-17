package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.ThresholdTemplateDetails;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ThresholdTemplateDetailsRepository
		extends UcmdbAbstractEntityRepository<ThresholdTemplateDetails, String> {
	List<ThresholdTemplateDetails> findThresholdTemplateDetailsByNetStatus(NetStatus item);
}
