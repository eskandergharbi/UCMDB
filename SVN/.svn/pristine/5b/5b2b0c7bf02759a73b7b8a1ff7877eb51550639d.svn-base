package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperSubUnit;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CopperSubUnitRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CopperSubUnitService extends UcmdbGenericEntityService<CopperSubUnit, String, CopperSubUnitRepository>{

	public List<CopperSubUnit> findCopperSubUnitByCable(String cable) {
		return getRepository().findCopperSubUnitByCable(cable);
	}
	
	
	@Transactional
	public Set<CopperSubUnit> createSubUnits(CopperCable copperCable) {
		Set<CopperSubUnit> copperSubUnits = null;
		CopperCableType copperCableType = null;
		if(copperCable != null && copperCable.getType() != null) {
			copperCableType = UcmdbServiceProvider.getInstance().getCopperCableTypeService().loadById(copperCable.getType());
		}
		if(copperCableType != null && copperCableType.getSubUnitNumber() > 0 && copperCableType.getPairsNumber() > 0 && copperCableType.getPairsNumberPerUnit() > 0)
		{
			Integer subUnitNumber = copperCableType.getSubUnitNumber();
			Integer pairsNumber = copperCableType.getPairsNumberPerUnit();
			copperSubUnits = new HashSet<CopperSubUnit>();
			for (int i = 0; i < subUnitNumber; i++)
			{
				String subUnitName = "subUnit_" + (i + 1);
				CopperSubUnit copperSubUnit = new CopperSubUnit(getIdStatic(), copperCable.getId(), subUnitName, null);
				UcmdbServiceProvider.getInstance().getCopperSubUnitService().save(copperSubUnit);
				UcmdbServiceProvider.getInstance().getCopperPairService().createCopperPairs(copperSubUnit, pairsNumber,copperCable.getVersionId());
				copperSubUnits.add(copperSubUnit);
				
			}
		}
		return copperSubUnits;
	}

}
