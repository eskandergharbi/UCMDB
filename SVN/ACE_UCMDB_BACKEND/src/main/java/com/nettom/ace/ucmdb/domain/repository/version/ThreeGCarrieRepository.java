package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCarrier;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ThreeGCarrieRepository extends UcmdbAbstractEntityRepository<ThreeGCarrier, String> {

	List<ThreeGCarrier> findByCell(String cell);
	Optional<ThreeGCarrier>findByNameOrObjectId(String name, String objectId);

}
