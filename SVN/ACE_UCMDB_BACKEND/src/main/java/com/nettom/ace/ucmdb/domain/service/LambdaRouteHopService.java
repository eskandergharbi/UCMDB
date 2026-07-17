package com.nettom.ace.ucmdb.domain.service;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaRouteHop;
import com.nettom.ace.ucmdb.domain.repository.version.LambdaRouteHopRepository;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LambdaRouteHopService extends UcmdbGenericEntityService<LambdaRouteHop, String, LambdaRouteHopRepository> {
	public List<LambdaRouteHop> findByInterface1KeyAndInterface2Key(String node1Id,String node2Id){
		return getRepository().findByInterface1KeyAndInterface2Key(node1Id,node2Id);
	}
	
	public LambdaRouteHop findByKey1Key2AndNodeId(String k1, String k2, String nodeId) {
		return getJPAQueryFactory().selectFrom(QLambdaRouteHop.lambdaRouteHop)
				.where(QLambdaRouteHop.lambdaRouteHop.node1Id.eq(nodeId)
						.and(QLambdaRouteHop.lambdaRouteHop.node2Id.eq(nodeId)
						.and((QLambdaRouteHop.lambdaRouteHop.interface1Key.eq(k1).and(QLambdaRouteHop.lambdaRouteHop.interface2Key.eq(k2)))
									.or(QLambdaRouteHop.lambdaRouteHop.interface2Key.eq(k1).and(QLambdaRouteHop.lambdaRouteHop.interface1Key.eq(k2))))))
						.fetchFirst();
						
					
	}
	
	
	public List<LambdaRouteHop> findByLambdaRouteId(String routeId) {
		return getRepository().findByLambdaRouteId(routeId);
	}

	public List<LambdaRouteHop> findByNodeId(String nodeId) {
		return getJPAQueryFactory().selectFrom(QLambdaRouteHop.lambdaRouteHop)
				.where(QLambdaRouteHop.lambdaRouteHop.node1Id.eq(nodeId).and(QLambdaRouteHop.lambdaRouteHop.node2Id.eq(nodeId)))
				.fetch();
	}

	@Transactional
	public void deleteByLambdaRouteId(String lambdaRouteId) {
		if (StringUtils.isBlank(lambdaRouteId)) {
			return;
		}
        getJPAQueryFactory()
            .delete(QLambdaRouteHop.lambdaRouteHop)
            .where(QLambdaRouteHop.lambdaRouteHop.lambdaRouteId.eq(lambdaRouteId))
            .execute();
    }
}
