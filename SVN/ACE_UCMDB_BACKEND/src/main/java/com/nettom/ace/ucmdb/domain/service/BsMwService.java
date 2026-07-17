package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.BsMw;
import com.nettom.ace.ucmdb.domain.repository.BsMwRepository;

@Transactional(readOnly = true)
@Service
public class BsMwService  extends UcmdbGenericEntityService<BsMw, String, BsMwRepository>{

}
