package com.nettom.ace.ucmdb.domain.model.network.enums;

public enum NamingRuleCounterOrder {
	GENERATE_FROM_FIRST,GENERATE_FROM_LAST;
	
	@Override
	public String toString() {
		switch (this) {
		case GENERATE_FROM_FIRST:
			return "Generate From First Free";
		case GENERATE_FROM_LAST:
			return "Generate From Last Free";
		default:
			return super.toString();
		}
	}
}