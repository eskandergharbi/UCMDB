package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvNetworkElementRepository extends UcmdbAbstractEntityRepository<InvNetworkElement, String>{

	
	@Query ("SELECT new com.nettom.ace.ucmdb.domain.model.view.network.InvNode(ne.id,ne.objectId,ne.nodeName,ne.nodeType) FROM LogicalConnectionParticipant L, LogicalConnection C, LogicalConnectionParticipant L1, InvNetworkElement ne WHERE C.versionId=:versionId AND L.instanceId=:instanceId AND L.logicalConnection=C.id AND L1.logicalConnection = C.id and ne.id=L1.instanceId")
	List<InvNode> findNodeByVersionIdAndInstanceId(@Param("versionId") String versionId,
			@Param("instanceId")String instanceId);
	
	@Query("SELECT ne from InvNetworkElement ne ,InvThreeGCell cell where ne.id= cell.nodebId and cell.nodebId is not null and cell.lacId= :lacId")
	List<InvNetworkElement> findNEByThreeGLacId(@Param("lacId") String lacId);
	@Query("SELECT ne from InvNetworkElement ne ,InvGsmCell cell where ne.id= cell.btsId and cell.btsId is not null and cell.lacId= :lacId")
	List<InvNetworkElement> findNEByGsmCellLacId(@Param("lacId") String lacId);
	
	@Query("SELECT ne from InvNetworkElement ne ,InvThreeGCell cell where ne.id= cell.nodebId and cell.nodebId is not null and cell.racId= :racId")
	List<InvNetworkElement> findNEByThreeGCellRacId(@Param("racId") String racId);
	@Query("SELECT ne from InvNetworkElement ne ,InvGsmCell cell where ne.id= cell.btsId and cell.btsId is not null and cell.racId= :racId")
	List<InvNetworkElement> findNEByGsmCellRacId(@Param("racId") String racId);

}
