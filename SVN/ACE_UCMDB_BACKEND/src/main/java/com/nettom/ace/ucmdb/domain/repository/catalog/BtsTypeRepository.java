package com.nettom.ace.ucmdb.domain.repository.catalog;

import com.nettom.ace.ucmdb.domain.model.catalog.BtsType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface BtsTypeRepository extends UcmdbAbstractEntityRepository<BtsType, String> {

	BtsType findByRoleTypeContainer(String roleTypeContainer);

}
