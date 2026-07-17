package com.nettom.ace.ucmdb.domain.service.lambda;

import java.util.List;

import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.GisLambdaHop;

public interface LambdaRouteGisService {
	List<GisLambdaHop> getLambdaRouteGisData(
		String versionId,
		String routeId,
		boolean includeMain,
		boolean includeSpare
	);

	boolean hasSpareRoute(String versionId, String routeId);
}

