package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.InvBoardType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvBoardTypeRepository extends UcmdbAbstractEntityRepository<InvBoardType, String>{
	List<InvBoardType> findAllByBoardTypeId(String boardTypeId);

	InvBoardType findFirstByBoardTypeId(String boardTypeId);
	List<InvBoardType> findByBoardTypeCode(String boardTypeCode);

	InvBoardType findFirstByBoardTypeCode(String boardTypeCode);
}
