package com.nettom.ace.ucmdb.domain.repository;

import com.nettom.ace.ucmdb.domain.model.Antennacfg;

public interface AntennacfgRepository  extends UcmdbAbstractEntityRepository<Antennacfg, String>{

	public Antennacfg findByBsMw(String bsMw);

}
