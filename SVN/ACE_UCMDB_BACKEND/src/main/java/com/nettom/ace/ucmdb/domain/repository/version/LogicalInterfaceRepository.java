package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.LogicalInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface LogicalInterfaceRepository extends UcmdbAbstractEntityRepository<LogicalInterface, String>{

	List<LogicalInterface> findByNodeIdAndVersionId(String nodeId, String versionId);
	Optional<LogicalInterface> findByIdAndVersionId(String id, String versionId);
	List<LogicalInterface> findByNodeIdAndVersionIdAndInterfaceName(String nodeId, String versionId, String name);
}
