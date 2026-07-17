package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRanBsNode;
import com.nettom.ace.ucmdb.domain.repository.view.InvRanBsNodeRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.domain.service.RanBsNodeService;
import com.querydsl.core.types.Predicate;

@Service
public class InvRanBsNodeService extends NetworkElementService<InvRanBsNode, String, InvRanBsNodeRepository> {
	@Autowired
	private RanBsNodeService ranBsNodeService;
	
	@Override
	public void delete(InvRanBsNode invRanBsNode) {
		try {
			ranBsNodeService.deleteRanBs(invRanBsNode);
		} catch (UcmdbException msg) {
			getLogger().error(msg.getMessage());
		}
	}
	
	@Override
	public Page<InvRanBsNode> findAnyMatching(Pageable pageable, Predicate... filters) {
 		return super.findAnyMatching(pageable, filters);
	}
}
