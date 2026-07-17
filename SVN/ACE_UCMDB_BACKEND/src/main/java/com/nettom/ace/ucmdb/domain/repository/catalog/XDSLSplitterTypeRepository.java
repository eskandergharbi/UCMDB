package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface XDSLSplitterTypeRepository extends UcmdbAbstractEntityRepository<XDSLSplitterType,String>{
	Optional<XDSLSplitterType> findXDSLSplitterTypeByName(String name);
}
