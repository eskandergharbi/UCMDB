package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxSubUnit;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CoaxSubUnitRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class CoaxSubUnitService extends UcmdbGenericEntityService<CoaxSubUnit, String, CoaxSubUnitRepository>{
	
	List<CoaxSubUnit> findCoaxSubUnitByCable(String cable){
		return getRepository().findCoaxSubUnitByCable(cable);
	}
	
	
	public Set<CoaxSubUnit> createSubUnits(CoaxCable coaxCable) {
		Set<CoaxSubUnit> copperSubUnits = null;
		CoaxCableType coaxCableType = null;
		if(coaxCable != null && coaxCable.getType() != null) {
			coaxCableType = UcmdbServiceProvider.getInstance().getCoaxCableTypeService().loadById(coaxCable.getType());
		}
		if(coaxCableType != null && coaxCableType.getNoOfQuads() > 0 && coaxCableType.getNumberOfCores() > 0 )
		{
			Integer subUnitNumber = coaxCableType.getNoOfQuads();
			Integer pairsNumber = coaxCableType.getNumberOfCores();
			copperSubUnits = new HashSet<CoaxSubUnit>();
			for (int i = 0; i < subUnitNumber; i++)
			{
				String subUnitName = "Quad_" + (i + 1);
				CoaxSubUnit copperSubUnit = new CoaxSubUnit(getIdStatic(), coaxCable.getElementId(), subUnitName, null);
				UcmdbServiceProvider.getInstance().getCoaxSubUnitService().save(copperSubUnit);
				UcmdbServiceProvider.getInstance().getCoaxPairService().createCoaxPairs(copperSubUnit, pairsNumber,coaxCable.getVersionId());
				copperSubUnits.add(copperSubUnit);
			}
		}
		return copperSubUnits;
	}

}
