package com.nettom.ace.ucmdb.domain.service.network;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.network.QTrafficUnit;
import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;
import com.nettom.ace.ucmdb.domain.repository.network.TrafficUnitRepository;
import com.nettom.ace.ucmdb.domain.service.FollowedEntityService;

@Service
public class TrafficUnitService extends FollowedEntityService<TrafficUnit, String, TrafficUnitRepository> {

	public List<TrafficUnit> findByVersionId(String versionId) {
		return getRepository().findAllByVersionId(versionId);
	}
	
	public List<TrafficUnit> findByTransmissionLinkId(String trLinkId) {
		return getRepository().findByTransmissionLinkId(trLinkId);
	}
	
	public List<TrafficUnit> findByNodeIdAndInverseNodeId(String id1, String id2){
		return getJPAQueryFactory().selectFrom(QTrafficUnit.trafficUnit)
				.where((QTrafficUnit.trafficUnit.nodeId.eq(id1).and(QTrafficUnit.trafficUnit.inverseNodeId.eq(id2)))
							.or(QTrafficUnit.trafficUnit.nodeId.eq(id2).and(QTrafficUnit.trafficUnit.inverseNodeId.eq(id1)))
						).fetch();
		
	}
	
	public List<TrafficUnit> findByLevel1Link(String l1LinkId){
		return getJPAQueryFactory().selectFrom(QTrafficUnit.trafficUnit)
				.where(QTrafficUnit.trafficUnit.sharedL1LinkId.startsWith(l1LinkId+":")
						.or(QTrafficUnit.trafficUnit.sharedL1LinkId.contains(":" + l1LinkId + ":"))
						.or(QTrafficUnit.trafficUnit.sharedL1LinkId.endsWith(":" +l1LinkId))
						).fetch();
	}
}


