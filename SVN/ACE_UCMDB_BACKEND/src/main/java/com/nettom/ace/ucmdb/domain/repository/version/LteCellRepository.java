package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface LteCellRepository extends UcmdbAbstractEntityRepository<LteCell, String> {
	
	/**
	 *  need to be replace by query dsl 
	 *  
	 **/ 
	Optional<LteCell> findByObjectId(String objectId);

	/**
	 *  need to be replace by query dsl 
	 *  
	 **/ 
 	Optional<LteCell> findByName(String name);
}
