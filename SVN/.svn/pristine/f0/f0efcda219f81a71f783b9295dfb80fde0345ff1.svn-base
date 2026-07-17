package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.FactoryOptions;
import com.nettom.ace.ucmdb.domain.model.network.gsm.Role2GController;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.repository.version.Role2GControllerRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;


@Service
public class Role2GControllerService extends NetworkElementService<Role2GController, String, Role2GControllerRepository>{

	public Role2GController findByRoleContainer(String roleContainer) {
		return getRepository().findByRoleContainer(roleContainer);
	}
	
	public Role2GController createRole2GControllerBean(InvBsc invBsc, String versionId) throws UcmdbException {
		Role2GController role2GControllerBean = (Role2GController)
				UcmdbServiceProvider.getInstance().getBscService().createBscFactory(invBsc, versionId, FactoryOptions.Role2GController);
		return role2GControllerBean;
	}

}
