package com.nettom.ace.ucmdb.domain.service;

import java.util.Collection;

import javax.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface.VirtualInterfaceName;
import com.nettom.ace.ucmdb.domain.repository.version.VirtualInterfaceRepository;

@Service
public class VirtualInterfaceService extends UcmdbGenericEntityService<VirtualInterface, String, VirtualInterfaceRepository> {

	public VirtualInterface findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElse(null);
	}
	
	public VirtualInterface getManagementInterface1(String nodeId) {
		return getRepository().findByNodeIdAndInterfaceName(nodeId, VirtualInterfaceName.MANAGEMENT1.toString());
	}

	public VirtualInterface getManagementInterface2(String nodeId) {
		return getRepository().findByNodeIdAndInterfaceName(nodeId, VirtualInterfaceName.MANAGEMENT2.toString());
	}
	
	@Transactional
	public VirtualInterface saveInterface(VirtualInterface virtualInterface) {
		VirtualInterface interfaceToSave = null;
		if(virtualInterface.getId() == null) {
			virtualInterface.setId(getIdStatic());
			interfaceToSave = virtualInterface;
		}else {
			VirtualInterface existing = loadById(virtualInterface.getId());
			if(existing == null)
				throw new EntityNotFoundException();
			interfaceToSave = virtualInterface;
		}
		return save(interfaceToSave);
	}

	public Collection<VirtualInterface> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}
}
