package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.data.repository.NoRepositoryBean;

import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@NoRepositoryBean
public interface NetworkElementRepository<E, ID> extends UcmdbAbstractEntityRepository<E, ID> {

	E findByNameAndVersionId(String name, String versionId);

	E findByObjectIdAndVersionId(String objectId, String versionId);
	
	E findByVersionIdAndId(String versionId,String elementId);

}
