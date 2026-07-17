package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvGsmCellRepository extends UcmdbAbstractEntityRepository<InvGsmCell, String>{
	Optional<InvGsmCell> findByBtsId(String btsId);
	Optional<InvGsmCell> findByCellNameIgnoreCase(String name);
	Optional<InvGsmCell> findByObjectIdIgnoreCase(String objectId);
}
