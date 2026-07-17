package com.nettom.ace.ucmdb.domain.model.network.telecomNodePhyInfo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;
import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.CCInformation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.InterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeBoard;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCabinet;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeSlot;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlow;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.VirtualInterface;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.NodeInterfaceBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;
import com.nettom.ace.ucmdb.domain.model.utils.NEInterfaceAssociation;

public class TelecomNodePhyInfoDTO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 6888572845449561909L;

	protected Map<String, NodeCabinet> cabinetsMap = new HashMap<String, NodeCabinet>();	
	protected Map<String, NodeSlot> nodeSlotsMap = new HashMap<String, NodeSlot>();
	protected List<NodeInterfaceBean> nodeInterfacesList = new ArrayList<NodeInterfaceBean>();
	protected Map<String, BoardBean> boardsMap = new HashMap<String, BoardBean>();
	protected NEInterfaceAssociation interfaceAssociationList = new NEInterfaceAssociation();
	protected Map<String, CCInformation> ccInformations = new HashMap<String, CCInformation>();
	protected VirtualInterface managementInterface1;
	protected VirtualInterface managementInterface2;
	protected Map<String, NodeInterfaceBean> allinterfaces = new HashMap<String, NodeInterfaceBean>();

 	protected Map<String, ShelfBean> nodeShlefsMap = new HashMap<String, ShelfBean>();
	protected Map<String, NodeShelf> cartRidgeMap = new HashMap<String, NodeShelf>(); 
	protected Map<String, NodeCartRidgeShelf> nodeCartRidgeShelfMap = new HashMap<String, NodeCartRidgeShelf>();
	private Map<String, SignalFlow> signalFlows;
    private Map<String,IPData> ipDatas=new HashMap<String, IPData>();
    
 

	public TelecomNodePhyInfoDTO() {
	}

	private Map<String, NodeInterfaceBean> getInterfacesCache() {
		return allinterfaces;
	}
 

	public void invalidateInterfaceCache() {
		if (this.allinterfaces != null)
			this.allinterfaces.clear();
		this.allinterfaces = null;
	}

	public Collection<NodeInterfaceBean> getNodeInterfacesList() {
		return allinterfaces.values();
	}

	// ================= Cabinet Services

	public Map<String, NodeCabinet> getCabinets() {
		return cabinetsMap;
	}

	public void setCabinets(Map<String, NodeCabinet> cabinetsMap) {
		this.cabinetsMap = cabinetsMap;
	}

	public NodeCabinet getCabinet(String cabinetId) {

		for (NodeCabinet cabinetBean : getCabinets().values()) {
			if (cabinetBean.getID_NPT().equals(cabinetId))
				return cabinetBean;
		}

		return null;
	}

	public NodeCabinet getCabinet(int cabinet) {
		for (NodeCabinet c : getCabinets().values()) {
			if (c.getCabinetIndex() == cabinet)
				return c;
		}

		return null;
	}

	public void removeCabinet(NodeCabinet cabinet) {
		getCabinets().remove(cabinet.getKey());
	}

	public void addCabinet(NodeCabinet cabinetBean) {
		getCabinets().put(cabinetBean.getKey(), cabinetBean);
	}

	// ================= Shelf Services

	public Map<String, ShelfBean> getShelves() {
		return nodeShlefsMap;
	}

	public void setShelfs(Map<String, ShelfBean> shelfsMap) {
		this.nodeShlefsMap = shelfsMap;
	}

	public NodeShelf getNodeShelf(String shelfId) {

		for (ShelfBean shelfNod : getShelves().values()) {
			if (shelfNod.getID_NPT().equals(shelfId))
				return shelfNod.getNptView();
		}

		return null;
	}

	public Set<ShelfBean> getShlefsByCabinet(String cabinet) {
		return getShelves().values().stream().filter(el -> el.getCabinet().getId().equals(cabinet)).collect(Collectors.toSet());
	}

	// Baords Services

	public Map<String, BoardBean> getBoardsMap() {
		return boardsMap;
	}
 

	public void setBoardsMap(Map<String, BoardBean> boardsMap) {
		this.boardsMap = boardsMap;
	}

	public BoardBean getBoardBean(String boardId) {
		for (BoardBean boardBean : getBoardsMap().values()) {
			if (boardBean.getId_Npt().equals(boardId))
				return boardBean;
		}
		return null;
	}

	public void removeBoard(NodeBoard board) {
		invalidateInterfaceCache();
		getBoardsMap().remove(board.getId());

	}

	public Collection<BoardBean> getBoards() {
		return getBoardsMap().values();
	}

	public void addBoard(BoardBean board) {
 		getBoardsMap().put(board.getKey(), board);
	}

	public void setBoards(Collection<BoardBean> boards) {
		invalidateInterfaceCache();
		setBoardsMap(new HashMap<String, BoardBean>());
		for (BoardBean bb : boards)
			addBoard(bb);
	}
	// ================= End Board Services

	public void addShelf(String key,ShelfBean shelfBean) {
		getShelves().put(key, shelfBean);
	}

	public void addInterface(NodeInterfaceBean nodeInterfaceBean) {
		getInterfacesCache().put(nodeInterfaceBean.getId(), nodeInterfaceBean);
	}

	public void addCartRidgeShelf(NodeCartRidgeShelf cartRidgeShelf) {

		nodeCartRidgeShelfMap.put(cartRidgeShelf.getId(), cartRidgeShelf);
	}

	public <T extends InterfaceAssociation> List<T> getInterfaceAssociations(Class<T> type) {
		return interfaceAssociationList.getInterfaceAssociationList(type);
	}

	public List<InterfaceAssociation> getInterfaceAssociation() {
		return interfaceAssociationList.getInterfaceAssociationList();
	}
 

	public Map<String, SignalFlow> getSignalFlows() {
		return signalFlows;
	}

	public void setSignalFlows(Map<String, SignalFlow> signalFlows) {
		this.signalFlows = signalFlows;
	}

	// slot

	public Map<String, NodeSlot> getNodeSlotsMap() {
		return nodeSlotsMap;
	}

	public void setNodeSlotsMap(Map<String, NodeSlot> nodeSlotsMap) {
		this.nodeSlotsMap = nodeSlotsMap;
	}

	public Collection<NodeSlot> getNodeSlots() {
		return nodeSlotsMap.values();
	}

	// cart ridge

	public Map<String, NodeShelf> getCartRidgeMap() {
		return cartRidgeMap;
	}

	public List<NodeShelf> getCartRidgeByCabinet(String cabinet) {
		return cartRidgeMap.values().stream().filter(el -> el.getCabinet().equals(cabinet))
				.collect(Collectors.toList());
	}

	//  NodeCartRidgeShelf
	public Map<String, NodeCartRidgeShelf> getNodeCartRidgeShelfs() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public VirtualInterface getManagementInterface1() {
		return managementInterface1;
	}
	public VirtualInterface getManagementInterface2() {
		return managementInterface2;
	}
	
	// ipdate 
	
	public Map<String, IPData> getIpDatas() {
		return ipDatas;
	}

	public List<NodeCartRidgeShelf> getCartRidgeShelsByParent(String id) {
		return getNodeCartRidgeShelfs().values().stream().filter(s -> s.getCartRidge().equals(id)).collect(Collectors.toList());
	}
	
	public String getPortCaption(INodeType nodeType, NodeInterfaceBean interfaceBean) {
		if(interfaceBean == null)
			return "";
		return getPortCaption(nodeType, interfaceBean, getBoardsMap());
	}
	
	protected String getPortCaption(INodeType nodeType, NodeInterfaceBean interfaceBean, Map<String, BoardBean> boardsMap) {
		
	 
		return null ;
	}
	
	public ShelfBean getShelf(int shelf, int cabinet) {
		
		for (NodeCabinet c : getCabinets().values())
		{
			for (ShelfBean s : c.getShelfBeanMap().values())
				if(c.getCabinetIndex() == cabinet && s.getShelfIndex() == shelf)
					return s;
		}
		
		return null;
	}
	 
 
}
