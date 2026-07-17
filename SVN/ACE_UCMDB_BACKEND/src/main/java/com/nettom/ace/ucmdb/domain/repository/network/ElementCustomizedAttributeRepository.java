package com.nettom.ace.ucmdb.domain.repository.network;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface ElementCustomizedAttributeRepository extends UcmdbAbstractEntityRepository<ElementCustomizedAttribute, String>{
	Optional<ElementCustomizedAttribute> findByName(String name);
	
	@EntityGraph(attributePaths = {"additionalInfoAttributeTypes"})
	Optional<ElementCustomizedAttribute> findWithAllAssociationsById(String elementCustomizedAttributeId);
}
