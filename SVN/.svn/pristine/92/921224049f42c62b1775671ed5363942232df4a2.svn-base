package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.UserTypes.NodeBTransmissionTechnology;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeBType;
import com.nettom.ace.ucmdb.domain.repository.catalog.NodeBTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class NodeBTypeService extends UcmdbGenericEntityService<NodeBType, String, NodeBTypeRepository> {
	
	public NodeBType findByRoleTypeContainer(String roleTypeContainer) {
		if(roleTypeContainer == null)
			return null;
		return getRepository().findByRoleTypeContainer(roleTypeContainer);
	}

	public NodeBTransmissionTechnology getNodeBTransmissionTechnology(String typeId) {
 		return loadById(typeId).getNodeBTransmissionTechnology();
	}

	public NodeBType findNodeBTypeByName(String name) {
		return getRepository().findNodeBTypeByName(name);
	}
}
