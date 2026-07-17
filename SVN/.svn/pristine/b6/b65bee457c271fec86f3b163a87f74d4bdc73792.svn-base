package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.TrackingArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface TrackingAreaRepository extends UcmdbAbstractEntityRepository<TrackingArea, String> {
	Optional<TrackingArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<TrackingArea> findByNameAndVersionId(String name, String versionId);
	Optional<TrackingArea> findByIdAndVersionId(String id, String versionId);
}
