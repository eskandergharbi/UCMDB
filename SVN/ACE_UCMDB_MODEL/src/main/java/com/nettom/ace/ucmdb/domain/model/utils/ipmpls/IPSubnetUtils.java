package com.nettom.ace.ucmdb.domain.model.utils.ipmpls;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IPSubnetUtils {
	

	private static class IPAddressMatcher {
		int iteratorIndex;
		String address;
		boolean acceptSwitch;
		
		public IPAddressMatcher(String address, boolean acceptSwitch) {
			reinit(address, acceptSwitch);
		}
		
		public IPAddressMatcher reinit(String address, boolean acceptSwitch) {
			iteratorIndex = 0;
			this.address = address;
			this.acceptSwitch = acceptSwitch;
			return this;
		}
		
		int next() {
			int res = 0;
			char ch = 0;
			while(iteratorIndex < address.length()) {
				ch = address.charAt(iteratorIndex);
				if(ch == '.' || ch == '/')
					break;
				int digit = ch - '0';
				if(digit > 9 || digit < 0) {
					iteratorIndex = address.length();
					return -1;
				}
				res = 10*res + digit;
				iteratorIndex++;
			}
			if(ch != '/')
				iteratorIndex++;
			return res;
		}
		
		boolean hasNext() {
			if(iteratorIndex >= address.length())
				return false;
			
			if(address.charAt(iteratorIndex) == '/' && acceptSwitch)
				return false;

			return true;
		}

		public int getSwitch() {
			int res = 0;
			char ch = 0;
			int p = 1;
			for(int index = address.length() - 1; index > 0; index--) {
				ch = address.charAt(index);
				if(ch == '/')
					return res;
				int digit = ch - '0';
				if(digit > 9 || digit < 0) {
					return -1;
				}
				res += p*digit;
				p = p * 10;
			}
			return -1;
		}
		
	};
	
	private static final int NBITS = 32;
	
	private static Map<String, Integer> subnetByDigit = new HashMap<String, Integer>();
	private static Map<String, String> subnetByDigitStrings = new HashMap<String, String>();
	private static Map<String, Long> nbOfIpsBySubnet = new HashMap<String, Long>();
	private static Map<String, Long> nbOfIpsByDigit = new HashMap<String, Long>();
	
	static {
		
		subnetByDigit.put("255.255.255.255", 32);
		subnetByDigit.put("255.255.255.254", 31);
		subnetByDigit.put("255.255.255.252", 30);
		subnetByDigit.put("255.255.255.248", 29);
		subnetByDigit.put("255.255.255.240", 28);
		subnetByDigit.put("255.255.255.224", 27);
		subnetByDigit.put("255.255.255.192", 26);
		subnetByDigit.put("255.255.255.128", 25);
		subnetByDigit.put("255.255.255.0", 24);
		subnetByDigit.put("255.255.254.0", 23);
		subnetByDigit.put("255.255.252.0", 22);
		subnetByDigit.put("255.255.248.0", 21);
		subnetByDigit.put("255.255.240.0", 20);
		subnetByDigit.put("255.255.224.0", 19);
		subnetByDigit.put("255.255.192.0", 18);
		subnetByDigit.put("255.255.128.0", 17);
		subnetByDigit.put("255.255.0.0", 16);
		subnetByDigit.put("255.254.0.0", 15);
		subnetByDigit.put("255.252.0.0", 14);
		subnetByDigit.put("255.248.0.0", 13);
		subnetByDigit.put("255.240.0.0", 12);
		subnetByDigit.put("255.224.0.0", 11);
		subnetByDigit.put("255.192.0.0", 10);
		subnetByDigit.put("255.128.0.0", 9);
		subnetByDigit.put("255.0.0.0", 8);
		subnetByDigit.put("254.0.0.0", 7);
		subnetByDigit.put("252.0.0.0", 6);
		subnetByDigit.put("248.0.0.0", 5);
		subnetByDigit.put("240.0.0.0", 4);
		subnetByDigit.put("224.0.0.0", 3);
		subnetByDigit.put("192.0.0.0", 2);
		subnetByDigit.put("128.0.0.0", 1);
		subnetByDigit.put("0.0.0.0", 0);
		
		for(String key : subnetByDigit.keySet()) {
			subnetByDigitStrings.put(subnetByDigit.get(key).toString(), key);
		}
		
		nbOfIpsBySubnet.put("255.255.255.255", 1l);
		nbOfIpsBySubnet.put("255.255.255.254", 2l);
		nbOfIpsBySubnet.put("255.255.255.252", 4l);
		nbOfIpsBySubnet.put("255.255.255.248", 8l);
		nbOfIpsBySubnet.put("255.255.255.240", 16l);
		nbOfIpsBySubnet.put("255.255.255.224", 32l);
		nbOfIpsBySubnet.put("255.255.255.192", 64l);
		nbOfIpsBySubnet.put("255.255.255.128", 128l);
		nbOfIpsBySubnet.put("255.255.255.0", 256l);
		nbOfIpsBySubnet.put("255.255.254.0", 512l);
		nbOfIpsBySubnet.put("255.255.252.0", 1024l);
		nbOfIpsBySubnet.put("255.255.248.0", 2048l);
		nbOfIpsBySubnet.put("255.255.240.0", 4096l);
		nbOfIpsBySubnet.put("255.255.224.0", 8192l);
		nbOfIpsBySubnet.put("255.255.192.0", 16384l);
		nbOfIpsBySubnet.put("255.255.128.0", 32768l);
		nbOfIpsBySubnet.put("255.255.0.0", 65536l);
		nbOfIpsBySubnet.put("255.254.0.0", 131072l);
		nbOfIpsBySubnet.put("255.252.0.0", 262144l);
		nbOfIpsBySubnet.put("255.248.0.0", 524288l);
		nbOfIpsBySubnet.put("255.240.0.0", 1048576l);
		nbOfIpsBySubnet.put("255.224.0.0", 2097152l);
		nbOfIpsBySubnet.put("255.192.0.0", 4194304l);
		nbOfIpsBySubnet.put("255.128.0.0", 8388608l);
		nbOfIpsBySubnet.put("255.0.0.0", 16777216l);
		nbOfIpsBySubnet.put("254.0.0.0", 33554432l);
		nbOfIpsBySubnet.put("252.0.0.0", 67108864l);
		nbOfIpsBySubnet.put("248.0.0.0", 134217728l);
		nbOfIpsBySubnet.put("240.0.0.0", 268435456l);
		nbOfIpsBySubnet.put("224.0.0.0", 536870912l);
		nbOfIpsBySubnet.put("192.0.0.0", 1073741824l);
		nbOfIpsBySubnet.put("128.0.0.0", 2147483648l);
		nbOfIpsBySubnet.put("0.0.0.0", 4294967296l);
		
		
		nbOfIpsByDigit.put("32", 1l);
		nbOfIpsByDigit.put("31", 2l);
		nbOfIpsByDigit.put("30", 4l);
		nbOfIpsByDigit.put("29", 8l);
		nbOfIpsByDigit.put("28", 16l);
		nbOfIpsByDigit.put("27", 32l);
		nbOfIpsByDigit.put("26", 64l);
		nbOfIpsByDigit.put("25", 128l);
		nbOfIpsByDigit.put("24", 256l);
		nbOfIpsByDigit.put("23", 512l);
		nbOfIpsByDigit.put("22", 1024l);
		nbOfIpsByDigit.put("21", 2048l);
		nbOfIpsByDigit.put("20", 4096l);
		nbOfIpsByDigit.put("19", 8192l);
		nbOfIpsByDigit.put("18", 16384l);
		nbOfIpsByDigit.put("17", 32768l);
		nbOfIpsByDigit.put("16", 65536l);
		nbOfIpsByDigit.put("15", 131072l);
		nbOfIpsByDigit.put("14", 262144l);
		nbOfIpsByDigit.put("13", 524288l);
		nbOfIpsByDigit.put("12", 1048576l);
		nbOfIpsByDigit.put("11", 2097152l);
		nbOfIpsByDigit.put("10", 4194304l);
		nbOfIpsByDigit.put("9", 8388608l);
		nbOfIpsByDigit.put("8", 16777216l);
		nbOfIpsByDigit.put("7", 33554432l);
		nbOfIpsByDigit.put("6", 67108864l);
		nbOfIpsByDigit.put("5", 134217728l);
		nbOfIpsByDigit.put("4", 268435456l);
		nbOfIpsByDigit.put("3", 536870912l);
		nbOfIpsByDigit.put("2", 1073741824l);
		nbOfIpsByDigit.put("1", 2147483648l);
		nbOfIpsByDigit.put("0", 4294967296l);
	}
	
	private int netmask = 0;
	private int address = 0;
	private int network = 0;
	private int broadcast = 0;
	IPAddressMatcher matcher = null;
	private String errorMessage = "ok";
	
	/**
	 * Constructor that takes a CIDR-notation string, e.g. "192.168.0.1/16"
	 * 
	 * @param cidrNotation
	 *            A CIDR-notation string, e.g. "192.168.0.1/16"
	 */
	public IPSubnetUtils(String cidrNotation) {
		calculate(cidrNotation, false);
	}
	
	/**
	 * Constructor that takes two dotted decimal addresses.
	 * 
	 * @param address
	 *            An IP address, e.g. "192.168.0.1"
	 * @param mask
	 *            A dotted decimal netmask e.g. "255.255.0.0"
	 */
	public IPSubnetUtils(String address, String mask) {
		init(address, mask);
	}
	
	public void init(String address, String mask) {
		this.netmask = 0;
		this.address = 0;
		this.network = 0;
		this.broadcast = 0;
		this.errorMessage = "ok";
		if(calculate(address, mask, true) && !mask.equalsIgnoreCase(getInfo().getNetmask()))
		{
			setErrorMessage("Subnet mask '" +mask+ "' should be contiguous");
		}		
	}
	
	public IPSubnetUtils() {
	}
		
	private boolean calculate(String cidrNotation, boolean reportError) {
		if(matcher == null)
			matcher = new IPAddressMatcher(cidrNotation, true);
		else
			matcher.reinit(cidrNotation, true);
		int cidr = matcher.getSwitch();
		if(cidr == -1) {
			if(reportError) {
				StringBuffer sb = new StringBuffer();
				sb.append("Could not parse [");
				sb.append(matcher.address);
				sb.append("]");
				errorMessage = sb.toString();
			}
			return false;
		}
		
		return calculate(cidrNotation, cidr, false, reportError);
	}
	
	
	private boolean calculate(String address, String mask, boolean reportError) {
		int cidr = pop(addressToInteger(mask));
		if(!checkAddress(address, cidr, reportError)) {
			return false;
		}
		boolean res = calculate(address, cidr, true, reportError);
		if(res && !rangeCheck(cidr, 0, NBITS - 1)) {
			if(reportError) {
				StringBuffer sb = new StringBuffer();
				sb.append("Value out of range: [" );
				sb.append(cidr);
				sb.append("]");
				errorMessage = sb.toString();
			}
			return false;
		}
		return res;
	}
	
	private boolean calculate(String address, int cidrPart, boolean exactAddress, boolean reportError) {
		if(!checkAddress(address, cidrPart, reportError)) {
			return false;
		}
		if(matcher == null)
			matcher = new IPAddressMatcher(address, !exactAddress);
		else
			matcher.reinit(address, !exactAddress);
		if(parseIpAddress(matcher, cidrPart, reportError)) {
			if(this.address == -1) {
				if(reportError)
					errorMessage = "Value out of range";
				return false;
			}
			else {
				calculate(this.address, cidrPart);
				if(reportError)
					errorMessage = "ok";
				return true;
			}
		}
		return false;
	}
	
	private boolean checkAddress(String address, int cidrPart, boolean reportError) {
		if(address == null) {
			if(reportError) {
				if(reportError) {
					StringBuffer sb = new StringBuffer();
					sb.append("Could not parse [");
					sb.append("null");
					sb.append("/");
					sb.append(cidrPart);
					sb.append("]");
					errorMessage = sb.toString();
				}
			}
			return false;
		}
		return true;
	}

	private void calculate(int address, int cidrPart) {
		
		if(cidrPart == NBITS) {
			return;
		}
		netmask = network = broadcast = 0;
				
		/* Create a binary netmask from the number of bits specification /x */
		for (int j = 0; j < cidrPart; ++j)
		{
			netmask |= (1 << 31 - j);
		}
		
		/* Calculate base network address */
		network = (address & netmask);
		
		/* Calculate broadcast address */
		broadcast = network | ~(netmask);
	}
	
	private boolean parseIpAddress(IPAddressMatcher matcher, int cidr, boolean reportError) {
		int[] addressPtr = {0};
		if(false == matchAddress(matcher, addressPtr)) {
			if(addressPtr[0] == -1)
			{
				if(reportError)
					errorMessage = "Value out of range";
				return false;
			}
			if(reportError) {
				StringBuffer sb = new StringBuffer();
				sb.append("Could not parse [");
				sb.append(matcher.address);
				sb.append("/");
				sb.append(cidr);
				sb.append("]");
				errorMessage = sb.toString();
			}
			return false;
		}
		address = addressPtr[0];
		return true;
	}
	
	public int addressToInteger(String address) {
		if(matcher == null)
			matcher = new IPAddressMatcher(address, false);
		else
			matcher.reinit(address, false);
		return toInteger(matcher);
	}
	
	private static int toInteger(IPAddressMatcher matcher) {
		int[] res = {0};
		if(matchAddress(matcher, res))
		{
			return res[0];
		}
		else
		{
			throw new IllegalArgumentException("Could not parse [" + matcher.address + "]");
		}
	}
	
	/*
	 * Convert a dotted decimal format address to a packed integer format
	 */	
	public static int toInteger(String address) {
		IPAddressMatcher matcher = new IPAddressMatcher(address, false);
		return toInteger(matcher);
	}
	
	public int compareAddress(String ip1, String ip2) {
		boolean inverseRule = false;
		if(Integer.parseInt(ip1.split("\\.")[0]) > 127 && Integer.parseInt(ip2.split("\\.")[0]) > 127)
			inverseRule = true;
		else if(Integer.parseInt(ip1.split("\\.")[0]) > 127 && Integer.parseInt(ip2.split("\\.")[0]) < 127)
			return -1;
		else if(Integer.parseInt(ip1.split("\\.")[0]) < 127 && Integer.parseInt(ip2.split("\\.")[0]) > 127)
			return 1;
		if(inverseRule)
		{
			if(Math.abs(toInteger(ip1)) < Math.abs(toInteger(ip2)))
				return -1;
			else if(Math.abs(toInteger(ip1)) > Math.abs(toInteger(ip2)))
				return 1;
			else
				return 0;
		}
		else
		{
			if(Math.abs(toInteger(ip1)) > Math.abs(toInteger(ip2)))
				return -1;
			else if(Math.abs(toInteger(ip1)) < Math.abs(toInteger(ip2)))
				return 1;
			else
				return 0;
		}
	}
	
	public static int compareAddress(int ip1Int, int ip2Int) {
		boolean inverseRule = false;
		if(ip1Int < 0 && ip2Int < 0)
			inverseRule = true;
		else if(ip1Int < 0 && ip2Int > 0)
			return -1;
		else if(ip1Int > 0 && ip2Int < 0)
			return 1;
		if(inverseRule)
		{
			if(Math.abs(ip1Int) < Math.abs(ip2Int))
				return -1;
			else if(Math.abs(ip1Int) > Math.abs(ip2Int))
				return 1;
			else
				return 0;
		}
		else
		{
			if(Math.abs(ip1Int) > Math.abs(ip2Int))
				return -1;
			else if(Math.abs(ip1Int) < Math.abs(ip2Int))
				return 1;
			else
				return 0;
		}
	}
	
	private static boolean matchAddress(IPAddressMatcher matcher, int[] address) {
		int addr = 0;
		int i = 1;
		while(matcher.hasNext())
		{
			int n = matcher.next();
			if(n == -1) {
				address[0] = -2;
				return false;
			}
			if(!rangeCheck(n, 0, 255)) {
				address[0] = -1;
				return false;
			}
			addr |= ((n & 0xff) << 8 * (4 - i));
			if(i == 4)
				break;
			++i;
		}
		if(i < 4 || matcher.hasNext()) {
			address[0] = -2;
			return false;
		}
		address[0] = addr;
		return true;
	}
	
	/*
	 * Convert a packed integer address into a 4-element array
	 */
	public int[] toArray(int val) {
		int ret[] = new int[4];
		for (int j = 3; j >= 0; --j)
			ret[j] |= ((val >>> 8 * (3 - j)) & (0xff));
		return ret;
	}
	
	private int intSize(int octet) {
		return octet < 10 ? 1 : octet < 100 ? 2 : 3;
	}
	
	private int intSize(int[] octets) {
		int res = 0;
		for(int i = 0; i < octets.length; i++) {
			res += intSize(octets[i]);
		}
		return res;
	}
	
	/*
	 * Convert a 4-element array into dotted decimal format
	 */
	private String format(int[] octets) {
		char[] buf = new char[intSize(octets) + octets.length - 1];
		int k = 0;
		for (int i = 0; i < octets.length; ++i) {
			int n = octets[i];
			int l = intSize(octets[i]);
			int pos = k + l - 1;
			do {
				buf[pos] = (char) ('0' + (n % 10));
				n = n / 10;
				k++;pos--;
			} while (n != 0);
			if(i != octets.length - 1) {
				buf[k++] = '.';
			}
		}
		String res = new String(buf);
		return res;
	}

	/*
	 * Convenience function to check integer boundaries
	 */
	private static boolean rangeCheck(int value, int begin, int end) {
		if(value >= begin && value <= end)
			return true;
		
		return false;
	}
	
	/*
	 * Count the number of 1-bits in a 32-bit integer using a divide-and-conquer strategy see Hacker's Delight section 5.1
	 */
	int pop(int x) {
		x = x - ((x >>> 1) & 0x55555555);
		x = (x & 0x33333333) + ((x >>> 2) & 0x33333333);
		x = (x + (x >>> 4)) & 0x0F0F0F0F;
		x = x + (x >>> 8);
		x = x + (x >>> 16);
		return x & 0x0000003F;
	}
	
	/*
	 * Convert two dotted decimal addresses to a single xxx.xxx.xxx.xxx/yy format by counting the 1-bit population in the mask address. (It may be better to count NBITS-#trailing zeroes for this case)
	 */
	public String toCidrNotation(String addr, String mask) {
		StringBuffer sb = new StringBuffer();
		sb.append(addr);
		sb.append("/");
		sb.append(pop(toInteger(mask)));
		return sb.toString();
	}
	
	public String getErrorMessage() {
		return errorMessage;
	}
	
	private void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	
	public static String getInterfaceSubnetByDigit(String digitToConvert) {
		return subnetByDigitStrings.get(digitToConvert);
	}
	
	public static Integer getCidrByMask(String maskToConvert) {
		
		return subnetByDigit.get(maskToConvert);
	}
	
	public static Long getNbIpsByMask(String mask) {
		return nbOfIpsBySubnet.get(mask);
	}
	
	public static Long getNbIpsByCidr(String cidr) {
		return nbOfIpsByDigit.get(cidr);
	}

	private int netmask() {
		return netmask;
	}
	
	private int network() {
		return network;
	}
	
	private int address() {
		return address;
	}
	
	private int broadcast() {
		return broadcast;
	}
	
	private int low() {
		return network() + 1;
	}
	
	private int high() {
		return broadcast() - 1;
	}
	
	public boolean isInRange(String address) {
		return isInRange(toInteger(address));
	}
	
	private boolean isInRange(int address) {
		return((address - low()) <= (high() - low()));
	}
	
	public String getBroadcastAddress() {
		return format(toArray(broadcast()));
	}
	
	public String getNextSubNetworkAddress() {
		return format(toArray(broadcast() + 1));
	}
	
	public String getPreviousSubNetworkAddress() {
		return format(toArray(network() - getAddressCount() -2));
	}
	
	public String getNetworkAddress() {
		return format(toArray(network()));
	}
	
	public String getNetmask() {
		return format(toArray(netmask()));
	}
	
	public String getAddress() {
		return format(toArray(address()));
	}
	
	public String getLowAddress() {
		return format(toArray(low()));
	}
	
	public String getHighAddress() {
		return format(toArray(high()));
	}
	
	public int getAddressCount() {
		return(broadcast() - low());
	}
	
	public int asInteger(String address) {
		return toInteger(address);
	}
	
	public boolean isNetworkAddress() {
		if(getAddress().equals(getNetworkAddress()))
			return true;
		return false;
	}
	
	public boolean isBroadcastAddress() {
		if(getAddress().equals(getBroadcastAddress()))
			return true;
		return false;
	}
	
	public String getCidrSignature() {
		return toCidrNotation(format(toArray(address())), format(toArray(netmask())));
	}
	
	public String getNetworkCidrSignature() {
		return toCidrNotation(format(toArray(network())), format(toArray(netmask())));
	}
	
	public Integer getCidr() {
		return pop(toInteger(format(toArray(netmask()))));
	}
	
	public String[] getAllAddresses() {
		if(getAddressCount()<0)
			return new String[0];
		String[] addresses = new String[getAddressCount()];
		for (int add = low(), j = 0; add <= high(); ++add, ++j)
		{
			addresses[j] = format(toArray(add));
		}
		return addresses;
	}
	
	public List<String> getAllAddressesAsList() {
		List<String> addresses = new ArrayList<String>();
		for (int add = low(); add <= high(); ++add)
		{
			addresses.add(format(toArray(add)));
		}
		return addresses;
	}
	
	public List<String> getAllAddresses(String minAddress, String maxAddress, String mask, int maxIpsForIpam) throws Exception {
		int[] min = {0};
		int[] max = {0};
		IPAddressMatcher matcher = new IPAddressMatcher(minAddress, false);
		
		if(!matchAddress(matcher, min))
		{
			min[0] = 0;
		}
		
		matcher.reinit(maxAddress, false);
		
		if(!matchAddress(matcher, max))
		{
			max[0] = 0;
		}
		if(max[0] - min[0] > maxIpsForIpam)
			throw new Exception("Cannot save more than " + maxIpsForIpam + " records");
		
		List<String> addresses = new ArrayList<String>();
		for (int add = low(); add <= high(); ++add)
		{
			if(add >= min[0] && add <= max[0])
				addresses.add(format(toArray(add)));
		}
		return addresses;
	}

	public List<String> getFreeAddresses(List<String> listOfUsedIps) {
		List<String> addresses = new ArrayList<String>();
		for (int add = low(); add <= high(); ++add)
		{
			String ip = format(toArray(add));
			if(!listOfUsedIps.contains(ip))
				addresses.add(ip);
			if(addresses.size() == 5)
				return addresses;
		}
		return addresses;
	}

	
	/**
	 * Return a {@link SubnetInfo} instance that contains subnet-specific statistics
	 * 
	 * @return
	 */
	public final IPSubnetUtils getInfo() {
		return this;
	}

	public List<String> getAllAddresses(String fromIP, String toIP, int maxIpsForIpam) throws Exception {
		InetAddress fromIpAD = InetAddress.getByName(fromIP);
		InetAddress toIpAD = InetAddress.getByName(toIP);
		
		long fromIp = ipToLong(fromIpAD);
		long toIp = ipToLong(toIpAD);
		if(toIp - fromIp > maxIpsForIpam)
			throw new Exception("Cannot save more than " + maxIpsForIpam + " records");
		List<String> addresses = new ArrayList<String>();
		for (long add = fromIp; add <= toIp; ++add)
		{
			addresses.add(format(toArray((Long.valueOf(add)).intValue())));
		}
		return addresses;
    }
	
	public long ipToLong(InetAddress ip) {
		byte[] octets = ip.getAddress();
        long result = 0;
        for (byte octet : octets) {
            result <<= 8;
            result |= octet & 0xff;
        }
        return result;
    }
	
}