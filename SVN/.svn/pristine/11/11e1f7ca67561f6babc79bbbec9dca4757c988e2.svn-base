package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.warehouse.Warehouse;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface WarehouseRepository extends UcmdbAbstractEntityRepository<Warehouse, String> {
	public Warehouse findByWarehouseIdAndWarehouseName(String warehouseId, String warehouseName);
}