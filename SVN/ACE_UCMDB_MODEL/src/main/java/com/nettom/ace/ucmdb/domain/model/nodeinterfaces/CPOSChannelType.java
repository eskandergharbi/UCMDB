package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

public enum CPOSChannelType {
	CPOS_E1("E1s", 63), CPOS_T1("T1s", 84);
	private String name;
	private int channelsNumber;
	
	private CPOSChannelType(String name, int channelsNumber) {
		this.name = name;
		this.channelsNumber = channelsNumber;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	CPOSChannelType fromString(String name) {
		if(name.equalsIgnoreCase("E1s"))
			return CPOS_E1;
		if(name.equalsIgnoreCase("T1s"))
			return CPOS_T1;
		return null;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int getChannelsNumber() {
		return channelsNumber;
	}
	
	public void setChannelsNumber(int channelsNumber) {
		this.channelsNumber = channelsNumber;
	}
	
}
