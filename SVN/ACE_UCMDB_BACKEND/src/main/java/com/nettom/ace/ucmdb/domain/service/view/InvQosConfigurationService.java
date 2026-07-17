package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.qosConfiguration.CommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.NEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommand;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QCommandInstance;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QNEConfigurationItem;
import com.nettom.ace.ucmdb.domain.model.view.network.qos.InvQosConfiguration;
import com.nettom.ace.ucmdb.domain.repository.view.InvQosConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvQosConfigurationService extends UcmdbGenericEntityService<InvQosConfiguration, String, InvQosConfigurationRepository> {
	
	public List<InvQosConfiguration> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);
	}
	
//	public Collection<CommandInstance> getCommandInstancesById(String nodeId, String commandId, String versionId) throws UcmdbException {
//	    QNEConfigurationItem neConfigurationItem = QNEConfigurationItem.nEConfigurationItem;
//	    QCommandInstance commandInstance = QCommandInstance.commandInstance;
//	    QCommand command = QCommand.command;
//
//	    JPAQueryFactory queryFactory = getJPAQueryFactory();
//
//	    return queryFactory
//	            .select(commandInstance)
//	            .from(neConfigurationItem)
//	            .leftJoin(neConfigurationItem.neId)
//	            .on(commandInstance.command.id.eq(commandId)) 
//	            .leftJoin(commandInstance.command)
//	            .on(command.id.eq(commandId))
//	            .where(
//	                neConfigurationItem.neId.eq(nodeId)
//	                    .and(neConfigurationItem.versionId.eq(versionId))
//	            )
//	            .fetch()
//	            .stream()
//	            .collect(Collectors.toSet());
//	}
	
	public Collection<CommandInstance> getCommandInstancesById(String neId, String commandName,String versionId) {
		Collection<NEConfigurationItem> neConfigurationItems = UcmdbServiceProvider.getInstance().getQosConfigurationItemService().findByNeIdAndVersionId(neId, versionId);
		return getCommandInstancesById(neConfigurationItems, commandName, versionId);
	}
	
	private Collection<CommandInstance> getCommandInstancesById(Collection<NEConfigurationItem> neConfigurationItems, String commandId, String versionId) {
	    if (neConfigurationItems == null || neConfigurationItems.isEmpty()) {
	        return null;
	    }
	    
	    QNEConfigurationItem qNeConfigurationItem = QNEConfigurationItem.nEConfigurationItem;
	    QCommandInstance qCommandInstance = QCommandInstance.commandInstance;
	    QCommand qCommand = QCommand.command;

	    Set<String> neConfigurationItemIds = neConfigurationItems.stream()
	        .map(NEConfigurationItem::getId)
	        .collect(Collectors.toSet());

	    return getJPAQueryFactory().select(qCommandInstance)
	        .from(qCommandInstance)
	        .innerJoin(qNeConfigurationItem).on(qCommandInstance.qosConfigurationItem.eq(qNeConfigurationItem.id))
	        .innerJoin(qCommand)
	        .on(qCommand.id.eq(qCommandInstance.command))
	        .where(qCommand.id.eq(commandId).and(qNeConfigurationItem.id.in(neConfigurationItemIds)
	        		.and(qNeConfigurationItem.versionId.eq(versionId))))
	        .fetch();
	}
}
