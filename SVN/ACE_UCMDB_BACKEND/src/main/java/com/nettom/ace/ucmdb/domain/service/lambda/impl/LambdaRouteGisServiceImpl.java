package com.nettom.ace.ucmdb.domain.service.lambda.impl;

import static com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaRoute.lambdaRoute;
import static com.nettom.ace.ucmdb.domain.model.dwdm.lambda.QLambdaRouteHop.lambdaRouteHop;
import static com.querydsl.core.types.Projections.constructor;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.GisLambdaHop;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.network.QSite;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.repository.version.LambdaRouteHopRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.domain.service.lambda.LambdaRouteGisService;
import com.querydsl.core.types.dsl.BooleanExpression;

@Service
public class LambdaRouteGisServiceImpl extends UcmdbGenericEntityService<LambdaRouteHop, String, LambdaRouteHopRepository>
		implements LambdaRouteGisService {

	private static final Set<LambdaDirection> MAIN_DIRECTIONS = Collections.unmodifiableSet(
			new HashSet<>(Arrays.asList(LambdaDirection.Main, LambdaDirection.Reverse)));

	private static final Set<LambdaDirection> SPARE_DIRECTIONS = Collections.unmodifiableSet(
			new HashSet<>(Arrays.asList(LambdaDirection.Main_Spare, LambdaDirection.Reverse_Spare)));

	@Override
	public List<GisLambdaHop> getLambdaRouteGisData(String versionId, String routeId, boolean includeMain,
			boolean includeSpare) {
		if (StringUtils.isBlank(versionId) || StringUtils.isBlank(routeId)) {
			return Collections.emptyList();
		}

		return fetchRouteHopsWithSites(versionId, routeId, includeMain, includeSpare);
	}

	private List<GisLambdaHop> fetchRouteHopsWithSites(String versionId, String routeId, boolean includeMain,
			boolean includeSpare) {
		QWdm qNode1 = new QWdm("node1");
		QWdm qNode2 = new QWdm("node2");
		QSite qSite1 = new QSite("site1");
		QSite qSite2 = new QSite("site2");

		BooleanExpression basePredicate = lambdaRoute.versionId.eq(versionId).and(lambdaRoute.id.eq(routeId));

		BooleanExpression directionFilter = buildDirectionFilter(includeMain, includeSpare);
		if (directionFilter != null) {
			basePredicate = basePredicate.and(directionFilter);
		}

		return getJPAQueryFactory()
				.select(constructor(GisLambdaHop.class,
						lambdaRoute.id, lambdaRoute.name, lambdaRoute.lambda, lambdaRoute.frequency,
						lambdaRouteHop.id, lambdaRouteHop.direction, lambdaRouteHop.node1Id, lambdaRouteHop.node2Id,
						qSite1.latitude, qSite1.longitude, qSite2.latitude, qSite2.longitude))
				.from(lambdaRoute)
				.innerJoin(lambdaRouteHop).on(lambdaRouteHop.lambdaRouteId.eq(lambdaRoute.id))
				.leftJoin(qNode1).on(qNode1.id.eq(lambdaRouteHop.node1Id).and(qNode1.versionId.eq(versionId)))
				.leftJoin(qSite1).on(qSite1.id.eq(qNode1.site).and(qSite1.versionId.eq(versionId)))
				.leftJoin(qNode2).on(qNode2.id.eq(lambdaRouteHop.node2Id).and(qNode2.versionId.eq(versionId)))
				.leftJoin(qSite2).on(qSite2.id.eq(qNode2.site).and(qSite2.versionId.eq(versionId)))
				.where(basePredicate)
				.orderBy(lambdaRouteHop.direction.asc(), lambdaRouteHop.indexOnRoute.asc())
				.fetch();
	}

	@Override
	public boolean hasSpareRoute(String versionId, String routeId) {
		if (StringUtils.isBlank(versionId) || StringUtils.isBlank(routeId)) {
			return false;
		}

		return getJPAQueryFactory()
				.select(lambdaRouteHop.id)
				.from(lambdaRoute)
				.innerJoin(lambdaRouteHop).on(lambdaRouteHop.lambdaRouteId.eq(lambdaRoute.id))
				.where(lambdaRoute.versionId.eq(versionId)
						.and(lambdaRoute.id.eq(routeId))
						.and(lambdaRouteHop.direction.in(SPARE_DIRECTIONS)))
				.fetchFirst() != null;
	}

	private BooleanExpression buildDirectionFilter(boolean includeMain, boolean includeSpare) {
		if (includeMain && includeSpare) {
			return null;
		}
		if (includeMain) {
			return lambdaRouteHop.direction.in(MAIN_DIRECTIONS);
		}
		if (includeSpare) {
			return lambdaRouteHop.direction.in(SPARE_DIRECTIONS);
		}
		return lambdaRouteHop.direction.isNull();
	}
}
