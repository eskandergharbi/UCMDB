package com.nettom.ace.ucmdb.domain.repository.version;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.nettom.ace.ucmdb.domain.model.gis.LayerInfo.GisLayerInfoMap;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;
@Repository
public interface GisLayerInfoMapRepository  extends UcmdbAbstractEntityRepository<GisLayerInfoMap, String>{
	List<GisLayerInfoMap> findByIdUserId(String userId);
}
