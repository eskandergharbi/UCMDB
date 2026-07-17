package com.nettom.ace.ucmdb.domain.model.utils;

import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit;

public class TrafficUnitComparator  implements Comparator<TrafficUnit>  {
	Pattern descPattern = Pattern.compile("(.+)(~[0-9]+)");
	
	@Override
	public int compare(TrafficUnit o1, TrafficUnit o2) {
		
		Matcher matcher1 = descPattern.matcher(o1.getTrafficName());
		Matcher matcher2 = descPattern.matcher(o2.getTrafficName());
		
		if(matcher1.find() && matcher2.find())
		{
			String s1 = matcher1.group(1);
			String s2 = matcher2.group(1);
			
			if(s1.compareTo(s2) == 0)
				return Integer.valueOf(matcher1.group(2).replace("~", "")).compareTo(Integer.valueOf(matcher2.group(2).replace("~", "")));
			else
				return s1.compareTo(s2);
		}
		
		return o1.getTrafficName().compareToIgnoreCase(o2.getTrafficName());
	}
}
