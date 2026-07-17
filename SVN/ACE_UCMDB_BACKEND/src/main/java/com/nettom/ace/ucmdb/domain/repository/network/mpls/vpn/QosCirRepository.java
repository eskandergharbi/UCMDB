package com.nettom.ace.ucmdb.domain.repository.network.mpls.vpn;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.QosCir;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface QosCirRepository extends UcmdbAbstractEntityRepository<QosCir, String> {

}
