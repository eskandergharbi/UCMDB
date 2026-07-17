package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.mdf.MdfMagazine;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface MdfMagazineRepository extends UcmdbAbstractEntityRepository<MdfMagazine,String>{

	List<MdfMagazine> findByCabinet(String cabinet);

	MdfMagazine findByName(String magazineName);

}
