package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.Antennacfg;
import com.nettom.ace.ucmdb.domain.repository.AntennacfgRepository;

@Transactional(readOnly = true)
@Service
public class AntennacfgService extends UcmdbGenericEntityService<Antennacfg, String, AntennacfgRepository>{

	public Antennacfg findByBsMw(String bsMw) {

		return getRepository().findByBsMw(bsMw);
	}

}
