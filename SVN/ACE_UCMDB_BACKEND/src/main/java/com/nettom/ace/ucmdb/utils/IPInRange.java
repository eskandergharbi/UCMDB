package com.nettom.ace.ucmdb.utils;

import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;

public class IPInRange {
	private static final String classA = "A";
	private static final String classB = "B";
	private static final String classC = "C";
	private static final String classAMask ="255.0.0.0";
	private static final String classBMask ="255.255.0.0";
	private static final String classCMask ="255.255.255.0";
	private static final String bigIPA = "127.255.255.255";
	private static final String minIPB = "128.0.0.0";
	private static final String bigIPB = "191.255.255.255";
	private static final String minIPC = "192.0.0.0";
	
	public Boolean isInRange(String ipFrom,String ipTo, String ipSearch){
		Boolean result = false;
		String classFrom = getClass(ipFrom);
		String classTo = getClass(ipTo);
		String classSearch = getClass(ipSearch);
		if(classFrom == null || classTo == null || classSearch == null)
			return false;
		int fromValue = getIntFromIP(ipFrom, classFrom);
		int toValue = getIntFromIP(ipTo, classTo);
		int searchValue = getIntFromIP(ipSearch, classSearch);
		int bigAValue = getIntFromIP(bigIPA, classA);
		int minBValue = getIntFromIP(minIPB, classB);
		int bigBValue = getIntFromIP(bigIPB, classB);
		int minCValue = getIntFromIP(minIPC, classC);
		if(classFrom.equals(classTo)){
			if(!classSearch.equals(classFrom))
				result = false;
			else
				result = isBetween(fromValue, toValue, searchValue);
				
		}
		else{
			if(classFrom.equals(classA)&& classTo.equals(classB)){
				if(classSearch.equals(classC))
						result = false;
				else{
					boolean inA = isBetween(fromValue, bigAValue, searchValue);
					boolean inB = isBetween(minBValue, toValue, searchValue);
					if(inA || inB)
						result = true;
					else
						result = false;
				}		
			}
			else if(classFrom.equals(classB)&& classTo.equals(classC)){
				if(classSearch.equals(classA))
					result = false;
				else{
					boolean inB = isBetween(fromValue,bigBValue,searchValue);
					boolean inC = isBetween(minCValue,toValue,searchValue);
					if(inB || inC)
						result = true;
					else
						result = false;
				}
			}
			else if(classFrom.equals(classA)&& classTo.equals(classC)){
				if(classSearch.equals(classB))
					result = true;
				else{
					boolean inA = isBetween(fromValue,bigAValue,searchValue);
					boolean inC = isBetween(minCValue,toValue,searchValue);
					if(inA || inC)
						result = true;
					else
						result = false;
				}
			}
			
		}
		return result;
	}
	
	private String getClass(String ip){
		int[] comp = splitIp(ip);
		if(comp!= null){
			if(0 <= comp[0] && comp[0] <= 127)
				return classA;
			else if(128 <= comp[0] && comp[0] <= 191)
				return classB;
			else if(192 <= comp[0] && comp[0] <= 255)
				return classC;
		}
		return null;
	}
	
	private int[] splitIp(String ip){
		String[] comp = ip.split("\\.");
		if(comp.length != 4)
			return null;
		int[] compInt = new int[4];
		compInt[0] = Integer.parseInt(comp[0]);
		compInt[1] = Integer.parseInt(comp[1]);
		compInt[2] = Integer.parseInt(comp[2]);
		compInt[3] = Integer.parseInt(comp[3]);
		return compInt;
	}
	
	private int getIntFromIP(String ip,String classOfIP){
		int value = Integer.MAX_VALUE;
		if(classOfIP != null){
			if(classOfIP.equals(classA))
				value = getInteger(ip, classAMask);
			else if(classOfIP.equals(classB))
				value = getInteger(ip, classBMask);
			else if(classOfIP.equals(classC))
				value = getInteger(ip, classCMask);
		}
		return value;
	}
	
	private int getInteger(String ip,String mask){
		IPSubnetUtils ipSubnet = new IPSubnetUtils(ip, mask);
		int ipInt = ipSubnet.getInfo().asInteger(ip);
		return ipInt;
	}
	
	private Boolean isBetween(int from, int to,int search){
		if(from <=search && search <= to)
			return true;
		else 
			return false;
	}
}
