package com.nettom.ace.ucmdb.domain.model;


public enum VersionType {
	PLANNING,VALID,HISTORY;
	
	public String toString() {
		
		switch (this)
		{
			case PLANNING:
				return "PLANNING";
			case VALID:
				return "VALID";
			case HISTORY:
				return "HISTORY";				
			default:
				return "PLANNING";
		}
	}
}
