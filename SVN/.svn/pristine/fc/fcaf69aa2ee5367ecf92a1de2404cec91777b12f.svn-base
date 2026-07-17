package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.gsm.GsmRoutingArea;

@Repository
public interface GsmRoutingAreaRepository extends UcmdbAbstractEntityRepository<GsmRoutingArea, String> {
	Optional<GsmRoutingArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<GsmRoutingArea> findByNameAndVersionId(String name, String versionId);
	Optional<GsmRoutingArea> findByIdAndVersionId(String id, String versionId);
}
