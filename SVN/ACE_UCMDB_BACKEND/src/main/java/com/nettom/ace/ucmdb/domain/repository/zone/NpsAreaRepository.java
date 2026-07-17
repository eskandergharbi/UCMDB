package com.nettom.ace.ucmdb.domain.repository.zone;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface NpsAreaRepository extends UcmdbAbstractEntityRepository<NpsArea, String>{

	NpsArea findByAreaLevelAndNameIgnoreCase(Integer level, String name);

	Optional<NpsArea> findByParentAreaId(String ParentAreaId);
	Optional<NpsArea> findByName(String name);
}
