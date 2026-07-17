package com.nettom.ace.ucmdb.domain.service.dwdm;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.CopperCableType;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CopperCableTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class CopperCableTypeService extends UcmdbGenericEntityService<CopperCableType, String, CopperCableTypeRepository>{

	public CopperCableType findCopperCableTypeByName(String name) {
		return getRepository().findCopperCableTypeByName(name);
	}

}
