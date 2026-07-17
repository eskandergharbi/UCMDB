package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Collection;

import org.springframework.data.jpa.repository.Query;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeShelfRepository extends UcmdbAbstractEntityRepository<NodeShelf, String> {

	NodeShelf findByCabinetAndShelfIndex(String cabinet, int shelfIndex);

	@Query("SELECT s from NodeShelf s, NodeCabinet c , InvNetworkElement ne where ne.id=:nodeId and c.nodeId=ne.id and s.cabinet=c.id and c.cabinetIndex=:cabinetIndex and s.shelfIndex=:shelfIndex")
	NodeShelf findByNodeIdAndCabinetIndexAndShelfIndex(String nodeId, int cabinetIndex, int shelfIndex);

	Collection<NodeShelf> findByCabinet(String id);

	NodeShelf findByVersionIdAndId(String versionId, String id);

}
