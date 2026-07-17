package com.nettom.ace.ucmdb.utils;

import java.util.regex.Pattern;

import com.nettom.ace.ucmdb.config.UcmdbI18nManager;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;

public class IPAddressValidation {
	
	public static boolean validateIpAndMask(String ipAddress, String subNetMask, boolean isVirtualInterface, boolean isIpam) throws Exception {
		return validateIpAndMask(true, ipAddress, subNetMask, isVirtualInterface, isIpam);
	}
	
	public static boolean validateIpAndMask(boolean validateIPRange, String ipAddress, String subNetMask, boolean isVirtualInterface, boolean isIpam) throws Exception {
		if((ipAddress == null || ipAddress.trim().isEmpty()) && (subNetMask == null || subNetMask.trim().isEmpty()))
			return true;
		
		if(ipAddress != null && ipAddress.equals("0.0.0.0") && subNetMask != null && subNetMask.equals("0.0.0.0"))
			return true;
		String errorMessage = "";
		if(ipAddress == null || ipAddress.trim().isEmpty())
		{
			errorMessage += UcmdbI18nManager.getText("exception.subnetmask.wrongentry");
		}
		else
		{
			if(!validateAddressFormat(ipAddress))
			{
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress);
				throw new Exception(errorMessage);
			}
			
			else if(ipAddress.equals("127.0.0.1"))
			{
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.couldnt.beused");
				throw new Exception(errorMessage);
			}
		}
		
		if(subNetMask == null || subNetMask.trim().isEmpty())
		{
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.subnetmask.wrongentry");
			throw new Exception(errorMessage);
		}
		else
		{
			if(!validateAddressFormat(subNetMask))
			{
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.subnetMask.wrongFormat", subNetMask);
				throw new Exception(errorMessage);
			}
			
			if(subNetMask.equalsIgnoreCase("255.255.255.255") && !isVirtualInterface)
			{
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.subnetmask.available");
				throw new Exception(errorMessage);
			}
			
			if(subNetMask.equalsIgnoreCase("0.0.0.0"))
			{
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.lowest.subnetmask");
				throw new Exception(errorMessage);
			}
			
			if(ipAddress != null && subNetMask != null)
			{
				IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(ipAddress, subNetMask);
				if(!ipSubnetUtils.getErrorMessage().equalsIgnoreCase("ok") && ipSubnetUtils.getErrorMessage().length() > 2)
				{
					if(!(ipSubnetUtils.getErrorMessage().equals("Value out of range: [32]") && isVirtualInterface))
					{
						errorMessage += "\n" + ipSubnetUtils.getErrorMessage();
						throw new Exception(errorMessage);
					}
				}
				if(validateIPRange && (!isIpam && (ipSubnetUtils.getInfo().isNetworkAddress() || ipSubnetUtils.getInfo().isBroadcastAddress()))&& !subNetMask.equalsIgnoreCase("255.255.255.254"))
				{
					errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipData.validrange", ipSubnetUtils.getInfo().getLowAddress(), ipSubnetUtils.getInfo().getHighAddress());
					throw new Exception(errorMessage);
				}
			}
		}
		if(errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}
	
	public static boolean validateIpAndMask(String ipAddress, String subNetMask, boolean isVirtualInterface) throws Exception {
		return validateIpAndMask(ipAddress, subNetMask, isVirtualInterface, false);
	}
	
	public static boolean validateIpData(String ipAddress, String subNetMask, String gatewayAddress, boolean isVirtualInterface) throws Exception {
		return validateIpData(ipAddress, subNetMask, gatewayAddress, isVirtualInterface, true);
	}
	
	public static boolean validateIpData(String ipAddress, String subNetMask, String gatewayAddress, boolean isVirtualInterface, boolean validateIPRange) throws Exception {
		String errorMessage = "";
		try{
			validateIpAndMask(validateIPRange, ipAddress, subNetMask, isVirtualInterface, false);
		}
		catch(Exception e){
			errorMessage = e.getMessage();
			throw new Exception(errorMessage);
		}
		if(ipAddress!=null && ipAddress.equals("0.0.0.0") && subNetMask!=null && subNetMask.equals("0.0.0.0") && gatewayAddress!=null && gatewayAddress.equals("0.0.0.0"))
			return true;
		if(ipAddress!=null && subNetMask!= null && gatewayAddress != null && !gatewayAddress.trim().isEmpty()){
			if(!validateAddressFormat(gatewayAddress))
			{
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.gateway.wrongFormat", gatewayAddress);
				throw new Exception(errorMessage);
			}
			if(ipAddress.equals(gatewayAddress))
			{
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.ipandGateway.couldntbe.same");
				throw new Exception(errorMessage);
			}
			
			IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(ipAddress, subNetMask);
			IPSubnetUtils ipSubnetUtils4GW = new IPSubnetUtils(gatewayAddress, subNetMask);
			
			if(!ipSubnetUtils4GW.getErrorMessage().equalsIgnoreCase("ok") && ipSubnetUtils4GW.getErrorMessage().length() > 2)
			{
				errorMessage += "\n" + ipSubnetUtils4GW.getErrorMessage();
				throw new Exception(errorMessage);
			}
			if(validateIPRange) {
				if(!ipSubnetUtils4GW.getInfo().getNetworkAddress().equals(ipSubnetUtils.getInfo().getNetworkAddress()) || !ipSubnetUtils.getInfo().isInRange(gatewayAddress))
				{
					errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.gateway.validrange", ipSubnetUtils.getInfo().getLowAddress(), ipSubnetUtils.getInfo().getHighAddress());
					throw new Exception(errorMessage);
				}
				else
				{
					if(ipSubnetUtils4GW.getInfo().isNetworkAddress() || ipSubnetUtils4GW.getInfo().isBroadcastAddress())
					{
						errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipData.validrange", ipSubnetUtils.getInfo().getLowAddress(), ipSubnetUtils.getInfo().getHighAddress());
						throw new Exception(errorMessage);
					}
				}
			}
		}
		if(errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}
	
	private static String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private static Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");
	
	public static boolean validateAddressFormat(String strAddress) {
		return ipPattern.matcher(strAddress).matches();
	} 
	
	public static boolean validateNetworkIpAndMask(String ipAddress, String subNetMask, boolean isStaticRoute) throws Exception {
		String errorMessage = "";
		if(ipAddress==null && subNetMask==null)
			return false;
		if(ipAddress == null)
		{
			errorMessage = UcmdbI18nManager.getText("exception.ipaddress.wrongentry");
		}
		else {
			if(!validateAddressFormat(ipAddress))
			{
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipaddress.wrongFormat", ipAddress);
			}
			if(ipAddress.equals("127.0.0.1"))
			{
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.couldnt.beused");
			}
		}
		
		if(subNetMask == null)
		{
			errorMessage += "\n" + UcmdbI18nManager.getText("exception.subnetmask.wrongentry");
		}
		else{
			if(!validateAddressFormat(subNetMask))
			{
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.subnetMask.wrongFormat", subNetMask);
			}
			
			if(!isStaticRoute && subNetMask.equalsIgnoreCase("255.255.255.255"))
			{
				errorMessage += "\n" + UcmdbI18nManager.getText("exception.subnetmask.available");
			}
			
			IPSubnetUtils ipSubnetUtils = new IPSubnetUtils(ipAddress, subNetMask);
			if(!ipSubnetUtils.getErrorMessage().equalsIgnoreCase("ok") && ipSubnetUtils.getErrorMessage().length() > 2)
			{
				if(!(ipSubnetUtils.getErrorMessage().equals("Value out of range: [32]") && isStaticRoute))
					errorMessage += "\n" + ipSubnetUtils.getErrorMessage();
			}
			if(!ipSubnetUtils.getInfo().isNetworkAddress() &&  !isStaticRoute) 
			{
				errorMessage += "\n" + UcmdbI18nManager.getTextParam("exception.ipData.invalidNetworkIp", ipAddress, subNetMask);
			}
		}
		
		if(errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}
	
	public boolean inSameRange(String node1IpAddr, String node1Mask, String node2IpAddr) throws Exception {
		if(node1IpAddr == null || node1IpAddr.isEmpty() || node2IpAddr == null || node2IpAddr.isEmpty())
		{
			throw new Exception(UcmdbI18nManager.getText("exception.ipAddress.notNull"));
		}
		
		if(node1Mask == null || node1Mask.isEmpty())
		{
			throw new Exception(UcmdbI18nManager.getText("ucmdb.exception.mask.notNull"));
		}
		
		IPInRange ipInRange = new IPInRange();
		IPSubnetUtils interface1IpUtils = new IPSubnetUtils(node1IpAddr, node1Mask);
		String networkAddr = interface1IpUtils.getInfo().getNetworkAddress();
		String broadCatAddr = interface1IpUtils.getInfo().getBroadcastAddress();
		
		return ipInRange.isInRange(networkAddr, broadCatAddr, node2IpAddr);
	}
}
