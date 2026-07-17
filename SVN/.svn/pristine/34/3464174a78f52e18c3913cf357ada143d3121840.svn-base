package com.nettom.ace.ucmdb.utils;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.dto.LightIpData;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPType;
import com.nettom.ace.ucmdb.domain.model.preferences.NepGeneralPreferences;
import com.nettom.ace.ucmdb.domain.model.utils.Pair;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;

public class IpUtils {
	private static final Log log = LogFactory.getLog(IpUtils.class);
	private static final String separator = "\\,";


	public static Map<String, IPType> getIPsType(List<LightIpData> ips,NepGeneralPreferences ipPrivateRange,NepGeneralPreferences publicIpMask,NepGeneralPreferences publicIncludedRange){

		if(ips==null ||ips.isEmpty())
			return new HashMap<>();

		Map<String, IPType> results = new HashMap<>();

		Set<String>publicMasks= new HashSet<>();
		Set<Pair>includedRanges = new HashSet<>();
		Set<Pair>excludedRanges = new HashSet<>();

		String publicIpMasks="";
		String includedRangeText="";
		String excludedRangeText="";
		

		if(publicIpMask!=null && publicIpMask.getPreferencesValue()!=null)
			publicIpMasks = publicIpMask.getPreferencesValue().trim();
		
		if(publicIncludedRange!=null && publicIncludedRange.getPreferencesValue() != null)
			includedRangeText = publicIncludedRange.getPreferencesValue().trim();
		
		if(ipPrivateRange!=null && ipPrivateRange.getPreferencesValue() != null)
			excludedRangeText = ipPrivateRange.getPreferencesValue().trim();

		/* Public IP Mask */
		if(!publicIpMasks.isEmpty())
			fillPublicIpMasksSet(publicMasks, publicIpMasks);
		else
			log.info("Public IP Masks text is empty");
		
		if(publicMasks.isEmpty())
			log.info("Public IP Masks Set is empty");
		
		
		/* Public IP Range */
		if(!includedRangeText.isEmpty())
			fillRangeDetailsSet(includedRanges, includedRangeText);
		else
			log.info("IP Range text is empty");
		
		if(includedRanges.isEmpty())
			log.info("Public IP Range Set is empty");
		

		/* Private IP Range */
		if(!excludedRangeText.isEmpty())
			fillRangeDetailsSet(excludedRanges, excludedRangeText);
		else
			log.info("Private IP Range text is empty");
		
		if(excludedRanges.isEmpty())
			log.info("Private IP Range Set is empty");
		
		
		
		for (LightIpData ip : ips)
		{
			IPType ipType = deduceIpType(excludedRanges,publicMasks, ip,includedRanges);				
			results.put(ip.getIpAddress(), ipType);
		}

		return results;

	}
	

	private static IPType deduceIpType(Set<Pair> ranges, Set<String> publicMasks, LightIpData ip, Set<Pair> publicIncludedRanges) {
		
		IPType ipType = IPType.Public;	
		ipType = checkPublicMask(publicMasks, ip, ipType);	
		
		if(IPType.Public.equals(ipType))
			ipType = checkIncludedRange(ip, publicIncludedRanges, ipType);	
		
		if(IPType.Public.equals(ipType))
			ipType = checkExcludedRange(ranges, ip, ipType);
		
		return ipType;
	}


	private static IPType checkPublicMask(Set<String> publicMasks, LightIpData ip, IPType ipType) {
		if(!publicMasks.isEmpty() && !publicMasks.contains(ip.getMask()))
			ipType = IPType.Private;
		return ipType;
	}

	private static IPType checkIncludedRange(LightIpData ip, Set<Pair> publicIncludedRanges, IPType ipType) {
		if(!publicIncludedRanges.isEmpty()){
			Boolean inRange=false;
			for(Pair range:publicIncludedRanges){
				try{
					if(isInRange(ip.getIpAddress(), range)){
						inRange = true;
						break;
					}
				}
				catch(Exception ex)
				{
					log.error("Public IP Range: "+ex.getMessage(), ex);
				}
			}

			if(!inRange)
				ipType = IPType.Private;
		}
		return ipType;
	}

	private static IPType checkExcludedRange(Set<Pair> ranges, LightIpData ip, IPType ipType) {
		for(Pair range:ranges){
			try{
				if(isInRange(ip.getIpAddress(), range)){
					ipType = IPType.Private;
					break;
				}
			}
			catch(Exception ex)
			{
				log.error("Private IP Range: "+ex.getMessage(), ex);
			}
		}

		return ipType;
	}


	private static void fillRangeDetailsSet(Set<Pair> ranges, String privateIpText) {
		try
		{
			List<String> vals = new ArrayList<>();
			String[] commaV = privateIpText.split(separator);
			if(commaV.length > 0)
			{
				for (String val : commaV)
				{
					vals.add(val);
				}
			}
			else
			{
				vals.add(privateIpText);
			}

			for (String val : vals)
			{
				String[] range = val.split("\\-");
				if(range.length != 2)
				{
					log.warn("Private IP - wrong range format: " + val);
					continue;
				}

				String ip1 = range[0], ip2 = range[1];
				if(!IPAddressValidation.validateAddressFormat(ip1.trim()))
				{
					log.warn("IpRangeExclusion - wrong ip format: " + ip1);
					continue;
				}

				if(!IPAddressValidation.validateAddressFormat(ip2.trim()))
				{
					log.warn("IpRangeExclusion - wrong ip format: " + ip2);
					continue;
				}

				ranges.add(new Pair(ip1, ip2));
			}
		}
		catch(Exception ex)
		{
			log.warn("Private IP Range: preparing IPs...", ex);
		}
	}

	private static void fillPublicIpMasksSet(Set<String> publicMasks, String publicIpMasks) {
		try{
			String[] masks = publicIpMasks.split(separator);
			for(String mask: masks){
				try{
					String maskAsIp = IPSubnetUtils.getInterfaceSubnetByDigit(mask);
					if(maskAsIp!=null && !maskAsIp.isEmpty())
						publicMasks.add(maskAsIp);
					else
						log.error("Public Ip mask <"+mask+"> is wrong  ");

				}
				catch(Exception e){
					log.error("Public Ip mask wrong format >> "+e.getMessage(),e);
				}
			}
			
		}
		catch(Exception e){
			log.error("Error while getting public ip masks"+e.getMessage(),e);
		}
	}
	

	private static Boolean isInRange(String ip, Pair range) throws Exception {
		
		String ip1 = (String) range.getFst(), ip2 = (String) range.getSnd();
		long fromIp = new IPSubnetUtils().ipToLong(InetAddress.getByName(ip1));
		long toIp = new IPSubnetUtils().ipToLong(InetAddress.getByName(ip2));
		long ipToCheck = new IPSubnetUtils().ipToLong(InetAddress.getByName(ip));

		return ipToCheck >= fromIp && ipToCheck <= toIp;
	}

	public static String generateNsap(String routerId, String areaId, String selId) throws Exception {
	    if (areaId == null || areaId.isEmpty()) {
	        throw new Exception("First field of NSAP should be set prior to NSAP generation!");
	    }

	    StringBuilder nsap = new StringBuilder();
	    nsap.append(String.format("%02d", Integer.parseInt(areaId)));

	    if (selId != null && !selId.isEmpty()) {
	        nsap.append(".").append(String.format("%04d", Integer.parseInt(selId)));
	    }

	    if (routerId != null && IPAddressValidation.validateAddressFormat(routerId)) {
	        byte[] ipBytes = InetAddress.getByName(routerId).getAddress();
	        StringBuilder convertedIp = new StringBuilder();
	        for (byte b : ipBytes) {
	            // Java bytes are signed; mask with 0xFF to get 0-255
	            convertedIp.append(String.format("%03d", b & 0xFF));
	        }
	        // Split every 4 digits and append with dots
	        for (int i = 0; i < convertedIp.length(); i += 4) {
	            int end = Math.min(i + 4, convertedIp.length());
	            nsap.append(".").append(convertedIp.substring(i, end));
	        }
	    } else {
	        throw new Exception("Could not generate NSAP: Router ID is not IP formatted: " + routerId);
	    }

	    return nsap.toString();
	}

}
