package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.model.rsvp.RsvpDestination;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RsvpRepository extends UcmdbAbstractEntityRepository<Rsvp, String>{

	List<Rsvp> findByRouterAndVersionId(String router, String versionId);

	List<RsvpDestination> findByIdInAndRouter(List<String> ids, String router);

	Rsvp findByVersionIdAndId(String versionId, String id);
	
	List<Rsvp> findByVersionIdAndName(String versionId, String name);
	
	Optional<Rsvp> findByVersionIdAndObjectId(String versionId, String objectId);
}
