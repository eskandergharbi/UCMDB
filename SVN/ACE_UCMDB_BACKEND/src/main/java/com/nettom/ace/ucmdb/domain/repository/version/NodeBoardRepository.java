package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeBoardRepository extends UcmdbAbstractEntityRepository<NodeBoard,String>{

	List<NodeBoard> findBySlotId(String slotId);

	@Query("select b from NodeBoard b,NodeSlot s,NodeShelf h,NodeCabinet c where c.nodeId =:nodeId and c.id=h.cabinet and h.id=s.shelf and s.id=b.slotId and version =:versionId")
	List<NodeBoard> findByNode(@Param("nodeId") String nodeId,@Param("versionId") String versionId);

}
