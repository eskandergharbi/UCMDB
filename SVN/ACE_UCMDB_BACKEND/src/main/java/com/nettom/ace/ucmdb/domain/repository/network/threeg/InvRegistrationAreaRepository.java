package com.nettom.ace.ucmdb.domain.repository.network.threeg;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRegistrationArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface InvRegistrationAreaRepository extends UcmdbAbstractEntityRepository<InvRegistrationArea, String> {
	Optional<InvRegistrationArea> findByObjectIdAndVersionId(String objectId, String versionId);
}
