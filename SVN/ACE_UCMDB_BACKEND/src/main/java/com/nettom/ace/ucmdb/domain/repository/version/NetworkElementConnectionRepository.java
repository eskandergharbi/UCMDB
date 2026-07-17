package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NetworkElementConnectionRepository extends UcmdbAbstractEntityRepository<NetworkElementConnection, String>{

	NetworkElementConnection findByVersionIdAndId(String versionId, String id);
	List<NetworkElementConnection> findBySourceElementAndVersionId(String sourceElement, String versionId);
	boolean existsBySourceElementAndDestinationElementAndVersionId(String sourceElement, String destinationElement, String versionId);
}
