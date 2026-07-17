package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeBBandwidth;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ENodeBBandwidthRepository extends UcmdbAbstractEntityRepository<ENodeBBandwidth, String>{

	List<ENodeBBandwidth> findByEnodeB(@Param("enodeB")String nodeId);

}
