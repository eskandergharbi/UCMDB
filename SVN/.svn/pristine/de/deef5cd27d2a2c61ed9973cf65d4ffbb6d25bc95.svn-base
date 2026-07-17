package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.logicalCircuit.LogicalCircuit;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface LogicalCircuitRepository extends UcmdbAbstractEntityRepository<LogicalCircuit, String>{

	Integer countByStartNodeIdOrEndNodeIdAndVersionId(String startNodeId, String endNodeId, String versionId);

	List<LogicalCircuit> findByStartNodeIdAndEndNodeIdAndVersionId(String startNodeId, String endNodeI,String versionId);

	LogicalCircuit findByVersionIdAndId(String versionId, String id);

	@Query("SELECT distinct(c) from LogicalCircuit c where (c.startNodeId=:nodeId or c.endNodeId=:nodeId) and c.versionId=:versionId")
	Collection<LogicalCircuit> getLogicalCircuitsPassingByNodeId(@Param("nodeId") String nodeId,@Param("versionId") String versionId);

}
