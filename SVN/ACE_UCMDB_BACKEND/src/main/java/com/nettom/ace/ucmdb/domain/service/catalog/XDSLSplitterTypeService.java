package com.nettom.ace.ucmdb.domain.service.catalog;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.XDSLSplitterType;
import com.nettom.ace.ucmdb.domain.repository.catalog.XDSLSplitterTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class XDSLSplitterTypeService extends UcmdbGenericEntityService<XDSLSplitterType, String, XDSLSplitterTypeRepository> {
	public XDSLSplitterType findXDSLSplitterTypeByName(String name) {
		return getRepository().findXDSLSplitterTypeByName(name).orElse(null);
	}
}
