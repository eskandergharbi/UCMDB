package com.nettom.ace.ucmdb.domain.repository.catalog.template;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCartRidgeTemplate;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvCartRidgeTemplateRepository extends UcmdbAbstractEntityRepository<InvCartRidgeTemplate, String> {

	List<InvCartRidgeTemplate> findByCabinetTemp(String id);

}
