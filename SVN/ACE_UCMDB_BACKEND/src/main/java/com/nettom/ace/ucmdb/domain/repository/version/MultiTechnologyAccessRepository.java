package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.MultiTechnologyAccess;

public interface MultiTechnologyAccessRepository extends NetworkElementRepository<MultiTechnologyAccess, String> {
	Optional<MultiTechnologyAccess> findByObjectIdAndNameIgnoreCase(String objectId, String name);

}
