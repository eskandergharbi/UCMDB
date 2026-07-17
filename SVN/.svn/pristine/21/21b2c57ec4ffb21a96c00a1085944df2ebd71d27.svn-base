package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvHlr;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

public interface InvHlrRepository extends NetworkElementRepository<InvHlr, String> {

		@Query("SELECT hlr FROM InvHlr hlr JOIN LogicalConnectionParticipant lcp1 ON lcp1.instanceId = :nodeId AND lcp1.nodeType = :nodeType JOIN LogicalConnectionParticipant lcp2 ON lcp1.logicalConnection = lcp2.logicalConnection JOIN LogicalConnection lc ON lc.id = lcp1.logicalConnection AND lc.versionId = :versionId WHERE lcp2.instanceId = hlr.id")
	List<InvHlr> findByVersionIdAndConnectedNode(@Param("versionId") String versionId, @Param("nodeId") String nodeId, @Param("nodeType") PossibleNodeType nodeType);
	
}
