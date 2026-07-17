package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.repository.catalog.EquipmentModelCabinetTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
@Service
public class EquipmentModelCabinetTypeService extends UcmdbGenericEntityService<EquipmentModelCabinetType, String, EquipmentModelCabinetTypeRepository> {

	public EquipmentModelCabinetType findByDisplayName(String displayName) {
		return findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.displayName.eq(displayName))
				.stream().findFirst().orElseGet(null);
	}
	public List<EquipmentModelCabinetType> findAllByDisplayName(String displayName) {
		return findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.displayName.eq(displayName));
	}
	public List<EquipmentModelCabinetType> findAllByCabinetTypeId(String cabinetTypeId) {
		return findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.cabinetTypeId.eq(cabinetTypeId));
	}
}
