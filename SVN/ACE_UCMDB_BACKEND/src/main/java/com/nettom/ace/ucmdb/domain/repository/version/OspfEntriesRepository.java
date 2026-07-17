package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface OspfEntriesRepository extends UcmdbAbstractEntityRepository<OspfEntries, String>{

	List<OspfEntries> findByOspfIdAndVersionId(String ospfId, String versionId);

	List<OspfEntries> findByOspfInterfaceId(String ospfInterfaceId);

}
