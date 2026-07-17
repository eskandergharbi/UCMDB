package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeCabinet;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvNodeCabinetRepository extends UcmdbAbstractEntityRepository<InvNodeCabinet, String>{
	
	List<InvNodeCabinet> findByVersionIdAndObjectId(String version, String objectId);

	InvNodeCabinet findByObjectIdAndVersionId(String objectId, String versionId);

}
