package com.nettom.ace.ucmdb.domain.service.catalog.template;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.template.InvShelfTemplate;
import com.nettom.ace.ucmdb.domain.repository.catalog.template.InvShelfTemplateRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvShelfTemplateService
		extends UcmdbGenericEntityService<InvShelfTemplate, String, InvShelfTemplateRepository> {

	public List<InvShelfTemplate> findByCabinetTemp(String id) {
 		return getRepository().findByCabinetTemp(id);
	}

}
