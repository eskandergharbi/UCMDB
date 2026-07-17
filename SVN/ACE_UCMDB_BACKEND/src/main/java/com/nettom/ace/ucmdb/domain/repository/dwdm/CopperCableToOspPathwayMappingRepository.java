package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CopperCableToOspPathwayMappingRepository extends UcmdbAbstractEntityRepository<CopperCableToOspPathwayMapping, String>{

	List<CopperCableToOspPathwayMapping> findCopperCableToOspPathwayMappingByCopperCable(String copperCable);

}
