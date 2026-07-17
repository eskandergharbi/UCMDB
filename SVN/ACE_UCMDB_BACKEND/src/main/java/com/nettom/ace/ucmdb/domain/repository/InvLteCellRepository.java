package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;

public interface InvLteCellRepository extends UcmdbAbstractEntityRepository<InvLteCell, String>{
	Optional<InvLteCell> findByNameIgnoreCase(String name);
	Optional<InvLteCell> findByObjectIdIgnoreCase(String objectId);
}
