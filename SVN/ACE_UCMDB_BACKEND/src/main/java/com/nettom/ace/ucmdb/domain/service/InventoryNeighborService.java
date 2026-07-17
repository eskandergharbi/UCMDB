package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.InventoryNeighbor;
import com.nettom.ace.ucmdb.domain.repository.version.InventoryNeighborRepository;

@Service
public class InventoryNeighborService extends UcmdbGenericEntityService<InventoryNeighbor, String,InventoryNeighborRepository>{

	public void deleteCellNeighbor(String id, String versionId) {
		if(id != null) {
			deleteById(id);
		}
	}
	
	public List<InventoryNeighbor> findByCellIdAndVersionId(String cellId,String versionId) {
		return getRepository().findByCellIdAndVersionId(cellId,versionId);
	}

}
