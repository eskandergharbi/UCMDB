package com.nettom.ace.ucmdb.ui.menu;

public enum PageTabsName {

	//MAIN
	ELEMENT, CUSTOMIZABLE_CONFIGURATION, IP_CONFIGURATION, VLAN, INVENTORY, CONNECTIONS, NETWORKING, DIMENSIONING,
	INTERFACES, ROUTING,NE_ASSOCIATION;
	
	// SUB TABS
	
	
	@Override
	public String toString() {
		return this.toString().toLowerCase() ;
 	}
	 

}
