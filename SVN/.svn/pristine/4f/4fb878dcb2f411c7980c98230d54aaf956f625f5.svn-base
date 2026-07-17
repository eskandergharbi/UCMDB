package com.nettom.ace.ucmdb.domain.model.network.mpls;

public enum TopologyType {
	HOP_SPOKE("HOP&SPOKE*"), Mesh("Mesh");

	private String value;

	private TopologyType(String value) {
		this.value = value;
	}

	public static TopologyType valueOfString(String value) {
		if (value == null || value.isEmpty())
			return null;
		if (HOP_SPOKE.toString().equalsIgnoreCase(value))
			return HOP_SPOKE;

		if (Mesh.toString().equalsIgnoreCase(value))
			return Mesh;

		return null;
	}

	@Override
	public String toString() {
		return this.value;
	}
}
