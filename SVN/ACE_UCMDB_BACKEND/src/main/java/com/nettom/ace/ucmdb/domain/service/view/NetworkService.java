package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.LightIpData;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPType;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences.PreferencesType;
import com.nettom.ace.ucmdb.utils.IpUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class NetworkService {
	
	public IPType getIPType(LightIpData lightIpData) {
		if(lightIpData==null || lightIpData.getIpAddress()==null)
			return null;
		return _getIPType(lightIpData.getIpAddress(), Arrays.asList(lightIpData));
	}

	private IPType _getIPType(String ipAddress, List<LightIpData> lightIpDatas) {
		if(ipAddress==null || lightIpDatas==null)
			return null;

		Map<String, IPType> map = IpUtils.getIPsType(lightIpDatas, UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService().findByPreferencesType(PreferencesType.PrivateIpRange),UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService().findByPreferencesType(PreferencesType.PublicIpMasks), UcmdbServiceProvider.getInstance().getNepGeneralPreferencesService().findByPreferencesType(PreferencesType.PublicIncludedRange));
		if(map.size() != 0)
			return map.get(ipAddress);
		return null;
	}
}
