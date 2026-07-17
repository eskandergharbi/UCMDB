package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;


public interface EquipmentModelCabinetTypeRepository extends UcmdbAbstractEntityRepository<EquipmentModelCabinetType, String> {

	List<EquipmentModelCabinetType> findByDisplayName(String model);

	List<EquipmentModelCabinetType> findByEquipmentModelId(String equipmentModelId);

}
