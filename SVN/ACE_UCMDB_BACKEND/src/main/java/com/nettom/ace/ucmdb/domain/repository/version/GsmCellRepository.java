package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;
import java.util.Set;

import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmCell;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface GsmCellRepository extends UcmdbAbstractEntityRepository<GsmCell, String> {

 	Set<GsmCell> findByBts(@Param("nodeId") String nodeId);
 	Optional<GsmCell> findByObjectId(String objectId);
 	Optional<GsmCell> findByName(String name);
	GsmCell getGsmCellByObjectId(String objectId);
}
