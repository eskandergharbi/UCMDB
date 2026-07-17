package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnection;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.model.network.QLogicalConnection;
import com.nettom.ace.ucmdb.domain.model.network.QLogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.repository.version.LogicalConnectionRepository;

@Service
public class LogicalConnectionService extends FollowedEntityService<LogicalConnection, String, LogicalConnectionRepository> {

	@Autowired
	private LogicalConnectionParticipantService logicalConnectionParticipantService;
	public List<LogicalConnection> findByVersionId(String versionId) {
		return getRepository().findByVersionId(versionId);
	}
	
	public List<LogicalConnection> findByVersionIdAndNodeId(String versionId, String nodeId) {
		return getQuerydslDao().newQuery().select(QLogicalConnection.logicalConnection)
				.from(QLogicalConnection.logicalConnection)
				.join(QLogicalConnectionParticipant.logicalConnectionParticipant)
				.on(QLogicalConnection.logicalConnection.id
						.eq(QLogicalConnectionParticipant.logicalConnectionParticipant.logicalConnection))
				.where(QLogicalConnection.logicalConnection.versionId.eq(versionId)
						.and(QLogicalConnectionParticipant.logicalConnectionParticipant.instanceId.eq(nodeId)))
				.fetch();
	}
	public void deleteLogicalConnections(String versionId,String nodeId) throws UcmdbException {
		
		try {
			List<LogicalConnection> logicalConnections = findByVersionIdAndNodeId(versionId, nodeId);

			for (LogicalConnection logicalConnection : logicalConnections) {
			    List<LogicalConnectionParticipant> logicalConnectionParticipants = logicalConnectionParticipantService
			            .findByLogicalConnection(logicalConnection.getId());
			    
			    for (LogicalConnectionParticipant logicalConnectionParticipant : logicalConnectionParticipants) {
			        logicalConnectionParticipantService.delete(logicalConnectionParticipant);
			    }
			    if(logicalConnection != null)
			    delete(logicalConnection);
			}
		} catch (Exception e) {
			getLogger().error("error:",e);
			new UcmdbException(UcmdbI18nManager.getText("Error during deletion"));
		}
	}
	
	public void createLogicalConnections(List<LogicalConnection> newConnections, List<LogicalConnection> oldConnections, String versionId) throws UcmdbException{
		List<LogicalConnection> connections = new ArrayList<LogicalConnection>();
		List<String> idParticipants = new ArrayList<String>();
		
		List<LogicalConnectionParticipant> logicalConnectionParticipants = null;
		for(LogicalConnection connection : newConnections)
		{
			LogicalConnection newconn = loadById(connection.getID_NPT());
			logicalConnectionParticipants = logicalConnectionParticipantService.findByLogicalConnection(connection.getId());
			String removedId = connection.getNptView().getId();
			if(newconn == null)
			{
				newconn = connection;
				newconn.getNptView().setId(getIdStatic());
				newconn.getNptView().setVersionId(versionId);
			}
		}
		
		// to be done later
	}

    @Transactional
	public void deleteLogicalConnection(LogicalConnection connection) {
 
    	getLogger().info(" start deete LogicalConnection : "+ connection.getId());
		List<LogicalConnectionParticipant>  connectionParticipants=logicalConnectionParticipantService.findAnyMatching(QLogicalConnectionParticipant.logicalConnectionParticipant.logicalConnection.eq(connection.getId())) ;
		logicalConnectionParticipantService.delete(connectionParticipants);
		delete(connection);
    	getLogger().info(" end deete LogicalConnection : "+ connection.getId());

	}

}
