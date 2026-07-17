package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface CopperPairRepository extends UcmdbAbstractEntityRepository<CopperPair, String>{
	List<CopperPair> findByTrLinkId(String trLinkId);

	List<CopperPair> findCopperPairByCableTube(String cableTube);
}
