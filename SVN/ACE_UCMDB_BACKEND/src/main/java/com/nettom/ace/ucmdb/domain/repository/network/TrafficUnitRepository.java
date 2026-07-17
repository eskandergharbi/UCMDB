package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface TrafficUnitRepository extends UcmdbAbstractEntityRepository<TrafficUnit, String>{
	List<TrafficUnit> findAllByVersionId(String versionId);

	List<TrafficUnit> findByTransmissionLinkId(String trLinkId);

}

