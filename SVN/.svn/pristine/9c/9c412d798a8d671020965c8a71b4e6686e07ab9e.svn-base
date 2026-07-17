package com.nettom.ace.ucmdb.domain.repository.network;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.network.EquipementColorPreferences;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface EquipementColorPreferencesRepository extends UcmdbAbstractEntityRepository<EquipementColorPreferences, String> {
	boolean existsByNepStatus(String netStatusId);
	List<EquipementColorPreferences> findEquipementColorPreferencesByNepStatus(String netStatusId);
}
