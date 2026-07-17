
package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.IsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.ipprotocol.QIsisInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.IsisInterfaceConfigurationRepository;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class IsisInterfaceConfigurationService
		extends UcmdbGenericEntityService<IsisInterfaceConfiguration, String, IsisInterfaceConfigurationRepository> {

	public IsisInterfaceConfiguration findByNodeIdAndVersionId(String nodeId, String nepInterfaceId) {
		return getRepository().findByIdAndVersionId(nodeId, nepInterfaceId);
	}

	public void deleteIsisInterfaceConfiguration(String nepInterfaceId, String versionId) {
		getRepository().deleteByNepInterfaceIdAndVersionId(nepInterfaceId, versionId);
	}

	public IsisInterfaceConfiguration findIsisInterfaceByNepInterfaceIdAndVersionId(String nepInterfaceId,
			String versionId) {
		return getRepository().findIsisInterfaceByNepInterfaceIdAndVersionId(nepInterfaceId, versionId);
	}

	public IsisInterfaceConfiguration saveIsisInterfaceConfiguration(String nodeId,
			IsisInterfaceConfiguration clientIsis, String versionId) throws UcmdbException {
		Category cat = null;
		String errorMessage = "";
		String nepInterfaceId = clientIsis.getNepInterfaceId();
		String parentInterfaceId = clientIsis.getParentInterfaceId();

		if (nodeId == null || nodeId.isEmpty()) {
			errorMessage += UcmdbI18nManager.getText("exception.nodeId.notNull");
			cat = Category.MUST_BE_NOT_NULL;
		} else {
			InvNode node = versionService.findByVersionIdAndNodeId(versionId, nodeId);
			if (node == null)
				errorMessage += UcmdbI18nManager.getText("exception.node.notFound");
			cat = Category.MISSING_NODE;
		}

		if (!errorMessage.isEmpty()) {
			UcmdbException e = new UcmdbException(errorMessage);
			e.setCat(cat);
			throw e;
		}

		// update/create ospf
		IsisInterfaceConfiguration isis = findIsisInterfaceByNepInterfaceIdAndVersionId(nepInterfaceId, versionId);

		if (isis == null)
			isis = new IsisInterfaceConfiguration(getIdStatic());
		isis.setNepInterfaceId(nepInterfaceId);
		isis.setParentInterfaceId(parentInterfaceId);
		isis.setVersionId(versionId);
		isis.setProcessId(clientIsis.getProcessId());
		isis.setIsisLevel(clientIsis.getIsisLevel());
		isis.setCircuitType(clientIsis.getCircuitType());
		isis.setAuthenticationMode(clientIsis.getAuthenticationMode());
		isis.setCost(clientIsis.getCost());
		isis.setTimerHello(clientIsis.getTimerHello());
		isis.setTimerHoldingMultiplier(clientIsis.getTimerHoldingMultiplier());
		isis.setTimerLdpCost(clientIsis.getTimerLdpCost());
		isis.setIsisComment(clientIsis.getIsisComment());

//		VersionUpdateManager.getInstance().addIsisInterfaceConfiguration(versionId, isis);
//		getAddPersister().addIpInterfaceProtocol(isis);

		save(isis);

		return isis;
	}

	public List<IsisInterfaceConfiguration> findByInterfaceId(String versionId, Set<String> nepInterfaceIds) {
		if(nepInterfaceIds == null || nepInterfaceIds.isEmpty())
			return Collections.emptyList();
		List<IsisInterfaceConfiguration> interfaceConfigurations = new ArrayList<IsisInterfaceConfiguration>();
		for(String nepInterfaceId : nepInterfaceIds) {
			if(nepInterfaceId != null) {
				interfaceConfigurations.add(UcmdbServiceProvider.getInstance().getIsisInterfaceConfigurationService()
						.findAnyMatching(QIsisInterfaceConfiguration.isisInterfaceConfiguration.versionId.eq(versionId)
						.and(QIsisInterfaceConfiguration.isisInterfaceConfiguration.nepInterfaceId.eq(nepInterfaceId)))
						.stream().findFirst().orElse(null));
			}
				
		}
		
		return interfaceConfigurations;
		//return IterableConverter.toList(super.find(versionId, super.conjunction().add(super.in(IsisInterfaceConfigurationIndexes.NepInterfaceId, nepInterfaceIds.toArray(new String[0])))));
	}
}
