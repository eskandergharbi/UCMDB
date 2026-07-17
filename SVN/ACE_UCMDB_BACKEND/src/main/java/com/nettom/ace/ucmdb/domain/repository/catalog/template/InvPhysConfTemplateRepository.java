package com.nettom.ace.ucmdb.domain.repository.catalog.template;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvPhysConfTemplate;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvPhysConfTemplateRepository extends UcmdbAbstractEntityRepository<InvPhysConfTemplate, String> {

	InvPhysConfTemplate getDefaultPhysicalConfigurationTemplateByEquipmentModel(String model);

}
