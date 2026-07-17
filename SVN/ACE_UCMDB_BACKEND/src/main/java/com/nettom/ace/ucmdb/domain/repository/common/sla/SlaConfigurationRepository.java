package com.nettom.ace.ucmdb.domain.repository.common.sla;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.sla.enums.SlaConfigObjectType;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface SlaConfigurationRepository extends UcmdbAbstractEntityRepository<SlaConfiguration, String>{

	List<SlaConfiguration> findByObjectTypeAndActivationStatus(SlaConfigObjectType objectType, ActivationStatus status);
}
