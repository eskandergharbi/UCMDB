package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvAdditionalInformationRepository
		extends UcmdbAbstractEntityRepository<InvAdditionalInformation, String> {
	Optional<InvAdditionalInformation> findByAttributeIgnoreCaseAndElementId(String name, String elementId);

	Optional<InvAdditionalInformation> findByIdAndElementIdIsNotNull(String id);
}
