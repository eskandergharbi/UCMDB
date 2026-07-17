package com.nettom.ace.ucmdb.utils;

import java.text.NumberFormat;
import java.util.StringTokenizer;


/**
 * Static functions for parsing degree values and formatting them in various ways.
 */
public class Degrees
{
	public static final String CVSID = "@(#) $Id: Degrees.java,v 1.6 2005-07-25 12:04:20 schenery Exp $ INFOSTRING";

	static final NumberFormat m_nfForSec = NumberFormat.getInstance();
	static final NumberFormat m_nfForGrad = NumberFormat.getIntegerInstance();

	/**
	 * Format decimal degrees value as degrees-minutes-seconds string.
	 * 
	 * @param decimalDegrees
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	private static StringBuffer format(double decimalDegrees, int digits, boolean hasLeftHandZeros)
	{
		int iDigit = (int) Math.pow(10, digits);
		m_nfForSec.setMinimumFractionDigits(digits);
		m_nfForSec.setMaximumFractionDigits(digits);

		int nGrad = (int) decimalDegrees;
		double dMinuts = (decimalDegrees - nGrad) * 60;
		int nMinutes = (int) dMinuts;
		double nSeconds = ((double) (Math.round(((dMinuts - nMinutes) * 60) * iDigit))) / iDigit;

		/*
		 * If seconds round to 60.000.. then change value to 0 and add one minute.
		 */
		long secondCheck = Math.round(((dMinuts - nMinutes) * 60) * iDigit);
		if (secondCheck == 60 * iDigit)
		{
			nSeconds = 0;
			nMinutes++;
			if (nMinutes == 60)
			{
				nMinutes = 0;
				nGrad++;
			}
		}

		StringBuffer retval = new StringBuffer();
		if (hasLeftHandZeros)
			retval.append(m_nfForGrad.format(nGrad));
		else
			retval.append(nGrad);
		retval.append("\u00B0 ");
		if (nMinutes < 10)
			retval.append("0");
		retval.append(nMinutes);
		retval.append("' ");
		if (nSeconds < 10)
			retval.append("0");
		retval.append(m_nfForSec.format(nSeconds));
		retval.append('"');

		return retval;
	}

	/**
	 * Format decimal degrees longitude value as degrees-minutes-seconds string.
	 * 
	 * @param Grads
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	public static String formatLongitude(double decimalDegrees, int digits)
	{
		return formatLongitude(decimalDegrees,digits,false);
	}

	/**
	 * Format decimal degrees longitude value as degrees-minutes-seconds string.
	 * 
	 * @param Grads
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	public static String formatLongitude(double decimalDegrees, int digits, boolean hasLeftHandZeros)
	{
		m_nfForGrad.setMinimumIntegerDigits(3);
		m_nfForGrad.setMaximumIntegerDigits(3);
		StringBuffer sb = format(Math.abs(decimalDegrees), digits, hasLeftHandZeros);
		if (decimalDegrees >= 0)
			sb.append(" E");
		else
			sb.append(" W");
		return (sb.toString());
	}

	/**
	 * Format decimal degrees longitude value as degrees-minutes-seconds string.
	 * 
	 * @param Grads
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	public static String formatLatitude(double decimalDegrees, int digits)
	{
		return formatLatitude(decimalDegrees,digits,false);
	}
	/**
	 * Format decimal degrees latitude value as degrees-minutes-seconds string.
	 * 
	 * @param Grads
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	public static String formatLatitude(double decimalDegrees, int digits, boolean hasLeftHandZeros)
	{
		m_nfForGrad.setMinimumIntegerDigits(2);
		m_nfForGrad.setMaximumIntegerDigits(2);
		StringBuffer sb = format(Math.abs(decimalDegrees), digits, hasLeftHandZeros);
		if (decimalDegrees >= 0)
			sb.append(" N");
		else
			sb.append(" S");
		return (sb.toString());
	}

	/**
	 * Format decimal degrees latitude value as degrees-minutes-seconds string.
	 * 
	 * @param Grads
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	public static String formatLonLat(double decimalDegrees, int digits)
	{
		StringBuffer sb = format(Math.abs(decimalDegrees), digits, false);
		if (decimalDegrees >= 0)
			sb.insert(0, "+ ");
		else
			sb.insert(0, "- ");
		return (sb.toString());
	}

	public static String formatLonLatWhitNegativeFrontSign(double decimalDegrees, int digits)
	{
		StringBuffer sb = format(Math.abs(decimalDegrees), digits, false);
		if (decimalDegrees < 0)
			sb.insert(0, "- ");
		return (sb.toString());
	}
	
	
	
	/**
	 * Format decimal degrees latitude value as degrees-minutes-seconds string.
	 * 
	 * @param Grads
	 *          decimal degree value.
	 * @param digits
	 *          number of decimal places for seconds value.
	 * @return formatted string.
	 */
	public static String formatLonLatWhitoutFrontSign(double decimalDegrees, int digits)
	{
		StringBuffer sb = format(Math.abs(decimalDegrees), digits, false);
		return (sb.toString());
	}

	/**
	 * Parse string containing either decimal degree value or degrees-minutes-seconds values to a
	 * decimal degree value.
	 * 
	 * @param str
	 *          string to parse.
	 * @return decimal degree value.
	 */
	public static double parse(String str) throws NumberFormatException
	{
		double retval;
		StringTokenizer st;
		String s;
		int sign = 1;

		s = str.trim();
		
		/*
		 *  recover the value escaped using quotations
		 *  example: "36° 08' 57.84"" E" ==> 36° 08' 57.84" E
		 */
		
		if(s.startsWith("\"") && s.endsWith("\"")) {
			s = s.substring(1,s.length() -1);
			if(s.contains("\"\"")) {
				s = s.replace("\"\"", "\"");
			}
		}
		
		/*
		 * Take any 'N', 'S', 'E', 'W' direction character from end of string.
		 */
		
		if (s.endsWith("N") || s.endsWith("E"))
		{
			sign = 1;
			s = s.substring(0, s.length() - 1);
		}
		else if (s.endsWith("S") || s.endsWith("W"))
		{
			sign = -1;
			s = s.substring(0, s.length() - 1);
		}

		/*
		 * Split remaining string on whitespace and characters commonly used for noting degrees, minutes
		 * and seconds values.
		 */
		st = new StringTokenizer(s, " \u00B0'\"DMS");
		int tokenCount = st.countTokens();
		String token;
		double degrees = 0;
		double minutes = 0;
		double seconds = 0;

		/*
		 * Degree value must have 1, 2 or 3 values.
		 */
		if (tokenCount == 0 || tokenCount > 3)
			throw new NumberFormatException("Invalid degree value: " + str);

		/*
		 * First word must be degree value.
		 */
		degrees = Double.parseDouble(st.nextToken());
		if (tokenCount > 1)
		{
			/*
			 * Second word must be minutes value in range [0, 60).
			 */
			token = st.nextToken();
			minutes = Double.parseDouble(token);
			if (minutes < 0 || minutes >= 60)
				throw new NumberFormatException("Invalid minutes value: " + token);
			if (tokenCount > 2)
			{
				/*
				 * Third word must be seconds value in range [0, 60).
				 */
				token = st.nextToken();
				token = token.replaceAll(",", ".");
				seconds = Double.parseDouble(token);
				if (seconds < 0 || seconds >= 60)
					throw new NumberFormatException("Invalid seconds value: " + token);
			}
		}

		/*
		 * Put degrees, minutes and seconds components together. Then add correct sign.
		 */
		retval = Math.abs(degrees) + minutes / 60 + seconds / 3600;
		if (degrees < 0)
			retval = -retval;
		if (sign < 0)
			retval = -retval;
		return (retval);
	}
	
	public static void main(String[] args) {
		String str = "\"36° 08' 57.84\"\" S\"";
		double d  = parse(str);
		System.out.println("d = " + d);
		
		String str1 = "36° 08' 57.84\" S";
		d = parse(str1);
		System.out.println("d1 = " + d);
		
	}
	
}

