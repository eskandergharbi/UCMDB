package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.RadioAntenna;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface RadioAntennaRepository extends UcmdbAbstractEntityRepository<RadioAntenna, String>{
	Optional<RadioAntenna>findByVersionIdAndId(String versionId, String id);
}
