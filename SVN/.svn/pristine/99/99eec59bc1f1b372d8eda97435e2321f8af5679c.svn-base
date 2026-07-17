

package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface BoardTypeRepository extends UcmdbAbstractEntityRepository<BoardType, String> {

	List<BoardType> findByShelfTypeId(String shelfTypeId);

	BoardType findByBoardTypeCode(String defaultBoardType);

	BoardType findFirstByBoardTypeId(String boardTypeId);
}

