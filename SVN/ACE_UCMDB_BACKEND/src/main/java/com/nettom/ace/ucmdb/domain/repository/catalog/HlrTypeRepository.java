package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.HlrType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface HlrTypeRepository extends UcmdbAbstractEntityRepository<HlrType, String>{

	HlrType findByName(String name);
}
