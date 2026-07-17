package com.nettom.ace.ucmdb.domain.model.warehouse;

public enum WarehouseType {
	physicalWareshouse,site;
	
	@Override
	public String toString() {
		switch (this) {
		case physicalWareshouse:
			return "Physical Warehouse";

		case site :
			return "Site";
		}
		return super.toString();
	}
}
