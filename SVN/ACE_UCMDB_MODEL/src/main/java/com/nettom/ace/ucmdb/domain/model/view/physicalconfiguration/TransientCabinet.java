package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.CartRidgeBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;
import com.nettom.ace.ucmdb.domain.model.transientinfo.TransientBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

public class TransientCabinet extends TransientBean {

	private static final long serialVersionUID = 1L;
	
	
	private Map<String, ShelfBean> shelfBeanMap;
	private Map<String, CartRidgeBean> cartRidgeBeanMap;
	private InvNode node;
	
	
	public Map<String, ShelfBean> getShelfBeanMap() {
		return shelfBeanMap;
	}
	
	public void setShelfBeanMap(Map<String, ShelfBean> shelfBeanList) {
		this.shelfBeanMap = shelfBeanList;
	}
	
	public InvNode getNode() {
		return node;
	}
	
	public void setNode(InvNode node) {
		this.node = node;
	}
	
	public Map<String, CartRidgeBean> getCartRidgeBeanMap() {
		return cartRidgeBeanMap;
	}
	
	public void setCartRidgeBeanMap(Map<String, CartRidgeBean> cartRidgeBeanMap) {
		this.cartRidgeBeanMap = cartRidgeBeanMap;
	}

	public void copyFrom(TransientCabinet transientCabinet) {
		shelfBeanMap = transientCabinet.shelfBeanMap;
		cartRidgeBeanMap = transientCabinet.cartRidgeBeanMap;
		node = transientCabinet.node;
	}


}
