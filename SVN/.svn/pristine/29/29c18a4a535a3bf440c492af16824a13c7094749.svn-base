package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.OpticalSplitterType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModelCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.repository.catalog.OpticalSplitterTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.validation.BeanConverter;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OpticalSplitterTypeService extends UcmdbGenericEntityService<OpticalSplitterType, String, OpticalSplitterTypeRepository> {

	public OpticalSplitterType findByName(String name) {
		return getRepository().findByName(name);
	}
	public OpticalSplitterType getDefaultOpticalSplitterType() throws UcmdbException {
		try
		{
			
			// So model to be selected is the one with max number of boards <= number of splitters starting by sorting models by max boards in descending order.
			int numberOfSplitters = 8;
			
			Map<String, String> opticalSplitterTypes = findAll().stream().filter(e -> e.getTypeModel() != null)
			        .collect(Collectors.toMap(OpticalSplitterType::getId, OpticalSplitterType::getTypeModel));
			
			List<EquipmentModel> equipmodels = UcmdbServiceProvider.getInstance().getEquipmentModelService()
					.findAnyMatching(QEquipmentModel.equipmentModel.nodeType.equalsIgnoreCase(PossibleNodeType.Optical_Splitter.toString()))
					
					.stream()
			        .filter(e -> opticalSplitterTypes.containsValue(e.getDisplayName())).collect(Collectors.toList());
			
			Map<String, Integer> shelfTypeMap = new HashMap<>();
			for (EquipmentModel model : equipmodels)
			{
				List<EquipmentModelCabinetType> cabinetTypes = UcmdbServiceProvider.getInstance().getEquipmentModelCabinetTypeService().
						findAnyMatching(QEquipmentModelCabinetType.equipmentModelCabinetType.equipmentModelId.eq(model.getId()));
						
						
				for (EquipmentModelCabinetType cabtype : cabinetTypes)
				{
					List<ShelfType> shelfTypes = UcmdbServiceProvider.getInstance().getShelfTypeService()
							.findAnyMatching(QShelfType.shelfType.cabinetTypeId.eq(cabtype.getCabinetTypeId())
									.and(QShelfType.shelfType.cabinetTypeShelfTypeId.eq(cabtype.getId())));
					for (ShelfType shelftype : shelfTypes)
					{
						if(shelftype.getNumberOfSlot() != null && BeanConverter.toIntegerPrimitive(shelftype.getNumberOfSlot()) <= numberOfSplitters)
							shelfTypeMap.put(model.getDisplayName(), BeanConverter.toIntegerPrimitive(shelftype.getNumberOfSlot()));
					}
				}
			}
			Entry<String, Integer> filteredshelf = shelfTypeMap.entrySet().stream().sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).findFirst().orElse(null);
			
			if(filteredshelf != null)
			{
				String modeltype = filteredshelf.getKey();
				Entry<String, String> map = opticalSplitterTypes.entrySet().stream().filter(e -> modeltype.equals(e.getValue())).findFirst().orElse(null);
				OpticalSplitterType model = map != null ? loadById(map.getKey()) : null;
				return model;
			}
			
			return null;
			
		}
		catch(Exception e)
		{
			throw new UcmdbException(e.getMessage());
		}
		
	}
}
