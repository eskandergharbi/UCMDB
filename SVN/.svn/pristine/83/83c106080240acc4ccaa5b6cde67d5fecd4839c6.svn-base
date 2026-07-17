package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Collection;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFOCable;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvFOCableRepository extends UcmdbAbstractEntityRepository<InvFOCable, String>{

	InvFOCable findByNameAndVersionId(String elementObjectId, String selectedVersionId);
	
	Collection<InvFOCable> findByVersionIdAndOspPathwayId(String versionId, String ospPathwayId);

}
