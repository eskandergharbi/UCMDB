package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.repository.catalog.BoardTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class BoardTypeService extends UcmdbGenericEntityService<BoardType, String, BoardTypeRepository> {

	public BoardType findByBoardTypeCode(String defaultBoardType) {
 		return getRepository().findByBoardTypeCode(defaultBoardType);
	}
	
	public BoardType findByBoardTypeId(String boardTypeId) {
		return getRepository().findFirstByBoardTypeId(boardTypeId);
	}

}
