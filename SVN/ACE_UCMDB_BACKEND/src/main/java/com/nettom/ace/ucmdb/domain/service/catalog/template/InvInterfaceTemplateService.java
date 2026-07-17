package com.nettom.ace.ucmdb.domain.service.catalog.template;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvInterfaceTemplate;
import com.nettom.ace.ucmdb.domain.repository.catalog.template.InvInterfaceTemplateRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvInterfaceTemplateService
		extends UcmdbGenericEntityService<InvInterfaceTemplate, String, InvInterfaceTemplateRepository> {

	public List<InvInterfaceTemplate> findByBoardTemp(String id) {
 		return getRepository().findByBoardTemp(id);
	}

}
