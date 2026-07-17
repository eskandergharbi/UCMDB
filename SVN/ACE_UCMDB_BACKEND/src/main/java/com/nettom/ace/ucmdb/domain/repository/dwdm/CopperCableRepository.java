package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCable;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface CopperCableRepository extends UcmdbAbstractEntityRepository<CopperCable, String>{

	List<CopperCable> findCopperCableByVersionId(String versionId);

	CopperCable findByNameAndVersionId(String name, String versionId);

}
