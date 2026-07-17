package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.gsm.Trx;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface TrxRepository extends UcmdbAbstractEntityRepository<Trx, String>{

	@Query("SELECT c.objectId from Trx t, GsmCell c where t.gsmcell=c.id and t.id=:id")
	String getGsmCellObjectId(@Param("id") String id);

 	Integer countTrxByGsmcell(String gsmcell);

	List<Trx> findTrxByGsmcell(String gsmcell);

	@Query("SELECT DISTINCT t.gsmcell FROM Trx t")
	List<String> findGsmCellIds();
	
	@Query("SELECT c.id FROM GsmCell c WHERE c.id = :cellId")
	String getCellId(@Param("cellId") String cellId);




}
