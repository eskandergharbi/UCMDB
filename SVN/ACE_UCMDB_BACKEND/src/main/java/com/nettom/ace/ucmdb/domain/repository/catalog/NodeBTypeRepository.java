package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeBTypeRepository extends UcmdbAbstractEntityRepository<NodeBType, String>{

	NodeBType findByRoleTypeContainer(String roleTypeContainer);

	public NodeBType findNodeBTypeByName(String name);


}
