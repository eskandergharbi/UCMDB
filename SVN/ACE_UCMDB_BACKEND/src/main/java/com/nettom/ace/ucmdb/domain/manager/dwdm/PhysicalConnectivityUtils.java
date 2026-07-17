package com.nettom.ace.ucmdb.domain.manager.dwdm;

import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PhysicalConnectivityUtils {
	public static OspConnectionElement getOspConnectionElement(String versionId,
			Map<String, OspConnectionElement> updatedElements, String connectionId) {
		if (updatedElements.containsKey(connectionId))
			return updatedElements.get(connectionId);

		return UcmdbServiceProvider.getInstance().getVersionService().getOspConnectionElement(versionId, connectionId);
	}
	
	public static OspConnectionElement getOspConnectionElement(String versionId,
			Map<String, OspConnectionElement> updatedElements, String connectionId,OspConnectionNodeType ospConnectionNodeType) {
		if (updatedElements.containsKey(connectionId))
			return updatedElements.get(connectionId);

		return UcmdbServiceProvider.getInstance().getVersionService().getOspConnectionElement(versionId, connectionId,ospConnectionNodeType);
	}
}
