package com.nettom.ace.ucmdb.domain.service.dwdm;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.OspConnectionNodeDto;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.dwdm.FoStrand;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoBufferTube;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCable;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoCableToOspPathwayMapping;
import com.nettom.ace.ucmdb.domain.model.dwdm.QFoStrand;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.repository.dwdm.FoStrandRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Projections;

@Service
public class FoStrandService extends UcmdbGenericEntityService<FoStrand, String, FoStrandRepository> {



	public List<FoStrand> findByTrLinkId(String trLinkId){
		return getRepository().findByTrLinkId(trLinkId);
	}

	public Collection<FoStrand> findFoStrandByCableTube(String cableTube) {
		return getRepository().findFoStrandByCableTube(cableTube);
	}
	
	@Transactional
	public void deleteFoStrand(String foStrandId) throws UcmdbException {

		Set<FoStrand> allStrands = new HashSet<FoStrand>();
		FoStrand strand = null;

		if (foStrandId != null)
			strand = loadById(foStrandId);

		if(strand != null)
		{
			allStrands.add(strand);
			for (FoStrand foStrand : allStrands)
			{
				TransmissionLink link = null;
				// delete lambdas with no Trlink on this strand
				if(foStrand == null)
					continue;
				if(foStrand.getTrLinkId() != null)
				{
					link = UcmdbServiceProvider.getInstance().getTransmissionLinkService().loadById(foStrand.getTrLinkId());
				}

				this.removeStrandsConnectivities(foStrand);// To be complete

				if(link != null)
				{
					Set<String> linkIds = new LinkedHashSet<String>();
					linkIds.add(link.getID_NPT());

					UcmdbServiceProvider.getInstance().getTransmissionLinkService().updateStrandsOnTrLinkDeletion(linkIds,link.getVersion());

					UcmdbServiceProvider.getInstance().getTransmissionLinkService().saveLinkInMaintenanceMode(link.getID_NPT(),link.getVersion()); 
				}
				delete(strand);
			}
		}
		else
			throw new UcmdbException(UcmdbI18nManager.getText("ucmdb.exception.object.does.not.exist"));
	}

	@ToBeImplemented
	private void removeStrandsConnectivities(FoStrand foStrand) throws UcmdbException {
		/*if(foStrand != null)
		{

			OspConnectionElement connectionNode = versionService.getOspConnectionElement(versionId,foStrand.getBackConnectionId());
				if(connectionNode.getBackConnectionId() != null && connectionNode.getBackConnectionId().equals(foStrand.getId()))
				{
					deleteOspConnection(connectionNode.getBackConnection().getId(), false, versionId);
				}
				if(connectionNode.getFrontConnectionId() != null && connectionNode.getFrontConnectionId().equals(foStrand.getId()))
				{
					deleteOspConnection(connectionNode.getFrontConnection().getId(), false, versionId);
				}



			if(foStrand.getFrontConnectionId() != null)
			{
				OspConnectionElement connectionNode = versionService.getOspConnectionElement(versionId,foStrand.getFrontConnectionId());

				if(connectionNode.getBackConnectionId() != null && connectionNode.getBackConnectionId().equals(foStrand.getId()))
				{
					deleteOspConnection(connectionNode.getBackConnection().getId(), false, versionId);
				}
				if(connectionNode.getFrontConnectionId() != null && connectionNode.getFrontConnectionId().equals(foStrand.getId()))
				{
					deleteOspConnection(connectionNode.getFrontConnection().getId(), false, versionId);
				}
			}
			 
		}*/
	}
	
    @ToBeImplemented
	public void saveTrLinkStrands(String id_NPT, Set<String> strands, String versionId) {
		// TODO Auto-generated method stub

	}

	public Collection<OspConnectionNodeDto> findByFoCable(String nodeId, String versionId) {
		List<OspConnectionNodeDto> portDtos = getJPAQueryFactory()
				.select(Projections.constructor(OspConnectionNodeDto.class, QFoStrand.foStrand.id, QFoStrand.foStrand.name,
						QFoCable.foCable.versionId))
				.from(QFoStrand.foStrand).innerJoin(QFoBufferTube.foBufferTube)
				.on(QFoStrand.foStrand.cableTube.eq(QFoBufferTube.foBufferTube.id)).innerJoin(QFoCable.foCable)
				.on(QFoCable.foCable.id.eq(QFoBufferTube.foBufferTube.cable))
				.where(QFoCable.foCable.id.eq(nodeId).and(QFoCable.foCable.versionId.eq(versionId)))
				.fetch();
		portDtos.stream().distinct().collect(Collectors.toList()).forEach(el -> el.setNodeType(OspConnectionNodeType.FoStrand));
		return portDtos;
	}

	public List<OspConnectionNodeDto> findFreeByNodeId(String nodeId, String versionId) {
		Collection<OspConnection> exisitingConnections = versionService.getOspConnectionByNode1OrNode2(
				nodeId,versionId);
		Set<String> usedPorts = Collections.emptySet();
		if (exisitingConnections != null && !exisitingConnections.isEmpty())
			usedPorts = exisitingConnections.stream()
					.map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id() : o.getElement2Id())
					.collect(Collectors.toSet());
		
		List<OspConnectionNodeDto> portDtos = getJPAQueryFactory()
				.select(Projections.constructor(OspConnectionNodeDto.class, QFoStrand.foStrand,QFoBufferTube.foBufferTube.name))
				.from(QFoStrand.foStrand).innerJoin(QFoBufferTube.foBufferTube)
				.on(QFoStrand.foStrand.cableTube.eq(QFoBufferTube.foBufferTube.id)).innerJoin(QFoCable.foCable)
				.on(QFoCable.foCable.id.eq(QFoBufferTube.foBufferTube.cable))
				.where(QFoCable.foCable.id.eq(nodeId).and(QFoCable.foCable.versionId.eq(versionId)).and(QFoStrand.foStrand.id.notIn(usedPorts)))
				.orderBy(QFoBufferTube.foBufferTube.name.asc())
				.fetch();
		portDtos.stream().distinct().collect(Collectors.toList()).forEach(el -> el.setNodeType(OspConnectionNodeType.FoStrand));
		return portDtos;
	}

	public String getFoStrandDescription(FoStrand ospLink) {
		// TODO Auto-generated method stub
		return null;
	}
}