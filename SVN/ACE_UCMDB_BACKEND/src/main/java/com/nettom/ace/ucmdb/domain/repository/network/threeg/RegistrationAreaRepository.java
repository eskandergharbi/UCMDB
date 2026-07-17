package com.nettom.ace.ucmdb.domain.repository.network.threeg;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.threeg.RegistrationArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface RegistrationAreaRepository extends UcmdbAbstractEntityRepository<RegistrationArea, String> {
	Optional<RegistrationArea> findByObjectIdAndVersionId(String objectId, String versionId);
	Optional<RegistrationArea> findByNameAndVersionId(String name, String versionId);
	Optional<RegistrationArea> findByIdAndVersionId(String id, String versionId);
}
