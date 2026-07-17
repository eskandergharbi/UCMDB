package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Set;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveNode;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface PassiveElementRepository extends UcmdbAbstractEntityRepository<PassiveNode, String> {

	@Query("SELECT a.vertex from InvPassiveNodeAttribute a where a.attribute=:attributeId and a.value=:value")
	Set<String> getByPassiveNodeAttributeAndValue(@Param("attributeId") String attributeId,@Param("value") String value);

}
