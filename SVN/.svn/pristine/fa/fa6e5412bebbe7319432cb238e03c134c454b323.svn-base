package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvBoard;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class BoardServerCsvHandler extends ServerCsvHandler{
	
	private InvBoard invBoard;
	public BoardServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	}
	
	@Override
	public void line(String[] _cols, int _lineNumber) {

	    super.line(_cols, _lineNumber);

	    if (valueTab != null) {
	        try {

	        	  String nodeType = valueTab.length > 0 ? valueTab[0] : null;
	              String objectId = valueTab.length > 1 ? valueTab[1] : null;
	              String cabinet = valueTab.length > 2 ? valueTab[2] : null;
	              String shelf = valueTab.length > 3 ? valueTab[3] : null;
	              String slot = valueTab.length > 4 ? valueTab[4] : null;
	              String indexOnSlot = valueTab.length > 5 ? valueTab[5] : null;
	              String boardType = valueTab.length > 6 ? valueTab[6] : null;
	              String caption = valueTab.length > 7 ? valueTab[7] : null;
	              String terminalId = valueTab.length > 8 ? valueTab[8] : null;
	              String farEndId = valueTab.length > 9 ? valueTab[9] : null;
	              String boardModel = valueTab.length > 10 ? valueTab[10] : null;
	              String boardPartNumber = valueTab.length > 11 ? valueTab[11] : null;
	              String boardDescription = valueTab.length > 12 ? valueTab[12] : null;
	              String boardManufacturer = valueTab.length > 13 ? valueTab[13] : null;
	              String boardManufacturingDate = valueTab.length > 14 ? valueTab[14] : null;
	              String boardSerialNumber = valueTab.length > 15 ? valueTab[15] : null;
	              String boardDumpsSerialNumber = valueTab.length > 16 ? valueTab[16] : null;
	              
	            List<String> eb = new ArrayList<>();
	            StringBuilder message = new StringBuilder();
	            boolean result = true;

	            try {
	                // validations basiques
	                if (nodeType == null || nodeType.trim().isEmpty()) {
	                    result = false;
	                    message.append(UcmdbI18nManager.getText("ucmdb.exception.cabinet.noNodeType"));
	                }

	                if (objectId == null || objectId.trim().isEmpty()) {
	                    result = false;
	                    message.append(UcmdbI18nManager.getText("ucmdb.exception.cabinet.noNode"));
	                }

	                // parse numerics early and validate format
	                Integer cabinetIdx = null;
	                Integer shelfIdx = null;
	                Integer slotIdx = null;
	                Integer indexOnSlotIdx = null;
	                try {
	                    if (cabinet != null && !cabinet.trim().isEmpty()) cabinetIdx = Integer.parseInt(cabinet.trim());
	                    if (shelf != null && !shelf.trim().isEmpty()) shelfIdx = Integer.parseInt(shelf.trim());
	                    if (slot != null && !slot.trim().isEmpty()) slotIdx = Integer.parseInt(slot.trim());
	                    if (indexOnSlot != null && !indexOnSlot.trim().isEmpty()) indexOnSlotIdx = Integer.parseInt(indexOnSlot.trim());
	                } catch (NumberFormatException nfe) {
	                    result = false;
	                    message.append("Invalid position values ​​(cabinet/shelf/slot/indexOnSlot)).");
	                }

	                // node search (protected)
	                InvNetworkElement telNode = null;
	                if (result && nodeType != null && objectId != null) {
	                    try {
	                        telNode = UcmdbServiceProvider.getInstance()
	        	                            .getInvNetworkElementService()
	        	                            .findAnyMatching(
	        	                                    QInvNetworkElement.invNetworkElement.objectId.eq(objectId)
	        	                                            .and(QInvNetworkElement.invNetworkElement.nodeType.stringValue().eq(nodeType))
	        	                                            .and(QInvNetworkElement.invNetworkElement.versionId.eq(versionId))
	        	                            )
	        	                            .stream()
	        	                            .findFirst()
	        	                            .orElse(null);
	                        if (telNode == null) {
	                            result = false;
	                            message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.nodeNotFound", objectId));
	                        }
	                    } catch (IllegalArgumentException iae) {
	                        result = false;
	                        message.append("NodeType invalide : " + nodeType);
	                    } catch (Exception e) {
	                        // Protects against any service exception
	                        result = false;
	                        message.append("Error searching for the node: " + e.getMessage());
	                    }
	                }

	                // If a node is found, verify that the cabinet/shelf (if provided) are numeric and not zero.
	                if (telNode != null) {
	                    if (cabinetIdx == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.cabinet.notFound", cabinet, telNode.getObjectId()));
	                    } else if (shelfIdx == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.shelf.notFound", cabinet, shelf, telNode.getObjectId()));
	                    }
	                }

	                // boardType must be specified
	                if (boardType == null || boardType.trim().isEmpty()) {
	                    result = false;
	                    message.append(UcmdbI18nManager.getText("ucmdb.exception.cabinet.noBoardType"));
	                } else {
	                    if (indexOnSlotIdx != null && objectId != null) {
	                        try {
	                            InvBoard invBoard = UcmdbServiceProvider
	                                    .getInstance()
	                                    .getInvBoardService()
	                                    .findByNodeIndexAndObjectIdAndVersionId(indexOnSlot, objectId, versionId);

	                            if (invBoard != null) {
	                                if (invBoard.getBoardTypeId() == null) {
	                                    result = false;
	                                    message.append(UcmdbI18nManager.getText("ucmdb.exception.boardType.notFound"));
	                                }
	                            }
	                        } catch (Exception e) {
	                            result = false;
	                            message.append("boardType verification error: " + e.getMessage());
	                        }
	                    } 
	                }

	                if (result) {
	                    Collections.addAll(eb,
	                            nodeType,
	                            objectId,
	                            cabinet,
	                            shelf,
	                            slot,
	                            indexOnSlot,
	                            boardType,
	                            caption,
	                            terminalId,
	                            farEndId,
	                            boardModel,
	                            boardPartNumber,
	                            boardDescription,
	                            boardManufacturer,
	                            boardManufacturingDate,
	                            boardSerialNumber,
	                            boardDumpsSerialNumber
	                    );
	                    lineList.add(eb);
	                } else {
	                    String errorMsg = message.toString();
	                    addError("ucmdb.exception.board.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, errorMsg);
	                }
	            } catch (Exception e) {
	                addError("ucmdb.exception.board.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	            }
	        } catch (Exception e) {
	            addError("ucmdb.exception.board.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	        }
	    }
	}
	@Override
	public void endDocument() {

	    if (lineList.isEmpty()) {
	        return;
	    }

	    for (int i = 0; i < lineList.size(); i++) {
	        try {

	            List<String> link = lineList.get(i);
	            if (link == null) continue;
	            String nodeTypeStr               = link.get(0);
	            String objectId                  = link.get(1);
	            String cabinet                   = link.get(2);
	            String shelf                     = link.get(3);
	            String slot                      = link.get(4);
	            String indexOnSlot               = link.get(5);
	            String boardType                 = link.get(6);
	            String caption                   = link.get(7);
	            String terminalId                = link.get(8);
	            String farEndId                  = link.get(9);
	            String boardModel                = link.get(10);
	            String boardPartNumber           = link.get(11);
	            String boardDescription          = link.get(12);
	            String boardManufacturer         = link.get(13);
	            String boardManufacturingDateStr = link.get(14);
	            String boardSerialNumber         = link.get(15);
	            String boardDumpsSerialNumber    = link.get(16);


	            PossibleNodeType nodeType;
	            try {
	                nodeType = PossibleNodeType.valueOf(nodeTypeStr);
	            } catch (Exception e) {
	                addError("ucmdb.exception.board.importerror", Category.UNKNOWN_CATEGORY,
	                        "Invalid NodeType : " + nodeTypeStr);
	                continue;
	            }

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
	                addError("ucmdb.exception.board.importerror", Category.UNKNOWN_CATEGORY,
	                        "Node not found : " + objectId);
	                continue;
	            }

	           
	            NodeShelf nodeShelf = null;
	            NodeCabinet nodeCabinet = null;
	            nodeCabinet = UcmdbServiceProvider.getInstance().getNodeCabinetService()
	            		.findAnyMatching(QNodeCabinet.nodeCabinet.nodeId.eq(invNetworkElement.getId())
	            		.and(QNodeCabinet.nodeCabinet.versionId.eq(invNetworkElement.getVersionId())))
	            		.stream().findFirst().orElse(nodeCabinet);
	            if(nodeCabinet != null) {
	            	nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
	            			.findAnyMatching(QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId())
	            			.and(QNodeShelf.nodeShelf.versionId.eq(nodeCabinet.getVersionId()))
	            			.and(QNodeShelf.nodeShelf.shelfIndex.eq(Integer.parseInt(shelf))))
	            			.stream().findFirst().orElse(null);
	            			
	            }
	            NodeSlot nodeSlot = null;
	            if (nodeShelf != null) {
	                nodeSlot =
	                    UcmdbServiceProvider.getInstance()
	                        .getNodeSlotService()
	                        .findAnyMatching(
	                            QNodeSlot.nodeSlot.nodeId.eq(invNetworkElement.getId())
	                                .and(QNodeSlot.nodeSlot.versionId.eq(versionId))
	                                .and(QNodeSlot.nodeSlot.shelf.eq(nodeShelf.getId()))
	                                .and(QNodeSlot.nodeSlot.slotIndex.eq(Integer.parseInt(slot)))
	                        )
	                        .stream()
	                        .findFirst()
	                        .orElse(null);
	            }

	            NodeBoard nodeBoard = null;

	            if (nodeSlot != null) {
	                nodeBoard =
	                        UcmdbServiceProvider.getInstance()
	                                .getNodeBoardService()
	                                .findAnyMatching(
	                                        QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId())
	                                                .and(QNodeBoard.nodeBoard.version.eq(versionId))
	                                                .and(QNodeBoard.nodeBoard.boardSerialNumber.eq(boardSerialNumber))
	                                )
	                                .stream()
	                                .findFirst()
	                                .orElse(null);
	            }

	            InvBoard invBoard;

	            if (nodeBoard == null) {
	                invBoard = new InvBoard();
	            } else {
	                invBoard =
	                        UcmdbServiceProvider.getInstance()
	                                .getInvBoardService()
	                                .findAnyMatching(
	                                        QInvBoard.invBoard.id.eq(nodeBoard.getId())
	                                                .and(QInvBoard.invBoard.versionId.eq(versionId))
	                                )
	                                .stream()
	                                .findFirst()
	                                .orElse(new InvBoard());
	            }

	        
	            invBoard.setNodeType(nodeTypeStr);
	            invBoard.setObjectId(objectId);
	            invBoard.setCabinetIndex(Integer.parseInt(cabinet));
	            invBoard.setShelfIndex(Integer.parseInt(shelf));
	            invBoard.setSlotIndex(Integer.parseInt(slot));
	            invBoard.setBoardIndexOnSlot(Integer.parseInt(indexOnSlot));
	            invBoard.setBoardTypeCode(boardType);
	            invBoard.setCaption(caption);
	            invBoard.setTerminalId(terminalId);
	            invBoard.setFarEndId(farEndId);
	            invBoard.setModel(boardModel);
	            invBoard.setPartNumber(boardPartNumber);
	            invBoard.setDescription(boardDescription);
	            invBoard.setManufacturer(boardManufacturer);
	            invBoard.setSerialNumber(boardSerialNumber);
	            invBoard.setDumpsSerialNumber(boardDumpsSerialNumber);
	            invBoard.setManufacturerDate(boardManufacturingDateStr);

	            UcmdbServiceProvider.getInstance()
	                        .getNodeBoardService()
	                        .saveNodeBoard(invBoard, versionId, invNetworkElement, nodeType,nodeCabinet,nodeShelf,nodeSlot);
	           

	        } catch (Exception e) {
	            addError("ucmdb.exception.board.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	        }
	    }

	    
	    if (!getErrorList().isEmpty()) {
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }
	}


}
