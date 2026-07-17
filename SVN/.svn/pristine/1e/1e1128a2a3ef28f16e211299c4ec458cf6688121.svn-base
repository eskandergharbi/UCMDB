package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.repository.version.RoleRepository;

@Service
public class RoleService extends UcmdbGenericEntityService<Role,String, RoleRepository>{

	public Role findByRoleName(String roleName) {
		return getRepository().findByRoleName(roleName).orElse(null);
	}
}
