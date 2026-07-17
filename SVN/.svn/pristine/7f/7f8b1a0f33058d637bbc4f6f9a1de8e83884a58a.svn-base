package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeCabinetRepository extends UcmdbAbstractEntityRepository<NodeCabinet, String> {

	@Query("SELECT c from NodeCabinet c ,NodeShelf s where s.cabinet=c.id and s.id=:cartRidge  ")
	NodeCabinet findByCartRidge(@Param("cartRidge") String cartRidge);

	NodeCabinet findByCabinetIndexAndNodeId(int cabinetIndex, String nodeId);

	NodeCabinet findByVersionIdAndId(String versionId, String id);

}
