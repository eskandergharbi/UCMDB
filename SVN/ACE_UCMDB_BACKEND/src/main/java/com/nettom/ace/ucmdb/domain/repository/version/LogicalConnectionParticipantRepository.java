package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.LogicalConnectionParticipant;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface LogicalConnectionParticipantRepository extends UcmdbAbstractEntityRepository<LogicalConnectionParticipant, String>{


	@Query ("SELECT L1 FROM LogicalConnectionParticipant L, LogicalConnection C, LogicalConnectionParticipant L1 WHERE C.versionId=:versionId AND L.instanceId=:instanceId AND L.logicalConnection=C.id AND L1.logicalConnection = C.id")
	List<LogicalConnectionParticipant> findLogicalConnectionParticipantByVersionIdAndInstanceId(@Param("versionId") String versionId,@Param("instanceId")String instanceId);

	List<LogicalConnectionParticipant> findByLogicalConnectionAndNodeType(String logicalConnection,PossibleNodeType nodeType);

	List<LogicalConnectionParticipant> findByLogicalConnection(String logicalConnection);

	@Query("SELECT CASE WHEN COUNT(lc) > 0 THEN true ELSE false END FROM LogicalConnection lc JOIN LogicalConnectionParticipant p1 ON lc.id = p1.logicalConnection JOIN LogicalConnectionParticipant p2 ON lc.id = p2.logicalConnection WHERE lc.versionId = :versionId AND p1.instanceId = :sourceElementId AND p2.instanceId = :targetElementId")
	boolean existsBySourceAndDestinationAndVersion( @Param("sourceElementId") String sourceElementId,@Param("targetElementId") String targetElementId,@Param("versionId") String versionId);
	    
	@Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM LogicalConnectionParticipant p WHERE p.logicalConnection = :logicalConnection")
	boolean existsByLogicalConnectionId(@Param("logicalConnection") String logicalConnection);

}
