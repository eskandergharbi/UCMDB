package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Set;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.catalog.FunctionalRole;
import com.nettom.ace.ucmdb.domain.model.view.network.InvCoreElement;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

public interface InvCoreElementRepository extends NetworkElementRepository<InvCoreElement, String> {

	@Query("SELECT f FROM CoreElementFunctRole cfr JOIN FunctionalRole f ON f.id = cfr.id.functionalRoleId WHERE cfr.id.coreElementId = :id")
	Set<FunctionalRole> findSelectedFunctionalRoles(@Param("id")String id);
}

