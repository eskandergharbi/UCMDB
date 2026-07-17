package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;

import org.springframework.data.jpa.repository.Query;

import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;

public interface RouterRepository extends NetworkElementRepository<Router, String> {

	String findRsvpNameById(String Id);

	@Query("SELECT r from Router r, RouterType type where r.type=type.id and type.typeCategory = :routerTypeCategory")
	Collection<Router> findByRouterCategory(String versionId, String routerTypeCategory);

}
