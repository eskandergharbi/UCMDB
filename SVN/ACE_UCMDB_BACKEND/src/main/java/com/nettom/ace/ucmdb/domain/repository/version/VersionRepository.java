package com.nettom.ace.ucmdb.domain.repository.version;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VersionRepository extends UcmdbAbstractEntityRepository<Version, String> {

	@Modifying
	@Transactional
	@Query(value = "CALL empty_version(:versionId)", nativeQuery = true)
	void emptyVersion(@Param("versionId") String versionId);
	
	@Modifying
	@Transactional
	@Query(value = "CALL delete_version(:versionId)", nativeQuery = true)
	void deleteVersion(@Param("versionId") String versionId);
}
