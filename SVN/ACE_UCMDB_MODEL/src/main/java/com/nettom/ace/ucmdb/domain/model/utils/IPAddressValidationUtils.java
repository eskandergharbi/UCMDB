package com.nettom.ace.ucmdb.domain.model.utils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class IPAddressValidationUtils {

	private static String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private static Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");

	public static boolean _validateAddressFormat(String strAddress) {
		try {
			Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "/(\\d+)$");
			Matcher m = ipPattern.matcher(strAddress);
			if (m.matches()) {
				Integer netMask = Integer.parseInt(m.group(1));
				if (netMask == 0 || netMask > 32)
					return false;
				else
					return true;
			}

			return false;
		} catch (Exception e) {
			return false;
		}
	}
	public static boolean validateAddressFormat(String strAddress) {
		return ipPattern.matcher(strAddress).matches();
	}

	public static boolean validateMask(String strMask, Integer prefixLength) {
		String[] octets = strMask.split("\\.");
		if (octets.length != 4) {
			return false;
		}

		int mask = 0;
		try {
			for (String octet : octets) {
				int value = Integer.parseInt(octet);
				if (value < 0 || value > 255) {
					return false;
				}
				mask = (mask << 8) | value;
			}
		} catch (NumberFormatException e) {
			return false;
		}

		boolean hasSeenZero = false;
		for (int i = 31; i >= 0; i--) {
			if ((mask & (1 << i)) == 0) {
				hasSeenZero = true;
			} else if (hasSeenZero) {
				return false;
			}
		}

		if (mask == 0) {
			return false;
		}
		if (prefixLength == null || prefixLength < 1 || prefixLength > 32) {
			return false;
		}

		int expectedMask = -1 << (32 - prefixLength);
		return mask == expectedMask;
	}



	public static long convertIpToInt(String ipAddress) {
		String[] ipParts = ipAddress.split("\\.");
		long ip = 0;
		for (int i = 0; i < ipParts.length; i++) {
			ip |= (Integer.parseInt(ipParts[i]) << (24 - (8 * i)));
		}
		return ip;
	}

}
