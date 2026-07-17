package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.BoardTypeEquipmentProtectionDTO;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypeEquipmentProtection;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypeEquipmentProtection;
import com.nettom.ace.ucmdb.domain.repository.catalog.BoardTypeEquipmentProtectionRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;



@Service
public class BoardTypeEquipmentProtectionService
		extends UcmdbGenericEntityService<BoardTypeEquipmentProtection, String, BoardTypeEquipmentProtectionRepository> {

	public Set<BoardTypeEquipmentProtectionDTO> getBoardTypeEquipmentProtections(String defaultBoardType) {
		  return findAnyMatching(QBoardTypeEquipmentProtection.boardTypeEquipmentProtection.boardTypeId.eq(defaultBoardType)).stream().map(btEp->
		 new BoardTypeEquipmentProtectionDTO(btEp.getId(),btEp.getCatalogId(),btEp.getBoardTypeId(),btEp.getEquipmentModel()))
					.collect(Collectors.toSet());
		};;
	}

	


