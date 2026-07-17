package com.nettom.ace.ucmdb.domain.service.view;

import java.util.List;
import java.util.Set;

import javax.persistence.EntityNotFoundException;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRoute;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLambdaRoute;
import com.nettom.ace.ucmdb.domain.repository.version.InvLambdaRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;

@Service
public class InvLambdaRouteService extends UcmdbGenericEntityService<InvLambdaRoute, String, InvLambdaRepository> {
	
	public InvLambdaRoute findByIdAndVersionId(String id, String versionId) {
		return getRepository().findByIdAndVersionId(id, versionId).orElseThrow(EntityNotFoundException::new);
	}
	
	public List<InvLambdaRoute> findByNodeNameAndVersionId(String nodeName, String versionId) {
		QInvLambdaRoute qLambdaRoute = QInvLambdaRoute.invLambdaRoute;
		return getJPAQueryFactory()
				.selectFrom(qLambdaRoute)
				.where(qLambdaRoute.versionId.eq(versionId)
						.and(qLambdaRoute.startNodeName.eq(nodeName)
								.or(qLambdaRoute.endNodeName.eq(nodeName))))
				.fetch();
	}

	public List<InvLambdaRoute> findConnectableRoutes(String endNodeName, String versionId, Set<String> excludeRouteIds) {
		QInvLambdaRoute q = QInvLambdaRoute.invLambdaRoute;

		return getJPAQueryFactory()
				.selectFrom(q)
				.where(q.versionId.eq(versionId)
						.and(q.id.notIn(excludeRouteIds))
						.and(q.startNodeName.eq(endNodeName)
								.or(q.endNodeName.eq(endNodeName))))
				.fetch();
	}
}
