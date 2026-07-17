package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.dto.OspConnectionNodeDto;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CoaxSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCoaxSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CoaxPairRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class CoaxPairService extends UcmdbGenericEntityService<CoaxPair, String, CoaxPairRepository> {
	public List<CoaxPair> findByTrLinkId(String trLinkId) {
		return getRepository().findByTrLinkId(trLinkId);
	}

	public List<CoaxPair> findCoaxPairByCableTubeAndVersionId(String cableTube, String versionId) {
		return getRepository().findCoaxPairByCableTubeAndVersionId(cableTube, versionId);
	}

	public Set<CoaxPair> createCoaxPairs(CoaxSubUnit copperSubUnit, Integer pairsNumber, String versionId) {
		Set<CoaxPair> copperPairs = null;
		if (copperSubUnit != null && pairsNumber > 0 && pairsNumber > 0) {
			copperPairs = new HashSet<CoaxPair>();
			for (int i = 0; i < pairsNumber; i++) {
				String pairName = "Core_" + (i + 1);
				CoaxPair copperPair = new CoaxPair(getIdStatic(), copperSubUnit.getId(), pairName, null, null, null);
				copperPair.setVersionId(versionId);
				copperPairs.add(copperPair);
				UcmdbServiceProvider.getInstance().getCoaxPairService().save(copperPair);
			}
		}
		return copperPairs;
	}

	public List<OspConnectionNodeDto> findFreeByNodeId(String nodeId, String versionId) {
		Collection<OspConnection> exisitingConnections = versionService.getOspConnectionByNode1OrNode2(
				nodeId,versionId);
		Set<String> usedPorts = Collections.emptySet();
		if (exisitingConnections != null && !exisitingConnections.isEmpty())
			usedPorts = exisitingConnections.stream()
					.map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id() : o.getElement2Id())
					.collect(Collectors.toSet());

		if (nodeId == null)
			return new ArrayList<>();
		List<OspConnectionNodeDto> portDtos = getJPAQueryFactory()
				.select(Projections.constructor(OspConnectionNodeDto.class, QCoaxPair.coaxPair,QCoaxSubUnit.coaxSubUnit.name))
				.from(QCoaxPair.coaxPair).innerJoin(QCoaxSubUnit.coaxSubUnit)
				.on(QCoaxSubUnit.coaxSubUnit.id.eq(QCoaxPair.coaxPair.cableTube))
				.where(QCoaxSubUnit.coaxSubUnit.cable.eq(nodeId).and(QCopperPair.copperPair.id.notIn(usedPorts)))
				.orderBy(QCoaxSubUnit.coaxSubUnit.name.asc())
				.fetch();
		portDtos.stream().distinct().collect(Collectors.toList())
				.forEach(el -> el.setNodeType(OspConnectionNodeType.CoaxPair));
		return portDtos;
	}
}
