package com.nettom.ace.ucmdb.domain.repository.common;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.common.subscriber.Request;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface RequestRepository extends UcmdbAbstractEntityRepository<Request, String>{

}
