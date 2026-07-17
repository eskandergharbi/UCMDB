package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.slaconfiguration.InvSlaConfiguration;
import com.nettom.ace.ucmdb.domain.repository.view.InvSlaConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvSlaConfigurationService extends UcmdbGenericEntityService<InvSlaConfiguration, String, InvSlaConfigurationRepository> {
	
	public InvSlaConfiguration findSlaConfigurationByNeIdAndNeTypeAndVersionId(String neId, PossibleNodeType nodeType, String versionId) {
		return getRepository().findServiceAccountByNeIdAndNeTypeAndVersionId(neId, nodeType, versionId);
	}
	
	public List<InvSlaConfiguration> findByName(String name) {
		return getRepository().findByName(name);
	}
	
}
