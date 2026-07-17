package com.nettom.ace.ucmdb.domain.repository.networkservice;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.view.networkservice.InvNetworkServiceProvisionning;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface InvNetworkServiceProvisionningRepository extends UcmdbAbstractEntityRepository<InvNetworkServiceProvisionning, String>{
	Optional<InvNetworkServiceProvisionning> findByServiceRequest(String serviceRequest);

	Optional<InvNetworkServiceProvisionning> findByWorkOrderNbAndTechnology(Long workOrderNb,NetworkServiceTechnology technology);

	Optional<InvNetworkServiceProvisionning> findByWorkOrderNb(Long editedelementId);
}
