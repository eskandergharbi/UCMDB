package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCable;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface CoaxCableRepository extends UcmdbAbstractEntityRepository<CoaxCable, String>{

	List<CoaxCable> findCoaxCableByVersionId(String versionId);

	CoaxCable findByNameAndVersionId(String name, String versionId);

}
