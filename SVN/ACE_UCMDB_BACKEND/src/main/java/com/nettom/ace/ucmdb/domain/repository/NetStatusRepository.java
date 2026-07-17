package com.nettom.ace.ucmdb.domain.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

public interface NetStatusRepository extends UcmdbAbstractEntityRepository<NetStatus, String>{

	@Query("Select n from NetStatus n INNER JOIN NepStatusAttribute statusAtt on n.id=statusAtt.nepStatus and statusAtt.isActive=true and statusAtt.elementType=:pointElementType order by n.name")
	List<NetStatus> findByNepStatusAttributeElementType(@Param("pointElementType") PointElementType pointElementType);

	NetStatus findByNameAndId(String name, String id);
	
	Optional<NetStatus> findById(String id);

	@Query("Select n from NetStatus n INNER JOIN NepStatusAttribute statusAtt on n.id=statusAtt.nepStatus and statusAtt.isActive=true and statusAtt.elementType=:pointElementType and Lower(n.name)=Lower(:name)")
	List<NetStatus> findByNepStatusAttributeElementTypeAndName(@Param("pointElementType") PointElementType pointElementType, @Param("name") String name);
}
