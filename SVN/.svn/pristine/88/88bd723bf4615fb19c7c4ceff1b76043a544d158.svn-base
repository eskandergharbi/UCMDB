package com.nettom.ace.ucmdb.domain.repository.network.threeg;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.threeg.ServiceArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface ServiceAreaRepository extends UcmdbAbstractEntityRepository<ServiceArea, String> {
	Optional<ServiceArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<ServiceArea> findByNameAndVersionId(String name, String versionId);
	Optional<ServiceArea> findByIdAndVersionId(String id, String versionId);
}
