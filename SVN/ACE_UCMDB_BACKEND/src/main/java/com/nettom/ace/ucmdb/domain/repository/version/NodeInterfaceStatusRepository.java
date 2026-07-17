package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceStatus;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeInterfaceStatusRepository  extends UcmdbAbstractEntityRepository<NodeInterfaceStatus, String>{

	Optional<NodeInterfaceStatus> findNodeInterfaceStatusByName(String name);
}
