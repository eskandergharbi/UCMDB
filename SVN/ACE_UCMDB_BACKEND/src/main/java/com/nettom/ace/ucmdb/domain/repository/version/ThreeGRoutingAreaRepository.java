package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.threeg.ThreeGRoutingArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ThreeGRoutingAreaRepository extends UcmdbAbstractEntityRepository<ThreeGRoutingArea, String>{
	Optional<ThreeGRoutingArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<ThreeGRoutingArea> findByNameAndVersionId(String name, String versionId);
	Optional<ThreeGRoutingArea> findByIdAndVersionId(String id, String versionId);
}
