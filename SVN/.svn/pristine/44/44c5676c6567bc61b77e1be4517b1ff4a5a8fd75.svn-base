package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.repository.view.InvTrauBoardRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.TrauBoardService;

@Service
public class InvTrauBoardService extends NetworkElementService<InvTrauBoard, String, InvTrauBoardRepository> {
	
	@Autowired
	private TrauBoardService trauBoardService;
	
	@Override
	public void delete(InvTrauBoard invTrauBoard) {
		try {
			trauBoardService.deleteTrauBoard(invTrauBoard);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
}
