package com.nettom.ace.ucmdb.domain.repository.catalog.template;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCabinetTemplate;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvCabinetTemplateRepository extends UcmdbAbstractEntityRepository<InvCabinetTemplate, String> {

	List<InvCabinetTemplate> findByPhysConfTemp(String id);

}
