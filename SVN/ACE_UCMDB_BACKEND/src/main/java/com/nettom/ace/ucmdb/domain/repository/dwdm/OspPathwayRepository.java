package com.nettom.ace.ucmdb.domain.repository.dwdm;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface OspPathwayRepository extends UcmdbAbstractEntityRepository<OspPathway, String>{

	OspPathway findByNameAndVersionId(String name, String versionId);

}
