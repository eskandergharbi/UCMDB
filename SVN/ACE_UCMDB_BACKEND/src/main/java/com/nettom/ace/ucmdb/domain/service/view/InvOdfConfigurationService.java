package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOdfConfiguration;
import com.nettom.ace.ucmdb.domain.repository.view.InvOdfConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvOdfConfigurationService extends UcmdbGenericEntityService<InvOdfConfiguration, String, InvOdfConfigurationRepository> {
	
}
