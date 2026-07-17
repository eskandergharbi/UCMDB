package com.nettom.ace.ucmdb.domain.repository.version;

import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface NodeCartRidgeShelfRepository extends UcmdbAbstractEntityRepository<NodeCartRidgeShelf, String>{

	NodeCartRidgeShelf findByCartRidgeAndIndexOnCartRidge(String cartRidge, Integer indexOnCartRidge);

	NodeShelf findByCartRidge(String cartRidge);

	NodeCartRidgeShelf findByVersionIdAndId(String versionId, String id);

}
