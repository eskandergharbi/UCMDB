package com.nettom.ace.ucmdb.domain.repository.dwdm;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface OspPathwayTypeRepository extends UcmdbAbstractEntityRepository<OspPathwayType, String>{

	OspPathwayType findOspPathwayTypeByName(String name);

}
