package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IsisInterfaceConfigurationRepository extends UcmdbAbstractEntityRepository<IsisInterfaceConfiguration, String>{

	IsisInterfaceConfiguration findByIdAndVersionId(String id, String nepInterfaceId);
	@Transactional
    void deleteByNepInterfaceIdAndVersionId(String nepInterfaceId, String versionId);
	
	IsisInterfaceConfiguration findIsisInterfaceByNepInterfaceIdAndVersionId(String nepInterfaceId, String versionId);
}
