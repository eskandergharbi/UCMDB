package com.nettom.ace.ucmdb.domain.service.catalog.template;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvBoardTemplate;
import com.nettom.ace.ucmdb.domain.repository.catalog.template.InvBoardTemplateRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvBoardTemplateService
		extends UcmdbGenericEntityService<InvBoardTemplate, String, InvBoardTemplateRepository> {

	public List<InvBoardTemplate> findByShefTemp(String id) {
 		return getRepository().findByShefTemp(id);
	}

	public List<InvBoardTemplate> findByCartRidgeShelfTemplate(String id) {
 		return getRepository().findByCartRidgeShelfTemplate(id);
	}

}
