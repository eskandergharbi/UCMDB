package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CoaxCableToOspPathwayMappingRepository extends UcmdbAbstractEntityRepository<CoaxCableToOspPathwayMapping, String>{

	List<CoaxCableToOspPathwayMapping> findCoaxCableToOspPathwayMappingByCoaxCable(@Param("coaxCable")String coaxCable);

}
