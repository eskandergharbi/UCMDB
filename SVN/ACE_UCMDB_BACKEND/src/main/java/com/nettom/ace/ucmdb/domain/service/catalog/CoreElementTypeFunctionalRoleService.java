package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.CoreElementTypeFunctRolePK;
import com.nettom.ace.ucmdb.domain.model.catalog.CoreElementTypeFunctionalRole;
import com.nettom.ace.ucmdb.domain.repository.CoreElementTypeFunctionalRoleRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CoreElementTypeFunctionalRoleService extends
		UcmdbGenericEntityService<CoreElementTypeFunctionalRole, CoreElementTypeFunctRolePK, CoreElementTypeFunctionalRoleRepository> {

}
