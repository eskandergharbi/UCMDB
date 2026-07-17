package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mobinets.nep.client.backend.support.IterableUtil;
import com.nettom.ace.ucmdb.domain.dto.BoardTypePortDTO;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypePort;
import com.nettom.ace.ucmdb.domain.repository.catalog.BoardTypePortRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class BoardTypePortService
		extends UcmdbGenericEntityService<BoardTypePort, String, BoardTypePortRepository> {

	public List<BoardTypePort> findByBoardTypeCode(String boardTypeCode) {
 		return IterableUtil.toList(getRepository().findAll(QBoardTypePort.boardTypePort.boardTypeId.eq(boardTypeCode)));
	}

	public Set<BoardTypePortDTO> getPorts(String defaultBoardType) {
		return findAnyMatching(QBoardTypePort.boardTypePort.boardTypeId.eq(defaultBoardType)).stream().map(btp->
	new	BoardTypePortDTO(btp.getId(), btp.getBoardTypePortId(),btp.getPortType(), btp.getPortIndex(),
				btp.getPortFrequency(), btp.getPortCaption(), btp.getDrawingIndex(), btp.getXPercentage(), btp.getYPercentage(),
				btp.getWidthPercentage(), btp.getHeightPercentage(), btp.getBoardTypeId(), btp.getChannelNumber(),
				btp.isHasFunctionnality(), btp.getPortFlowDirection(), btp.getTechnology(),
				btp.getPortMeduimType(), btp.getActivePortCaption())
		)
				.collect(Collectors.toSet());
	}

}
