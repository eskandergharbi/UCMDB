package com.nettom.ace.ucmdb.domain.model.network;

import javax.xml.bind.annotation.adapters.XmlAdapter;

public class XmlSerialNumberAdapter extends XmlAdapter<String, String>{

	String doubleQuotation="";
	@Override
	public String marshal(String v) throws Exception {
		if(v != null)
			return doubleQuotation.concat(v).concat(doubleQuotation);		
		return "";
	}
	
	@Override
	public String unmarshal(String v) throws Exception {
		return v;
	}
}
