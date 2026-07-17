package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvRanInterfaceRepository extends UcmdbAbstractEntityRepository<InvRanInterface, String> {

	InvRanInterface findByNameAndVersionId(String elementName, String selectedVersionId);

}
