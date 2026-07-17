package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.network.Battery;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface BatteryRepository extends UcmdbAbstractEntityRepository<Battery, String> {

	Battery findByVersionIdAndId(String versionId, String elementId);
	Optional<Battery>findByObjectIdAndVersionId(String ObjectId, String versionId);
}
