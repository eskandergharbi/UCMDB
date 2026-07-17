package com.nettom.ace.ucmdb.domain.service.catalog;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvCartRidgeTemplate;
import com.nettom.ace.ucmdb.domain.repository.catalog.template.InvCartRidgeTemplateRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvCartRidgeTemplateService
		extends UcmdbGenericEntityService<InvCartRidgeTemplate, String, InvCartRidgeTemplateRepository> {

	public List<InvCartRidgeTemplate> findByCabinetTemp(String id) {
		return getRepository().findByCabinetTemp(id);
	}

}
