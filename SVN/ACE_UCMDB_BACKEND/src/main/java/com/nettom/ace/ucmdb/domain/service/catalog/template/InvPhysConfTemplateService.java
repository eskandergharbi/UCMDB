package com.nettom.ace.ucmdb.domain.service.catalog.template;

import java.util.Collection;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvPhysConfTemplate;
import com.nettom.ace.ucmdb.domain.model.catalog.template.QInvPhysConfTemplate;
import com.nettom.ace.ucmdb.domain.repository.catalog.template.InvPhysConfTemplateRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvPhysConfTemplateService
		extends UcmdbGenericEntityService<InvPhysConfTemplate, String, InvPhysConfTemplateRepository> {

	public InvPhysConfTemplate getDefaultPhysicalConfigurationTemplateByEquipmentModel(String model) {
 		return getRepository().getDefaultPhysicalConfigurationTemplateByEquipmentModel(model);
	}
	
	public InvPhysConfTemplate findDefaultTemplateByEquipmentModel(String model, String id) {
		return findAnyMatching((QInvPhysConfTemplate.invPhysConfTemplate.equipmentModel.eq(model)
				.or(QInvPhysConfTemplate.invPhysConfTemplate.equipmentModel.eq(id)))
				.and(QInvPhysConfTemplate.invPhysConfTemplate.default$.isTrue())).stream().findFirst().orElse(null);
	}

	public InvPhysConfTemplate getPhysicalConfigurationTemplateByName(String name) {
		
		return findAnyMatching(QInvPhysConfTemplate.invPhysConfTemplate.name.eq(name)).stream().findFirst().orElseGet(null);
	}

	public Collection<InvPhysConfTemplate> getPhysicalConfigurationTemplateByEquipmentModel(String equipmentModelId) {
		return findAnyMatching(QInvPhysConfTemplate.invPhysConfTemplate.equipmentModel.eq(equipmentModelId));
	}

}
