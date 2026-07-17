package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface CoaxPairRepository extends UcmdbAbstractEntityRepository<CoaxPair, String>{
	List<CoaxPair> findByTrLinkId(String trLinkId);

	List<CoaxPair> findCoaxPairByCableTubeAndVersionId(String cableTube, String versionId);
}

