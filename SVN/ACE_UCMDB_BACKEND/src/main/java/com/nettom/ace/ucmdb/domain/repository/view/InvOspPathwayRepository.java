package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvOspPathwayRepository extends UcmdbAbstractEntityRepository<InvOspPathway, String>{

	InvOspPathway findByNameAndVersionId(String elementObjectId, String selectedVersionId);

}
