package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.domain.dto.OspConnectionNodeDto;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperSubUnit;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperPair;
import com.nettom.ace.ucmdb.domain.model.dwdm.QCopperSubUnit;
import com.nettom.ace.ucmdb.domain.repository.dwdm.CopperPairRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class CopperPairService  extends UcmdbGenericEntityService<CopperPair, String, CopperPairRepository> {
	public List<CopperPair> findByTrLinkId(String trLinkId){
		return getRepository().findByTrLinkId(trLinkId);
	}

	public List<CopperPair> findCopperPairByCableTube(String cableTube) {
		return getRepository().findCopperPairByCableTube(cableTube);
	}
	
	
	@Transactional
	public Set<CopperPair> createCopperPairs(CopperSubUnit copperSubUnit, Integer pairsNumber,String versionId) {
		Set<CopperPair> copperPairs = null;
		CopperPair copperPair = null;
		if(copperSubUnit != null && pairsNumber > 0 && pairsNumber > 0)
		{
			copperPairs = new HashSet<CopperPair>();
			for (int i = 0; i < pairsNumber; i++)
			{
				String pairName = "pair_" + (i + 1);
				copperPair = new CopperPair(getIdStatic(), copperSubUnit.getId(), pairName, null, null, null);
				copperPair.setVersionId(versionId);
				copperPairs.add(copperPair);
				UcmdbServiceProvider.getInstance().getCopperPairService().save(copperPair);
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
				.select(Projections.constructor(OspConnectionNodeDto.class, QCopperPair.copperPair,
						QCopperSubUnit.copperSubUnit.name))
				.from(QCopperPair.copperPair).innerJoin(QCopperSubUnit.copperSubUnit)
				.on(QCopperSubUnit.copperSubUnit.id.eq(QCopperPair.copperPair.cableTube))
				.where(QCopperSubUnit.copperSubUnit.cable.eq(nodeId).and(QCopperPair.copperPair.id.notIn(usedPorts)))
				.orderBy(QCopperSubUnit.copperSubUnit.name.asc())
				.fetch();
		portDtos.stream().distinct().collect(Collectors.toList())
				.forEach(el -> el.setNodeType(OspConnectionNodeType.CopperPair));
		return portDtos;
	}

	public String getCopperPairName(String elementId) {
		return getJPAQueryFactory()
				.select(QCopperSubUnit.copperSubUnit.name.append(" ").append(QCopperPair.copperPair.name))
				.from(QCopperSubUnit.copperSubUnit).innerJoin(QCopperPair.copperPair)
				.on(QCopperPair.copperPair.cableTube.eq(QCopperSubUnit.copperSubUnit.id))
				.where(QCopperPair.copperPair.id.eq(elementId)).fetchFirst();
	}
}
