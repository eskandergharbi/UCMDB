package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeBoardType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MotherBoardTypeBoardTypeRepository
		extends UcmdbAbstractEntityRepository<MotherBoardTypeBoardType, String> {
	List<MotherBoardTypeBoardType> findByBoardTypeId(String boardTypeId);

}
