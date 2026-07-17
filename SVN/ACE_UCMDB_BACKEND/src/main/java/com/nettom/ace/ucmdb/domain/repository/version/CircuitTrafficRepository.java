package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.CircuitTraffic;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CircuitTrafficRepository extends UcmdbAbstractEntityRepository<CircuitTraffic, String>{

	List<CircuitTraffic> findByIdAndVersionId(String id, String versionId);

	CircuitTraffic findByVersionIdAndId(String versionId, String circuitId);
	Optional<CircuitTraffic> findByVersionIdAndObjectId(String versionId, String objectId);

	CircuitTraffic findFirstByProtectedId(String id);
}
