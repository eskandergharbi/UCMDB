package com.nettom.ace.ucmdb.domain.service.physicalconfiguration;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.PortConnection;
import com.nettom.ace.ucmdb.domain.repository.physicalconfiguration.PortConnectionRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class PortConnectionService extends UcmdbGenericEntityService<PortConnection, String, PortConnectionRepository> {

	private static final Log log = LogFactory.getLog(PortConnectionService.class);
	
	public void savePortConnections(Collection<PortConnection> portConnectionToSave,
			Collection<PortConnection> portConnectionToDelete, boolean isCsvImport) throws UcmdbException {
		StringBuffer errors = new StringBuffer();

		Collection<PortConnection> oldConnections = findAnyMatching();

		Map<PossibleNodeType, Map<String, Map<String, PortConnection>>> oldPortConnectionsMap = new HashMap<>();
		Map<PossibleNodeType, Map<String, Map<String, PortConnection>>> newPortConnectionsMap = new HashMap<>();
		Map<String, PortConnection> oldPortConnectionKey1sMap = new HashMap<>();
		Map<String, PortConnection> oldPortConnectionKey2sMap = new HashMap<>();

		for (PortConnection portConnection : portConnectionToSave) {
			try {
				validatePortConnection(portConnection);
			} catch (Exception e) {
				errors.append(e.getMessage()).append("\n");
				continue;
			}

			if (!newPortConnectionsMap.containsKey(portConnection.getSrcNeType()))
				newPortConnectionsMap.put(portConnection.getSrcNeType(), new HashMap<>());

			if (!newPortConnectionsMap.get(portConnection.getSrcNeType()).containsKey(portConnection.getSrcNeId()))
				newPortConnectionsMap.get(portConnection.getSrcNeType()).put(portConnection.getSrcNeId(),
						new HashMap<>());

			newPortConnectionsMap.get(portConnection.getSrcNeType()).get(portConnection.getSrcNeId())
					.put(portConnection.getPortConnectionKey(), portConnection);
		}

		for (PortConnection portConnection : oldConnections) {
			if (!newPortConnectionsMap.containsKey(portConnection.getSrcNeType()))
				continue;

			if (!newPortConnectionsMap.get(portConnection.getSrcNeType()).containsKey(portConnection.getSrcNeId()))
				continue;

			if (!oldPortConnectionsMap.containsKey(portConnection.getSrcNeType()))
				oldPortConnectionsMap.put(portConnection.getSrcNeType(), new HashMap<>());

			if (!oldPortConnectionsMap.get(portConnection.getSrcNeType()).containsKey(portConnection.getSrcNeId()))
				oldPortConnectionsMap.get(portConnection.getSrcNeType()).put(portConnection.getSrcNeId(),
						new HashMap<>());

			oldPortConnectionsMap.get(portConnection.getSrcNeType()).get(portConnection.getSrcNeId())
					.put(portConnection.getPortConnectionKey(), portConnection);

			oldPortConnectionKey1sMap.put(portConnection.getPort1Key(), portConnection);
			oldPortConnectionKey2sMap.put(portConnection.getPort2Key(), portConnection);
		}

		if (isCsvImport) {
			for (PossibleNodeType srcNeType : oldPortConnectionsMap.keySet()) {
				if (newPortConnectionsMap.containsKey(srcNeType)) {
					Map<String, Map<String, PortConnection>> oldMap = oldPortConnectionsMap.get(srcNeType);
					for (String id : oldMap.keySet()) {
						if (newPortConnectionsMap.get(srcNeType).get(id) != null) {
							Map<String, PortConnection> oldConnectionsMap = oldPortConnectionsMap.get(srcNeType)
									.get(id);
							Map<String, PortConnection> newConnectionsMap = newPortConnectionsMap.get(srcNeType)
									.get(id);
							for (String key : oldConnectionsMap.keySet()) {
								if (!newConnectionsMap.containsKey(key))
									try {
										delete(oldConnectionsMap.get(key));
									} catch (Exception e) {
										log.error(e, e);
									}
							}
						}
					}
				}
			}
		}

		if (portConnectionToDelete != null && portConnectionToDelete.size() > 0) {
			for (PortConnection portConnection : portConnectionToDelete) {
				try {
					delete(portConnection);
				} catch (Exception e) {
					log.error(e, e);
				}
			}
		}

		for (PortConnection portConnection : portConnectionToSave) {
			if (oldPortConnectionsMap.containsKey(portConnection.getSrcNeType())
					&& oldPortConnectionsMap.get(portConnection.getSrcNeType()).containsKey(portConnection.getSrcNeId())
					&& oldPortConnectionsMap.get(portConnection.getSrcNeType()).get(portConnection.getSrcNeId())
							.containsKey(portConnection.getPortConnectionKey()))
				continue;

			if (portConnection.getId() == null && oldPortConnectionKey1sMap.containsKey(portConnection.getPort1Key())) {
				errors.append(UcmdbI18nManager
						.getTextParam("Source Port key " + portConnection.getSrcPortKey() + " is already used on "
								+ portConnection.getSrcNeType().toString() + " : " + portConnection.getSrcNeId())
						+ "\n");
				continue;
			}

			if (portConnection.getId() == null && oldPortConnectionKey2sMap.containsKey(portConnection.getPort2Key())) {
				errors.append(UcmdbI18nManager
						.getTextParam("Far Port key " + portConnection.getFarPortKey() + " is already used on "
								+ portConnection.getFarNeType().toString() + " : " + portConnection.getFarNeId())
						+ "\n");
				continue;
			}

			oldPortConnectionKey1sMap.put(portConnection.getPort1Key(), portConnection);
			oldPortConnectionKey2sMap.put(portConnection.getPort2Key(), portConnection);
			if (portConnection.getSrcNeType() != null && portConnection.getSrcNeId() != null
					&& portConnection.getSrcPortKey() != null && portConnection.getFarNeId() != null
					&& portConnection.getFarNeType() != null && portConnection.getFarPortKey() != null) {
				if (portConnection.getId() == null)
					portConnection.setId(getIdStatic());

				super.save(portConnection);

			}
		}

		if (errors.length() > 0)
			throw new UcmdbException(errors.toString());
	}

	private void validatePortConnection(PortConnection portConnection) throws UcmdbException {
		if (portConnection.getSrcNeId() == null || portConnection.getSrcNeId().trim().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory", "Source NE ID"));

		if (portConnection.getSrcNeType() == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"Source NE Type for " + portConnection.getSrcNeId()));

		if (portConnection.getFarNeId() == null || portConnection.getFarNeId().trim().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"Far NE ID for " + portConnection.getSrcNeId()));

		if (portConnection.getFarNeType() == null)
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"Far NE Type for " + portConnection.getFarNeId()));

		if (portConnection.getSrcPortKey() == null || portConnection.getSrcPortKey().trim().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"Source Port Key on " + portConnection.getSrcNeId()));

		if (portConnection.getFarPortKey() == null || portConnection.getFarPortKey().trim().isEmpty())
			throw new UcmdbException(UcmdbI18nManager.getTextParam("general.exception.missing.mandatory",
					"Far Port Key on " + portConnection.getFarNeId()));

		if (portConnection.getSrcNeId().equals(portConnection.getFarNeId()))
			throw new UcmdbException(UcmdbI18nManager.getTextParam("Source node should be diffrent than Far node"));
	}
}
