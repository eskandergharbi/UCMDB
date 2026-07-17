
package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface BoardTypePortRepository extends UcmdbAbstractEntityRepository<BoardTypePort, String> {

	List<BoardTypePort> findByBoardTypeId(String boardTypeId);
}
