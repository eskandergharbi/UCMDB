package com.nettom.ace.ucmdb.domain.repository.network;

import com.nettom.ace.ucmdb.domain.model.odf.OdfMagazine;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface OdfMagazineRepository extends UcmdbAbstractEntityRepository<OdfMagazine,String>{

	OdfMagazine findByName(String magazineName);

}
