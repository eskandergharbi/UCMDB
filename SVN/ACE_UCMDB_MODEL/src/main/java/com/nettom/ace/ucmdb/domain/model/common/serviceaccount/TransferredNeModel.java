package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeType;

public class TransferredNeModel  implements Serializable{

	private static final long serialVersionUID = 6498687112313073793L;
	
	private INodeType neType;
	private LightServiceTypeEquipmentType equipmentType;
	
	public TransferredNeModel(INodeType neType, LightServiceTypeEquipmentType equipmentType) {
		super();
		this.neType = neType;
		this.equipmentType = equipmentType;
	}

	public INodeType getNeType() {
		return neType;
	}

	public void setNeType(INodeType neType) {
		this.neType = neType;
	}

	public LightServiceTypeEquipmentType getEquipmentType() {
		return equipmentType;
	}

	public void setEquipmentType(LightServiceTypeEquipmentType equipmentType) {
		this.equipmentType = equipmentType;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((equipmentType == null) ? 0 : equipmentType.hashCode());
		result = prime * result + ((neType == null) ? 0 : neType.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TransferredNeModel other = (TransferredNeModel) obj;
		if (equipmentType == null) {
			if (other.equipmentType != null)
				return false;
		} else if (!equipmentType.equals(other.equipmentType))
			return false;
		if (neType == null) {
			if (other.neType != null)
				return false;
		} else if (!neType.equals(other.neType))
			return false;
		return true;
	}
	
}