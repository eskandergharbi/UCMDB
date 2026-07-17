package com.nettom.ace.ucmdb.domain.service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.model.network.QLogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.repository.version.LogicalConnectionParticipantRepository;

@Service
public class LogicalConnectionParticipantService extends FollowedEntityService<LogicalConnectionParticipant, String, LogicalConnectionParticipantRepository> {
	
	public Map<PossibleNodeType, Set<LogicalConnectionParticipant>> findLogicalConnectionParticipantByVersionIdAndInstanceId(String versionId, String instanceId) {
		
		List<LogicalConnectionParticipant> connectionParticipants = getRepository().findLogicalConnectionParticipantByVersionIdAndInstanceId(versionId, instanceId);
		return connectionParticipants.stream().collect(Collectors.groupingBy(LogicalConnectionParticipant::getNodeType, Collectors.toSet()));
	}

	public List<LogicalConnectionParticipant> findByLogicalConnectionAndNodeType(String logicalConnection, PossibleNodeType nodeType) {
		return getRepository().findByLogicalConnectionAndNodeType(logicalConnection,nodeType);
	}
	
	public List<LogicalConnectionParticipant> findByLogicalConnection(String logicalConnection) {
		return findAnyMatching(QLogicalConnectionParticipant.logicalConnectionParticipant.logicalConnection.eq(logicalConnection));
	}
	
    public boolean existsBySourceAndDestinationAndVersion(String sourceElementId, String targetElementId, String versionId) {
        return getRepository().existsBySourceAndDestinationAndVersion(sourceElementId, targetElementId, versionId);
    }
    

    @Transactional
	public void delete(List<LogicalConnectionParticipant> connectionParticipants) {

		for (LogicalConnectionParticipant logicalConnectionParticipant : connectionParticipants) {
			delete(logicalConnectionParticipant);
		}
		
	}
    
}
