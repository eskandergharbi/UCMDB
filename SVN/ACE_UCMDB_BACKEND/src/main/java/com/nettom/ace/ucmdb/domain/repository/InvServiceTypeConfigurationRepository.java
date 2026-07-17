package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.view.serviceaccount.InvServiceTypeConfiguration;

public interface InvServiceTypeConfigurationRepository
		extends UcmdbAbstractEntityRepository<InvServiceTypeConfiguration, String> {

	Optional<InvServiceTypeConfiguration> findByServiceType(String serviceName);
	Optional<InvServiceTypeConfiguration> findById(String id);
}
