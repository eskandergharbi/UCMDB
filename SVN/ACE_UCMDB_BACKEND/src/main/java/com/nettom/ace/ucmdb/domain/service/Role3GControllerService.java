package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Role3GController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.repository.version.Role3GControllerRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class Role3GControllerService extends NetworkElementService<Role3GController, String, Role3GControllerRepository>{

	public Role3GController findByRoleContainer(String roleContainer) {
		return getRepository().findByRoleContainer(roleContainer);
	}
	
	
	public Role3GController createRole3GControllerBean(InvRnc invRnc, String versionId) throws UcmdbException {
		Role3GController role3GControllerBean = (Role3GController) 
				UcmdbServiceProvider.getInstance().getRncService().createRncFactory(invRnc, versionId, FactoryOptions.Role3GController);
		return role3GControllerBean;
	}
	

}
