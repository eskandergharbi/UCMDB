package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.BoardTypeEquipmentProtectionDTO;
import com.nettom.ace.ucmdb.domain.dto.BoardTypePortDTO;
import com.nettom.ace.ucmdb.domain.dto.MotherBoardTypeBoardTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.MotherBoardTypeSlotDTO;
import com.nettom.ace.ucmdb.domain.dto.OdfTypeDTO;
import com.nettom.ace.ucmdb.domain.model.catalog.OdfType;
import com.nettom.ace.ucmdb.domain.repository.catalog.OdfTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class OdfTypeService extends UcmdbGenericEntityService<OdfType, String, OdfTypeRepository> {
	public OdfType findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}

	public OdfTypeDTO findOdfTypeDTOByName(String name) {
		try {
		OdfType odfType=findByName(name);
		OdfTypeDTO odfTypeDto =new OdfTypeDTO(odfType.getId(), odfType.getName(), odfType.getManufacturerId(), odfType.getManufacturerName(), odfType.getEqModelfamily(),
				odfType.getTypeCategory(),odfType.getTypeModel());
		if(odfType != null && odfType.getDefaultBoardType() != null)
		{
			  Set<BoardTypePortDTO> ports =UcmdbServiceProvider.getInstance().getBoardTypePortService().getPorts(odfType.getDefaultBoardType()); 
			  Set<MotherBoardTypeBoardTypeDTO> motherBoardTypeBoardTypes =UcmdbServiceProvider.getInstance().getMotherBoardTypeBoardTypeService().getMotherBoardTypeBoardTypes(odfType.getDefaultBoardType());
			  Set<MotherBoardTypeSlotDTO> motherBoardTypeSlots =UcmdbServiceProvider.getInstance().getMotherBoardTypeSlotService().getMotherBoardTypeSlots(odfType.getDefaultBoardType());
			  Set<BoardTypeEquipmentProtectionDTO> boardTypeEquipmentProtections = UcmdbServiceProvider.getInstance().getBoardTypeEquipmentProtectionService().getBoardTypeEquipmentProtections(odfType.getDefaultBoardType());

			
			  odfTypeDto.setBoardTypeEquipmentProtections(boardTypeEquipmentProtections);
			  odfTypeDto.setMotherBoardTypeBoardTypes(motherBoardTypeBoardTypes);
			  odfTypeDto.setMotherBoardTypeSlots(motherBoardTypeSlots);
			  odfTypeDto.setPorts(ports);
		}
		if(odfType != null && odfType.getDefaultBoardType() != null){
			odfTypeDto.setDefaultBoardType(UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(odfType.getDefaultBoardType()));
		}
		

		return odfTypeDto;
		}
		catch(Exception e)
		{
			throw e;
		}
	}
}
