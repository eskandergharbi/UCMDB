package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.domain.repository.version.NetworkElementRepository;

public interface InvMscRepository extends NetworkElementRepository<InvMsc, String> {
	
	@Query("SELECT msc FROM InvMsc msc JOIN LogicalConnectionParticipant lcp1 ON lcp1.instanceId = :nodeId AND lcp1.nodeType = :nodeType JOIN LogicalConnectionParticipant lcp2 ON lcp1.logicalConnection = lcp2.logicalConnection JOIN LogicalConnection lc ON lc.id = lcp1.logicalConnection AND lc.versionId = :versionId WHERE lcp2.instanceId = msc.id")
	List<InvMsc> findByVersionIdAndConnectedNode(@Param("versionId") String versionId, @Param("nodeId") String nodeId, @Param("nodeType") PossibleNodeType nodeType);
	
}
