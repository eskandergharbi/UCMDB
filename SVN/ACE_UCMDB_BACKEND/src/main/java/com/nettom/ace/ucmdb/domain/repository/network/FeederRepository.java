package com.nettom.ace.ucmdb.domain.repository.network;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.Feeder;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface FeederRepository extends UcmdbAbstractEntityRepository<Feeder, String> {

	Feeder findByObjectIdAndVersionId(String objectId, String versionId);

}
