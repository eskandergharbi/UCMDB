package com.nettom.ace.ucmdb.domain.model.physicalconfiguration;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.NptObjectImpl;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeShelfCommon;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeShelfCommon;

/**
 * @author ahello
 */
public abstract class ShelfCommonBean<T extends NodeShelfCommon> extends NptObjectImpl<T> implements Serializable,Cloneable, INodeShelfCommon {
	
	private static final long serialVersionUID = 1L;
	
	protected int cabinetIndex;
	protected int shelfIndex;
	protected int startRu = 1;
	
	
	public int getCabinetIndex() {
		return cabinetIndex;
	}
	
	public void setCabinetIndex(int cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}
	
	public int getShelfIndex() {
		return shelfIndex;
	}
	
	public void setShelfIndex(int shelfIndex) {
		this.shelfIndex = shelfIndex;
	}
	
	public String getKey() {
		return cabinetIndex + "_" + shelfIndex;
	}
	
	public int getStartRu() {
		return startRu;
	}
	
	public void setStartRu(int startRu) {
		this.startRu = startRu;
	}
	public Integer getIndexOnCartRidge() {
		return null;
	}
	@Override
	public String toString() {
		return getNptName();
	}
	
}
