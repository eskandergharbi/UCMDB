package com.nettom.ace.ucmdb.domain.repository.network.mpls.vpn;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.mpls.vpn.VpnRange;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface VpnRangeRepository extends UcmdbAbstractEntityRepository<VpnRange, String> {

}
