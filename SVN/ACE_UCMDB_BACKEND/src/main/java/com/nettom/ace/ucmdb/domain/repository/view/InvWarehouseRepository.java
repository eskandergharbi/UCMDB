package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.warehouse.InvWarehouseView;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvWarehouseRepository extends UcmdbAbstractEntityRepository<InvWarehouseView, String> {
	
	InvWarehouseView findByWarehouseIdAndWarehouseName(String warehouseId,String warehouseName);
}