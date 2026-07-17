package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.NetworkElementDump;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementDumpRepository;

@Service
public class NetworkElementDumpService
		extends UcmdbGenericEntityService<NetworkElementDump, String, NetworkElementDumpRepository> {

	public List<NetworkElementDump> findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getRepository().findByVersionIdAndNodeId(versionId, nodeId);
	}

	@Transactional
	public void deleteNetworkElementDumpByNode(String nodeId, String versionId) throws UcmdbException {
		try {
			List<NetworkElementDump> results = findByVersionIdAndNodeId(versionId, nodeId);

			if (results.size() > 0) {
				for (NetworkElementDump o : results)
					delete(o);
			}
		} catch (Exception e) {
			getLogger().error("Error while deleting NED",e);
		}
	}
}
