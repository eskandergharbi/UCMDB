package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface VirtualInterfaceRepository extends UcmdbAbstractEntityRepository<VirtualInterface, String> {
	Optional<VirtualInterface>findByIdAndVersionId(String id, String versionId);

	VirtualInterface findByNodeIdAndInterfaceName(String nodeId, String string);

	Collection<VirtualInterface> findByNodeIdAndVersionId(String nodeId, String versionId);
}
