package com.nettom.ace.ucmdb.domain.model.network;

public enum PairStatus {

	P, W;

	public static PairStatus valueOfString(String value) {
		if (value == null || value.isEmpty())
			return null;
		if (P.toString().equalsIgnoreCase(value))
			return P;

		if (W.toString().equalsIgnoreCase(value))
			return W;

		return null;

	}

}
