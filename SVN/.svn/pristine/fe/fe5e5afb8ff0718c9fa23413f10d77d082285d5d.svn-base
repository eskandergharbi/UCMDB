package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.ipManagement.Adsl;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface AdslRepository extends UcmdbAbstractEntityRepository<Adsl, String> {
	@Query("SELECT a FROM Adsl a WHERE a.staticIP = :staticIP AND a.staticIP IS NOT NULL")
	Adsl findByStaticIP(@Param("staticIP") String staticIP);
}
