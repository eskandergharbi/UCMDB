package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.EquipementColorPreferences;
import com.nettom.ace.ucmdb.domain.repository.network.EquipementColorPreferencesRepository;

@Service
@Transactional(readOnly = true)
public class EquipementColorPreferencesService extends UcmdbGenericEntityService<EquipementColorPreferences, String, EquipementColorPreferencesRepository> {
	public boolean isNetStatusUsed(String netStatusId) {
		return getRepository().existsByNepStatus(netStatusId);
	}
	
	public List<EquipementColorPreferences> findEquipementColorPreferencesByNepStatus(NetStatus item){
		if(item == null) return new ArrayList<EquipementColorPreferences>();
		
		return getRepository().findEquipementColorPreferencesByNepStatus(item.getId());
	}
}
