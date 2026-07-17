package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ServiceInstanceInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ServiceInstanceInterfaceRepository extends UcmdbAbstractEntityRepository<ServiceInstanceInterface, String>{

	List<ServiceInstanceInterface> findByNodeInterfaceId(String nodeInterfaceId);

	void deleteByNodeInterfaceId(String id);

}
