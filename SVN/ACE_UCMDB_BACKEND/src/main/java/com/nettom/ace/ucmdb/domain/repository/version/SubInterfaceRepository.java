package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SubInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface SubInterfaceRepository extends UcmdbAbstractEntityRepository<SubInterface, String>{
	List<SubInterface> findByNodeInterfaceId(String nodeInterfaceId);
	Optional<SubInterface> findById(String id);
}
