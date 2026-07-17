package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeCartridge;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelf;

/**
 * @author ahello
 */
public class CartRidgeBean extends ShelfCommonBean<NodeShelf> implements INodeCartridge{
	/**
	 * 
	 */
	private static final long serialVersionUID = -5555497752392167230L;
	private NodeShelf shelfView;
	private Map<String, CartRidgeShelfBean> cartRidgeShelfBeanMap;
	private String cartRidgeType;
	
	public CartRidgeBean(int cabinetIndex, int shelfIndex, int startRu, String cartRidgeType) {
		shelfView = new NodeShelf();
		cartRidgeShelfBeanMap = new TreeMap<String, CartRidgeShelfBean>();
		
		this.cabinetIndex = cabinetIndex;
		this.shelfIndex = shelfIndex;
		this.cartRidgeType = cartRidgeType;
		this.startRu = startRu;
		
		shelfView.setShelfType(cartRidgeType);
		shelfView.setShelfIndex(shelfIndex);
	}
	
	public NodeShelf getShelfView() {
		return shelfView;
	}
	
	public void setShelfView(NodeShelf shelfView) {
		this.shelfView = shelfView;
	}
	
	public Map<String, CartRidgeShelfBean> getCartRidgeShelfBeanMap() {
		return cartRidgeShelfBeanMap;
	}
	
	public void setCartRidgeShelfBeanMap(Map<String, CartRidgeShelfBean> cartRidgeShelfBeanMap) {
		this.cartRidgeShelfBeanMap = cartRidgeShelfBeanMap;
	}
	
	public String getCartRidgeType() {
		return cartRidgeType;
	}
	
	public void setCartRidgeType(String cartRidgeType) {
		this.cartRidgeType = cartRidgeType;
	}
	
	@Override
	public String getID_NPT() {
		return shelfView.getId();
	}
	

	public String getName() {
		return shelfView.getDescription();
	}
	
	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}
	
	@Override
	public NodeShelf getNptView() {
		return shelfView;
	}
	public CartRidgeBean copy() {
		CartRidgeBean cartRidgeBean = new CartRidgeBean(this.getCabinetIndex(), this.getShelfIndex(), this.getStartRu(), this.getCartRidgeType());
		cartRidgeBean.setShelfView(this.getShelfView());
		for(CartRidgeShelfBean cartRidgeShelfBean:this.getCartRidgeShelfBeanMap().values()){
			cartRidgeBean.getCartRidgeShelfBeanMap().put(cartRidgeShelfBean.getKey(), cartRidgeShelfBean.copy());
		}
		return cartRidgeBean;
	}

	@Override
	public List<Integer> getAvailableUnit() {
		List<Integer> RUsAvailable = new ArrayList<Integer>();
		/*
		 * int numSlot = Integer.parseInt(shelfView.getShelfType().getNumberOfSlot());
		 * for (int i = 0; i < numSlot; i++) { RUsAvailable.add(new Integer(i)); }
		 * 
		 * for (CartRidgeShelfBean cartRidgeShelfBean :
		 * getCartRidgeShelfBeanMap().values()) { int sizeInRu =
		 * (cartRidgeShelfBean.getShelfType().getSizeInRu() == null)? 1 :
		 * cartRidgeShelfBean.getShelfType().getSizeInRu(); int shelfInd =
		 * cartRidgeShelfBean.getIndexOnCartRidge(); for (int i = shelfInd + 1; i <
		 * shelfInd + sizeInRu; i++) { RUsAvailable.remove((Integer) i); } }
		 */
		return RUsAvailable;
	}
}
