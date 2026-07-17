package com.nettom.ace.ucmdb.domain.service.dwdm;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxCableType;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CoaxCableTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CoaxCableTypeService extends UcmdbGenericEntityService<CoaxCableType, String, CoaxCableTypeRepository>{

	public CoaxCableType findCoaxCableTypeByName(String name) {
		return getRepository().findCoaxCableTypeByName(name);
	}
}
