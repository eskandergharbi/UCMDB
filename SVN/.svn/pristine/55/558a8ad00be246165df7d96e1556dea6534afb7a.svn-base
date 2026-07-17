package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.CoreElementFunctRole;
import com.nettom.ace.ucmdb.domain.model.catalog.QCoreElementFunctRole;
import com.nettom.ace.ucmdb.domain.repository.version.CoreElementFunctRoleRepsoitory;

@Service
public class CoreElementFunctRoleService extends UcmdbGenericEntityService<CoreElementFunctRole,String,CoreElementFunctRoleRepsoitory>{

	public void deleteByCoreElementId(String id) {
		List<CoreElementFunctRole> coreElementFunctRoles = findAnyMatching(QCoreElementFunctRole.coreElementFunctRole.id.coreElementId.eq(id));
		for(CoreElementFunctRole coreElementFunctRole : coreElementFunctRoles) {
			delete(coreElementFunctRole);
		}
	}

}
 