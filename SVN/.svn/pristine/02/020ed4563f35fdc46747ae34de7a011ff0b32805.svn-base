package com.nettom.ace.ucmdb.domain.model.view;

public enum CustomerCategory {
	LocalCustomer, CorpCustomer;

	public static CustomerCategory valueOfString(String value) {
		if (value == null || value.isEmpty())
			return null;
		if (LocalCustomer.toString().equalsIgnoreCase(value) || "Local Customer".toString().equalsIgnoreCase(value))
			return LocalCustomer;
		if (CorpCustomer.toString().equalsIgnoreCase(value) || "Corp Customer".toString().equalsIgnoreCase(value))
			return CorpCustomer;
		return null;
	}

	@Override
	public String toString() {
		switch (this) {
		case LocalCustomer:
			return "Local Customer";
		case CorpCustomer:
			return "Corp Customer";
		default:
			return null;
		}
	}
}
