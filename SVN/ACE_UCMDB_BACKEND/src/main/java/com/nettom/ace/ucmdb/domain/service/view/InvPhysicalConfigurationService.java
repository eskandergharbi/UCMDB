package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvPhysicalConfiguration;
import com.nettom.ace.ucmdb.domain.repository.view.InvPhysicalConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvPhysicalConfigurationService extends UcmdbGenericEntityService<InvPhysicalConfiguration, String, InvPhysicalConfigurationRepository> {
	
}
