package com.nettom.ace.ucmdb.domain.service.view;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.nettom.ace.ucmdb.domain.model.catalog.InvBoardType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType.PortType;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.view.InvNodeInterfaceRepository;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

@Service
public class InvNodeInterfaceService
extends UcmdbGenericEntityService<InvNodeInterface, String, InvNodeInterfaceRepository> {

	public InvNodeInterface findByNodeIdAndNodeIndex(String nodeId, String nodeIndex) {
		return getJPAQueryFactory().selectFrom(QInvNodeInterface.invNodeInterface)
				.where(QInvNodeInterface.invNodeInterface.nodeIndex.eq(nodeIndex).and(QInvNodeInterface.invNodeInterface.nodeId.eq(nodeId)))
				.fetchFirst();
	}

	public List<InvNodeInterface> findByNodeIdAndVersionId(String nodeId, String versionId) {
		return getRepository().findByNodeIdAndVersionId(nodeId, versionId);

	}

	public boolean hasLambdaFrequency(String nodeId, String versionId) {
		InvNodeInterface invNodeInterface = loadById(nodeId);

		InvBoard invBoard = UcmdbServiceProvider.getInstance().getInvBoardService()
				.findByIdAndVersionId(invNodeInterface.getBoardId(), versionId);

		if (invBoard != null) {
			if (invNodeInterface.getModelIdentifier() != null && hasFrequencyPort(invBoard.getBoardTypeId())) {
				return invNodeInterface.getModelIdentifier().carryLambda();
			}

			if (invNodeInterface.getModelIdentifier() != null && hasFrequencyGridPort(invBoard.getBoardTypeId())) {
				return invNodeInterface.getModelIdentifier().getPortType().equals(PortType.Lambda);
			}
		}

		return false;
	}

	public boolean hasFrequencyPort(String boardTypeId) {// model_identifier
		List<InvBoardType> boardType = UcmdbServiceProvider.getInstance().getInvBoardTypeService()
				.findByBoardTypeId(boardTypeId);

		if (boardType != null
				&& (boardType.get(0).getdType().equals("WssBoardType")
						|| boardType.get(0).getdType().equals("WSS_DEMUXBoardType")
						|| boardType.get(0).getdType().equals("WSS_MUXBoardType"))
				|| boardType.get(0).getdType().equals("FOADMBoardType"))
			return true;
		return false;
	}

	public boolean hasFrequencyGridPort(String boardTypeId) {// model_identifier
		List<InvBoardType> boardType = UcmdbServiceProvider.getInstance().getInvBoardTypeService()
				.findByBoardTypeId(boardTypeId);

		if (boardType != null && (boardType.get(0).getdType().equals("WssBoardType")
				|| boardType.get(0).getdType().equals("WSS_DEMUXBoardType")
				|| boardType.get(0).getdType().equals("WSS_MUXBoardType")
				|| boardType.get(0).getdType().equals("FOADMBoardType")
				|| boardType.get(0).getdType().equals("MuxDemuxBoardType")
				|| boardType.get(0).getdType().equals("OpticalMultiplexerBoardType")
				|| boardType.get(0).getdType().equals("OpticalDemultiplexerBoardType")))

			return true;
		return false;
	}

	public boolean hasFrequencyCls(String nodeId, String versionId) {
		InvNodeInterface invNodeInterface = loadById(nodeId);

		InvBoard invBoard = UcmdbServiceProvider.getInstance().getInvBoardService()
				.findByIdAndVersionId(invNodeInterface.getBoardId(), versionId);

		if (invNodeInterface.getModelIdentifier() != null && hasFrequencyPort(invBoard.getBoardTypeId())) {
			return invNodeInterface.getModelIdentifier().carryLambda();
		}
		return false;
	}
	public InvNodeInterface findByTrLinkId(String trLinkId) {
		return getRepository().findByTrLinkId(trLinkId);
	}
	
	public String getKey(InvNodeInterface invInterface) {
		return invInterface.getKey();
	}

	public Collection<InvNodeInterface> findFreeByNodeIdAndVersionId(String nodeId, String versionId) {
		Collection<OspConnection> exisitingConnections = versionService.getOspConnectionByNode1OrNode2(
				nodeId,versionId);
		Set<String> usedPorts = Collections.emptySet();
		if (exisitingConnections != null && !exisitingConnections.isEmpty())
			usedPorts = exisitingConnections.stream()
					.map(o -> o.getNodeId().equals(nodeId) ? o.getElement1Id().replace(nodeId+"-","") : o.getElement2Id().replace(nodeId+"-",""))
					.collect(Collectors.toSet());

		return getJPAQueryFactory().select(QInvNodeInterface.invNodeInterface).from(QInvNodeInterface.invNodeInterface).where(
				QInvNodeInterface.invNodeInterface.versionId.eq(versionId).and(QInvNodeInterface.invNodeInterface.nodeId
						.eq(nodeId).and(QInvNodeInterface.invNodeInterface.nodeIndex.notIn(usedPorts)))).fetch();
	}
	
	public InvNodeInterface findByIdAndVersionId(String id, String versionId) {
		QInvNodeInterface nodeInterface = QInvNodeInterface.invNodeInterface;
		return getJPAQueryFactory().select(nodeInterface).from(nodeInterface)
				.where(nodeInterface.id.eq(id).and(nodeInterface.versionId.eq(versionId))
						.and(nodeInterface.trLinkId.isNotNull()))
				.fetchOne();
	}
	
	public List<InvNodeInterface> findByBoardIdAndVersionId(String boardId, String versionId) {
		QInvNodeInterface nodeInterface = QInvNodeInterface.invNodeInterface;
		return getJPAQueryFactory().select(nodeInterface).from(nodeInterface)
				.where(nodeInterface.boardId.eq(boardId)
						.and(nodeInterface.versionId.eq(versionId))
						.and(nodeInterface.trLinkId.isNotNull()))
				.fetch();
	}
	
	public List<InvNodeInterface> findByObjectIdAndVersionId(String objectId, String versionId) {
		QInvNodeInterface nodeInterface = QInvNodeInterface.invNodeInterface;
		return getJPAQueryFactory().select(nodeInterface).from(nodeInterface)
				.where(nodeInterface.objectId.eq(objectId)
						.and(nodeInterface.versionId.eq(versionId)))
				.fetch();
	}
	
	public List<InvNodeInterface> findClientInterfacesByNodeIdAndVersionId(String nodeId, String versionId) {
		QInvNodeInterface nodeInterface = QInvNodeInterface.invNodeInterface;
		return getJPAQueryFactory().select(nodeInterface).from(nodeInterface)
				.where(nodeInterface.nodeId.eq(nodeId)
						.and(nodeInterface.versionId.eq(versionId))
						.and(nodeInterface.interfaceType.in("CLIENT", "LAMBDA_CLIENT", "TRANCEIVER")))
				.orderBy(nodeInterface.nodeIndex.asc())
				.fetch();
	}

	public List<InvNodeInterface> findLineInterfacesByBoardIdAndVersionId(String boardId, String versionId) {
		QInvNodeInterface nodeInterface = QInvNodeInterface.invNodeInterface;
		return getJPAQueryFactory().select(nodeInterface).from(nodeInterface)
				.where(nodeInterface.boardId.eq(boardId)
						.and(nodeInterface.versionId.eq(versionId))
						.and(nodeInterface.interfaceType.in("LINE", "LAMBDA_LINE")))
				.orderBy(nodeInterface.nodeIndex.asc())
				.fetch();
	}

	public List<InvNodeInterface> findClientInterfacesByBoardIdAndVersionId(String boardId, String versionId) {
		QInvNodeInterface nodeInterface = QInvNodeInterface.invNodeInterface;
		return getJPAQueryFactory().select(nodeInterface).from(nodeInterface)
				.where(nodeInterface.boardId.eq(boardId)
						.and(nodeInterface.versionId.eq(versionId))
						.and(nodeInterface.interfaceType.in("CLIENT", "LAMBDA_CLIENT", "TRANCEIVER")))
				.orderBy(nodeInterface.nodeIndex.asc())
				.fetch();
	}
}
