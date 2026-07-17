package com.nettom.ace.ucmdb.domain.utils;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;

public class VIDValidation {
	
	private static final Log log = LogFactory.getLog(VIDValidation.class);
	
	public static final String SERVICEINSTANCE_VID_COS = "cos";
	public static final String SERVICEINSTANCE_VID_SECONDDOT1Q = "second-dot1q";
	
	public static boolean validateVIDFormat(boolean encapsulationIsDot1q, String vid) {
		if(!encapsulationIsDot1q)
			return true;
		else if(vid == null || vid.isEmpty())
			return false;
		
		List<String> vlanids = splitVID(vid);
		for (String vlanId : vlanids)
		{
			List<String> list = matchFormat(vlanId);
			if(list == null || list.isEmpty())
				return false;
		}
		
		return true;
	}
	
	private static List<String> splitVID(String vid) {
		List<String> list = new ArrayList<String>();
		if(vid.contains(SERVICEINSTANCE_VID_COS) || vid.contains(SERVICEINSTANCE_VID_SECONDDOT1Q))
		{
			String s1 = null;
			String s2 = null;
			
			if(vid.contains(SERVICEINSTANCE_VID_COS))
			{
				String[] v = vid.split(SERVICEINSTANCE_VID_COS);
				if(v.length > 0)
					s1 = v[0].trim();
				
				if(v.length > 1)
				{
					s2 = v[1].trim();
					s2 = s2.substring(1, s2.length()).trim();
				}
			}
			else
				s1 = vid;
			
			if(s1.contains(SERVICEINSTANCE_VID_SECONDDOT1Q))
			{
				String[] v = s1.split(SERVICEINSTANCE_VID_SECONDDOT1Q);
				if(v.length > 0 && !v[0].trim().isEmpty())
					list.add(v[0].trim());
				
				if(v.length > 1 && !v[1].trim().isEmpty())
					list.add(v[1].trim());
			}
			else if(!s1.trim().isEmpty())
				list.add(s1);
			
			if(s2.contains(SERVICEINSTANCE_VID_SECONDDOT1Q))
			{
				String[] v = s2.split(SERVICEINSTANCE_VID_SECONDDOT1Q);
				if(v.length > 0 && !v[0].trim().isEmpty())
					list.add(v[0].trim());
				
				if(v.length > 1 && !v[1].trim().isEmpty())
					list.add(v[1].trim());
			}
			else if(!s2.trim().isEmpty())
				list.add(s2);
		}
		else
			list.add(vid);
		
		return list;
	}
	
	private static List<String> matchFormat(String vid) {
		List<String> vlanids = new ArrayList<String>();
		if(vid == null || vid.isEmpty())
			return vlanids;
		try
		{
			if(vid.contains(","))
			{
				String[] vlanIds = vid.split(",");
				for (int i = 0; i < vlanIds.length; i++)
				{
					String vlanId = vlanIds[i].trim();
					if(vlanId != null && !vlanId.isEmpty())
					{
						List<String> vidRanges = getVIDRange(vlanId);
						if(vidRanges.size() > 0)
							vlanids.addAll(vidRanges);
					}
				}
			}
			else
			{
				List<String> vidRanges = getVIDRange(vid);
				if(vidRanges.size() > 0)
					vlanids.addAll(getVIDRange(vid));
			}
		}
		catch(NumberFormatException e)
		{
			log.error(UcmdbI18nManager.getTextParam("exception.vlan.idsTrunk.number.commas", vid));
		}
		catch(Exception e)
		{
			log.error(e.getMessage());
		}
		
		return vlanids;
	}
	
	private static List<String> getVIDRange(String vid) {
		List<String> vlanids = new ArrayList<String>();
		// int max = 4094;
		if(vid.contains("-"))
		{
			String[] vlanTab = vid.split("-");
			if(vlanTab.length > 1)
			{
				int from = Integer.valueOf(vlanTab[0]);
				int to = Integer.valueOf(vlanTab[1]);
				if(to < from)
				{
					int s = from;
					from = to;
					to = s;
				}
				
				for (int i = from; i <= to; i++)
					vlanids.add(i + "");
			}
			else
			{
				Integer.parseInt(vid);
				vlanids.add(vid);
			}
		}
		else
		{
			Integer.parseInt(vid);
			vlanids.add(vid);
		}
		
		return vlanids;
	}
	
	/*private static List<String> matchFormat(String vid) {
		Pattern pattern = Pattern.compile("(?i)(((\\d+)(-(\\d*)){0,1}),{0,1})");
		Matcher vlanMatcher = pattern.matcher(vid.trim());
		
		if(!vlanMatcher.find())
			return null;
		
		List<String> bdiList = new ArrayList<String>();
		
		while (vlanMatcher.find())
		{
			if(vlanMatcher.group(5) == null)
			{
				bdiList.add(vlanMatcher.group(3));
			}
			else
			{
				for (int i = Integer.parseInt(vlanMatcher.group(3)); i <= Integer.parseInt(vlanMatcher.group(5)); i++)
				{
					bdiList.add(String.valueOf(i).trim());
				}
			}
		}
		return bdiList;
	}*/
	
	public static List<String> getVlanIdsFomVID(String vid, boolean fromEncapsulation) {
		if(!fromEncapsulation || vid == null || vid.trim().isEmpty())
			return null;
		
		List<String> result = new ArrayList<String>();
		
		List<String> vlanids = splitVID(vid);
		if(vlanids != null)
			for (String vlanId : vlanids)
			{
				List<String> vlanIds = matchFormat(vlanId);
				
				if(vlanids != null && vlanids.size() > 0)
					result.addAll(vlanIds);
			}
		
		return result;
	}
}