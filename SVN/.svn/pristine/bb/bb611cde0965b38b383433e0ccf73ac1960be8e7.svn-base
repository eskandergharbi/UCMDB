package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.MotherBoardTypeSlotDTO;
import com.nettom.ace.ucmdb.domain.model.catalog.MotherBoardTypeSlot;
import com.nettom.ace.ucmdb.domain.model.catalog.QMotherBoardTypeSlot;
import com.nettom.ace.ucmdb.domain.repository.catalog.MotherBoardTypeSlotRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class MotherBoardTypeSlotService extends UcmdbGenericEntityService<MotherBoardTypeSlot, String, MotherBoardTypeSlotRepository> {

	public Set<MotherBoardTypeSlotDTO> getMotherBoardTypeSlots(String defaultBoardType) {
		 return findAnyMatching(QMotherBoardTypeSlot.motherBoardTypeSlot.boardTypeId.eq(defaultBoardType)).stream().map(mbts->
			new MotherBoardTypeSlotDTO(mbts.getId(), mbts.getBoardTypeId(), mbts.getIndexOnSlot(), mbts.getXPercentage(), mbts.getYPercentage(), 
					mbts.getWidthPercentage(), mbts.getHeightPercentage()))
						.collect(Collectors.toSet());
			};
			
	}
	

