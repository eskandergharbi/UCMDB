package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ShelfTypeRepository extends UcmdbAbstractEntityRepository<ShelfType, String> {

	ShelfType findFirstByShelfTypeId(String id);

	List<ShelfType> findByCabinetTypeId(String id);


}
