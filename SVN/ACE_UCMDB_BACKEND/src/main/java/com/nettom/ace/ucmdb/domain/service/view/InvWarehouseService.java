package com.nettom.ace.ucmdb.domain.service.view;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.warehouse.InvWarehouseView;
import com.nettom.ace.ucmdb.domain.repository.view.InvWarehouseRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvWarehouseService extends UcmdbGenericEntityService<InvWarehouseView, String, InvWarehouseRepository> {
	
	public InvWarehouseView findByWarehouseIdAndWarehouseName(String warehouseId, String warehouseName) {
		return getRepository().findByWarehouseIdAndWarehouseName(warehouseId, warehouseName);
	}
}
