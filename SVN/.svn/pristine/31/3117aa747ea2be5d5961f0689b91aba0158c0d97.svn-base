package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.routingprotocol.OspfEntries;
import com.nettom.ace.ucmdb.domain.repository.version.OspfEntriesRepository;

@Service
public class OspfEntriesService extends UcmdbGenericEntityService<OspfEntries, String, OspfEntriesRepository>{

	public List<OspfEntries> findByOspfIdAndVersionId(String ospfId, String versionId) {
		return getRepository().findByOspfIdAndVersionId(ospfId,versionId);
	}
	
	public List<OspfEntries> findByOspfInterfaceId(String ospfInterfaceId){
		return getRepository().findByOspfInterfaceId(ospfInterfaceId);
	}
}
