package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLambdaRouteHop;
import com.nettom.ace.ucmdb.domain.repository.view.InvLambdaRouteRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class InvLambdaRouteHopService extends UcmdbGenericEntityService<InvLambdaRouteHop, String, InvLambdaRouteRepository> {

	
	public InvLambdaRouteHop findByNameAndVersionId(String name, String versionId) {
		return getRepository().findByNameAndVersionId(name, versionId).orElse(null);
	}

	public Map<LambdaDirection, List<InvLambdaRouteHop>> findAllByVersionIdAndRouteId(String versionId, String routeId) {
		if (StringUtils.isAnyBlank(versionId,routeId)) {
			return Collections.emptyMap();
		}

		QInvLambdaRouteHop q = QInvLambdaRouteHop.invLambdaRouteHop;

		BooleanExpression predicate = q.versionId.eq(versionId)
				.and(q.lambdaRouteId.eq(routeId));

		List<InvLambdaRouteHop> hops = getJPAQueryFactory()
				.selectFrom(q)
				.where(predicate)
				.orderBy(q.indexOnRoute.asc())
				.fetch();

		return hops.stream()
				.filter(hop -> hop.getLambdaDirection() != null)
				.collect(Collectors.groupingBy(InvLambdaRouteHop::getLambdaDirection));
	}



	
}
