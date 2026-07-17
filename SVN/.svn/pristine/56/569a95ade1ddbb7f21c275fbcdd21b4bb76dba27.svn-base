package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.IpVrfRecord;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface IpVrfRecordRepository extends UcmdbAbstractEntityRepository<IpVrfRecord, String>{

	List<IpVrfRecord> findByVpnId(String vpnId);

}
