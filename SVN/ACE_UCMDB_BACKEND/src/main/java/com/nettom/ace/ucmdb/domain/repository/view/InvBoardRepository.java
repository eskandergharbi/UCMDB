package com.nettom.ace.ucmdb.domain.repository.view;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvBoardRepository extends UcmdbAbstractEntityRepository<InvBoard, String>{

		@Query("SELECT invBoard.boardCaption FROM InvBoard invBoard , InvNodeInterface invNodeInterface,InvInterfaceAssociation iia "
				+ "where invBoard.id = invNodeInterface.boardId and iia.associatedInterfaceKey=invNodeInterface.nodeIndex  "
				+ "and invNodeInterface.nodeId=iia.nodeId and"
				+ " invBoard.versionId=iia.versionId and invBoard.versionId=invNodeInterface.versionId and iia.versionId=invNodeInterface.versionId and"
				+ " iia.mainInterfaceKey=:nodeIndex and iia.nodeId=:nodeId and invBoard.versionId =:versionId")
	public String findByVersionIdAndNodeIdAndNodeIndex(@Param("versionId") String versionId,@Param("nodeId")  String nodeId,@Param("nodeIndex")  String nodeIndex);

		public InvBoard findByIdAndVersionId(String boardId, String versionId);

		public InvBoard findByNodeIndexAndObjectIdAndVersionId(String indexOnSlot, String objectId, String versionId);

		public InvBoard findByObjectIdAndVersionId(String objectId, String versionId);
}
