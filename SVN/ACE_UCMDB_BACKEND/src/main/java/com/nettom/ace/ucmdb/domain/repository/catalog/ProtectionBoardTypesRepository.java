
package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.ProtectionBoardTypes;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ProtectionBoardTypesRepository
		extends UcmdbAbstractEntityRepository<ProtectionBoardTypes, String> {
	List<ProtectionBoardTypes> findByShelfTypeId(String shelfTypeId);

}
