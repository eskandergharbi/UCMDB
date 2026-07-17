package com.nettom.ace.ucmdb.domain.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.zone.ZonePoint;
import com.nettom.ace.ucmdb.domain.repository.view.ZonePointRepository;

@Service
public class ZonePointService extends FollowedEntityService<ZonePoint, String, ZonePointRepository> {
	
	public List<ZonePoint> getZonePointsByZone(String zone) {
		return getRepository().getZonePointsByZone(zone);
	}
	
}
