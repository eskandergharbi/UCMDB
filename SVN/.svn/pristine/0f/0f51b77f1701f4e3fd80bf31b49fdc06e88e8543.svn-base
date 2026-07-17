package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.repository.version.ServiceInstanceInterfaceRepository;

@Service
public class ServiceInstanceInterfaceService extends UcmdbGenericEntityService<ServiceInstanceInterface, String, ServiceInstanceInterfaceRepository>{

	public List<ServiceInstanceInterface> findByNodeInterfaceId(String nodeInterfaceId){
		return getRepository().findByNodeInterfaceId(nodeInterfaceId);
	}

	public void deleteByNodeInterfaceId(String id) {
		getRepository().deleteByNodeInterfaceId(id);
	}
}
