package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.IpAddressingService;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PhysicalConfigurationServerCsvHandler extends ServerCsvHandler{

	public PhysicalConfigurationServerCsvHandler(Attribute[] attribute, String versionId,IpAddressingService ipAddressingService) {
		super(attribute, versionId);
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

	    super.line(_cols, _lineNumber);

	    if (valueTab != null) {
	        try {
	        	boolean result = true;
				StringBuffer message = new StringBuffer();
				List<String> eb = new ArrayList<>();
				
	            String nodeType = valueTab[0];
	            String objectId = valueTab[1];
	            String cabinet = valueTab[2];
	            String shelf = valueTab[3];
	            String slot = valueTab[4];
	            String indexOnSlot = valueTab[5];
	            String boardType = valueTab[6];
	            String protectionBoard = valueTab[7];
	            String mergedBoard = valueTab[8];
	            String interfaceType = valueTab[9];
	            String indexOnBoard = valueTab[10];
	            String lineState = valueTab[11];
	            String transceiverDescription = valueTab[12];
	            String terminalId = valueTab[13];
	            String farEndId = valueTab[14];
	            String caption = valueTab[15];
	            String adminState = valueTab[16];
	            String supportPmp = valueTab[17];
	            String supportXpic = valueTab[18];
	            String xpicBoard = valueTab[19];
	            String interfaceStatus = valueTab[20];


				TelecomNodeBean<?> telNode = versionService
						.getTelecomNodeByNodeTypeAndObjectId(nodeType, objectId, versionId);
				
				if(telNode == null)
					objectId += "<!--0-->";
				try
				{
					versionService
					.testPhysicalConfiguration(objectId, nodeType, cabinet, shelf, slot, indexOnSlot, boardType, interfaceType, indexOnBoard, lineState, transceiverDescription);
				}
				catch(UcmdbException e)
				{
					result = false;
					message.append(e.getMessage());
					//ErrorHandler.getInstance().addImportError(message.toString(), NeTypes.NODE_SLOT,e.getCat());
				}
				Collections.addAll(
					    eb,
					    nodeType,
					    objectId,
					    cabinet,
					    shelf,
					    slot,
					    indexOnSlot,
					    boardType,
					    protectionBoard,
					    mergedBoard,
					    interfaceType,
					    indexOnBoard,
					    lineState,
					    transceiverDescription,
					    terminalId,
					    farEndId,
					    caption,
					    adminState,
					    supportPmp,
					    supportXpic,
					    xpicBoard,
					    interfaceStatus
					);

				lineList.add(eb);
	        } catch (Exception e) {
	        	addError("ucmdb.exception.physical-configuration.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	        }
	    }
	}
	@Override
	public void endDocument() {

	    if (lineList.isEmpty()) {
	        super.endDocument();
	        return;
	    }

	    Map<String, NodeBoard> createdBoards = new HashMap<>();
	    Map<String, String> protectionMap = new HashMap<>();
	    Map<String, String> mergedMap = new HashMap<>();
	    Map<String, String> xpicMap = new HashMap<>();

	    for (List<String> link : lineList) {
	        try {
	            if (link == null || link.size() < 21) {
	                continue;
	            }

	            PossibleNodeType nodeType = PossibleNodeType.valueOf(link.get(0));
	            String objectId = link.get(1);

	            InvNetworkElement invNetworkElement =
	                    UcmdbServiceProvider.getInstance()
	                            .getInvNetworkElementService()
	                            .findAnyMatching(
	                                    QInvNetworkElement.invNetworkElement.objectId.eq(objectId)
	                                            .and(QInvNetworkElement.invNetworkElement.nodeType.eq(nodeType))
	                                            .and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))
	                            )
	                            .stream()
	                            .findFirst()
	                            .orElse(null);

	            if (invNetworkElement == null) {
	                addError(
	                        "ucmdb.exception.physical-configuration.importerror",
	                        Category.UNKNOWN_CATEGORY,
	                        "Node not found : " + objectId
	                );
	                continue;
	            }

	            // Cabinet
	            NodeCabinet nodeCabinet =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeCabinetService()
	                            .findAnyMatching(
	                                    QNodeCabinet.nodeCabinet.nodeId.eq(invNetworkElement.getId())
	                                            .and(QNodeCabinet.nodeCabinet.versionId.eq(versionId))
	                            )
	                            .stream()
	                            .findFirst()
	                            .orElse(null);

	            if (nodeCabinet == null) {
	                addError(
	                        "ucmdb.exception.physical-configuration.importerror",
	                        Category.UNKNOWN_CATEGORY,
	                        "Cabinet not found for node " + objectId
	                );
	                continue;
	            }

	            // Shelf
	            int shelfIndex = Integer.parseInt(link.get(3));

	            NodeShelf nodeShelf =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeShelfService()
	                            .findAnyMatching(
	                                    QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId())
	                                            .and(QNodeShelf.nodeShelf.versionId.eq(versionId))
	                                            .and(QNodeShelf.nodeShelf.shelfIndex.eq(shelfIndex))
	                            )
	                            .stream()
	                            .findFirst()
	                            .orElse(null);

	            if (nodeShelf == null) {
	                addError(
	                        "ucmdb.exception.physical-configuration.importerror",
	                        Category.UNKNOWN_CATEGORY,
	                        "Shelf not found : " + shelfIndex
	                );
	                continue;
	            }

	            // Slot
	            int slotIndex = Integer.parseInt(link.get(4));

	            NodeSlot nodeSlot =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeSlotService()
	                            .findAnyMatching(
	                                    QNodeSlot.nodeSlot.nodeId.eq(invNetworkElement.getId())
	                                            .and(QNodeSlot.nodeSlot.versionId.eq(versionId))
	                                            .and(QNodeSlot.nodeSlot.shelf.eq(nodeShelf.getId()))
	                                            .and(QNodeSlot.nodeSlot.slotIndex.eq(slotIndex))
	                            )
	                            .stream()
	                            .findFirst()
	                            .orElse(null);

	            if (nodeSlot == null) {
	                addError(
	                        "ucmdb.exception.physical-configuration.importerror",
	                        Category.UNKNOWN_CATEGORY,
	                        "Slot not found : " + slotIndex
	                );
	                continue;
	            }

	            // Board
	            int boardIndexOnSlot = Integer.parseInt(link.get(5));
	            String boardType = link.get(6);

	            String boardKey =
	                    nodeCabinet.getCabinetIndex() + "/"
	                            + shelfIndex + "/"
	                            + slotIndex + "/"
	                            + boardIndexOnSlot;

	            InvBoard invBoard = new InvBoard();
	            invBoard.setNodeType(nodeType.name());
	            invBoard.setObjectId(objectId);
	            invBoard.setCabinetIndex(nodeCabinet.getCabinetIndex());
	            invBoard.setShelfIndex(shelfIndex);
	            invBoard.setSlotIndex(slotIndex);
	            invBoard.setBoardIndexOnSlot(boardIndexOnSlot);
	            invBoard.setBoardTypeCode(boardType);
	            invBoard.setCaption(link.get(15));

	            NodeBoard nodeBoard =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeBoardService()
	                            .saveNodeBoard(
	                                    invBoard,
	                                    versionId,
	                                    invNetworkElement,
	                                    nodeType,
	                                    nodeCabinet,
	                                    nodeShelf,
	                                    nodeSlot
	                            );

	            createdBoards.put(boardKey, nodeBoard);

	            // Protection / Merged / XPIC
	            if (link.get(7) != null && !link.get(7).isEmpty()) {
	                protectionMap.put(boardKey, link.get(7));
	            }
	            if (link.get(8) != null && !link.get(8).isEmpty()) {
	                mergedMap.put(boardKey, link.get(8));
	            }
	            if (link.get(19) != null && !link.get(19).isEmpty()) {
	                xpicMap.put(boardKey, link.get(19));
	            }

	         // Port / Interface 
	            if (link.get(10) != null && !link.get(10).isEmpty()) {

	                InvNodeInterface invNodeInterface = new InvNodeInterface();

	                invNodeInterface.setInterfaceName(link.get(9));
	                invNodeInterface.setInterfaceType(link.get(9));
	                invNodeInterface.setStationName(objectId);
	                invNodeInterface.setSfpDescription(link.get(12));
	                invNodeInterface.setAdminStatus(link.get(16));
	               
	                invNodeInterface.setInterfaceIndex(Integer.parseInt(link.get(10)));
	                invNodeInterface.setBoardId(nodeBoard.getId());
	                invNodeInterface.setSlotIndex(slotIndex);
	                invNodeInterface.setShelfIndex(shelfIndex);

	            
	                if (link.get(20) != null && !link.get(20).isEmpty()) {
	                    invNodeInterface.setNodeState(
	                        InterfaceState.valueOf(link.get(20))
	                    );
	                }

	                // Model identifier (FIX)
	                try {
	                    invNodeInterface.setModelIdentifier(
	                        NodeInterfaceType.valueOf(link.get(9))
	                    );
	                } catch (Exception e) {
	                    addError(
	                        "ucmdb.exception.physical-configuration.importerror",
	                        Category.UNKNOWN_CATEGORY,
	                        "Invalid NodeInterfaceType : " + link.get(9)
	                    );
	                }

	                UcmdbServiceProvider.getInstance()
	                        .getNodeInterfaceService()
	                        .saveNodeInterface(
	                                invNodeInterface,
	                                versionId,
	                                invNetworkElement,
	                                nodeType,
	                                nodeCabinet,
	                                nodeShelf,
	                                nodeSlot,
	                                nodeBoard
	                        );
	            }


	        } catch (Exception e) {
	            addError(
	                    "ucmdb.exception.physical-configuration.importerror",
	                    Category.UNKNOWN_CATEGORY,
	                    e.getMessage()
	            );
	        }
	    }

	    // Resolve Protection / Merged / XPIC
	    for (Map.Entry<String, String> e : protectionMap.entrySet()) {
	        NodeBoard src = createdBoards.get(e.getKey());
	        NodeBoard dst = createdBoards.get(e.getValue());
	        if (src != null && dst != null) {
	            src.setProtectionBoardId(dst.getProtectionBoardId());
	        }
	    }

	    for (Map.Entry<String, String> e : mergedMap.entrySet()) {
	        NodeBoard src = createdBoards.get(e.getKey());
	        NodeBoard dst = createdBoards.get(e.getValue());
	        if (src != null && dst != null) {
	            src.setMergedBoardId(dst.getMergedBoardId());
	        }
	    }

	    for (Map.Entry<String, String> e : xpicMap.entrySet()) {
	        NodeBoard src = createdBoards.get(e.getKey());
	        NodeBoard dst = createdBoards.get(e.getValue());
	        if (src != null && dst != null) {
	            src.setXpicBoardId(dst.getXpicBoardId());
	        }
	    }

	    if (!getErrorList().isEmpty()) {
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }

	    super.endDocument();
	}

}
