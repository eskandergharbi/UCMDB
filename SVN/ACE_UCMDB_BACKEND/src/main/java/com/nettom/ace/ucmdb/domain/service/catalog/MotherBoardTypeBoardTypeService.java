package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.MotherBoardTypeBoardTypeDTO;
import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QMotherBoardTypeBoardType;
import com.nettom.ace.ucmdb.domain.repository.catalog.MotherBoardTypeBoardTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MotherBoardTypeBoardTypeService extends UcmdbGenericEntityService<MotherBoardTypeBoardType, String, MotherBoardTypeBoardTypeRepository> {

	public Set<MotherBoardTypeBoardTypeDTO> getMotherBoardTypeBoardTypes(String defaultBoardType) {
		 return findAnyMatching(QMotherBoardTypeBoardType.motherBoardTypeBoardType.boardTypeId.eq(defaultBoardType)).stream().map(mbtp->
	new	MotherBoardTypeBoardTypeDTO(mbtp.getId(), mbtp.getMotherBoardTypeBoardTypeId(), mbtp.getBoardTypeId(),
			mbtp.getBoardTypeCode(), mbtp.getDescription(), mbtp.getNodeType(), mbtp.getDisplayDescription(), mbtp.getStartingIndex(),
			mbtp.getHeight(), mbtp.getWidth())
		)
				.collect(Collectors.toSet());
	};
	
	
}
