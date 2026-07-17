package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.Cell;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface CellRepository extends UcmdbAbstractEntityRepository<Cell, String> {
	Optional<Cell> findById(String id);
}
