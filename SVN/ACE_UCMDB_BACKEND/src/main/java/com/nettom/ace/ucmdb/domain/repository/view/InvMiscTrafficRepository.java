package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.InvMiscTraffic;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvMiscTrafficRepository extends UcmdbAbstractEntityRepository<InvMiscTraffic, String>{

	InvMiscTraffic findByObjectIdAndVersionId(String editedelementId, String selectedVersionId);

}
