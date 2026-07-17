package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvServiceArea;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

@Repository
public interface InvServiceAreaRepository extends UcmdbAbstractEntityRepository<InvServiceArea, String> {
	Optional<InvServiceArea> findByObjectIdAndVersionId(String objectId, String versionId);
}
