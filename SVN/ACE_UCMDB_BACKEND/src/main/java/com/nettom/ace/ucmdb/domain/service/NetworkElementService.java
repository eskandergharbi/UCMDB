package com.nettom.ace.ucmdb.domain.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.VCMapping;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterErrorTemplate;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.MultiplexingMode;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnection;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.model.network.NetworkElementConnection;
import com.nettom.ace.ucmdb.domain.model.network.QLogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.network.threeg.QAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAtmSwitch;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class NetworkElementService<E extends Followed, ID, R extends NetworkElementRepository<E, ID>>
extends FollowedEntityService<E, ID, R> {
	
	@Autowired
	 protected NetworkElementConnectionService networkElementConnectionService;
	
	@Autowired
	protected LogicalConnectionParticipantService logicalConnectionParticipantService;
	
	@Autowired
	protected LogicalConnectionService logicalConnectionService;
	
	@Autowired
	private IdGeneratorService idGeneratorService; 

	public E findByObjectIdAndVersionId(String objectId, String versionId) {
		return getRepository().findByObjectIdAndVersionId(objectId, versionId);
	}

	public E findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId);
	}

	public E findByVersionIdAndElementId(String versionId, String elementId) {
		return getRepository().findByVersionIdAndId(versionId, elementId);
	}

	protected void validateNameAndObjectId(InvNode invNode, String versionId) throws UcmdbException {
		if (invNode.getName() == null || invNode.getObjectId() == null || invNode.getName().trim().isEmpty()
				|| invNode.getObjectId().trim().isEmpty()) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.node.fillNameAndId"));
		}
		E nodeBean = findByNameAndVersionId(invNode.getName(), versionId);

		if ((nodeBean != null && invNode.getId() == null)
				|| (nodeBean != null && !nodeBean.getId().equals(invNode.getId()))) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.name.already.exist"));
		}

		E nodeObjID = findByObjectIdAndVersionId(invNode.getObjectId(), versionId);

		if ((nodeObjID != null && invNode.getId() == null)
				|| (nodeObjID != null && !nodeObjID.getId().equals(nodeObjID.getId()))) {
			throw new UcmdbException(UcmdbI18nManager.getTextParam("exception.id.already.exist"));
		}
		if (invNode.getName().length() > 100) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.node.name.less.characters", invNode.getNodeType().toString()));
		}
		if (invNode.getObjectId().length() > 100) {
			throw new UcmdbException(
					UcmdbI18nManager.getTextParam("exception.node.id.less.characters", invNode.getNodeType().toString()));
		}

	}


    protected void manageConnections(
            InvNode invNode,
            String versionId,
            List<? extends NetworkElementConnection> currentConnections,
            Set<String> targetIds,
            PossibleNodeType sourceType,
            PossibleNodeType destinationType) throws UcmdbException {

        for (String targetId : targetIds) {
            boolean exists = currentConnections.stream()
                .anyMatch(conn -> conn.getDestinationElement().equals(targetId));

            if (!exists) {
                NetworkElementConnection connection = new NetworkElementConnection();
                connection.setId(getIdStatic());
                connection.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
                connection.setSourceElement(invNode.getId());
                connection.setDestinationElement(targetId);
                connection.setVersionId(versionId);
                connection.setSourceType(sourceType.toString());
                connection.setDestinationType(destinationType.toString());

                saveNetworkElementConnection(connection);
            }
        }

        deleteUnusedConnections(currentConnections, targetIds, invNode, versionId);
    }

    protected void deleteUnusedConnections(
            List<? extends NetworkElementConnection> currentConnections,
            Set<String> targetIds,
            InvNode invNode,
            String versionId) {

        List<NetworkElementConnection> connectionsToDelete = currentConnections.stream()
                .filter(connection -> !targetIds.contains(connection.getDestinationElement()))
                .collect(Collectors.toList());
        connectionsToDelete.forEach(connection -> networkElementConnectionService.delete(connection));
    }


    
    protected void saveNetworkElementConnection(NetworkElementConnection connection) {
	    networkElementConnectionService.save(connection);
	}
    
   
    @Transactional 
    protected void manageLogicalConnections(
            InvNode invNode,
            String versionId,
            Set<String> targetIds,
            PossibleNodeType sourceType,
            PossibleNodeType destinationType) {

        for (String targetId : targetIds) {
        	 boolean exists = logicalConnectionParticipantService.existsBySourceAndDestinationAndVersion(
                     invNode.getId(), targetId, versionId); 
            if (!exists) {
                LogicalConnection logicalConnection = saveLogicalConnection(versionId);
                saveLogicalConnectionParticipant(logicalConnection.getId(), invNode.getId(), sourceType);
                saveLogicalConnectionParticipant(logicalConnection.getId(), targetId, destinationType);
            }
         
        }
        deleteUnusedLogicalConnections(invNode, targetIds, destinationType,versionId);
    }

    protected LogicalConnection saveLogicalConnection(String versionId) {
        LogicalConnection logicalConnection = new LogicalConnection();
        logicalConnection.setId(getIdStatic());
        logicalConnection.setVersionId(versionId);
        logicalConnection.setFollowedAttributes(AuthenticationUtils.getUserName(),  LocalDateTime.now());
        logicalConnectionService.save(logicalConnection);
        return logicalConnection;
    }

    protected void saveLogicalConnectionParticipant(String logicalConnectionId, String instanceId, PossibleNodeType nodeType) {
        LogicalConnectionParticipant participant = new LogicalConnectionParticipant();
        participant.setId(getIdStatic());
        participant.setLogicalConnection(logicalConnectionId);
        participant.setNodeType(nodeType);
        participant.setInstanceId(instanceId);
        participant.setFollowedAttributes(AuthenticationUtils.getUserName(),  LocalDateTime.now());
        logicalConnectionParticipantService.save(participant);
    }

    @Transactional
    protected void deleteUnusedLogicalConnections(InvNode invNode, Set<String> targetIds,PossibleNodeType targetType, String versionId) {
        getLogger().info(" start loading logical connections ....");
    	List<LogicalConnection> connections = logicalConnectionService.findByVersionIdAndNodeId(versionId,invNode.getId());
    	  getLogger().info(" end loading logical connections ....");
		Map<String, List<LogicalConnectionParticipant>> participantsByConnectin = logicalConnectionParticipantService
				.findAnyMatching(QLogicalConnectionParticipant.logicalConnectionParticipant.logicalConnection
						.in(connections.stream().map(e -> e.getId()).collect(Collectors.toList())))
				.stream().collect(Collectors.groupingBy(LogicalConnectionParticipant::getLogicalConnection));
		for (LogicalConnection connection : connections) {
			List<LogicalConnectionParticipant> participants = participantsByConnectin.get(connection.getId());
			if (participants == null)
				participants = new ArrayList<LogicalConnectionParticipant>();
			
			if(participants.stream().filter(el-> el.getNodeType().equals(targetType)).count()==0)
				continue ;
			
			boolean hasTargetParticipant = false;

			for (LogicalConnectionParticipant participant : participants) {
				if (targetIds.contains(participant.getInstanceId())) {
					hasTargetParticipant = true;
				}
			}

			if (!hasTargetParticipant) {
				logicalConnectionService.deleteLogicalConnection(connection);
			}
		}
    }


	protected String generateId() {

		return idGeneratorService.generateId();
	}
}
