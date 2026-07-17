package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeShelf;
import com.nettom.ace.ucmdb.domain.repository.view.InvNodeShelfRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvNodeShelfService extends UcmdbGenericEntityService<InvNodeShelf, String, InvNodeShelfRepository> {
	
	public InvNodeShelf findByNodeIdAndCabinetIndexAndShelfIndex(String nodeId, int cabinetIndex, int shelfIndex) {
 		return getRepository().findByNodeIdAndCabinetIndexAndShelfIndex(nodeId,cabinetIndex,shelfIndex);
	}
	
}
