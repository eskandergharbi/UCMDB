package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.LogicalConnection;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface LogicalConnectionRepository extends UcmdbAbstractEntityRepository<LogicalConnection, String>{

	List<LogicalConnection> findByVersionId(String versionId);

	@Query("Select l from LogicalConnection l, LogicalConnectionParticipant p where p.logicalConnection=l.id and p.instanceId=:nodeId and l.versionId=:versionId")
	List<LogicalConnection> findByVersionIdAndNodeId(@Param("versionId")String versionId,@Param("nodeId")String nodeId);

}
