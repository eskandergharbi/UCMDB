package com.nettom.ace.ucmdb.domain.model;

import java.util.HashMap;

public class XmlIdGenerator {
	
	private static char[] b64 = new char[] {
		'0', '1', '2', '3', '4', '5', '6', '7', '8', '9',
			'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z','_'
	};
	
	private static int incID = 0;
	private static HashMap<String, String> allxmlidsmap = new HashMap<String, String>();
	
	public static String getNextID(String key) {
		
		if(allxmlidsmap.containsKey(key))
			return allxmlidsmap.get(key);
		else
		{
			String nextid = "i" + incrementXmlID(++incID);
			allxmlidsmap.put(key, nextid);
			return nextid;
		}
	}
	
	private static String incrementXmlID(int incID) {
		char[] res = new char[16];
		int i = 0;
		while(incID != 0) {
			int k = incID % b64.length;
			incID = incID / b64.length;
			res[i++] = b64[k];
		}
		return new String(res, 0, i);
	}	
}

