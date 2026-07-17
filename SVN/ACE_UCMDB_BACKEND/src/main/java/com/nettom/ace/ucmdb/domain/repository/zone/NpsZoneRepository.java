package com.nettom.ace.ucmdb.domain.repository.zone;


import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.network.zone.ZoneCategory;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface NpsZoneRepository extends UcmdbAbstractEntityRepository<NpsZone, String>{
	
	NpsZone findByNameIgnoreCase(String zone);
//	Optional<NpsZone> findByElementId(String elementId);
	Optional<NpsZone> findByObjectIdAndName(String objectId, String name);
	
	Optional<NpsZone> findByZoneCategoryAndName(ZoneCategory category, String name);
}

