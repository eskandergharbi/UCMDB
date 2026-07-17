package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.gsm.Bts;

@Repository
public interface BTSRepository extends NetworkElementRepository<Bts, String> {

	@Query("SELECT s.objectId from Site s, Bts b where b.id=:btsId and b.site=s.id")
	public String findBtsSiteObjectId(@Param("btsId") String btsId);
	Optional<Bts> findByIdAndVersionId(String id, String versionId);
}
