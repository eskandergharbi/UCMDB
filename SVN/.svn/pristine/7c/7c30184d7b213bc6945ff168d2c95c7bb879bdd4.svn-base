package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Set;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeSlotRepository extends UcmdbAbstractEntityRepository<NodeSlot, String> {

	Set<NodeSlot> findByNodeId(String nodeId);

	@Query("SELECT s.slotIndex from NodeSlot s, NodeBoard b where b.slotId=s.id and b.id=:nodeBoardId")
	Integer getSlotIndex(@Param("nodeBoardId") String nodeBoardId);

}
