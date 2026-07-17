package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.ThresholdTemplateDetails;
import com.nettom.ace.ucmdb.domain.repository.network.ThresholdTemplateDetailsRepository;

@Service
@Transactional(readOnly = true)
public class ThresholdTemplateDetailsService
		extends UcmdbGenericEntityService<ThresholdTemplateDetails, String, ThresholdTemplateDetailsRepository> {
	List<ThresholdTemplateDetails> findThresholdTemplateDetailsByNetStatus(NetStatus item) {
		if (item == null)
			return new ArrayList<ThresholdTemplateDetails>();
		return getRepository().findThresholdTemplateDetailsByNetStatus(item);
	}
}
