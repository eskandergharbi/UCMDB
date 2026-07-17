package com.nettom.ace.ucmdb.domain.repository.catalog.template;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvBoardTemplate;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvBoardTemplateRepository extends UcmdbAbstractEntityRepository<InvBoardTemplate, String> {

	List<InvBoardTemplate> findByShefTemp(String id);

	List<InvBoardTemplate> findByCartRidgeShelfTemplate(String id);

}
