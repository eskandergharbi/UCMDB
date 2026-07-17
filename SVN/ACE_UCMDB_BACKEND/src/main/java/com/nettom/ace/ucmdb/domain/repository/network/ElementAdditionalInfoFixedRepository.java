package com.nettom.ace.ucmdb.domain.repository.network;
import java.util.Collection;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface ElementAdditionalInfoFixedRepository extends UcmdbAbstractEntityRepository<ElementAdditionalInfoFixed, String>{
	Collection<ElementAdditionalInfoFixed> findByElementId(String elementId);
	Optional<ElementAdditionalInfoFixed> findByAttribute(String attribute);
	Optional<ElementAdditionalInfoFixed> findByAttributeIgnoreCaseAndElementId(String name, String elementId);
	Collection<ElementAdditionalInfoFixed> findByFixedRefAndVersionId(String fixedRef, String versionId);
}