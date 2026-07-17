package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RsvpDestinationRepository extends UcmdbAbstractEntityRepository<RsvpDestination, String>{

	List<RsvpDestination> findByRouterAndVersionId(String router, String versionId);

	RsvpDestination findByVersionIdAndId(String versionId, String id);

}
