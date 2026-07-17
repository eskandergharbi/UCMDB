package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.CircuitTrafficDestination;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CircuitTrafficDestinationRepository extends UcmdbAbstractEntityRepository<CircuitTrafficDestination, String>{

	List<CircuitTrafficDestination> findByIdAndNodeType(String id, PossibleNodeType nodeType);

	CircuitTrafficDestination findByVersionIdAndId(String versionId, String id);

}
