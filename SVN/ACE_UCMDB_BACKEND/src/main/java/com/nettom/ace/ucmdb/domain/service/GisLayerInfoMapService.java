package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.GisLayerInfoMap;
import com.nettom.ace.ucmdb.domain.repository.version.GisLayerInfoMapRepository;

@Service
public class GisLayerInfoMapService extends UcmdbGenericEntityService<GisLayerInfoMap, String, GisLayerInfoMapRepository> {
	
	public List<GisLayerInfoMap> getUserLayerInfoMaps(String userId) {
		return getRepository().findByIdUserId(userId);
	}
	
}
