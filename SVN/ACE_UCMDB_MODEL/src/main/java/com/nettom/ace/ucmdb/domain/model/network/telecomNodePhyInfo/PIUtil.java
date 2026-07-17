package com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterface;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ProcessingBoardMapping;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;

/**
 * @author majouz
 *
 */
public class PIUtil {

	public static Integer getCatalogPortIndexFromCaption(String portName, String boardType) {
		// if(boardType == null)
		{
			return -1;
		}
		/*
		 * List<BoardTypePort> list = boardType.getNodeInterfacesOrderByDrawingIndex();
		 * for (BoardTypePort boardTypePort : list) {
		 * if(boardTypePort.getActivePortCaption() != null &&
		 * boardTypePort.getActivePortCaption().equalsIgnoreCase(portName)) { return
		 * boardTypePort.getPortIndex(); } } try { Integer portIdx =
		 * Integer.parseInt(portName); return portIdx; } catch(NumberFormatException ex)
		 * { return null; }
		 */
	}

	public static String getCatalogCaption(int realPortIdx, String boardType) {

		return String.valueOf(realPortIdx);
	}

	public static String strValue(BoardBean board) {
		String toString = "";
		Integer realSlot = board.getSlot();
		if (board.getNode().getType() != null)
			if (realSlot != board.getSlot()) {
//			BoardBean realBoardType = board.getNode().getTelPhyInfo().getBoard(board.getIndexOnSlot(), realSlot, board.getShelf(), board.getCabinet());
//			if(realBoardType != null && realBoardType.getBoardType() != null)
//				toString += realBoardType.getBoardType() + " , ";
			} else {
				toString += board.getBoardType() + " , ";
			}
		if (board.getIndexOnCartRidge() == null)
			toString += "c: '" + board.getCabinet() + "' - s: '" + board.getShelf() + "' - " + "s: '" + realSlot
					+ "' -  b: '" + board.getIndexOnSlot() + "'";
		else
			toString += "c: '" + board.getCabinet() + "' - s: '" + board.getShelf() + "' - cr: '"
					+ board.getIndexOnCartRidge() + "' - " + "s: '" + realSlot + "' -  b: '" + board.getIndexOnSlot()
					+ "'";

		return toString;
	}

	public static String strValue(NodeInterfaceBean interf) {

		return "UNKNOWN NodeInterface";

	}

	public static BoardBean getRealBoard(BoardBean boardIn, Map<String, BoardBean> boardsMap) {

		Integer realSlot = null;
//		if(boardIn.getNode()==null || boardIn.getNode().getCatalogType() == null)
//			realSlot =  boardIn.getSlot();
//		else{
// 		}

		for (BoardBean board : boardsMap.values()) {
			if (board.getCabinet() == boardIn.getCabinet() && board.getShelf() == boardIn.getShelf()
					&& board.getIndexOnSlot() == boardIn.getIndexOnSlot() && board.getSlot() == realSlot)
				return board;
		}
		return boardIn;
	}

	// @PerformanceIssue
	// No need to alloacte objects to get the key.
	public static NodeBoard getBoard(int boardIndex, int slotIndex, int shelf, int cabinet,
			Map<String, NodeBoard> boardsMap) {
		return boardsMap.get(BoardBean.getBoardKey(cabinet, shelf, null, slotIndex, boardIndex));
	}

	protected static BoardBean getBoard(int boardIndex, int slotIndex, int indexOnCartRidge, int shelf, int cabinet,
			Map<String, BoardBean> boardsMap) {
		return boardsMap.get(BoardBean.getBoardKey(cabinet, shelf, indexOnCartRidge, slotIndex, boardIndex));
	}

	public static NodeInterface getNodeInterfaceBean(int cabinet, int shelf, int slot, int indexOnSlot,
			int indexOnBoard, Collection<NodeInterfaceBean> nodeInterfaces) {

		for (NodeInterfaceBean nodeIntBean : nodeInterfaces)
			if (nodeIntBean.getBoardBean() != null)
				if (nodeIntBean.getCabinet() == cabinet && nodeIntBean.getShelf() == shelf
						&& nodeIntBean.getSlot() == slot && nodeIntBean.getIndexOnSlot() == indexOnSlot
						&& nodeIntBean.getIndexOnBoard() == indexOnBoard)
					return nodeIntBean.getNodeInterface();

		return null;
	}


	public static Integer getRealSlot(INodeType nodeType, Integer slot, String boardType) {
		if (nodeType != null && nodeType.getProcessingBoardsMapping() != null)
			return nodeType.getProcessingBoardsMapping().getRealSlot(slot, boardType);
		return slot;
	}

	public static Integer getRealSlot(INodeType nodeType, NodeInterfaceBean interfaceBean) {
		if (nodeType == null)
			return interfaceBean.getSlot();
		return getRealSlot(nodeType, interfaceBean.getSlot(), interfaceBean.getBoardBean().getBoardType());
	}

	public static Integer getRealInterface(INodeType nodeType, NodeInterfaceBean interfaceBean) {
		if (nodeType == null)
			return interfaceBean.getIndexOnBoard();
		return getRealInterface(nodeType, interfaceBean.getSlot(), interfaceBean.getIndexOnBoard(),
				interfaceBean.getBoardBean().getBoardType());
	}

	protected static Integer getRealInterface(INodeType nodeType, Integer slot, Integer portIdx, String boardType) {
		if (nodeType != null && nodeType.getProcessingBoardsMapping() != null)
			return nodeType.getProcessingBoardsMapping().getRealInterface(slot, portIdx, boardType);
		return portIdx;
	}
	// slot 1 to connectionslot 18
	public static Integer getProcessedSlot(Integer slot, Integer portIdx, String boardType,Set<ProcessingBoardMapping> set) {
		for (ProcessingBoardMapping processingBoardMapping : set) {
			if (processingBoardMapping.getSlot().equals(slot)
					&& processingBoardMapping.getBoardTypeCode().equalsIgnoreCase(boardType)
					&& portIdx >= processingBoardMapping.getConnectionFirstInterface()
					&& portIdx <= processingBoardMapping.getConnectionLastInterface()) {
				return processingBoardMapping.getConnectionSlot();
			}
		}
		return slot;
	}

//	public Integer getProcessedInterface(Integer cabinet, Integer shelf, Integer slot, Integer boardIdx, Integer portIdx, String boardType) {
	public static Integer getProcessedInterface(Integer slot, Integer portIdx, String boardType,Set<ProcessingBoardMapping> set) {
		for (ProcessingBoardMapping processingBoardMapping : set) {
			if (processingBoardMapping.getSlot().equals(slot)
					&& processingBoardMapping.getBoardTypeCode().equalsIgnoreCase(boardType)
					&& portIdx >= processingBoardMapping.getConnectionFirstInterface()
					&& portIdx <= processingBoardMapping.getConnectionLastInterface()) {
				return (portIdx - processingBoardMapping.getConnectionFirstInterface() + 1);
			}
		}
		return portIdx;
	}

}
