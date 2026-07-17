package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.EquipementColorPreferencesDetails;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface EquipementColorPreferencesDetailsRepository extends UcmdbAbstractEntityRepository<EquipementColorPreferencesDetails, String> {
	List <EquipementColorPreferencesDetails> findEquipementColorPreferencesDetailsByNepStatus(NetStatus item);
}
