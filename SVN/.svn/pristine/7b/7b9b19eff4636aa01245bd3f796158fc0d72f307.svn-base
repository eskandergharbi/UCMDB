package com.nettom.ace.ucmdb.domain.repository.network;
import java.util.Collection;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface ElementAdditionalInfoRepository extends UcmdbAbstractEntityRepository<ElementAdditionalInfo, String>{
	Collection<ElementAdditionalInfo> findByElementId(String elementId);
	Optional<ElementAdditionalInfo> findByAttribute(String attribute);
	Optional<ElementAdditionalInfo> findByAttributeIgnoreCaseAndElementId(String name, String elementId);
}
