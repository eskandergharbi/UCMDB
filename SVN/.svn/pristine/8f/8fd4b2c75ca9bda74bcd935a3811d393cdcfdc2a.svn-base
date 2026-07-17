package com.nettom.ace.ucmdb.domain.service.catalog.template;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCabinetTemplate;
import com.nettom.ace.ucmdb.domain.repository.catalog.template.InvCabinetTemplateRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCabinetTemplateService
		extends UcmdbGenericEntityService<InvCabinetTemplate, String, InvCabinetTemplateRepository> {

	public List<InvCabinetTemplate> findByPhysConfTemp(String id) {
		return getRepository().findByPhysConfTemp(id);
	}

}
