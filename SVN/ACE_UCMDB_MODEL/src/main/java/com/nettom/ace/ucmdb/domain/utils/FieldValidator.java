package com.nettom.ace.ucmdb.domain.utils;

public class FieldValidator {
protected static final String VALIDATED = "validated";
	
	//Only used for dimensioning check at instance level
	/**
	 * 
	 * @param strValue
	 * @param minlimit
	 * @param maxlimit possible to use maxlimit = -1 means user can use any value greater than minlimit
	 * @return
	 */
	public static String checkIntegerGreaterOrEqualTo(String strValue, int minlimit , int maxlimit) {
		
		int value;
		
		try
		{
			value = Integer.valueOf(strValue).intValue();
		}
		catch(Exception e)
		{
			return " should be an integer value greater or equal to " + minlimit;
		}
		
		if(value < minlimit)
			return " should be an integer value greater or equal to " + minlimit;
		
		if(maxlimit == -1)
			return VALIDATED;
		
		if (maxlimit == 0 && value > maxlimit)
			return " Only " + maxlimit +" can be used.";
		else if(value > maxlimit)
			return " should be an integer value lower than or equal to " + maxlimit;
		
		return VALIDATED;
	}
	
	/**
	 * 
	 * @param strValue
	 * @param minlimit
	 * @param maxlimit possible to use maxlimit = -1 means user can use any value greater than minlimit
	 * @return
	 */
	public static String checkRealGreaterThanOrEqualTo(String strValue, float minlimit , float maxlimit) {
		
		float value;
		
		try
		{
			value = Float.valueOf(strValue).floatValue();
		}
		catch(Exception e)
		{
			return " should be a real value greater than " + minlimit;
		}
		
		if(maxlimit == -1f)
			return VALIDATED;
		
		if(value < minlimit)
			return " should be a real value greater than " + minlimit;
		
		if (maxlimit == 0 && value > maxlimit)
			return " Only " + maxlimit +" can be used.";
		else if(value > maxlimit)
			return " should be a real value lower than " + maxlimit;		 
		
		return VALIDATED;
	}
	
	
	public static String checkIntegerValue(String strValue) {		
				
		try
		{
			Integer.valueOf(strValue).intValue();
		}
		catch(Exception e)
		{
			return " "+strValue +" should be an integer value ";
		}	
		
		return VALIDATED;
	}
	
	public static String checkLongValue(String strValue) {		
		
		try
		{
			Long.valueOf(strValue).longValue();
		}
		catch(Exception e)
		{
			return " "+strValue +" should be a long value ";
		}	
		
		return VALIDATED;
	}
	
	public static String checkRealValue(String strValue) {		
		
		try
		{
			Float.valueOf(strValue).floatValue();
		}
		catch(Exception e)
		{
			return " "+strValue +" should be a real value ";
		}	
		
		return VALIDATED;
	}
	
	/**
	 * check if num is between or equal min and max
	 * @param num
	 * @param min
	 * @param max
	 * @return
	 */
	public static boolean isBetweenOrEqual(Float num, Float min, Float max) {
		return num >= min && num <= max;
	}
}
