package com.nettom.ace.ucmdb.domain.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QNetworkElementConnection;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementConnectionRepository;

@Service
public class NetworkElementConnectionService
		extends UcmdbGenericEntityService<NetworkElementConnection, String, NetworkElementConnectionRepository> {

	public NetworkElementConnection findByVersionIdAndId(String versionId, String id) {
		return getRepository().findByVersionIdAndId(versionId, id);
	}

	public void deleteNetworkElementConnectionsBySourceId(String versionId, String sourceElement)
			throws UcmdbException {
		Map<String, NetworkElementConnection> networkElementConnections = versionService
				.getNetworkElementConnectionsBySourceId(versionId, sourceElement);
		for (NetworkElementConnection neconnection : networkElementConnections.values()) {
			delete(neconnection);
		}

	}

	public List<NetworkElementConnection> findBySourceNode(String id, PossibleNodeType nodeType, String versionId) {

		return findAnyMatching(QNetworkElementConnection.networkElementConnection.sourceElement.eq(id)
				.and(QNetworkElementConnection.networkElementConnection.sourceType.eq(nodeType.toString())
						.and(QNetworkElementConnection.networkElementConnection.versionId.eq(versionId))));
	}
	
	public List<NetworkElementConnection> findBySourceElementAndVersionId(String sourceElement, String versionId) {
		return getRepository().findBySourceElementAndVersionId(sourceElement,versionId);
	}
}
