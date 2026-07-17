package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvPassiveElementRepository
		extends UcmdbAbstractEntityRepository<InvPassiveElement, String> {

	InvPassiveElement findByNameAndVersionId(String editedelementId, String selectedVersionId);

	List<InvPassiveElement> findByCategoryNameAndVersionIdAndDtype(String name, String versionId, String string);

	List<InvPassiveElement> findByCategoryIdAndDtype(String id, String string);

	InvPassiveElement findByNameAndDtype(String editedelementId, String string);

	List<InvPassiveElement> findByVertexParentAndDtype(String id, String string);
	
	Optional<InvPassiveElement> findById(String id);

}
