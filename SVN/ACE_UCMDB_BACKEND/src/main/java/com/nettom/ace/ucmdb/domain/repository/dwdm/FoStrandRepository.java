package com.nettom.ace.ucmdb.domain.repository.dwdm;

import java.util.Collection;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface FoStrandRepository extends UcmdbAbstractEntityRepository<FoStrand, String>{
	List<FoStrand> findByTrLinkId(String trLinkId);
	Collection<FoStrand> findFoStrandByCableTube(String cableTube);

}

