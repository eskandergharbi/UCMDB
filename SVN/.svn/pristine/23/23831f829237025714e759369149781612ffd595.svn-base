package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.ServiceTrailHop;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ServiceTrailHopRepository extends UcmdbAbstractEntityRepository<ServiceTrailHop, String>{

	List<ServiceTrailHop> findByOspConnectionIdAndVersionId(String ospConnectionId, String versionId);

}
