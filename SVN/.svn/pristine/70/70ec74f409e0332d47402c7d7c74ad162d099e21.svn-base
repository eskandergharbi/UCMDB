package com.nettom.ace.ucmdb.domain.service.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.autoimporter.Category;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.AbstractInterface.RingInterfaceConfiguration;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.QNodeSlot;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.QInvNodeInterface;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;

public class PortServerCsvHandler extends ServerCsvHandler{
	
	public PortServerCsvHandler(Attribute[] attributes, String versionId) {
		super(attributes, versionId);
	}

	@Override
	public void line(String[] _cols, int _lineNumber) {

	    super.line(_cols, _lineNumber);

	    if (valueTab != null) {
	        try {

	            String nodeType = valueTab[0];
	            String objectId = valueTab[1];
	            String cabinetIndex = valueTab[2];
	            String shelfIndex = valueTab[3];
	            String slot = valueTab[4];
	            String indexOnSlot = valueTab[5];
	            String indexOnBoard = valueTab[6];
	            String interfaceName = valueTab[7];
	            String interfaceType = valueTab[8];
	            String lineState = valueTab[9];
	            String sVlan = valueTab[10];
	            String cVlan = valueTab[11];
	            String vlanSetTrunk = valueTab[12];
	            String mac = valueTab[13];
	            String externalState = valueTab[14];
	            String possibleLevel = valueTab[15];
	            String interfaceStatus = valueTab[16];
	            String sfpDescription = valueTab[17];
	            String adminState = valueTab[18];
	            String stationName = valueTab[19];
	            String physicalInterface = valueTab[20];
	            String siteId = valueTab[21];
	            String siteName = valueTab[22];

	            List<String> eb = new ArrayList<>();
	            StringBuffer message = new StringBuffer();
	            boolean result = true;

	            try {

	                if (nodeType == null) {
	                    result = false;
	                    message.append(UcmdbI18nManager.getText("ucmdb.exception.cabinet.noNodeType"));
	                }

	                if (objectId == null) {
	                    result = false;
	                    message.append(UcmdbI18nManager.getText("ucmdb.exception.nodeNotFound"));
	                }

	                InvNetworkElement telNode = null;
	                if (nodeType != null && objectId != null) {
	                    telNode = UcmdbServiceProvider.getInstance()
	                            .getInvNetworkElementService()
	                            .findByObjectIdAndNodeType(objectId, PossibleNodeType.valueOf(nodeType), versionId);

	                    if (telNode == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.nodeNotFound", objectId));
	                    }
	                }

	                if (telNode != null) {

	                    NodeCabinet nodeCabinet = UcmdbServiceProvider.getInstance()
	                            .getNodeCabinetService()
	                            .findAnyMatching(
	                                    QNodeCabinet.nodeCabinet.nodeId.eq(telNode.getId())
	                                            .and(QNodeCabinet.nodeCabinet.cabinetIndex.eq(Integer.parseInt(cabinetIndex)))
	                            )
	                            .stream()
	                            .findFirst()
	                            .orElse(null);

	                    if (nodeCabinet == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.cabinet.notFound", nodeCabinet, telNode.getObjectId()));
	                    }

	                    NodeShelf nodeShelf = null;
	                    if (nodeCabinet != null) {
	                        nodeShelf = UcmdbServiceProvider.getInstance().getNodeShelfService()
	                                .findAnyMatching(
	                                        QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId())
	                                                .and(QNodeShelf.nodeShelf.versionId.eq(versionId))
	                                                .and(QNodeShelf.nodeShelf.shelfIndex.eq(Integer.parseInt(shelfIndex)))
	                                )
	                                .stream().findFirst().orElse(null);
	                    }

	                    if (nodeShelf == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.shelf.notFound",
	                                cabinetIndex, shelfIndex, telNode.getObjectId()));
	                    }

	                    NodeSlot nodeSlot = null;
	                    if (nodeShelf != null) {
	                        nodeSlot = UcmdbServiceProvider.getInstance().getNodeSlotService()
	                                .findAnyMatching(
	                                        QNodeSlot.nodeSlot.shelf.eq(nodeShelf.getId())
	                                                .and(QNodeSlot.nodeSlot.versionId.eq(versionId))
	                                                .and(QNodeSlot.nodeSlot.slotIndex.eq(Integer.parseInt(slot)))
	                                )
	                                .stream().findFirst().orElse(null);
	                    }

	                    if (nodeSlot == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.slot.notFound",
	                                cabinetIndex, shelfIndex, slot));
	                    }

	                    NodeBoard boardBean = null;
	                    if (nodeSlot != null) {
	                        boardBean = UcmdbServiceProvider.getInstance()
	                                .getNodeBoardService()
	                                .findAnyMatching(
	                                        QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId())
	                                                .and(QNodeBoard.nodeBoard.boardIndexOnSlot.eq(Integer.parseInt(indexOnBoard)))
	                                )
	                                .stream().findFirst().orElse(null);
	                    }

	                    if (boardBean == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getTextParam("ucmdb.exception.board.notFound",
	                                cabinetIndex, shelfIndex, slot, indexOnBoard, telNode.getObjectId()));
	                    }

	                    if (interfaceType == null) {
	                        result = false;
	                        message.append(UcmdbI18nManager.getText("ucmdb.exception.interfaceType.null"));
	                    }

	                    if (result) {
	                        Collections.addAll(
	                                eb,
	                                nodeType, objectId, cabinetIndex, shelfIndex, slot,
	                                indexOnSlot, indexOnBoard, interfaceName, interfaceType,
	                                lineState, sVlan, cVlan, vlanSetTrunk, mac, externalState,
	                                possibleLevel, interfaceStatus, sfpDescription, adminState,
	                                stationName, physicalInterface, siteId, siteName
	                        );

	                        lineList.add(eb);
	                    } else {
	                        String errorMsg = message.toString();
	                        addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, errorMsg);
	                    }
	                }

	            } catch (Exception e) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
	            }

	        } catch (Exception e) {
	            addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY, _lineNumber, e.getMessage());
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

	            String nodeTypeStr     = link.get(0);
	            String objectId        = link.get(1);
	            String cabinetIndexStr = link.get(2);
	            String shelfIndexStr   = link.get(3);
	            String slotStr         = link.get(4);
	            String indexOnSlot     = link.get(5);
	            String indexOnBoardStr = link.get(6);
	            String interfaceName   = link.get(7);
	            String interfaceType   = link.get(8);

	            PossibleNodeType nodeType;
	            try {
	                nodeType = PossibleNodeType.valueOf(nodeTypeStr);
	            } catch (Exception e) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                        "Invalid NodeType : " + nodeTypeStr);
	                continue;
	            }
	            InvNetworkElement invNetworkElement =
	                    UcmdbServiceProvider.getInstance()
	                            .getInvNetworkElementService()
	                            .findByObjectIdAndNodeType(objectId, nodeType, versionId);

	            if (invNetworkElement == null) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                        "Node not found : " + objectId);
	                continue;
	            }

	            int cabinetIndex = Integer.parseInt(cabinetIndexStr);
	            int shelfIndex   = Integer.parseInt(shelfIndexStr);
	            int slotIndex    = Integer.parseInt(slotStr);
	            int boardIndex   = Integer.parseInt(indexOnBoardStr);

	            NodeCabinet nodeCabinet =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeCabinetService()
	                            .findAnyMatching(
	                                    QNodeCabinet.nodeCabinet.nodeId.eq(invNetworkElement.getId())
	                                            .and(QNodeCabinet.nodeCabinet.cabinetIndex.eq(cabinetIndex))
	                                            .and(QNodeCabinet.nodeCabinet.versionId.eq(versionId))
	                            )
	                            .stream().findFirst().orElse(null);

	            if (nodeCabinet == null) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                        "Cabinet not found : " + cabinetIndex);
	                continue;
	            }

	            NodeShelf nodeShelf =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeShelfService()
	                            .findAnyMatching(
	                                    QNodeShelf.nodeShelf.cabinet.eq(nodeCabinet.getId())
	                                            .and(QNodeShelf.nodeShelf.shelfIndex.eq(shelfIndex))
	                                            .and(QNodeShelf.nodeShelf.versionId.eq(versionId))
	                            )
	                            .stream().findFirst().orElse(null);

	            if (nodeShelf == null) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                        "Shelf not found : " + shelfIndex);
	                continue;
	            }

	            NodeSlot nodeSlot =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeSlotService()
	                            .findAnyMatching(
	                                    QNodeSlot.nodeSlot.shelf.eq(nodeShelf.getId())
	                                            .and(QNodeSlot.nodeSlot.slotIndex.eq(slotIndex))
	                                            .and(QNodeSlot.nodeSlot.versionId.eq(versionId))
	                            )
	                            .stream().findFirst().orElse(null);

	            if (nodeSlot == null) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                        "Slot not found : " + slotIndex);
	                continue;
	            }

	            NodeBoard nodeBoard =
	                    UcmdbServiceProvider.getInstance()
	                            .getNodeBoardService()
	                            .findAnyMatching(
	                                    QNodeBoard.nodeBoard.slotId.eq(nodeSlot.getId())
	                                            .and(QNodeBoard.nodeBoard.boardIndexOnSlot.eq(boardIndex))
	                                            .and(QNodeBoard.nodeBoard.version.eq(versionId))
	                            )
	                            .stream().findFirst().orElse(null);

	            if (nodeBoard == null) {
	                addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                        "Board not found : " + boardIndex);
	                continue;
	            }

	            NodeInterface nodeInterface = null;
	            if(nodeBoard != null) {
	            	nodeInterface =
		                    UcmdbServiceProvider.getInstance()
		                            .getNodeInterfaceService()
		                            .findAnyMatching(
		                                    QNodeInterface.nodeInterface.interfaceName.eq(interfaceName)
		                                            .and(QNodeInterface.nodeInterface.versionId.eq(versionId)
		                                            .and(QNodeInterface.nodeInterface.nodeBoardId.eq(nodeBoard.getId())))
		                            ).stream().findFirst().orElse(null);
	            }
	            InvNodeInterface invNodeInterface;

	            if (nodeInterface == null) {

	                invNodeInterface = new InvNodeInterface();

	            } else {

	                invNodeInterface =
	                        UcmdbServiceProvider.getInstance()
	                                .getInvNodeInterfaceService()
	                                .findAnyMatching(
	                                        QInvNodeInterface.invNodeInterface.id.eq(nodeInterface.getId())
	                                                .and(QInvNodeInterface.invNodeInterface.versionId.eq(versionId))
	                                )
	                                .stream().findFirst().orElse(new InvNodeInterface());
	            }

	            String physicalInterfaceStr = link.get(20);

	            RingInterfaceConfiguration physicalInterface = null;
	            if (physicalInterfaceStr != null && !physicalInterfaceStr.isEmpty()) {
	                try {
	                    physicalInterface = RingInterfaceConfiguration.valueOf(physicalInterfaceStr);
	                } catch (IllegalArgumentException e) {
	                    addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY,
	                             "Invalid Physical Interface : " + physicalInterfaceStr);
	                }
	            }

	            invNodeInterface.setPhysicalInterface(physicalInterface);

	            
	            invNodeInterface.setNodeType(nodeTypeStr);
	            invNodeInterface.setObjectId(objectId);
	            invNodeInterface.setCabinetIndex(cabinetIndex);
	            invNodeInterface.setShelfIndex(shelfIndex);
	            invNodeInterface.setSlotIndex(slotIndex);
	            invNodeInterface.setNodeIndex(indexOnSlot);
	            invNodeInterface.setInterfaceIndex(boardIndex);
	            invNodeInterface.setInterfaceName(interfaceName);
	            invNodeInterface.setInterfaceType(interfaceType);

	            invNodeInterface.setNodeState(
	                    !link.get(9).isEmpty() ? InterfaceState.valueOf(link.get(9)) : null
	            );

	            invNodeInterface.setVlanId(link.get(10));
	            invNodeInterface.setcVlanId(link.get(11));
	            invNodeInterface.setvLanSetTrunk(link.get(12));
	            invNodeInterface.setMac(link.get(13));
	            invNodeInterface.setExternalState(link.get(14));

	            invNodeInterface.setPossibleLevel(
	                    !link.get(15).isEmpty() ? Long.parseLong(link.get(15)) : 0
	            );

	            invNodeInterface.setInterfaceStatus(link.get(16));
	            invNodeInterface.setSfpDescription(link.get(17));
	            invNodeInterface.setAdminStatus(link.get(18));
	            invNodeInterface.setStationName(link.get(19));
	            invNodeInterface.setPhysicalInterface(physicalInterface);
	            invNodeInterface.setSiteId(link.get(21));
	            invNodeInterface.setSiteName(link.get(22));

	            UcmdbServiceProvider.getInstance()
	                    .getNodeInterfaceService()
	                    .saveNodeInterface(invNodeInterface,versionId, invNetworkElement, nodeType,nodeCabinet,nodeShelf,nodeSlot,nodeBoard);

	        } catch (Exception e) {
	            addError("ucmdb.exception.nodeinterface.importerror", Category.UNKNOWN_CATEGORY, e.getMessage());
	        }
	    }

	    if (!getErrorList().isEmpty()) {
	        ucmdbErrorImportLineService.saveAll(getErrorList());
	    }
	}

}
