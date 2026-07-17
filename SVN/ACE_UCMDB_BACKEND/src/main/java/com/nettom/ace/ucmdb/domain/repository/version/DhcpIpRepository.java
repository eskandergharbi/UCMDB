package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.ipManagement.DhcpIp;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface DhcpIpRepository extends UcmdbAbstractEntityRepository<DhcpIp, String> {
	
	boolean existsByIpAggBlock1AndIdNot(String ipAggBlock1, String id);

	boolean existsByIpAggBlock2AndIdNot(String ipAggBlock2, String id);

	boolean existsBySubnetsAndIdNot(String subnets, String id);
}
