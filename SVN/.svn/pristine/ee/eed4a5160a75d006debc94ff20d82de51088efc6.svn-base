package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.logical.RanLogicalInterface;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RanLogicalInterfaceRepository extends UcmdbAbstractEntityRepository<RanLogicalInterface, String>{
	
	@Query("select r from RanLogicalInterface r, RanInterfaceParticipant p where r.id=p.interfaceRef and r.versionId=:versionId and p.instanceId=:nodeId and p.nodeType=:nodeType")
	List<RanLogicalInterface> findByParticipants(@Param("nodeId")String nodeId, @Param("nodeType")PossibleNodeType nodeType, @Param("versionId")String versionId);

}
