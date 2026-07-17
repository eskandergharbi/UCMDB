package com.nettom.ace.ucmdb.domain.jasperreports;

import com.nettom.ace.ucmdb.domain.jasperreports.WorkorderConfigurationItem.ItemName;

public class WOItemFactory {
	
	public  static <T> WorkorderConfigurationItem<?> generate(ItemName itemName,T value,String name) {
		if(value instanceof String)
			return new WOStringItem(itemName, (String) value,name);
		if(value instanceof Boolean)
			return new WOBooleanItem(itemName, (Boolean) value);
		if(value instanceof Integer)
			return new WOIntegerItem(itemName,(Integer) value, name);
		else return new WorkorderConfigurationItem<T>(itemName, value,name);
			
	}

}
