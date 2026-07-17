package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperCable;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvCopperCableRepository extends UcmdbAbstractEntityRepository<InvCopperCable, String>{

	InvCopperCable findByNameAndVersionId(String elementObjectId, String selectedVersionId);

}
