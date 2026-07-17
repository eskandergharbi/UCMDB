package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.InventoryNeighbor;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InventoryNeighborRepository extends UcmdbAbstractEntityRepository<InventoryNeighbor, String>{

	List<InventoryNeighbor> findByCellIdAndVersionId(String cellId, String versionId);

}
