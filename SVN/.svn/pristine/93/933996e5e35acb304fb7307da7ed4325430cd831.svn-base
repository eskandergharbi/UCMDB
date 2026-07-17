package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.ipaddress.IPRange;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface IPRangeRepository extends UcmdbAbstractEntityRepository<IPRange, String>{

	 @Query("SELECT r FROM IPRange r WHERE " +
	           "r.versionId = :versionId AND " +
	           "((:fromIp < r.fromIP AND :toIp > r.fromIP AND :toIp < r.toIP) OR " +
	           "(:fromIp > r.fromIP AND :fromIp < r.toIP AND :toIp > r.toIP) OR " +
	           "(:fromIp = r.fromIP AND :toIp = r.toIP)) AND " +
	           "(:id IS NULL OR r.id != :id)")
	    List<IPRange> findOverlappingOrExactMatch(@Param("versionId") String versionId,
	                                              @Param("fromIp") String fromIp,
	                                              @Param("toIp") String toIp,
	                                              @Param("id") String id);

}
