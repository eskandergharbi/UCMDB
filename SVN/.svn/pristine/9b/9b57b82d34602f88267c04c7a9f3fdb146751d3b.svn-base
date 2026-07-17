package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.util.Collection;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.IShelfAndCartRidgeShelfCommon;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelfCommon;

/**
 * @author ahello
 */
public class ShelfAndCartRidgeShelfCommonBean<T extends NodeShelfCommon> extends ShelfCommonBean<T>
		implements IShelfAndCartRidgeShelfCommon {

	/**
	 * 
	 */
	private static final long serialVersionUID = -252969071494348751L;
	protected Collection<BoardBean> boardBeanList;
	protected String shelfType;

	public ShelfAndCartRidgeShelfCommonBean() {
		super();
	}

	public Collection<BoardBean> getBoardBeanList() {
		return boardBeanList;
	}

	public void setBoardBeanList(Collection<BoardBean> boardBeanList) {
		this.boardBeanList = boardBeanList;
	}

	public String getShelfType() {
		return shelfType;
	}

	@Override
	public String getID_NPT() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getName() {
		// TODO Auto-generated method stub
		return null;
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
	public T getNptView() {
		// TODO Auto-generated method stub
		return null;
	}

}
