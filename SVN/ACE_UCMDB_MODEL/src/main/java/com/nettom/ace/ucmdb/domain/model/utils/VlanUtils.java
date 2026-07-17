package com.nettom.ace.ucmdb.domain.model.utils;

import java.util.Iterator;
import java.util.TreeSet;

public class VlanUtils {
	
	public static void validateVlanIdsSetTrunk(String vlanIdsTrunk) throws Exception {
		
		if(vlanIdsTrunk == null || vlanIdsTrunk.isEmpty())
			return;
		try
		{
			if(vlanIdsTrunk.contains(","))
			{
				String[] vlanIds = vlanIdsTrunk.split(",");
				for (int i = 0; i < vlanIds.length; i++)
				{
					String vlanId = vlanIds[i].trim();
					if(vlanId != null && !vlanId.isEmpty())
						checkVlanIdTrunkRange(vlanId);
				}
			}
			else
			{
				checkVlanIdTrunkRange(vlanIdsTrunk);
			}
		}
		catch(NumberFormatException e)
		{
			throw new Exception("[VLAN IDs " + vlanIdsTrunk + "] wrong format: \nValue must be numbers between 1 and 4095 and/or ranges separated by commas.\n For example: 1,4,5-12,159");
		}
		catch(Exception e)
		{
			throw new Exception(e.getMessage());
		}
	}
	
	private static void checkVlanIdTrunkRange(String vlanIdsTrunk) throws Exception {
		
		Integer min = null;
		Integer max = null;
		
		if(vlanIdsTrunk.contains("-"))
		{
			String[] vlanIds = vlanIdsTrunk.split("-");
			for (int i = 0; i < vlanIds.length; i++)
			{
				String vlanId = vlanIds[i].trim();
				if(vlanId != null && !vlanId.isEmpty())
				{
					int value = Integer.parseInt(vlanId);
					if(i == 0)
						min = value;
					else if(i == vlanIds.length - 1)
						max = value;
				}
			}
			
			if(min == null || max == null || min.intValue() > max.intValue() || min.intValue() < 1 || max.intValue() > 4095)
				throw new Exception("[VLAN IDs " + vlanIdsTrunk + "] wrong format: \nValue must be numbers between 1 and 4095 and/or ranges separated by commas.\n For example: 1,4,5-12,159");
		}
		else
		{
			int value = Integer.parseInt(vlanIdsTrunk);
			
			if(value < 1 || value > 4095)
				throw new Exception("[VLAN ID " + vlanIdsTrunk + "] wrong format: \nValue must be numbers between 1 and 4095 and/or ranges separated by commas.\n For example: 1,4,5-12,159");
		}
	}
	
	public static String updateVlans(String vlansToRemoveStr, String vlansToAddStr, String intrefaceVlanid, String vlanTrunk) {
		
		TreeSet<Integer> currentVlans = getInterfacesVlans(intrefaceVlanid, vlanTrunk);
		TreeSet<Integer> vlansToRemove = getInterfacesVlans(null, vlansToRemoveStr);
		TreeSet<Integer> vlansToAdd = getInterfacesVlans(null, vlansToAddStr);
		
		currentVlans.removeAll(vlansToRemove);
		currentVlans.addAll(vlansToAdd);
		
		return convertVlansToTrunkFormat(currentVlans);
	}
	
	public static String convertVlansToTrunkFormat(TreeSet<Integer> currentVlans) {

		StringBuffer sb = new StringBuffer();
		
		if(!currentVlans.isEmpty())
		{
			Iterator<Integer> it = currentVlans.iterator();
			
			int val1 = it.next(), val2, seqVal2 = -1;
			
			sb.append(val1);
			
			while(it.hasNext())
			{
				val2 = it.next();
				
				if(val2 == (val1 + 1))
				{
					seqVal2 = val2;
				}
				else
				{
					if(seqVal2 != -1)
					{
						sb.append("-").append(seqVal2);
						seqVal2 = -1;
					}
					
					sb.append(",").append(val2);
				}
				
				val1 = val2;
			}
			
			if(seqVal2 != -1)
			{
				sb.append("-").append(seqVal2);
				seqVal2 = -1;
			}
			
		}
		
		return sb.toString();
	}
	
	public static TreeSet<Integer> getInterfacesVlans(String intrefaceVlanid, String vlanTrunk) {
		
		TreeSet<Integer> vlans = new TreeSet<Integer>();
		
		if(intrefaceVlanid != null && !intrefaceVlanid.isEmpty())
		{
			Integer vlan = getInt(intrefaceVlanid);
			if(vlan != null)
				vlans.add(vlan);
			
		}
		else if(vlanTrunk != null && !vlanTrunk.isEmpty())
		{
			for (String s : vlanTrunk.split(","))
			{
				if(s.contains("-"))
				{
					String[] range = s.split("-");
					if(range.length == 2)
					{
						String s1 = range[0];
						String s2 = range[1];
						
						Integer min = getInt(s1);
						Integer max = getInt(s2);
						
						if(min != null && max != null && min <= max)
						{
							for (int vlan = min; vlan <= max; vlan++)
								vlans.add(vlan);
						}
					}
				}
				else
				{
					Integer vlan = getInt(s);
					if(vlan != null)
						vlans.add(vlan);
				}
			}
		}
		
		return vlans;
	}
	
	private static Integer getInt(String s) {
		try
		{
			return Integer.parseInt(s);
		}
		catch(NumberFormatException e)
		{
			return null;
		}
	}
}


