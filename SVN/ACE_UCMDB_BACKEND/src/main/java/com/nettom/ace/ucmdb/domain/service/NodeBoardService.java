package com.nettom.ace.ucmdb.domain.service;

import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.catalog.DTypeBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QInvBoardType;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberPath;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.core.types.dsl.StringPath;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mobinets.nep.client.backend.i18n.I18nManager;
import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.dev.ToBeImplemented;
import com.nettom.ace.ucmdb.domain.exception.NoElementFoundException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.ImporterNeType.NeTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LinkType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.BoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardType;
import com.nettom.ace.ucmdb.domain.model.catalog.QBoardTypePort;
import com.nettom.ace.ucmdb.domain.model.catalog.QCabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QEquipmentModel;
import com.nettom.ace.ucmdb.domain.model.catalog.QShelfType;
import com.nettom.ace.ucmdb.domain.model.catalog.ShelfType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.network.Idu;
import com.nettom.ace.ucmdb.domain.model.network.QIdu;
import com.nettom.ace.ucmdb.domain.model.network.QWdm;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLink;
import com.nettom.ace.ucmdb.domain.model.network.Wdm;
import com.nettom.ace.ucmdb.domain.model.network.additionalInfo.ElementAdditionalInfoFixed;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelfCommon;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QSignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlowProtection;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceInfo;
import com.nettom.ace.ucmdb.domain.model.utils.DateUtils;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.repository.version.NodeBoardRepository;
import com.nettom.ace.ucmdb.domain.service.catalog.BoardTypePortService;
import com.nettom.ace.ucmdb.domain.service.catalog.EquipmentModelCabinetTypeService;
import com.nettom.ace.ucmdb.domain.service.network.ElementAdditionalInfoService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.SubQueryExpression;
import com.querydsl.jpa.JPAExpressions;

@Service
public class NodeBoardService extends FollowedEntityService<NodeBoard, String, NodeBoardRepository> {

	@Autowired
	private BoardTypePortService boardTypePortService;
	@Autowired
	private NodeInterfaceService nodeInterfaceService;
	@Autowired
	private ElementAdditionalInfoService elementAdditionalInfoService;
	@Autowired
	private HistoryDeletedItemService historyDeletedItemService;
	@Autowired
	private WarehouseHistoryTrackerService warehouseHistoryTrackerService;
	@Autowired
	private DecomissionedItemService decomissionedItemService;
	@Autowired
	private EquipmentModelCabinetTypeService equipmentModelCabinetTypeService;
	@Autowired
	private SignalFlowProtectionService signalFlowProtectionService;
	
	

	@Transactional

	public NodeBoard createDefaultBoard(BoardType boardType, InvNetworkElement networkElement) {

		NodeCabinet cabinetBean = new NodeCabinet();
		cabinetBean.setCabinetIndex(1);

		String cabinetType = "Rack";
		String shelfType = "Sub-Rack";
		int startRU = 1;

		NodeShelf nodeShelf = new NodeShelf();
		nodeShelf.setShelfIndex(1);

		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().createNodeslot(1,
				networkElement.getId(), networkElement.getNodeType(), cabinetType, 1, 1, shelfType, startRU, null,
				networkElement.getVersionId());
		NodeBoard boardView = new NodeBoard(getIdStatic());
		boardView.setBoardIndexOnSlot(0);
		boardView.setSlotId(nodeSlot.getId());
		boardView.setBoardTypeCode(boardType.getBoardTypeCode());
		boardView.setPowerConsumption(boardType.getPower());
		boardView.setVersion(networkElement.getVersionId());
		// nodeSlot.getNodeBoards().add(boardView);
		nodeSlot.setVersionId(networkElement.getVersionId());
		nodeSlot.setNodeType(networkElement.getNodeType().toString());
		UcmdbServiceProvider.getInstance().getConnectionAndPortsManager().connectBoardToDdf(boardView, networkElement);
		boardView = save(boardView);
		return boardView;
	}

	public Map<String, NodeBoard> findByNodeId(String nodeId, String versionId) {
		List<NodeBoard> boards = getJPAQueryFactory().select(QNodeBoard.nodeBoard).from(QNodeBoard.nodeBoard)
				.innerJoin(QNodeSlot.nodeSlot).on(QNodeBoard.nodeBoard.slotId.eq(QNodeSlot.nodeSlot.id))
				.where(QNodeSlot.nodeSlot.nodeId.eq(nodeId)).fetch();
		return boards.stream().collect(Collectors.toMap(NodeBoard::getId, Function.identity()));
	}

	public void checkBoardProtection(NodeBoard protectionBoard, NodeBoard nodeBoard, InvNode node)
			throws UcmdbException {

		if (protectionBoard != null) {
			/*
			 * List<NodeInterface> nodeInterfaces = nodeInterfaceService.findAnyMatching(
			 * QNodeInterface.nodeInterface.nodeBoardId.eq(protectionBoard.getId())
			 * .and(QNodeInterface.nodeInterface.versionId.eq(protectionBoard.getVersion()))
			 * 
			 * 
			 * );
			 */
			List<NodeInterface> nodeInterfaces = nodeInterfaceService
					.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())
							.and(QNodeInterface.nodeInterface.versionId.eq(nodeBoard.getVersion()))

					);
			if (nodeInterfaces != null) {
				for (NodeInterface interfaceNode : nodeInterfaces) {
					if (interfaceNode.hasConnection()) {
						if (interfaceNode.getTrlinkIds().size() > 0) {
							for (String trLinkId : interfaceNode.getTrlinkIds()) {
								TransmissionLink linkBean = UcmdbServiceProvider.getInstance()
										.getTransmissionLinkService().loadById(trLinkId);
								if (linkBean != null)
									UcmdbServiceProvider.getInstance().getTransmissionLinkService()
											.validateOnePlusOneCompatibility(linkBean, true);
							}
						}

					}
				}
			}

			boolean protectionCanBeDone = false;
			InvBoard invBoard = UcmdbServiceProvider.getInstance().getInvBoardService()
					.loadById(protectionBoard.getId());
			if (getNbModemInterface(invBoard) == 1)
				protectionCanBeDone = true;
			else if (protectionBoard.getBoardTypeCode().equalsIgnoreCase(nodeBoard.getBoardTypeCode()))
				protectionCanBeDone = true;
			if (!protectionCanBeDone)
				throw new UcmdbException(
						I18nManager.getTextParam("exception.physicalConfiguration.boardProtectionMismatching",
								getBoardKey(protectionBoard), getBoardKey(nodeBoard)));
			List<NodeInterface> nodeInterface1s = nodeInterfaceService
					.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(protectionBoard.getId())
							.and(QNodeInterface.nodeInterface.versionId.eq(protectionBoard.getVersion()))

					);
			if (nodeInterface1s != null) {

				NodeSlot protectionBoardNodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
						.loadById(protectionBoard.getSlotId());
				NodeSlot boardNodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
						.loadById(protectionBoard.getSlotId());
				for (NodeInterface interfaceNode : nodeInterface1s) {
					if (interfaceNode.hasConnection()) {

						TransmissionLink linkBean = UcmdbServiceProvider.getInstance().getTransmissionLinkService()
								.loadById(interfaceNode.getTrLinkId());
						if (linkBean.getType() != null) {
							InvTransmissionLinkType invTransmissionLinkType = UcmdbServiceProvider.getInstance()
									.getInvTransmissionLinkTypeService().loadById(linkBean.getType());
							if (invTransmissionLinkType.getMediumType() == LinkType.MW) {
								throw new UcmdbException(
										I18nManager.getTextParam("exception.physicalConfiguration.protectBoardWithLink",
												protectionBoardNodeSlot + "/" + protectionBoard.getBoardIndexOnSlot(),
												node, boardNodeSlot + "/" + nodeBoard.getBoardIndexOnSlot()));
							}
						}
					}
				}
			}
		} else {
			List<NodeInterface> nodeInterface1s = nodeInterfaceService
					.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())
							.and(QNodeInterface.nodeInterface.versionId.eq(nodeBoard.getVersion()))

					);
			if (nodeInterface1s != null) {
				for (NodeInterface interfaceNode : nodeInterface1s) {
					if (interfaceNode.hasConnection()) {
						if (interfaceNode.getTrlinkIds().size() > 0) {
							for (String trLinkId : interfaceNode.getTrlinkIds()) {

								TransmissionLink linkBean = UcmdbServiceProvider.getInstance()
										.getTransmissionLinkService().loadById(trLinkId);
								if (linkBean != null)
									UcmdbServiceProvider.getInstance().getTransmissionLinkService()
											.validateOnePlusOneCompatibility(linkBean, true);

							}
						}
					}
				}
			}
		}
	}

	public void checkBoardXpic(NodeBoard xpicBoard, NodeBoard board, InvNode node) throws UcmdbException {

		if (xpicBoard != null) {
			Idu idu = UcmdbServiceProvider.getInstance().getIduService().findAnyMatching(QIdu.idu.id.eq(node.getId()))
					.stream().findFirst().orElse(null);
			if (idu != null && !idu.getXpicAbility())
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.nodeHasNoXpicAbility",
								getBoardKey(board), node.getName()),
						NeTypes.NODE_SLOT, Category.BOARD_XPIC);

			if (getBoardKey(xpicBoard) != null && getBoardKey(board) != null && getBoardKey(xpicBoard).equals(getBoardKey(board))) {
				// ErrorHandler.getInstance().addImportWarn(I18nManager.getTextParam("ucmdb.exception.physicalConfiguration.boardHasXpicBoard",
				// board.getName(), telNode.getElementName()), NeTypes.Board,
				// Category.BOARD_XPIC);
				// board.setXpicBoardInstance(null);
			} else
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.boardHasXpicBoard",
								getBoardKey(xpicBoard), getBoardKey(board), node.getName()),
						NeTypes.NODE_SLOT, Category.BOARD_XPIC);

			if (!board.isXpicSupport() || !xpicBoard.isXpicSupport())
				throw new UcmdbException(
						UcmdbI18nManager.getTextParam("ucmdb.exception.physicalConfiguration.unsupportXpicAbility",
								getBoardKey(xpicBoard), getBoardKey(board), node.getName()),
						NeTypes.NODE_SLOT, Category.BOARD_XPIC);
			List<NodeInterface> nodeInterfaces = nodeInterfaceService
					.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(xpicBoard.getId())
							.and(QNodeInterface.nodeInterface.versionId.eq(xpicBoard.getVersion()))

					);
			if (nodeInterfaces != null) {
				for (NodeInterface interfaceNode : nodeInterfaces) {
					if (interfaceNode.hasConnection()) {
						TransmissionLink lk = UcmdbServiceProvider.getInstance().getTransmissionLinkService()
								.loadById(interfaceNode.getTrLinkId());

						if (lk.getType() != null) {
							InvTransmissionLinkType invTransmissionLinkType = UcmdbServiceProvider.getInstance()
									.getInvTransmissionLinkTypeService().loadById(lk.getType());
							if (invTransmissionLinkType.getMediumType() == LinkType.MW) {
								throw new UcmdbException(
										UcmdbI18nManager.getTextParam(
												"ucmdb.exception.physicalConfiguration.xpicBoardWithLink",
												getBoardKey(xpicBoard), getBoardKey(board), node.getName()),
										NeTypes.NODE_SLOT, Category.BOARD_XPIC);
							}
						}
					}
				}
			}
			if (xpicBoard.isXpicBoard() && hasManyMainXpicBoard(xpicBoard.getId()))
				throw new UcmdbException(
						I18nManager.getTextParam("ucmdb.exception.physicalConfiguration.xpicBoard.hasManyMainBoards",
								getBoardKey(xpicBoard), node.getName()),
						NeTypes.NODE_SLOT, Category.BOARD_XPIC);
		}

	}

	public void checkBoardMerged(NodeBoard mergedBoard, NodeBoard board, InvNode node) throws UcmdbException {

		NodeBoard oldMergedBoard = null;
		NodeBoard oldBoard = getOldBoard(node, board);
		if (oldBoard != null)
			oldMergedBoard = loadById(oldBoard.getMergedBoardId());
		if (mergedBoard != null) {
			if (!getBoardKey(mergedBoard).equals(getBoardKey(board)))
				throw new UcmdbException(
						"No compatible merging between " + getBoardKey(board) + " and " + getBoardKey(mergedBoard) + " !");
		}
		if (oldMergedBoard != null) {
			boolean modified = true;
			if (mergedBoard != null && getBoardKey(mergedBoard).equals(getBoardKey(oldMergedBoard)))
				modified = false;
			Wdm wdm = UcmdbServiceProvider.getInstance().getWdmService().findAnyMatching(QWdm.wdm.id.eq(node.getId()))
					.stream().findFirst().orElse(null);
			if (modified && wdm != null) {
				List<SignalFlow> signalFlows = UcmdbServiceProvider.getInstance().getSignalFlowService()
						.findAnyMatching(QSignalFlow.signalFlow.nodeId.eq(wdm.getId()));
				for (SignalFlow flow : signalFlows) {
					NodeInterface nodeInterface1 = nodeInterfaceService.loadById(flow.getInterface1Id());
					NodeInterface nodeInterface2 = nodeInterfaceService.loadById(flow.getInterface2Id());
					if ((nodeInterfaceService.isLambdaClient(nodeInterface1)
							&& nodeInterfaceService.isLambdaLine(nodeInterface1))
							|| (nodeInterfaceService.isLambdaLine(nodeInterface1)
									&& nodeInterfaceService.isLambdaClient(nodeInterface1))) {
						NodeBoard nodeBoardInterface1 = loadById(nodeInterface1.getNodeBoardId());
						NodeBoard nodeBoardInterface2 = loadById(nodeInterface2.getNodeBoardId());
						if ((getBoardKey(nodeBoardInterface1).equals(getBoardKey(board))
								&& getBoardKey(nodeBoardInterface2).equals(getBoardKey(oldMergedBoard)))
								|| (getBoardKey(nodeBoardInterface2).equals(getBoardKey(board))
										&& getBoardKey(nodeBoardInterface1).equals(getBoardKey(oldMergedBoard))))
							throw new UcmdbException("Signal flow is found between the board " + getBoardKey(board)
									+ " and its old merged board " + getBoardKey(oldMergedBoard));
					}
				}
			}
		}

	}

	@ToBeImplemented
	private NodeBoard getOldBoard(InvNode node, NodeBoard board) {
		return null;
	}
	
	public NodeBoard findBoardByNodeAndCabinetAndSlot(String versionId , String nodeId , String nodeType , int cabinetIndex , int shelfIndex , int slotIndex , int boardIndexOnSlot)
	{
		QNodeCabinet cabinet = QNodeCabinet.nodeCabinet;
		QNodeShelf shelf = QNodeShelf.nodeShelf;
		QNodeSlot slot = QNodeSlot.nodeSlot;
		QNodeBoard board = QNodeBoard.nodeBoard;
		
		// Subquery 1: cabinetId
		SubQueryExpression<String> cabinetIdSubquery = JPAExpressions.select(cabinet.id)
		    .from(cabinet)
		    .where(
		        cabinet.versionId.eq(versionId),
		        cabinet.nodeId.eq(nodeId),
		        cabinet.nodeType.eq(nodeType),
		        cabinet.cabinetIndex.eq(cabinetIndex)
		    )
		    .limit(1);

	    String cabinetId = UcmdbServiceProvider.getInstance()
	        .getNodeCabinetService()
	        .findAnyMatching(
	            cabinet.versionId.eq(versionId)
	            .and(cabinet.nodeId.eq(nodeId))
	            .and(cabinet.nodeType.eq(nodeType))
	            .and(cabinet.cabinetIndex.eq(cabinetIndex))
	        )
	        .stream()
	        .findFirst()
	        .map(NodeCabinet::getId)
	        .orElse(null);

	    if (cabinetId == null) {
	        return null;  
	    }

	    String shelfId = UcmdbServiceProvider.getInstance()
	        .getNodeShelfService()
	        .findAnyMatching(
	            shelf.versionId.eq(versionId)
	            .and(shelf.cabinet.eq(cabinetId))
	            .and(shelf.shelfIndex.eq(shelfIndex))
	        )
	        .stream()
	        .findFirst()
	        .map(NodeShelf::getId)
	        .orElse(null);

	    if (shelfId == null) {
	        return null; 
	    }

	    String slotId = UcmdbServiceProvider.getInstance()
	        .getNodeSlotService()
	        .findAnyMatching(
	            slot.versionId.eq(versionId)
	            .and(slot.shelf.eq(shelfId))
	            .and(slot.slotIndex.eq(slotIndex))
	        )
	        .stream()
	        .findFirst()
	        .map(NodeSlot::getId)
	        .orElse(null);

	    if (slotId == null) {
	        return null;  
	    }

	    NodeBoard result = UcmdbServiceProvider.getInstance()
	        .getNodeBoardService()
	        .findAnyMatching(
	            board.version.eq(versionId)
	            .and(board.slotId.eq(slotId))
	            .and(board.boardIndexOnSlot.eq(boardIndexOnSlot))
	        )
	        .stream()
	        .findFirst()
	        .orElse(null);

	    return result;
		
	}

	@ToBeImplemented
	private boolean hasManyMainXpicBoard(String xpicBoardId) {
		return false;
	}

	public void saveBoardProtection(NodeBoard nodeBoard, InvNode node) throws UcmdbException {

		if (nodeBoard != null) {
			NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(nodeBoard.getSlotId());
			List<NodeInterface> nodeInterfaces = nodeInterfaceService
					.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())
							.and(QNodeInterface.nodeInterface.versionId.eq(nodeBoard.getVersion()))

					);

			if (nodeInterfaces != null) {

				for (NodeInterface interfaceNode : nodeInterfaces) {
					if (interfaceNode.hasConnection()) {
						boolean isMW = false;
						if (interfaceNode.getTrlinkIds().size() > 0)
							isMW = true;

						if (!isMW) {
							TransmissionLink lk = UcmdbServiceProvider.getInstance().getTransmissionLinkService()
									.loadById(interfaceNode.getTrLinkId());
							if (lk.getType() != null) {
								InvTransmissionLinkType invTransmissionLinkType = UcmdbServiceProvider.getInstance()
										.getInvTransmissionLinkTypeService().loadById(lk.getType());
								if (invTransmissionLinkType.getMediumType() == LinkType.MW)
									isMW = true;
							}
						}

						if (isMW)
							throw new UcmdbException(UcmdbI18nManager.getTextParam(
									"exception.physicalConfiguration.protectBoardWithLink",
									nodeSlot + "/" + nodeBoard.getBoardIndexOnSlot(), node,
									nodeSlot + "/" + nodeBoard.getBoardIndexOnSlot()));
					}
				}
			}
			// set protection
			nodeBoard.setProtection(true);
			save(nodeBoard);
		}
	}

	public void saveBoardMerging(NodeBoard nodeBoard) throws UcmdbException {

		if (nodeBoard != null)
			nodeBoard.setMergedBoardId(nodeBoard.getId());
		save(nodeBoard);

	}

	public void saveBoardXpic(NodeBoard xpicBoard) throws UcmdbException {
		xpicBoard.setXpicBoard(true);
		save(xpicBoard);
	}

	public List<NodeBoard> findBySlotId(String slotId) {
		return getRepository().findBySlotId(slotId);
	}

	public boolean hasMultipleTrlinks(InvNode node, BoardBean b) {
		// TODO Auto-generated method stub
		return false;
	}

	public String getBoardCaption(BoardBean b, String versionId, InvNode clientNode) {
		return null;
	}

	public String getCaptionValue(InvNodeInterface board, String versionId) {
		String caption = "";
		/*
		 * String board1Caption = board.getBoardCaption(); if(board1Caption != null &&
		 * !board1Caption.isEmpty()) { Pattern pattern1 = Pattern.compile(
		 * "(T:(.*),\\s)?H:(.*),\\sFS:(.*),\\s((FT:(.*)),\\s)?(S-){0,1}([0-9]*(\\+[0-9]*){0,1})(/([0-9]*)){0,1}"
		 * ); Matcher m = pattern1.matcher(board1Caption.trim()); boolean isMatch =
		 * m.matches(); if(!isMatch) return board1Caption; }
		 * if(getNbModemInterface(board) == 0) { return board1Caption; }
		 * if(board.getTerminalId() != null && !board.getTerminalId().isEmpty()) caption
		 * += "T:" + board.getTerminalId() + ", ";
		 * 
		 * String slotDetails = ""; TransmissionLink trLink = null;
		 * if(nodeInterfaceBean.hasConnection() &&
		 * nodeInterfaceBean.getTrlinkIds().size() == 1) trLink =
		 * versionService.getTrLink(versionId,nodeInterfaceBean.getFirstLinkId());
		 * if(trLink != null) { BoardBean boardBean = null; caption += "H:" +
		 * trLink.getLinkName() + ", ";
		 * if(nodeInterfaceBean.equals(trLink.getNodeInterface1())) { caption += "FS:" +
		 * trLink.getToSite().getName() + ", "; if(trLink.getNodeInterface2() != null)
		 * boardBean = trLink.getNodeInterface2().getBoardBean(); } else { caption +=
		 * "FS:" + trLink.getFromSite().getName() + ", "; if(trLink.getNodeInterface1()
		 * != null) boardBean = trLink.getNodeInterface1().getBoardBean(); }
		 * if(boardBean != null) { String slot = String.valueOf(boardBean.getSlot());
		 * if(boardBean.getProtectionBoard() != null) slot = slot + "+" +
		 * boardBean.getProtectionBoard().getSlot(); if(boardBean.getIndexOnSlot() == 0)
		 * slotDetails = "S-" + slot; else slotDetails = slot + "/" +
		 * boardBean.getIndexOnSlot(); }
		 * 
		 * } if(board.getFarEndId() != null && !board.getFarEndId().isEmpty()) caption
		 * += "FT:" + board1.getFarEndId() + ", "; caption += slotDetails;
		 */
		return caption;
	}

	public void updateBoardConfigurations(InvNodeInterface newInterface1, InvNodeInterface newInterface2,
			InvBoard board1, InvBoard board2, String versionId) {
		/*
		 * board1.setCaption(getCaptionValue(newInterface1,versionId)); // if interface
		 * modified => remove old board caption
		 * configurationManager.updateOldBoardCaption(board1ToUpdate, versionId);
		 * configurationManager.updateOldBoardCaption(board2ToUpdate, versionId);
		 * 
		 * board2.setCaption(getCaptionValue(nodeInterface2, versionId));
		 * 
		 * configurationManager.saveBoardBeanForTelNode(boardBean1,
		 * nodeInterface1.getNode().getID_NPT(), versionId);
		 * configurationManager.saveBoardBeanForTelNode(boardBean2,
		 * nodeInterface2.getNode().getID_NPT(), versionId);
		 */
	}

	public int getNbModemInterface(InvBoard invBoard) {
		int nbModem = 0;
		LinkedList<NodeInterfaceType> list = getAvailableNodeInterfaces(invBoard);
		for (NodeInterfaceType nodeType : list) {
			if (nodeType.isModem())
				nbModem++;
		}
		return nbModem;
	}

	public LinkedList<NodeInterfaceType> getAvailableNodeInterfaces(InvBoard invBoard) {

		LinkedList<NodeInterfaceType> list = new LinkedList<NodeInterfaceType>();

		if (invBoard != null && invBoard.getBoardTypeId() != null) {
			List<BoardTypePort> boardTypePorts = boardTypePortService
					.findAnyMatching(QBoardTypePort.boardTypePort.boardTypeId.eq(invBoard.getBoardTypeId()));

			if (boardTypePorts != null) {
				for (BoardTypePort boardporttype : boardTypePorts) {
					NodeInterfaceType nit = NodeInterfaceType
							.valueOfNodeInterface(boardporttype.getPortType().toString());
					if (nit != null) {
						list.add(nit);
					}
				}
			}
		}
		return list;
	}

	public String getBoardKey(NodeBoard board) {
		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(board.getSlotId());
		NodeShelfCommon nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.loadById(nodeShelf.getCabinet());
		
		int cabinet = nodeCabinet.getCabinetIndex();
		int shelf = nodeShelf.getShelfIndex();
		
		Integer indexOnCartRidge = null;
		
	if (nodeShelf instanceof NodeCartRidgeShelf) {
			NodeCartRidgeShelf cartRidge = (NodeCartRidgeShelf) nodeShelf;
			indexOnCartRidge = cartRidge.getIndexOnCartRidge();
		}
		int slot = nodeSlot.getSlotIndex();
		int indexOnSlot = board.getBoardIndexOnSlot();
		return getBoardKey(cabinet, shelf, indexOnCartRidge, slot, indexOnSlot);
	}

	public static String getBoardKey(int cabinet, int shelf, Integer indexOnCartRidge, int slot, int indexOnSlot) {
		StringBuffer sb = new StringBuffer();
		sb.append(cabinet);
		sb.append("_");
		sb.append(shelf);
		sb.append("_");
		if (indexOnCartRidge != null) {
			sb.append(indexOnCartRidge);
			sb.append("_");
		}
		sb.append(slot);
		sb.append("_");
		sb.append(indexOnSlot);

		return sb.toString();
	}

	public String findExtCode(String nodeBoardId) {
		NodeBoard board = loadById(nodeBoardId);
		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(board.getSlotId());
		NodeShelf nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
		NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
				.loadById(nodeShelf.getCabinet());

		return "-" + nodeCabinet.getCabinetIndex() + "-" + nodeShelf.getShelfIndex() + "-" + nodeSlot.getSlotIndex()
				+ "-" + board.getBoardIndexOnSlot() + "-";

	}

	public List<NodeBoard> findByNodeIdAndVersionId(String nodeId, String versionId) {
		List<NodeBoard> boards = getJPAQueryFactory().select(QNodeBoard.nodeBoard).from(QNodeBoard.nodeBoard)
				.innerJoin(QNodeSlot.nodeSlot).on(QNodeBoard.nodeBoard.slotId.eq(QNodeSlot.nodeSlot.id))
				.where(QNodeSlot.nodeSlot.nodeId.eq(nodeId)).fetch();
		return boards;
	}

	public void checkBoardConnectivity(InvNode node, NodeBoard nodeBoard, NodeSlot nodeSlot, Map<String, Set<NodeInterfaceInfo>> infos) throws UcmdbException {
		StringBuffer errorMessage = new StringBuffer();
		List<NodeInterface> interfaceNodes = nodeInterfaceService
				.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())

				);		
		
		
		for (NodeInterface interfaceNode : interfaceNodes) {
			errorMessage.append(nodeInterfaceService.checkInterfacesInfo(interfaceNode,node, infos));
		}

		if (errorMessage.length() > 0)
			throw new UcmdbException(errorMessage.toString());

	}

	public NodeBoard checkBoards(NodeBoard nodeBoard, InvNode node) throws UcmdbException {
		// try {
		// Map<String, BoardBean> oldBoard = getBoardMap(telNode);
		// Map<String, BoardBean> newBoard = getBoardMap(clientNode);
		// Set<NodeBoard> boards = new HashSet<NodeBoard>();
		// for (String boardId : oldBoard.keySet())
		// {
		/*
		 * if(newBoard.get(boardId) == null) { NodeBoard board =
		 * NepServices.getVersionService().getBoardBean(versionId,boardId).getBoardView(
		 * );
		 */
		if (nodeBoard != null) {
			Map<String, Set<NodeInterfaceInfo>> infos = nodeInterfaceService.getNodePortsInfo(node.getVersionId(), node.getId());
			NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(nodeBoard.getSlotId());
			if (nodeSlot != null) {
				checkBoardConnectivity(node, nodeBoard, nodeSlot, infos);

			}
		}
		// }
		return nodeBoard;
		// }
		// finally {
		// mon.stop();
		// }
	}

	@ToBeImplemented
	public List<NodeInterface> checkPortsToDelete(NodeBoard nodeBoard) throws UcmdbException {

		/*
		 * List<NodeInterface> oldInterfaces =
		 * getPhyInfoService().getNodeInterfacesList(telNode); List<NodeInterfaceBean>
		 * newInterfaces = getPhyInfoService().getNodeInterfacesList(clientNode);
		 * List<NodeInterfaceBean> interfacesToDelete = new
		 * ArrayList<NodeInterfaceBean>(); for (NodeInterfaceBean oldInterface :
		 * oldInterfaces) { boolean found = false; if(oldInterface.getId() != null) for
		 * (NodeInterfaceBean newInterface : newInterfaces) { if(newInterface.getId() !=
		 * null) if(newInterface.getId().compareTo(oldInterface.getId()) == 0) { found =
		 * true; break; } } // remove Ports if(!found) { String message =
		 * checkInterfacesInfo(oldInterface); // Check if interface is already connected
		 * to another interface if(!message.isEmpty()) { throw new
		 * UcmdbException(message);; } interfacesToDelete.add(oldInterface); }
		 * 
		 * }
		 */
		return null;

	}

	public void removeNodeBoard(NodeBoard nodeBoard, NodeShelf nodeShelf, InvNode node) throws UcmdbException {

		if (nodeBoard != null) {
			// removeSlotOccupied(nodeBoard); a revoir
			removeBoardProtection(nodeBoard);
			removeBoardXPIC(nodeBoard);
			removeBoard(null, nodeBoard, null);
		}

	}
	
	public void removeBoard(InvNode node, NodeBoard nodeBoard, NodeSlot nodeSlot) throws UcmdbException {
		removeBoard(node, nodeBoard, nodeSlot, null);
	}
	
	public void removeBoard(InvNode node, NodeBoard nodeBoard, NodeSlot nodeSlot, Map<String, Set<NodeInterfaceInfo>> infos) throws UcmdbException {
//		deleteBoardToSaveAsset(nodeBoard);
		List<NodeInterface> nodeInterfaces = nodeInterfaceService
				.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())

				);

		if (nodeInterfaces != null) {
			for (NodeInterface interfaceNode : nodeInterfaces) {

				nodeInterfaceService.removeNodeInterface(node, interfaceNode, node.getVersionId(), false, infos);
			}
		}
//		NodeCartRidgeShelf nodeCartRidgeShelf = UcmdbServiceProvider.getInstance().getNodeCartRidgeShelfService()
//				.findAnyMatching(QNodeCartRidgeShelf.nodeCartRidgeShelf.id.eq(nodeSlot.getShelf())).stream().findFirst()
//				.orElse(null);
//		NodeBoard nodeBoard_;
//		NodeShelf nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService().loadById(nodeSlot.getShelf());
//		NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
//				.loadById(nodeShelf.getCabinet());
//		if (nodeCartRidgeShelf != null) {
//			nodeBoard_ = getBoard(node, nodeBoard.getBoardIndexOnSlot(), nodeSlot.getSlotIndex(),
//					nodeCartRidgeShelf.getIndexOnCartRidge(), nodeShelf.getShelfIndex(), nodeCabinet.getCabinetIndex());
//		} else {
//			nodeBoard_ = getBoard(node, nodeBoard.getBoardIndexOnSlot(), nodeSlot.getSlotIndex(), null,
//					nodeShelf.getShelfIndex(), nodeCabinet.getCabinetIndex());
//		}
//		List<NodeInterface> nodeInterfaces_ = nodeInterfaceService
//				.findAnyMatching(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard_.getId())
//						.and(QNodeInterface.nodeInterface.versionId.eq(nodeBoard_.getVersion()))
//
//				);
//		if (nodeBoard != null && nodeInterfaces != null) {
//
//			for (NodeInterface nodeInterface : nodeInterfaces_) {
//				nodeInterfaceService.removeNodeInterface(node, nodeInterface, nodeBoard.getVersion(), false);
//
//				/*
//				 * LinkedHashMap<String, Map<String, InterfaceAssociation>> associatedPorts =
//				 * getPhyInfoService().getAssociatedPorts(node,nodeInterface.getKey());
//				 * if(associatedPorts != null && !associatedPorts.isEmpty())
//				 * for(InterfaceAssociation association :
//				 * associatedPorts.get(nodeInterface.getKey()).values()) {
//				 * getPhyInfoService().removeInterfaceAssociation(node,association);
//				 * getAddPersister().removeInterfaceAssociation(association.getId());
//				 * getDeletePersister().addInterfaceAssociation(association); }
//				 */
//			}
//		}
		UcmdbServiceProvider.getInstance().getDdfCabinetService().disconnectBoardFromDdf(nodeBoard, node);
		considerDeleteNodeBoard(nodeBoard);
		elementAdditionalInfoService.deleteElementAdditionalInfo(nodeBoard);
		delete(nodeBoard);

	}

	@ToBeImplemented(by = "nouha", comment = "related to delete nodeBoard")
	private NodeBoard getBoard(InvNode node, Integer boardIndexOnSlot, Integer slotIndex, Integer indexOnCartRidge,
			Integer shelfIndex, Integer cabinetIndex) {
		if (indexOnCartRidge != null) {
			// case NodeCartRidgeShelf
		} else {
			// other case
		}
		return null;
	}

	public void deleteBoardToSaveAsset(NodeBoard nodeBoard) {
		historyDeletedItemService.considerItem(nodeBoard);
		warehouseHistoryTrackerService.considerItem(nodeBoard);
	}

	public void considerDeleteNodeBoard(NodeBoard nodeBoard) {
		decomissionedItemService.considerDeleteNode(nodeBoard, nodeBoard.getVersion());

	}

	public void removeBoardProtection(NodeBoard board) {
		if (board.getProtectionBoardId() != null) {
			boolean notProtection = true;
			NodeBoard protectionBoard = loadById(board.getProtectionBoardId());
			for (NodeBoard bd : findAll()) {
				if (getBoardKey(bd).equals(getBoardKey(protectionBoard)))
					protectionBoard = bd;
				if (!getBoardKey(bd).equals(getBoardKey(board)))
					if (bd.getProtectionBoardId() != null) {
						if (getBoardKey(loadById(bd.getProtectionBoardId())).equals(getBoardKey(protectionBoard)))
							notProtection = false;
					}
			}
			if (notProtection && protectionBoard != null)
				protectionBoard.setProtection(false);
			save(protectionBoard);
		}
	}

	public void removeBoardXPIC(NodeBoard nodeBoard) {
		if (nodeBoard.getXpicBoardId() != null) {
			boolean notXpic = true;
			NodeBoard xpicBoard = loadById(nodeBoard.getXpicBoardId());
			for (NodeBoard bd : findAll()) {
				if (getBoardKey(bd).equals(getBoardKey(xpicBoard)))
					xpicBoard = bd;
				if (!getBoardKey(bd).equals(getBoardKey(nodeBoard)))
					if (bd.getXpicBoardId() != null) {
						NodeBoard xpicBoardBd = loadById(bd.getXpicBoardId());
						if (getBoardKey(xpicBoardBd).equals(getBoardKey(xpicBoard)))
							notXpic = false;
					}
			}
			if (notXpic && xpicBoard != null)
				xpicBoard.setXpicBoard(false);
			save(xpicBoard);
		}
	}

	private List<NodeInterface> checkPortsToDelete(List<NodeInterface> oldInterfaces, List<NodeInterface> newInterfaces)
			throws UcmdbException {

		List<NodeInterface> interfacesToDelete = new ArrayList<NodeInterface>();
		for (NodeInterface oldInterface : oldInterfaces) {
			boolean found = false;
			if (oldInterface.getId() != null)
				for (NodeInterface newInterface : newInterfaces) {
					if (newInterface.getId() != null)
						if (newInterface.getId().compareTo(oldInterface.getId()) == 0) {
							found = true;
							break;
						}
				}
			// remove Ports
			if (!found) {
				String message = null;//nodeInterfaceService.(oldInterface);
				// Check if interface is already connected to another checkInterfacesInfointerface
				if (!message.isEmpty()) {
					throw new UcmdbException(message);
				}
				interfacesToDelete.add(oldInterface);
			}

		}
		return interfacesToDelete;

	}

	public void deleteAllBoards(InvNode node, List<NodeBoard> nodebords) throws UcmdbException {
		nodebords.forEach(nodeBoard -> {
			NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(nodeBoard.getSlotId());
			try {
				removeBoard(node, nodeBoard, nodeSlot);
			} catch (UcmdbException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		});
	}

	public void addCaption(NodeBoard nodeBoard, String caption) {
		nodeBoard.setCaption(caption);
		save(nodeBoard);
	}

	public void CopyBoardAction(NodeBoard nodeBoard) throws UcmdbException {
		/*
		 * if(nodeBoard==null) { throw new UcmdbException(I18nManager.getText(
		 * "message.physicalConfigurationPanel.SelectBoard")); }
		 */
	}

	/**
	 * 
	 * create new Board for node with the same attribute as the parameter board It
	 * create the slot if haven't been existed before.
	 */
	public void createBoardForNode(InvNetworkElement telecomNode, NodeBoard nodeBoard) throws UcmdbException {
		NodeBoard nodeBoardToAdd = new NodeBoard();
		nodeBoardToAdd.setId(getIdStatic());
		NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService().loadById(nodeBoard.getSlotId());
		/*
		 * List<NodeSlot> nodeSlots =
		 * UcmdbServiceProvider.getInstance().getNodeSlotService()
		 * .findAnyMatching(QNodeSlot.nodeSlot.nodeId.eq(telecomNode.getId())
		 * .and(QNodeSlot.nodeSlot.versionId.eq(telecomNode.getVersionId())) );
		 * for(NodeSlot slot : nodeSlots) { if(slot.getCabinetIndex() ==
		 * nodeBoard.getCabinet() && slot.getShelfIndex() == board.getShelf() &&
		 * slot.getSlotIndex() == board.getSlot()) { nodeSlot = slot; break; } }
		 */
		NodeShelf shelfBean = null;
		ShelfType shelfType = null;
		if (nodeSlot == null) {
			NodeCabinet cabinetBean = getNodeCabinetForNodeBoard();
			String cabinetType = NodeCabinet.RACK;
			String shelfTypeCode = NodeShelf.SUB_RACK;

			int startRU = 1;
			if (cabinetBean != null) {
				cabinetType = cabinetBean.getCabinetType() == null ? NodeCabinet.RACK
						: equipmentModelCabinetTypeService
								.findAnyMatching(
										QCabinetType.cabinetType.cabinetTypeCode.eq(cabinetBean.getCabinetType()))
								.stream().findFirst().orElseGet(null).getCabinetTypeCode();
				shelfBean = getNodeShelfForNodeBoard();
				if (shelfBean != null) {
					shelfType = UcmdbServiceProvider.getInstance().getShelfTypeService()
							.findAnyMatching(QShelfType.shelfType.shelfTypeId.eq(shelfBean.getShelfType())).stream()
							.findFirst().orElse(null);
					shelfTypeCode = shelfBean.getShelfType() == null ? NodeShelf.SUB_RACK
							: shelfType.getShelfTypeCode();
					startRU = shelfBean.getStartRu();
				}
			}
			UcmdbServiceProvider.getInstance().getNodeSlotService().createNodeslot(nodeBoard.getBoardIndexOnSlot(),
					telecomNode.getId(), telecomNode.getNodeType(), cabinetType, cabinetBean.getCabinetIndex(),
					shelfBean.getShelfIndex(), shelfTypeCode, startRU, null, telecomNode.getVersionId());

		}
		Set<BoardType> dictionnaries = new HashSet<BoardType>();
		BoardType boardDictionnary = getBoardDictionnaryByCode(nodeBoard.getBoardTypeCode());
		dictionnaries.add(boardDictionnary);
		UcmdbServiceProvider.getInstance().getNodeSlotService().save(nodeSlot);
		// board Creation
		nodeBoardToAdd.setBoardIndexOnSlot(nodeBoard.getBoardIndexOnSlot());
		nodeBoardToAdd.setBoardTypeCode(boardDictionnary.getBoardTypeCode());
		nodeBoardToAdd.setRelatedNodeBoard(getRelatedBoardType(nodeBoard));
		nodeBoardToAdd.setSlotId(nodeSlot.getId());
		nodeBoardToAdd.setTransmissionDirection(nodeBoard.getTransmissionDirection());
		nodeBoardToAdd.setTerminalId(nodeBoard.getTerminalId());
		nodeBoardToAdd.setFarEndId(nodeBoard.getFarEndId());
		nodeBoardToAdd.setProtection(false);
		nodeBoard.setSupportPmp(nodeBoard.isSupportPmp());
		String caption = "";
		if (nodeBoard.getCaption() != null && !nodeBoard.getCaption().isEmpty()) {
			caption = nodeBoard.getCaption();
		} else {
			caption = null;
			List<NodeInterfaceBean> interfacesBean = UcmdbServiceProvider.getInstance().getNodeInterfaceService()
					.getNodeInterfacesList(telecomNode);
			for (NodeInterfaceBean existingNodeInterfaces : interfacesBean) {
				if (existingNodeInterfaces.getBoardBean().getKey().equals(getBoardKey(nodeBoard))) {
					String tempCaption = getCaptionValue(existingNodeInterfaces);
					if (tempCaption != null && !tempCaption.isEmpty())
						caption = tempCaption;
				}
			}
			if (caption == null) {
				if (nodeBoard.getTerminalId() != null && !nodeBoard.getTerminalId().isEmpty())
					caption = "T:" + nodeBoard.getTerminalId() + ", ";
				if (nodeBoard.getFarEndId() != null && !nodeBoard.getFarEndId().isEmpty())
					caption += "FT:" + nodeBoard.getFarEndId() + ", ";
			}
		}
		nodeBoardToAdd.setCaption(caption);
		nodeBoardToAdd.setDescription(nodeBoard.getDescription());
		nodeBoardToAdd.setManufacturerName(nodeBoard.getManufacturerName());
		if (DateUtils.isValidDate(nodeBoard.getManufacturingDate()))
			nodeBoardToAdd.setManufacturingDate(nodeBoard.getManufacturingDate());
		nodeBoardToAdd.setModel(nodeBoard.getModel());
		nodeBoardToAdd.setPartNumber(nodeBoard.getPartNumber());
		nodeBoardToAdd.setBoardSerialNumber(nodeBoard.getBoardSerialNumber());
		if (nodeBoard.getBoardSerialNumber() == null) {
			/*
			 * ErrorHandler.getInstance().addImportWarn("Element " +
			 * board.getQualifiedName() + " serial number is empty", NeTypes.ASSET,
			 * Category.MISSING_SERIAL_NUMBER); String neName =
			 * board.getNode()!=null?board.getNode().getNptName():null;
			 * ErrorHandler.getInstance().addMissingSerialNumberError(ElementType.Board,
			 * board.getQualifiedName(),neName);
			 */
		}
		// Reset serial number value if already exists
		if (nodeBoard.getBoardSerialNumber() != null
				&& !elementAdditionalInfoService.isAssetIdAvailable(nodeBoard.getId(),
						getQualifiedName(nodeBoard, shelfBean, nodeSlot, telecomNode),
						ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME, nodeBoard.getBoardSerialNumber(),
						ElementType.Board, new StringBuffer(), telecomNode.getObjectId(), telecomNode.getNodeName(),
						telecomNode.getVersionId())) {
			nodeBoardToAdd.setBoardSerialNumber(null);
		}

		nodeBoardToAdd.setDescription(nodeBoard.getDescription());
		nodeBoardToAdd.setIssueNumber(nodeBoard.getIssueNumber());
		nodeBoardToAdd.setUsedTechnology(nodeBoard.getUsedTechnology());
		nodeBoardToAdd.setInterfaceType(nodeBoard.getInterfaceType());
		nodeBoardToAdd.setRanInterfaceTransmissionTechnology(nodeBoard.getRanInterfaceTransmissionTechnology());
		if (nodeBoard.getPowerConsumption() != null)
			nodeBoardToAdd.setPowerConsumption(nodeBoard.getPowerConsumption());
		else
			nodeBoardToAdd.setPowerConsumption(boardDictionnary.getPower());
		nodeBoardToAdd.setAdditionalInformation(nodeBoard.getAdditionalInformation());
		nodeBoardToAdd.setDimensionsAndWeight(nodeBoard.getDimensionsAndWeight());
		nodeBoardToAdd.setAmplifierGain(nodeBoard.getAmplifierGain());
		nodeBoardToAdd.setMinRxSensitivity(nodeBoard.getMinRxSensitivity());
		nodeBoardToAdd.setMaxRxSensitivity(nodeBoard.getMaxRxSensitivity());
		nodeBoardToAdd.setReceiverSensitivity(nodeBoard.getReceiverSensitivity());
		nodeBoardToAdd.setOutputPower(nodeBoard.getOutputPower());
		nodeBoardToAdd.setNoseFigure(nodeBoard.getNoseFigure());
		nodeBoardToAdd.setBandwidth(nodeBoard.getBandwidth());
		nodeBoardToAdd.setOsnrTolerance(nodeBoard.getOsnrTolerance());
		nodeBoardToAdd.setZeroDispersionSlope(nodeBoard.getZeroDispersionSlope());
		nodeBoardToAdd.setChromaticDispersionSlope(nodeBoard.getChromaticDispersionSlope());
		nodeBoardToAdd.setAttenuation(nodeBoard.getAttenuation());
		nodeBoardToAdd.setOutputPower(nodeBoard.getOutputPower());
		EquipmentModel equipmentModel = UcmdbServiceProvider.getInstance().getEquipmentModelService()
				.findAnyMatching(QEquipmentModel.equipmentModel.displayName.eq(telecomNode.getTypeName())
				.and(QEquipmentModel.equipmentModel.manufacturerName.eq(telecomNode.getManufacturer()))
				.and(QEquipmentModel.equipmentModel.nodeType.eq(telecomNode.getNodeType().toString())))
				.stream().findFirst().orElse(null);
		if (equipmentModel != null && equipmentModel.getNodeType().equals(PossibleNodeType.WDM.name())) {
			BoardType boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
					.findByBoardTypeCode(nodeBoard.getBoardTypeCode());
			// NodeCabinet cabinetBean = getNewCabinetMap(node).get(board.getCabinet() +
			// "");
			// ShelfBean shelfBean = cabinetBean.getShelfBeanMap().get(board.getCabinet() +
			// "_" + board.getShelf());
			// ShelfType shelfType=shelfBean.getShelfType();
			if (shelfType != null && boardType != null) {
				SignalFlowProtection signalFlowProtection = signalFlowProtectionService
						.getSignalFlowProtectionByEquipmentModelAndShelfTypeAndBoardType(equipmentModel.getId(),
								shelfType.getId(), boardType.getId());
				if (signalFlowProtection != null) {
					nodeBoardToAdd.setIsOdukProtection(signalFlowProtection.getIsOdukProtection());
					nodeBoardToAdd.setIsTransponderProtection(signalFlowProtection.getIsTransponderProtection());
				} else {
					nodeBoardToAdd.setIsOdukProtection(false);
					nodeBoardToAdd.setIsTransponderProtection(false);
				}
			}
		} else {
			nodeBoardToAdd.setIsOdukProtection(false);
			nodeBoardToAdd.setIsTransponderProtection(false);
		}
		// add board to slot
		save(nodeBoardToAdd);
		UcmdbServiceProvider.getInstance().getConnectionAndPortsManager().connectBoardToDdf(nodeBoardToAdd,
				telecomNode);

	}

	@ToBeImplemented
	public String getCaptionValue(NodeInterfaceBean existingNodeInterfaces) {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	public String getRelatedBoardType(NodeBoard nodeBoard) {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	public BoardType getBoardDictionnaryByCode(String boardTypeCode) {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	public NodeShelf getNodeShelfForNodeBoard() {
		// TODO Auto-generated method stub
		return null;
	}

	@ToBeImplemented
	private NodeCabinet getNodeCabinetForNodeBoard() {
		// TODO Auto-generated method stub
		return null;
	}

	
	public String getQualifiedName(NodeBoard nodeBoard, NodeShelf nodeShelf, NodeSlot nodeSlot, InvNetworkElement invNode) {

	    if (nodeBoard.getBoardTypeCode() != null 
	            && invNode != null 
	            && invNode.getNodeType() != null 
	            && invNode.getNodeName() != null) {

	        String subSlot = (nodeBoard.getBoardIndexOnSlot() == 0)
	                ? String.valueOf(nodeBoard.getBoardIndexOnSlot())
	                : "";

	        StringBuffer buffer = new StringBuffer("Board ");

	        buffer.append(nodeBoard.getBoardTypeCode());

	        buffer.append(" Sh");
	        buffer.append(nodeShelf.getShelfIndex());  

	        buffer.append("/S");
	        buffer.append(nodeSlot.getSlotIndex());

	        buffer.append("/SS");
	        buffer.append(subSlot);

	        buffer.append(" at ");
	        buffer.append(invNode.getNodeType()); 

	        buffer.append(" ");
	        buffer.append(invNode.getNodeName());

	        return buffer.toString();
	    }

	    return "";
	}


	public List<NodeBoard> findBoardsByNodeId(String nodeId, String versionId) {
		List<NodeBoard> boards = getJPAQueryFactory().select(QNodeBoard.nodeBoard).from(QNodeBoard.nodeBoard)
				.innerJoin(QNodeSlot.nodeSlot).on(QNodeBoard.nodeBoard.slotId.eq(QNodeSlot.nodeSlot.id))
				.where(QNodeSlot.nodeSlot.nodeId.eq(nodeId)).fetch();
		return boards;
	}
	
	public void updateBoard(String neId, String neType, String boardKey, String attribute, String value, String versionId) throws UcmdbException {
		InvNode node = UcmdbServiceProvider.getInstance().getVersionService().findByNodeIdAndNodeTypeAndVersionId(neId,PossibleNodeType.valueOf(neType), versionId);
		if (node == null) {
			throw new UcmdbException("Node not found for ID: " + neId + " and Type: " + neType);
		}
		String[] parts = boardKey.split("_");
		if(parts.length == 4) {
			String cabinetIndexStr = parts[0];
			String shelfIndexStr = parts[1];
			String slotIndexStr = parts[2];
			String subSlotIndexStr = parts[3]; 
			if(cabinetIndexStr != null && shelfIndexStr != null && slotIndexStr != null && subSlotIndexStr != null) {
				int cabinetIndex = Integer.parseInt(cabinetIndexStr);
				int shelfIndex = Integer.parseInt(shelfIndexStr);
				int slotIndex = Integer.parseInt(slotIndexStr);
				int subSlotIndex = Integer.parseInt(subSlotIndexStr);
				NodeBoard board = UcmdbServiceProvider.getInstance().getNodeBoardService().findBoardByNodeAndCabinetAndSlot(versionId , neId, neType, cabinetIndex, shelfIndex, slotIndex, subSlotIndex);
				if(board == null) {
					throw new UcmdbException("Board not found for key: " + boardKey);
				}
				updateBoardAttribute(board, attribute, value,versionId,neId,node);
			}
		}
	}
	@ToBeImplemented(comment = "Implement the logic to update the board attribute based on the provided parameters")
	public void updateBoardAttribute(NodeBoard board, String attribute, String value, String versionId, String neId, InvNode node) throws UcmdbException {
		if (board == null) {
			throw new UcmdbException("Board cannot be null");
		}
	}

	public NodeBoard findByVersionIdAndElementId(String versionId, String elementId) {
		return findAnyMatching(QNodeBoard.nodeBoard.version.eq(versionId).and(QNodeBoard.nodeBoard.id.eq(elementId)))
				.stream()
				.findFirst()
				.orElse(null);
	}
	
	@ToBeImplemented
	public boolean isLambda(NodeBoard nodeBoard) {
		return 1==1;
	}

	public NodeBoard findById(String id_Npt) {
		return getRepository().findById(id_Npt).orElse(null);
	}
	
	
	@ToBeImplemented(by="Bessem",comment="needs in tested")
	public Map<Integer, NodeInterfaceBean> buildNodeInterfacesMap(NodeBoard board, InvNode node) {
 		Map<Integer, NodeInterfaceBean> interfaces = new TreeMap<Integer, NodeInterfaceBean>();
		
 		List<BoardTypePort> boardTypePorts = UcmdbServiceProvider.getInstance().getBoardTypePortService().findByBoardTypeCode(board.getBoardTypeCode());
		
		for (BoardTypePort boardtypeport : boardTypePorts)
		{
			
			NodeInterfaceBean nodeInterface = new NodeInterfaceBean(null);
			nodeInterface.setInterfaceType(boardtypeport.getPortType());
			nodeInterface.setIndexOnBoard(boardtypeport.getPortIndex());
			
			String name = nodeInterfaceService.getPortCaption(node, nodeInterface);
			
			nodeInterface.setNodeInterfaceName(name);
			nodeInterface.setDescription(boardtypeport.getPortCaption());
			nodeInterface.setBoardId(board.getId());
			nodeInterface.setNode(node);
			nodeInterface.setHasFunctionnality(boardtypeport.isHasFunctionnality());
			interfaces.put(nodeInterface.getIndexOnBoard(), nodeInterface);
			
		}
		return interfaces;
	}
	
	public Map<Integer, NodeInterfaceBean> buildNodeInterfacesMap(NodeBoard board, String node) {
//		TelecomNodeBean<?> boardTelNode = board.getNode();
		Map<Integer, NodeInterfaceBean> interfaces = new TreeMap<Integer, NodeInterfaceBean>();
		
//		Set<BoardTypePort> boardTypePorts = board.getBoardTypeCode().getPorts();
		List<BoardTypePort> boardTypePorts = UcmdbServiceProvider.getInstance().getBoardTypePortService().findByBoardTypeCode(board.getBoardTypeCode());
		
		for (BoardTypePort boardtypeport : boardTypePorts)
		{
			
			NodeInterfaceBean nodeInterface = new NodeInterfaceBean(null);
			nodeInterface.setInterfaceType(boardtypeport.getPortType());
			nodeInterface.setIndexOnBoard(boardtypeport.getPortIndex());
			
		
//			TODO: IMPLEMENT THIS LINE
//			String name = nodeInterfaceService.getPortCaption(board.getNode() !=null ? board.getNode().getCatalogType() : null, nodeInterface);
			
//			nodeInterface.setNodeInterfaceName(name);
			nodeInterface.setDescription(boardtypeport.getPortCaption());
			nodeInterface.setBoardId(board.getId());
			nodeInterface.setNodeId(node);
			nodeInterface.setHasFunctionnality(boardtypeport.isHasFunctionnality());
			interfaces.put(nodeInterface.getIndexOnBoard(), nodeInterface);
			
		}
		return interfaces;
	}
	@ToBeImplemented(by="nouha",comment="needs in FnFDHParser")

	public BoardBean getFdhBoardBeanToSave(InvNode node, int slot, String versionId) throws UcmdbException {
		return null;
		
	}
	@ToBeImplemented(by="nouha",comment="needs in FnFDHParser")
	public BoardBean addBoard(InvNode node,BoardBean createdBoard,String versionId)throws UcmdbException {
		return null;
		
	}
	
	@Transactional
	public NodeBoard saveNodeBoard(InvBoard invBoard, String versionId, InvNetworkElement invNetworkElement,
			 PossibleNodeType nodeType,NodeCabinet nodeCabinet,NodeShelf nodeShelf,NodeSlot nodeSlot) throws UcmdbException {

	    	NodeBoard nodeBoard;
		    if (invBoard.getId() != null) {
		        nodeBoard = loadById(invBoard.getId());
		        if (nodeBoard == null) {
		            throw new NoElementFoundException(
		                    UcmdbI18nManager.getTextParam("exception.existing.node.not.found", "NodeBoard"));
		        }
		    } else {
		        nodeBoard = new NodeBoard(getIdStatic());
		    }
		  
		   if(nodeSlot == null) {
		        String cabinetType = NodeCabinet.RACK;
		        String shelfType = NodeShelf.SUB_RACK;
		        int startRU = 1;

		        if (nodeCabinet != null && nodeCabinet.getCabinetType() != null) {
		            CabinetType nodeCabinetType = UcmdbServiceProvider.getInstance().getCabinetTypeService()
		                    .loadById(nodeCabinet.getCabinetType());
		            cabinetType = nodeCabinetType != null ? nodeCabinetType.getCabinetTypeCode() : cabinetType;
		        }

		        if (nodeShelf != null && nodeShelf.getShelfType() != null) {
		            ShelfType type = UcmdbServiceProvider.getInstance().getShelfTypeService().loadById(nodeShelf.getShelfType());
		            shelfType = type != null ? type.getShelfTypeCode() : shelfType;
		            startRU = nodeShelf.getStartRu();
		        }
		        Integer indexOnCartRidge = (nodeShelf != null) ? Integer.valueOf(nodeShelf.getId()) : null;
		        nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
		                .createNodeslot(invBoard.getSlotIndex(), invNetworkElement.getId(), nodeType, cabinetType,
		                        invBoard.getCabinetIndex(), nodeShelf != null ? indexOnCartRidge : 0, shelfType,
		                        startRU, 0, versionId);
		        nodeSlot.setNodeBoards(new ArrayList<>());
		   }

		    nodeBoard.setSlotId(nodeSlot.getId());
		    nodeBoard.setBoardIndexOnSlot(invBoard.getBoardIndexOnSlot());
		    nodeBoard.setBoardSerialNumber(invBoard.getSerialNumber());
		    nodeBoard.setVersion(versionId);
		    nodeBoard.setBoardTypeCode(invBoard.getBoardTypeCode());
		    nodeBoard.setTerminalId(invBoard.getTerminalId());
		    nodeBoard.setFarEndId(invBoard.getFarEndId());
		    nodeBoard.setCaption(invBoard.getCaption());
		    nodeBoard.setDescription(invBoard.getDescription());
		    nodeBoard.setModel(invBoard.getModel());
		    nodeBoard.setPartNumber(invBoard.getPartNumber());
		    nodeBoard.setDumpsSerialNumber(invBoard.getDumpsSerialNumber());
		    String dateStr = invBoard.getManufacturerDate();
		    if (dateStr != null && !dateStr.trim().isEmpty()) {
		        try {
		            nodeBoard.setManufacturingDate(LocalDateTime.parse(dateStr));
		        } catch (DateTimeParseException e) {
		            throw new UcmdbException("Invalid manufacturing date format: " + dateStr);
		        }
		    }

		    nodeBoard.setManufacturerName(invBoard.getManufacturer());
		   
		    if (nodeBoard.getBoardSerialNumber() != null && invNetworkElement != null) {

		        boolean assetExists = !elementAdditionalInfoService.isAssetIdAvailable(
		            nodeBoard.getId(),
		            getQualifiedName(nodeBoard, nodeShelf, nodeSlot, invNetworkElement),
		            ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME,
		            nodeBoard.getBoardSerialNumber(),
		            ElementType.Board,
		            new StringBuffer(),
		            invNetworkElement.getObjectId(),
		            invNetworkElement.getNodeName(),
		            invNetworkElement.getVersionId()
		        );

		        if (assetExists) {
		            nodeBoard.setBoardSerialNumber(null);
		        }
		    }



		    NodeBoard saveNodeBoard = save(nodeBoard);
		   
		    // Create the associated BoardBean
		    BoardBean board = new BoardBean(invNetworkElement.getId(), invBoard.getCabinetIndex(),
		            invBoard.getShelfIndex(), invBoard.getSlotIndex(), nodeBoard);
		    
		    BoardType boardType = null;
		    ShelfType nodeShelfType = null;
		    if(nodeShelf != null) {
		    	nodeShelfType = UcmdbServiceProvider.getInstance().getShelfTypeService()
		    			.findAnyMatching(QShelfType.shelfType.id.eq(nodeShelf.getShelfType()))
		    			.stream().findFirst().orElse(null);
		    }
		    if(nodeBoard != null && nodeBoard.getBoardTypeCode() != null && nodeShelfType != null) {
		    	boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
		            .findAnyMatching(QBoardType.boardType.boardTypeCode.eq(nodeBoard.getBoardTypeCode())
		            .and(QBoardType.boardType.shelfTypeId.eq(nodeShelfType.getId())))
		            .stream().findFirst().orElse(null);
		    }

		    board.setCabinet(invBoard.getCabinetIndex());
		    board.setShelf(invBoard.getShelfIndex());
		    board.setIndexOnSlot(invBoard.getBoardIndexOnSlot());
		    board.setBoardTypeCode(boardType != null ? boardType.getBoardTypeCode() : null);
		    board.setSlot(invBoard.getSlotIndex());
		    board.setTerminalId(invBoard.getTerminalId());
		    board.setFarEndId(invBoard.getFarEndId());
		    //board.setProtectionBoard(invBoard.getProtectionBoard());
		    board.setCaption(invBoard.getCaption());
		    board.setDescription(invBoard.getDescription());
		    board.setManufacturerName(invBoard.getManufacturer());
		    if (dateStr != null && !dateStr.trim().isEmpty()) {
		        try {
		        	board.setManufacturingDate(LocalDateTime.parse(dateStr));
		        } catch (DateTimeParseException e) {
		            throw new UcmdbException("Invalid manufacturing date format: " + dateStr);
		        }
		    }
		    board.setModel(invBoard.getModel());
		    board.setPartNumber(invBoard.getPartNumber());
		    board.setDumpsSerialNumber(invBoard.getDumpsSerialNumber());
		    board.setBoardSerialNumber(invBoard.getSerialNumber());

		    // Add NodeBoard to NodeSlot
		    if (!nodeSlot.getNodeBoards().contains(nodeBoard)) {
		        nodeSlot.getNodeBoards().add(nodeBoard);
		    }

		    return saveNodeBoard;
		
	}

	
	@Transactional
	public BoardBean createBoardForNode(InvNode invNode, int indexOnSlot, int slotIndex,
	                                    String shelfIndex, int cabinetIndex, BoardBean newBoardBean,
	                                    String versionId, PossibleNodeType nodeType) throws UcmdbException {

		try {
			 
		    NodeSlot nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
		            .findAnyMatching(QNodeSlot.nodeSlot.nodeId.eq(invNode.getId())
		                    .and(QNodeSlot.nodeSlot.versionId.eq(versionId))
		                    .and(QNodeSlot.nodeSlot.shelf.eq(shelfIndex))
		                    .and(QNodeSlot.nodeSlot.slotIndex.eq(slotIndex)))
		            .stream().findFirst().orElse(null);

		    if (nodeSlot == null) {
		        NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
		                .findByCabinetIndexAndNodeId(invNode.getId(), cabinetIndex);

		        NodeShelf nodeShelf = null;
		        if (nodeCabinet != null) {
		            nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
		                    .findAnyMatching(QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId())
		                            .and(QNodeShelf.nodeShelf.versionId.eq(versionId)))
		                    .stream().findFirst().orElse(null);
		        }

		        String cabinetType = NodeCabinet.RACK;
		        String shelfType = NodeShelf.SUB_RACK;
		        int startRU = 1;

		        if (nodeCabinet != null && nodeCabinet.getCabinetType() != null) {
		            CabinetType type = UcmdbServiceProvider.getInstance().getCabinetTypeService()
		                    .loadById(nodeCabinet.getCabinetType());
		            cabinetType = type != null ? type.getCabinetTypeCode() : cabinetType;
		        }

		        if (nodeShelf != null && nodeShelf.getShelfType() != null) {
		            ShelfType type = UcmdbServiceProvider.getInstance().getShelfTypeService()
		                    .loadById(nodeShelf.getShelfType());
		            shelfType = type != null ? type.getShelfTypeCode() : shelfType;
		            startRU = nodeShelf.getStartRu();
		        }

		        Integer indexOnCartRidge = (nodeShelf != null) ? Integer.valueOf(nodeShelf.getId()) : null;
		        nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
		                .createNodeslot(
		                        slotIndex,
		                        invNode.getId(),
		                        nodeType,
		                        cabinetType,
		                        cabinetIndex,
		                        (nodeShelf != null ? nodeShelf.getShelfIndex() : Integer.parseInt(shelfIndex)),
		                        shelfType,
		                        startRU,
		                        indexOnCartRidge,
		                        versionId
		                );

		        nodeSlot.setNodeBoards(new ArrayList<>());
		    }

		    NodeBoard nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService()
		            .findAnyMatching(QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId())
		                    .and(QNodeBoard.nodeBoard.version.eq(versionId)))
		            .stream().findFirst().orElse(null);

		    if (nodeBoard == null) {
		        nodeBoard = new NodeBoard(getIdStatic());
		        nodeBoard.setSlotId(nodeSlot.getId());
		        nodeBoard.setBoardIndexOnSlot(indexOnSlot);
		        nodeBoard.setVersion(versionId);
		        nodeBoard = UcmdbServiceProvider.getInstance().getNodeBoardService().save(nodeBoard);
		    }
		    
		    int shelfIndexInt = Integer.parseInt(shelfIndex);
		    BoardBean board = new BoardBean(invNode.getId(), cabinetIndex, shelfIndexInt, slotIndex, nodeBoard);

		    BoardType boardType = null;
		    if (nodeBoard.getBoardTypeCode() != null) {
		        boardType = UcmdbServiceProvider.getInstance().getBoardTypeService()
		                .findAnyMatching(QBoardType.boardType.id.eq(nodeBoard.getBoardTypeCode()))
		                .stream().findFirst().orElse(null);
		    }

		    board.setCabinet(cabinetIndex);
		    try {
		        shelfIndexInt = Integer.parseInt(shelfIndex);
		    } catch (NumberFormatException e) {
		        throw new UcmdbException("Invalid shelf index : " + shelfIndex, e);
		    }
		    board.setShelf(shelfIndexInt);

		    board.setIndexOnSlot(indexOnSlot);
		    board.setBoardTypeCode(boardType != null ? boardType.getBoardTypeCode() : null);

		    if (newBoardBean != null) {
		        board.setSlot(newBoardBean.getSlot());
		        board.setTerminalId(newBoardBean.getTerminalId());
		        board.setFarEndId(newBoardBean.getFarEndId());
		        board.setProtectionBoard(newBoardBean.getProtectionBoard());
		        board.setCaption(newBoardBean.getCaption());
		        board.setDescription(newBoardBean.getDescription());
		        board.setManufacturerName(newBoardBean.getManufacturerName());
		        board.setManufacturingDate(newBoardBean.getManufacturingDate());
		        board.setModel(newBoardBean.getModel());
		        board.setPartNumber(newBoardBean.getPartNumber());
		        board.setBoardSerialNumber(newBoardBean.getBoardSerialNumber());
		    }

		    // Vérifier unicité du serial number
		    /*if (board.getBoardSerialNumber() != null &&
		        !AdditionalInfoManager.getInstance().isAssetIdAvailable(
		                board.getID_NPT(),
		                board.getQualifiedName(),
		                ElementAdditionalInfoFixed.SERIAL_NUMBER_ATTRIBUTE_NAME,
		                board.getBoardSerialNumber(),
		                ElementType.Board,
		                buffer,
		                invNode.getObjectId(),
		                invNode.getNptName(),
		                versionId)) {
		        board.setBoardSerialNumber(null);
		        nodeBoard.setBoardSerialNumber(null);
		       
		    }*/
		 UcmdbServiceProvider.getInstance().getNodeBoardService().save(nodeBoard);
		    // Ajouter NodeBoard au NodeSlot si pas déjà présent
		    if (!nodeSlot.getNodeBoards().contains(nodeBoard)) {
		        nodeSlot.getNodeBoards().add(nodeBoard);
		    }

		    return board;
		} catch (Exception e) {
			e.printStackTrace();
			
			return null;
		}
	}

    public List<LightBoardDTO> findTransponderBoards(
        String versionId,
        String nodeId,
        String filter,
        int offset,
        int limit) {

        if (StringUtils.isAnyBlank(versionId,nodeId)) {
            return Collections.emptyList();
        }

        QNodeBoard qBoard = QNodeBoard.nodeBoard;
        QNodeSlot qSlot = QNodeSlot.nodeSlot;
        QNodeShelf qShelf = QNodeShelf.nodeShelf;
        QNodeCabinet qCabinet = QNodeCabinet.nodeCabinet;
        QInvBoardType qBoardType = QInvBoardType.invBoardType;

        BooleanExpression whereClause = buildTransponderBoardsWhereClause(
            versionId, nodeId, filter, qBoard, qSlot, qShelf, qCabinet, qBoardType
        );

        return getJPAQueryFactory()
            .selectDistinct(Projections.constructor(
                LightBoardDTO.class,
                qBoard.id,
                qBoard.caption,
                qCabinet.cabinetIndex,
                qShelf.shelfIndex,
                qSlot.slotIndex,
                qBoard.boardIndexOnSlot,
                qBoard.boardTypeCode
            ))
            .from(qBoard)
            .join(qSlot).on(qSlot.id.eq(qBoard.slotId))
            .join(qShelf).on(qShelf.id.eq(qSlot.shelf))
            .join(qCabinet).on(qCabinet.id.eq(qShelf.cabinet))
            .join(qBoardType).on(qBoardType.boardTypeId.eq(qBoard.boardTypeCode))
            .where(whereClause)
            .offset(offset)
            .limit(limit)
            .fetch();
    }

    public long countTransponderBoards(String versionId, String nodeId, String filter) {

        if (StringUtils.isAnyBlank(versionId,nodeId)) {
            return 0;
        }

        QNodeBoard qBoard = QNodeBoard.nodeBoard;
        QNodeSlot qSlot = QNodeSlot.nodeSlot;
        QNodeShelf qShelf = QNodeShelf.nodeShelf;
        QNodeCabinet qCabinet = QNodeCabinet.nodeCabinet;
        QInvBoardType qBoardType = QInvBoardType.invBoardType;

        BooleanExpression whereClause = buildTransponderBoardsWhereClause(
            versionId, nodeId, filter, qBoard, qSlot, qShelf, qCabinet, qBoardType
        );

        Long count = getJPAQueryFactory()
            .select(qBoard.id.countDistinct())
            .from(qBoard)
            .join(qSlot).on(qSlot.id.eq(qBoard.slotId))
            .join(qShelf).on(qShelf.id.eq(qSlot.shelf))
            .join(qCabinet).on(qCabinet.id.eq(qShelf.cabinet))
            .join(qBoardType).on(qBoardType.boardTypeId.eq(qBoard.boardTypeCode))
            .where(whereClause)
            .fetchOne();

        return count != null ? count : 0;
    }

    private BooleanExpression buildTransponderBoardsWhereClause(
        String versionId,
        String nodeId,
        String filter,
        QNodeBoard qBoard,
        QNodeSlot qSlot,
        QNodeShelf qShelf,
        QNodeCabinet qCabinet,
        QInvBoardType qBoardType) {

        BooleanExpression where = qCabinet.nodeId.eq(nodeId)
            .and(qCabinet.versionId.eq(versionId))
            .and(qBoardType.dType.eq(DTypeBoardType.TransponderBoardType.name()))
            .and(hasAnyLinePort(qBoard));

        BooleanExpression filterExpr = buildTransponderBoardsFilterExpression(
            filter, qBoard, qSlot, qShelf, qCabinet
        );

        return filterExpr != null ? where.and(filterExpr) : where;
    }

    private BooleanExpression buildTransponderBoardsFilterExpression(
        String filter,
        QNodeBoard qBoard,
        QNodeSlot qSlot,
        QNodeShelf qShelf,
        QNodeCabinet qCabinet) {

        if (StringUtils.isBlank(filter) || "%".equals(filter) || "%%".equals(filter)) {
            return null;
        }

        return qBoard.boardTypeCode.likeIgnoreCase(filter)
            .or(qBoard.caption.isNotNull()
                .and(qBoard.caption.likeIgnoreCase(filter)))
            .or(stringify(qCabinet.cabinetIndex).likeIgnoreCase(filter))
            .or(stringify(qShelf.shelfIndex).likeIgnoreCase(filter))
            .or(stringify(qSlot.slotIndex).likeIgnoreCase(filter))
            .or(stringify(qBoard.boardIndexOnSlot).likeIgnoreCase(filter));
    }

    private BooleanExpression hasAnyLinePort(QNodeBoard qBoard) {
        return hasActivePhysicalLinePort(qBoard.id).or( supportsLinePort(qBoard.boardTypeCode));
    }

    private BooleanExpression hasActivePhysicalLinePort(StringPath boardId) {
        QNodeInterface qInterface = QNodeInterface.nodeInterface;

        return JPAExpressions
            .selectOne()
            .from(qInterface)
            .where(
                qInterface.nodeBoardId.eq(boardId)
                    .and(qInterface.interfaceType.in(NodeInterfaceType.getLinePortTypes()))
                    .and(
                        qInterface.nodeState.isNull()
                            .or(qInterface.nodeState.notIn(InterfaceState.downStates()))
                    )
            )
            .exists();
    }

    private BooleanExpression supportsLinePort(StringPath boardTypeCode) {
        QBoardTypePort qBoardTypePort = QBoardTypePort.boardTypePort;

        return JPAExpressions
            .selectOne()
            .from(qBoardTypePort)
            .where(
                qBoardTypePort.boardTypeId.eq(boardTypeCode)
                    .and(qBoardTypePort.portType.in(NodeInterfaceType.getLinePortTypes()))
            )
            .exists();
    }


    private StringExpression stringify(NumberPath<?> path) {
        return Expressions.stringTemplate("{0}", path);
    }

}
