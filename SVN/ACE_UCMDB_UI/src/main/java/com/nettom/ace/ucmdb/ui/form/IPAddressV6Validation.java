package com.nettom.ace.ucmdb.ui.form;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

import org.apache.commons.validator.routines.InetAddressValidator;

import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;

public class IPAddressV6Validation {


	public static boolean validateIpAndPrefix(String ipAddress, Integer prefix, boolean isVirtualInterface,
			boolean isIpam) throws Exception {

		String errorMessage = "";

		if ((ipAddress == null || ipAddress.trim().isEmpty()))
			return true;

		if (!validateAddressFormat(ipAddress) && !ipAddress.equals("")) {
			errorMessage += "\n" + UcmdbI18NProvider.getTranslation("exception.ipaddress.wrongFormat", ipAddress);
			throw new Exception(errorMessage);
		}
		
		if(prefix == null)
		{
			errorMessage += "\n" + UcmdbI18NProvider.getTranslation("exception.prefix.wrongentry");
			throw new Exception(errorMessage);
		}
		
		if(prefix < 0 || prefix > 128)
		{
			errorMessage += "\n IP V6 Prefix must be between 0 and 128";
			throw new Exception(errorMessage);

		}

		if (errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);

	}
	
	
	public static boolean validateIpAndPrefix(String ipAddress, String prefix, boolean isVirtualInterface, boolean isIpam) throws Exception {

		String errorMessage = "";
		
		if(ipAddress == null || ipAddress.trim().isEmpty())
			return true;
		
		
		if(!validateAddressFormat(ipAddress) &&  !ipAddress.equals(""))
		{
			errorMessage += "\n" + UcmdbI18NProvider.getTranslation("exception.ipaddress.wrongFormat", ipAddress);
			throw new Exception(errorMessage);
		}
	
		if(prefix == null)
		{
			errorMessage += "\n" + UcmdbI18NProvider.getTranslation("exception.prefix.wrongentry");
			throw new Exception(errorMessage);
		}
		
		try
		{
			Integer prefixValue = Integer.valueOf(prefix);
			
			if(prefixValue < 0 || prefixValue > 128)
			{
				errorMessage += "\n IP V6 Prefix must be between 0 and 128";
				throw new Exception(errorMessage);
			}
			
		}
		catch(Exception e)
		{
			errorMessage += "\n Invalid IP V6 Prefix";
			throw new Exception(errorMessage);
		}
		
		if(errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	
	}
	
	public static boolean validateIpAndPrefix(String ipAddress, Integer prefix, boolean isVirtualInterface) throws Exception {
		return validateIpAndPrefix(ipAddress, prefix, isVirtualInterface, false);
	}

	public static boolean validateIpDataV6(String ipAddress, Integer prefix, String gatewayAddress, boolean isVirtualInterface)
			throws Exception {
		String errorMessage = "";
		
		validateIpAndPrefix(ipAddress, prefix, isVirtualInterface);
			
		if(gatewayAddress != null && !gatewayAddress.trim().isEmpty()){
			if(!validateAddressFormat(gatewayAddress))
			{
				throw new Exception(UcmdbI18NProvider.getTranslation("exception.gateway.wrongFormat", gatewayAddress));
			}
			if(ipAddress.equals(gatewayAddress))
			{
				throw new Exception( UcmdbI18NProvider.getTranslation("exception.ipandGateway.couldntbe.same"));
			}
		}
		
		if(errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	
	}



	public static boolean validateAddressFormat(String strAddress) {
		return InetAddressValidator.getInstance().isValidInet6Address(strAddress);
	}
		
	public static boolean isLinkLocalAddress(String strAddress){
		
		InetAddress inetAdd;
		try {
			inetAdd = InetAddress.getByName(strAddress);
		} catch (UnknownHostException e) {
			return false;
		}
		return inetAdd.isLinkLocalAddress();
	
	}
	public static boolean validateIp(String ipAddress, Integer prefix, String gatewayAddress, boolean isVirtualInterface) throws Exception {
		String errorMessage = "";
		try{
			validateIpAndPrefix(ipAddress, prefix, isVirtualInterface);
		}
		catch(Exception e){
			errorMessage = e.getMessage();
			throw new Exception(errorMessage);
		}
		if(ipAddress!=null && ipAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000") && prefix!=null  && gatewayAddress!=null && gatewayAddress.equals("0000:0000:0000:0000:0000:0000:0000:0000"))
			return true;
		if(ipAddress!=null && prefix!= null && gatewayAddress != null && !gatewayAddress.trim().isEmpty()){
			if(!validateAddressFormat(gatewayAddress))
			{
				errorMessage += "\n" + UcmdbI18NProvider.getTranslation("exception.gateway.wrongFormat", gatewayAddress);
				throw new Exception(errorMessage);
			}
			if(ipAddress.equals(gatewayAddress))
			{
				errorMessage += "\n" + UcmdbI18NProvider.getTranslation("exception.ipandGateway.couldntbe.same");
				throw new Exception(errorMessage);
			}
			
			
			
		}
		if(errorMessage.isEmpty())
			return true;
		else
			throw new Exception(errorMessage);
	}
	
	public static boolean equalsAndValid(String ip1, String ip2) {
		Inet6Address inet1 = null, inet2= null;
		
		try {
			inet1 = (Inet6Address)InetAddress.getByName(ip1);
			inet2 = (Inet6Address)InetAddress.getByName(ip2);
		} catch (UnknownHostException e) {
			return false;
		}
		
		return inet1 != null && inet2 != null && inet1.getHostAddress().equals(inet1.getHostAddress());

	}

	
}
