package com.nettom.ace.ucmdb.domain.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.network.EquipementColorPreferencesDetails;
import com.nettom.ace.ucmdb.domain.repository.network.EquipementColorPreferencesDetailsRepository;

@Service
@Transactional(readOnly = true)
public class EquipementColorPreferencesDetailsService extends
		UcmdbGenericEntityService<EquipementColorPreferencesDetails, String, EquipementColorPreferencesDetailsRepository> {
	List<EquipementColorPreferencesDetails> findEquipementColorPreferencesDetailsByNepStatus(NetStatus item) {
		if (item == null)
			return new ArrayList<EquipementColorPreferencesDetails>();
		return getRepository().findEquipementColorPreferencesDetailsByNepStatus(item);
	}
}
