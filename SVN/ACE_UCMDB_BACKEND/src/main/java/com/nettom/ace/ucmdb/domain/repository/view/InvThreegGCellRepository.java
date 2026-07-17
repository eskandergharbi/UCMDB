package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvThreegGCellRepository extends UcmdbAbstractEntityRepository<InvThreeGCell, String>{
	Optional<InvThreeGCell> findByNodebId(String objectId);
	Optional<InvThreeGCell> findByCellNameIgnoreCase(String name);
	Optional<InvThreeGCell> findByObjectIdIgnoreCase(String objectId);
}
