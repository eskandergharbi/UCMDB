package com.nettom.ace.ucmdb.domain.jasperreports;

public class WOBooleanItem extends WorkorderConfigurationItem<Boolean> {

    private static final long serialVersionUID = -8511832501905652502L;
    
    public WOBooleanItem() {
    	
    }
	
    public WOBooleanItem(ItemName itemName, Boolean value) {
    	super(itemName,value,"");
    }
}
