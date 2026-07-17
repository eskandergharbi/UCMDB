package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.InvXDSLSplitter;
import com.nettom.ace.ucmdb.domain.repository.view.InvXDSLSplitterRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.network.XdslSplitterService;

@Service
public class InvXDSLSplitterService extends NetworkElementService<InvXDSLSplitter, String, InvXDSLSplitterRepository> {

	@Autowired
	private XdslSplitterService xdslSplitterService;
	@Override
	public void delete(InvXDSLSplitter invXDSLSplitter) {
		try {
			xdslSplitterService.deleteXDSLSplitter(invXDSLSplitter);
		}catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
}
