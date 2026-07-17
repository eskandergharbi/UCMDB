package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCoaxCable;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvCoaxCableRepository extends UcmdbAbstractEntityRepository<InvCoaxCable, String>{

	InvCoaxCable findByNameAndVersionId(String elementObjectId, String selectedVersionId);

}
