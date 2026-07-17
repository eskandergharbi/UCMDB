package com.nettom.ace.ucmdb.domain.repository.version;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface AttributeRepository extends UcmdbAbstractEntityRepository<Attribute, String> {

	@Query("SELECT a from Attribute a, Category c where c.type=:type and c.id=a.category and c.name=:passiveNodeCategoryName and a.name=:passiveNodeAttributeName ")
	Attribute findByCateogryNameAndAttributeName(@Param("passiveNodeCategoryName") String passiveNodeCategoryName,@Param("type") CategoryType type,
			@Param("passiveNodeAttributeName")	String passiveNodeAttributeName);

}
