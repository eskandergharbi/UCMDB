package com.nettom.ace.ucmdb.domain.service;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.management.person.contactperson.VendorType;
import com.nettom.ace.ucmdb.domain.repository.VendorTypeRepository;

@Service
public class VendorTypeService extends UcmdbGenericEntityService<VendorType, String, VendorTypeRepository> {
	public VendorType findByName(String name) {
		return getRepository().findByName(name).orElse(null);
	}
}
