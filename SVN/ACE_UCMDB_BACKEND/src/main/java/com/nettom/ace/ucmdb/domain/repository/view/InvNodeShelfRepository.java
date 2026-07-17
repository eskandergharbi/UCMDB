package com.nettom.ace.ucmdb.domain.repository.view;

import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeShelf;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvNodeShelfRepository extends UcmdbAbstractEntityRepository<InvNodeShelf, String>{

	InvNodeShelf findByNodeIdAndCabinetIndexAndShelfIndex(String nodeId, int cabinetIndex, int shelfIndex);

}
