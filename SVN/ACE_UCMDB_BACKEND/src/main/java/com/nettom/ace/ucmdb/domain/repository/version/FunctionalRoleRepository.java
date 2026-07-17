package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface FunctionalRoleRepository extends UcmdbAbstractEntityRepository<FunctionalRole, String> {

	List<FunctionalRole> findByCatalogAndId(String catalog, String id);

	@Query("SELECT f FROM FunctionalRole f JOIN CoreElementTypeFunctionalRole ctfr ON f.id = ctfr.id.functionalRoleId WHERE ctfr.id.coreElementTypeId = :typeId")
	List<FunctionalRole> findCoreElementType(@Param("typeId") String typeId);

	FunctionalRole findByNameIgnoreCase(String name);

}
