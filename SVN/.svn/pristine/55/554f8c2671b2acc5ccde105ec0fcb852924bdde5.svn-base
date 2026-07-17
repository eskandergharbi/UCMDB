package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvTrackingAreaRepository extends UcmdbAbstractEntityRepository<InvTrackingArea, String> {
	@Query("SELECT new com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea(ne.id,ne.objectId,ne.name) FROM LogicalConnectionParticipant L, LogicalConnection C, LogicalConnectionParticipant L1, InvTrackingArea ne WHERE C.versionId = :versionId AND L.instanceId=:instanceId AND L1.logicalConnection = C.id AND ne.id = L1.instanceId")
	List<InvTrackingArea> findNodeByVersionIdAndInstanceId(@Param("versionId") String versionId,
			@Param("instanceId") String instanceId);

	InvTrackingArea findByNameAndVersionId(String name, String versionId);
	InvTrackingArea findByObjectIdAndVersionId(String objectId, String versionId);
	InvTrackingArea findByVersionIdAndId(String versionId,String elementId);
	Optional<InvTrackingArea> findByIdAndVersionId(String id, String versionId);

	
	@Query("SELECT tac FROM InvTrackingArea tac JOIN LogicalConnectionParticipant lcp1 ON lcp1.instanceId = :nodeId AND lcp1.nodeType = :nodeType JOIN LogicalConnectionParticipant lcp2 ON lcp1.logicalConnection = lcp2.logicalConnection JOIN LogicalConnection lc ON lc.id = lcp1.logicalConnection AND lc.versionId = :versionId WHERE lcp2.instanceId = tac.id")
	List<InvTrackingArea> findByVersionIdAndConnectedNode(@Param("versionId") String versionId, @Param("nodeId") String nodeId, @Param("nodeType") PossibleNodeType nodeType);
	
}