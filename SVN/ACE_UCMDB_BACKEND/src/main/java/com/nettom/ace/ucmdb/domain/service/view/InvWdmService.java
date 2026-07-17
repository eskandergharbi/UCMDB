package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLambdaRouteHop;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvWdm;
import com.nettom.ace.ucmdb.domain.repository.view.InvWdmRepository;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;

@Service
public class InvWdmService extends NetworkElementService<InvWdm, String, InvWdmRepository> {
	public String findNodeNameById(String nodeId, String versionId) {
		QInvWdm qWdm = QInvWdm.invWdm;
		InvWdm wdm = getJPAQueryFactory()
				.selectFrom(qWdm)
				.where(qWdm.id.eq(nodeId).and(qWdm.versionId.eq(versionId)))
				.fetchFirst();
		return wdm != null ? wdm.getName() : null;
	}

	public InvWdm findByNameAndVersionId(String name, String versionId) {
		QInvWdm qWdm = QInvWdm.invWdm;
		return getJPAQueryFactory()
				.selectFrom(qWdm)
				.where(qWdm.name.eq(name).and(qWdm.versionId.eq(versionId)))
				.fetchFirst();
	}

	public List<InvWdm> findByLambdaRouteAndVersionId(String lambdaRouteId, String versionId) {
		QInvLambdaRouteHop qHop = QInvLambdaRouteHop.invLambdaRouteHop;
		QInvWdm qWdm = QInvWdm.invWdm;

		List<String> node1Names = getJPAQueryFactory()
				.select(qHop.node1)
				.from(qHop)
				.where(qHop.lambdaRouteId.eq(lambdaRouteId)
						.and(qHop.versionId.eq(versionId))
						.and(qHop.node1.isNotNull()))
				.distinct()
				.fetch();

		List<String> node2Names = getJPAQueryFactory()
				.select(qHop.node2)
				.from(qHop)
				.where(qHop.lambdaRouteId.eq(lambdaRouteId)
						.and(qHop.versionId.eq(versionId))
						.and(qHop.node2.isNotNull()))
				.distinct()
				.fetch();

		Set<String> allNodeNames = new HashSet<>();
		allNodeNames.addAll(node1Names);
		allNodeNames.addAll(node2Names);

		if (allNodeNames.isEmpty()) {
			return Collections.emptyList();
		}

		return getJPAQueryFactory()
				.selectFrom(qWdm)
				.where(qWdm.name.in(allNodeNames).and(qWdm.versionId.eq(versionId)))
				.fetch();
	}
}
