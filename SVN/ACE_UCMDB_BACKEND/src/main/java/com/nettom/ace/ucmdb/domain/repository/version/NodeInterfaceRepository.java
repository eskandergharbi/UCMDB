package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeInterfaceRepository extends UcmdbAbstractEntityRepository<NodeInterface, String>{

	List<NodeInterface> findBySoftwareVersionAndId(String softwareVersion, String id);

	@Query("SELECT n from NodeInterface n, NodeBoard b,NodeSlot s, NodeShelf sf,NodeCabinet c,InvNetworkElement node where n.nodeBoardId=b.id and b.slotId=s.id and s.shelf=sf.id and sf.cabinet=c.id and c.nodeId=node.id and node.id=:nodeId and node.versionId=:versionId")
	Collection<? extends NodeInterface> findPortsByNodeId(@Param("nodeId") String nodeId,@Param("versionId") String versionId);

	//@Query("Select n from NodeInterface n LEFT JOIN NodeBoard board on n.boardid=board.id")
	//Collection<NodeInterface> findByTelecomNodeIdAndVersionId(String id_NPT, String versionId);

}
