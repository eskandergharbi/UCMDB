package com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.CartRidgeBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.CartRidgeShelfBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfAndCartRidgeShelfCommonBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;

public interface TelecomNodePhyInfo extends Serializable{
	
	void init(TelecomNodeBean<?> telecomNode);
	
	void copyConfigurationToNewNode(TelecomNodeBean<?> srcNode, TelecomNodeBean<?> newNode);

	Map<String, NodeCabinet> getCabinets();
	void setCabinets(Map<String, NodeCabinet> cabinetsMap);
	NodeCabinet getCabinet(String cabinetId);
	NodeCabinet getCabinet(int cabinet);
	void removeCabinet(NodeCabinet cabinet);
	void addCabinet(NodeCabinet cabinetBean);
	CartRidgeBean getCartRidge(int shelf, int cabinet);
	CartRidgeShelfBean getCartRidgeShelf(int indexOnCartRidge, int shelf, int cabinet);
	ShelfAndCartRidgeShelfCommonBean<?> getShelfCommon(int shelf, int cabinet, Integer indexOnCartRidge);
	Collection<ShelfBean> getNodeShelves();
	ShelfBean getShelf(int shelf, int cabinet);
	ShelfBean getShelf(String shelfId);
	
	
	Map<String, NodeSlot> getNodeSlots();	
	void setNodeSlots(Map<String, NodeSlot> nodeSlotsMap);
	
	
 
	Map<String, BoardBean> getBoardsMap();
	void setBoardsMap(Map<String, BoardBean> boardsMap);
	BoardBean getBoardBean(String boardId);
	void removeBoard(BoardBean board);
	Collection<BoardBean> getBoards();
	void addBoard(BoardBean board);
	void setBoards(Collection<BoardBean> boards);
	BoardBean getBoardByKey(String boardKey);
	String getBoardCaption(String nodeType, String boardKey);
	BoardBean getBoard(int boardIndex, int slotIndex, int shelf, int cabinet);
	BoardBean getBoard(int boardIndex, int slotIndex, Integer indexOnCartRidge, int shelf, int cabinet);
	BoardBean getRealBoard(BoardBean boardIn);
	 
	 
	boolean isProtection(String key);	
	boolean isChannel(String key);
	boolean isXpic(String key);
	boolean hasXpic(String key);
	
//	Integer getRealSlot(String nodeType, Integer slot, String boardType);
	String getInterfaceType(String nodeType, String interfaceDescription);
	int getCabinetIndex(String nodeType, String interfaceDescription);
	int getShelfIndex(String nodeType, String interfaceDescription);
	int getSlotIndex(String nodeType, String interfaceDescription);
	int getBoardIndex(String nodeType, String interfaceDescription);
	int getInterfaceIndex(String nodeType, String interfaceDescription, String boardType);
	String getInterfaceKey(String description, String nodeType);

	void addShelf(ShelfBean shelf);

	void invalidateInterfaceCache();	
	NodeInterfaceBean getNodeInterfaceByKey(TelecomNodeBean<?> telNode, String key);
	
}
