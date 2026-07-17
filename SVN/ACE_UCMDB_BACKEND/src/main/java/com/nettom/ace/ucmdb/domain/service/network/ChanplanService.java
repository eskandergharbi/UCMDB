package com.nettom.ace.ucmdb.domain.service.network;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.hibernate.Chanplan;
import com.nettom.ace.ucmdb.domain.repository.network.ChanplanRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class ChanplanService extends UcmdbGenericEntityService<Chanplan, String, ChanplanRepository>{

}
