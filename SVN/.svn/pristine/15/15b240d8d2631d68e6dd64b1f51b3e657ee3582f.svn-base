package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.InvBoardType;
import com.nettom.ace.ucmdb.domain.repository.catalog.InvBoardTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvBoardTypeService extends UcmdbGenericEntityService<InvBoardType, String, InvBoardTypeRepository> {
	
	public List<InvBoardType> findByBoardTypeId(String boardTypeId) {
		return getRepository().findAllByBoardTypeId(boardTypeId);
	}
	
	public InvBoardType findFirstByBoardTypeId(String boardTypeId) {
		return getRepository().findFirstByBoardTypeId(boardTypeId);
	}
	
	public List<InvBoardType> findByBoardTypeCode(String boardTypeCode) {
		return getRepository().findByBoardTypeCode(boardTypeCode);
	}
	
	public InvBoardType findFirstByBoardTypeCode(String boardTypeCode) {
		return getRepository().findFirstByBoardTypeCode(boardTypeCode);
	}
}
