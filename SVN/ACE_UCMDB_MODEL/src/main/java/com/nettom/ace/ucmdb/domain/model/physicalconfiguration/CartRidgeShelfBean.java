package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.util.ArrayList;

import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeCartridgeShelf;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeCartRidgeShelf;

/**
 * @author ahello
 */
public class CartRidgeShelfBean extends ShelfAndCartRidgeShelfCommonBean<NodeCartRidgeShelf> implements INodeCartridgeShelf{
	/**
	 * 
	 */
	private static final long serialVersionUID = 4643494360537936474L;
	private NodeCartRidgeShelf shelfView;
	private int indexOnCartRidge;
	
	public CartRidgeShelfBean(int cabinetIndex, int shelfIndex, int indexOnCartRidge, String shelfType) {
		shelfView = new NodeCartRidgeShelf();
		boardBeanList = new ArrayList<BoardBean>();
		
		this.cabinetIndex = cabinetIndex;
		this.shelfIndex = shelfIndex;
		this.indexOnCartRidge = indexOnCartRidge;
		this.startRu = indexOnCartRidge;
		this.shelfType = shelfType;
		
		shelfView.setShelfType(shelfType);
		shelfView.setShelfIndex(shelfIndex);
		shelfView.setIndexOnCartRidge(indexOnCartRidge);
	}
	
	public NodeCartRidgeShelf getShelfView() {
		return shelfView;
	}
	
	public void setShelfView(NodeCartRidgeShelf shelfView) {
		this.shelfView = shelfView;
	}
	
	@Override
	public String getID_NPT() {
		return shelfView.getId();
	}
	
	@Override
	public String getName() {
		return shelfView.getDescription();
	}
	
	@Override
	public NodeCartRidgeShelf getNptView() {
		return shelfView;
	}
	
	@Override
	public String toString() {
		return getName();
	}
	
	public Integer getIndexOnCartRidge() {
		return indexOnCartRidge;
	}
	
	public void setIndexOnCartRidge(int indexOnCartRidge) {
		this.indexOnCartRidge = indexOnCartRidge;
	}
	
	public String getShelfType() {
		return  shelfType;
	}
	
	public void setShelfType(String shelfType) {
		this.shelfType = shelfType;
	}
	
	public String getKey() {
		
		return cabinetIndex + "_" + shelfIndex + "_" + indexOnCartRidge;
	}
	
	public CartRidgeShelfBean copy() {
		CartRidgeShelfBean cartRidgeShelfBean = new CartRidgeShelfBean(cabinetIndex, shelfIndex, indexOnCartRidge,shelfType);
		cartRidgeShelfBean.setShelfView(shelfView);
		return cartRidgeShelfBean;
	}
}

