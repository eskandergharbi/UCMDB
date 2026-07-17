package com.nettom.ace.ucmdb.domain.service.dwdm;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.FoCableType;
import com.nettom.ace.ucmdb.domain.repository.dwdm.FoCableTypeRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class FoCableTypeService extends UcmdbGenericEntityService<FoCableType, String, FoCableTypeRepository>{

	public FoCableType findFoCableTypeByName(String name) {
		return getRepository().findFoCableTypeByName(name);
	}
}
