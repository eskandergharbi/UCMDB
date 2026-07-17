package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.repository.version.CellRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CellService extends UcmdbGenericEntityService<Cell, String, CellRepository>{

	public Cell findById(String id) {
		return getRepository().findById(id).orElse(null);
	}
}
