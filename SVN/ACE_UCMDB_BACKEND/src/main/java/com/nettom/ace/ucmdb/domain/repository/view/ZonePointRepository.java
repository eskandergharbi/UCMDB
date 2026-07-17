package com.nettom.ace.ucmdb.domain.repository.view;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.nettom.ace.ucmdb.domain.model.network.zone.ZonePoint;
import com.nettom.ace.ucmdb.domain.repository.UcmdbAbstractEntityRepository;

public interface ZonePointRepository extends UcmdbAbstractEntityRepository<ZonePoint, String>{

	List<ZonePoint> getZonePointsByZone(@Param("zone")String zone);

}
