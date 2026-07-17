package com.nettom.ace.ucmdb.domain.service.common.sla;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.sla.enums.SlaConfigObjectType;
import com.nettom.ace.ucmdb.domain.repository.common.sla.SlaConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class SlaConfigurationService extends UcmdbGenericEntityService<SlaConfiguration, String, SlaConfigurationRepository> {

	public List<SlaConfiguration> findByObjectTypeAndActivationStatus(SlaConfigObjectType objectType, ActivationStatus status) {
		return getRepository().findByObjectTypeAndActivationStatus(objectType, status);
	}
}
