package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOpticalSplitter;
import com.nettom.ace.ucmdb.domain.repository.view.InvOpticalSplitterRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.network.OpticalSplitterService;

@Service
public class InvOpticalSplitterService
		extends NetworkElementService<InvOpticalSplitter, String, InvOpticalSplitterRepository> {

	@Autowired
	private OpticalSplitterService opticalSplitterService;

	@Override
	public void delete(InvOpticalSplitter invNode) {
		try {
			opticalSplitterService.deleteOpticalSplitter(invNode, invNode.getVersionId());
		} catch (UcmdbException e) {
 			getLogger().error("Errr whie deeting ptica spiiter",e);
 			throw new RuntimeException(e.getMessage());
		}

	}
}
