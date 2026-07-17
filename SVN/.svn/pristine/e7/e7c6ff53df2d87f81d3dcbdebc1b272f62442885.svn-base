package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.BoardTypeEquipmentProtectionDTO;
import com.nettom.ace.ucmdb.domain.dto.BoardTypePortDTO;
import com.nettom.ace.ucmdb.domain.dto.MdfTypeDto;
import com.nettom.ace.ucmdb.domain.dto.MotherBoardTypeBoardTypeDTO;
import com.nettom.ace.ucmdb.domain.dto.MotherBoardTypeSlotDTO;
import com.nettom.ace.ucmdb.domain.model.catalog.CopperDistributionFrameType;
import com.nettom.ace.ucmdb.domain.repository.catalog.CopperDistributionFrameTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CopperDistributionFrameTypeService extends UcmdbGenericEntityService<CopperDistributionFrameType, String, CopperDistributionFrameTypeRepository> {
	public static final String DEFAULT_MDF_TYPE = "MDFH_HUAWEI_3";
	public CopperDistributionFrameType findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
	public MdfTypeDto findMdfTypeDTOByName(String name) {
		try
		{
			CopperDistributionFrameType mdfType = UcmdbServiceProvider.getInstance().getCopperDistributionFrameTypeService().findByName(name);
			MdfTypeDto mdfTypeDto =new 
					 MdfTypeDto(mdfType.getId(), mdfType.getName(), mdfType.getManufacturerId(), mdfType.getManufacturerName(), mdfType.getEqModelfamily(),
							 mdfType.getTypeCategory(),mdfType.getTypeModel(),mdfType.isAutoCreateBsw());
			if(mdfType != null && mdfType.getDefaultBoardType() != null)
			{
				  Set<BoardTypePortDTO> ports =UcmdbServiceProvider.getInstance().getBoardTypePortService().getPorts(mdfType.getDefaultBoardType()); 
				  Set<MotherBoardTypeBoardTypeDTO> motherBoardTypeBoardTypes =UcmdbServiceProvider.getInstance().getMotherBoardTypeBoardTypeService(). getMotherBoardTypeBoardTypes(mdfType.getDefaultBoardType());
				  Set<MotherBoardTypeSlotDTO> motherBoardTypeSlots =UcmdbServiceProvider.getInstance().getMotherBoardTypeSlotService().getMotherBoardTypeSlots(mdfType.getDefaultBoardType());
				  Set<BoardTypeEquipmentProtectionDTO> boardTypeEquipmentProtections = UcmdbServiceProvider.getInstance().getBoardTypeEquipmentProtectionService().getBoardTypeEquipmentProtections(mdfType.getDefaultBoardType());

				
				  mdfTypeDto.setBoardTypeEquipmentProtections(boardTypeEquipmentProtections);
				  mdfTypeDto.setMotherBoardTypeBoardTypes(motherBoardTypeBoardTypes);
				  mdfTypeDto.setMotherBoardTypeSlots(motherBoardTypeSlots);
				  mdfTypeDto.setPorts(ports);
				  
					if(mdfType != null && mdfType.getDefaultBoardType() != null){
						mdfTypeDto.setDefaultBoardType(UcmdbServiceProvider.getInstance().getBoardTypeService().findByBoardTypeId(mdfType.getDefaultBoardType()));
					}
			}
			return mdfTypeDto;
		}
		catch(Exception e)
		{
			throw e;
		}
	}
}
