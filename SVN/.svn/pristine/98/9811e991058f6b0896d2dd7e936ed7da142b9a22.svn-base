package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvSRanController;
import com.nettom.ace.ucmdb.domain.repository.view.InvSRanControllerRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.SRanControllerService;

@Service
public class InvSRanControllerService extends NetworkElementService<InvSRanController, String, InvSRanControllerRepository> {
	
	@Autowired
	private SRanControllerService sRanControllerService;
	@Override
	public void delete(InvSRanController invSRanController) {
		try {
			sRanControllerService.deleteSRanController(invSRanController);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
}
