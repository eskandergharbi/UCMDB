package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGCell;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ThreeGCellRepository extends UcmdbAbstractEntityRepository<ThreeGCell, String> {

//	List<ThreeGCell> findByName(String btsOrNodeB);
	Optional<ThreeGCell> findByObjectId(String objectId);
	
	Optional<ThreeGCell> findByName(String objectId);
	//@Query("SELECT v from ThreeGCell c, Bts b, Version v where c.bts=b.id and b.versionId=v.id  and c.id=:cellid")
	//Version findVersionByCellId(@Param("cellid") String cellid);

	//@Query("SELECT l.objectId from GsmLocationArea l , ThreeGCell c where c.locId=l.id and c.id=:cellId")
	//String findLocationAreaObjectIdByCellId(@Param("cellId") String cellId);

}
