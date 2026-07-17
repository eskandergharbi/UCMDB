package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvLocationAreaRepository extends UcmdbAbstractEntityRepository<InvLocationArea, String>{
	
	@Query("SELECT new com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea(ne.id,ne.objectId,ne.name) " +
		       "FROM LogicalConnectionParticipant L, LogicalConnection C, LogicalConnectionParticipant L1, InvLocationArea ne " +
		       "WHERE C.versionId = :versionId AND L.instanceId = :instanceId AND L.logicalConnection = C.id AND L1.logicalConnection = C.id AND ne.id = L1.instanceId")
		List<InvLocationArea> findNodeByVersionIdAndInstanceIdla(@Param("versionId") String versionId, @Param("instanceId") String instanceId);

	InvLocationArea findByObjectIdAndVersionIdAndDType(@Param("objectId") String editedelementId, @Param("versionId") String selectedVersionId, @Param("dType") String dType);
	
	@Query("SELECT lac FROM InvLocationArea lac JOIN LogicalConnectionParticipant lcp1 ON lcp1.instanceId = :nodeId AND lcp1.nodeType = :nodeType JOIN LogicalConnectionParticipant lcp2 ON lcp1.logicalConnection = lcp2.logicalConnection JOIN LogicalConnection lc ON lc.id = lcp1.logicalConnection AND lc.versionId = :versionId WHERE lcp2.instanceId = lac.id")
	List<InvLocationArea> findByVersionIdAndConnectedNode(@Param("versionId") String versionId, @Param("nodeId") String nodeId, @Param("nodeType") PossibleNodeType nodeType);
}
