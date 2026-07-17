package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.warehouse.Warehouse;
import com.nettom.ace.ucmdb.domain.repository.version.WarehouseRepository;

@Service
public class WarehouseService extends FollowedEntityService<Warehouse, String, WarehouseRepository> {
	
	public Warehouse findByWarehouseIdAndWarehouseName(String warehouseId, String warehouseName) {
		return getRepository().findByWarehouseIdAndWarehouseName(warehouseId, warehouseName);
	}
	
}
