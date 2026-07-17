package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.FoCable;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface FoCableRepository extends UcmdbAbstractEntityRepository<FoCable, String>{

	List<FoCable> findFoCableByVersionId(String versionId);

	FoCable findByNameAndVersionId(String name, String versionId);

	FoCable findByVersionIdAndId(String versionId, String elementId);

}
