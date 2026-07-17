package com.nettom.ace.ucmdb.domain.repository.catalog;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface DemarcationTypeViewRepository extends UcmdbAbstractEntityRepository<DemarcationTypeView, String>{

	List<DemarcationTypeView> findByDtype(String dtype);

}

