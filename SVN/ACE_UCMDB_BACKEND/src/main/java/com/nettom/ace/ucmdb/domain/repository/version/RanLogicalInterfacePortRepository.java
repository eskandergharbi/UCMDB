package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterfacePort;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RanLogicalInterfacePortRepository extends UcmdbAbstractEntityRepository<RanLogicalInterfacePort, String>{

	List<RanLogicalInterfacePort> findByParticipant(String participant);

}
