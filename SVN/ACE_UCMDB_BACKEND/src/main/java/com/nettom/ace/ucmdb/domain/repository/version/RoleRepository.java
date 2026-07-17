package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RoleRepository extends UcmdbAbstractEntityRepository<Role, String>{
	Optional<Role> findByRoleName(String roleName);
}
