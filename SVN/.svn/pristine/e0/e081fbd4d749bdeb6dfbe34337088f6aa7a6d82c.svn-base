package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.view.serviceaccount.InvServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.repository.InvServiceTypeConfigurationRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.common.ServiceTypeConfigurationService;

@Service
public class InvServiceTypeConfigurationService
		extends UcmdbGenericEntityService<InvServiceTypeConfiguration, String, InvServiceTypeConfigurationRepository> {

	@Autowired
	private ServiceTypeConfigurationService serviceTypeConfigurationService;

	public InvServiceTypeConfiguration findByServiceType(String serviceType) {
		return getRepository().findByServiceType(serviceType).orElse(null);
	}
	
	public InvServiceTypeConfiguration findById(String id) {
		return getRepository().findById(id).orElse(null);
	}

	public void validateName(String id, String name) throws UcmdbException {
		if (name == null || name.length() < 1 || "".equals(name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException("ucmdb.exception.name.validator");

//		if (name.length() > 100)
//			throw new UcmdbException("nep.catalog.name.max.length");

		if (nameExist(id, name.replaceAll("^ +| +$|( )+", "$1")))
			throw new UcmdbException("ucmdb.view.name.validator");
	}

	public boolean nameExist(String id, String serviceType) {
		Optional<InvServiceTypeConfiguration> e = getRepository().findByServiceType(serviceType);

		if (e.isPresent())
			return !e.get().getId().equals(id);

		return false;
	}

	@Override
	@Transactional
	public InvServiceTypeConfiguration save(InvServiceTypeConfiguration entity) {
		try {
			serviceTypeConfigurationService.saveServiceTypeConfiguration(entity);
		} catch (UcmdbException e) {
			 getLogger().error("Errr : ",e);
		}
		
		return entity;
	}
}
