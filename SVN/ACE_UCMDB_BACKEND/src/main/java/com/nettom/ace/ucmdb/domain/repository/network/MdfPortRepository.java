package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfPort;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MdfPortRepository extends UcmdbAbstractEntityRepository<MdfPort,String>{

	List<MdfPort> findByMagazine(String magazine);

}
