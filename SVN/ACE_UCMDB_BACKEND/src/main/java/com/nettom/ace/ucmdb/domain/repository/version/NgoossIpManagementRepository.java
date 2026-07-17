package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.ipManagement.NgoossIpManagement;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NgoossIpManagementRepository extends UcmdbAbstractEntityRepository<NgoossIpManagement, String> {
	 @Query("SELECT n FROM NgoossIpManagement n WHERE n.ripePrefix = :ripePrefix")
	    NgoossIpManagement findByRipePrefix(@Param("ripePrefix") String ripePrefix);
}
