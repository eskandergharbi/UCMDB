package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.Group;

public interface GroupRepository extends UcmdbAbstractEntityRepository<Group, String>{
	Optional<Group> findByDescriptionAndVersionId(String description, String versionId);
}
