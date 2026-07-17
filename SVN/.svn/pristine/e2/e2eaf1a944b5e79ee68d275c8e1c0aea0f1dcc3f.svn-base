package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.XdslBoxType;
import com.nettom.ace.ucmdb.domain.repository.catalog.XdslBoxTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class XdslBoxTypeService extends UcmdbGenericEntityService<XdslBoxType, String, XdslBoxTypeRepository> {
	public XdslBoxType findXdslBoxTypeByName(String name) {
		return getRepository().findXdslBoxTypeByName(name).orElse(null);
	}
}
