package com.nettom.ace.ucmdb.domain.repository;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.management.person.contactperson.VendorType;

public interface VendorTypeRepository extends UcmdbAbstractEntityRepository<VendorType, String> {
	Optional<VendorType> findByName(String name);
}
