package com.nettom.ace.ucmdb.domain.validation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class BeanConverter {
	
	public static final double FEETS_TO_METER= 3.28084;
	
	private BeanConverter()
	{
		
	}
	
	public static String toStringValue(Object object)
	{
		return object == null ? null : object.toString();
	}
	
	/**
	 * return empty string if object is null
	 * @param object
	 * @return
	 */
	public static String toEmptyStringValue(Object object)
	{
		return object == null ? "" : object.toString();
	}
	
	public static Boolean toBoolean(String num) {
		try
		{
			return Boolean.valueOf(num);
		}
		
		catch(Exception e)
		{
			
		}
		return null;
	}
	
	public static boolean toBooleanPrimitive(String num)
	{
		Boolean value = toBoolean(num);
		
		return value==null ? false : value;
	}
	
	/**
	 * Convert String to Integer ,if String is not a number therefore
	 * return </code>null</code>
	 * @param num
	 * @return Integer value or null
	 */
	public static Integer toInteger(Object num)
	{
		try
		{
			Integer value = BeanValidation.convertToInteger(num.toString());
			return value;
		}
		catch(Exception e)
		{
		}
		return null;
	}
	
	/**
	 * Convert String to int ,if String is not a number therefore
	 * return 0;
	 * @param num
	 * @return
	 */
	public static int toIntegerPrimitive(String num) {
		Integer value = toInteger(num);
		
		return value == null ? 0 : value;
	}
	
	public static float toFloatPrimitive(String num)
	{
		Float value = BeanValidation.toFloat(num);
		return value == null ? 0f: value;
	}
	
	public static Float toFloat(String num)
	{
		try
		{
			return Float.parseFloat(num);
		}
		catch(Exception e)
		{
			
		}
		return null;
	}
	
	
	public static <T extends Number> T toNumber(Object value, Class<T> clazz) {
		if(clazz == null)
			return null;
		
		if(value == null)
			return (T) null;
		try
		{
		String str = String.valueOf(value);
		
		if(clazz == Double.class)
			return (T) Double.valueOf(str);
		if(clazz==Float.class)
			return (T) Float.valueOf(str);
		if(clazz==Integer.class)
			return (T)Integer.valueOf(str);
		}
		catch(Exception e)
		{
			return null;
		}
		return null;
		
	}
	
	
	public static Double toDouble(Object value) {
		return toNumber(value, Double.class);
	}
	
	public static Double toDouble(Object value, double defaultVal) {
		Double val = toNumber(value, Double.class);
		if(val == null)
			return defaultVal;
		return val;
	}
	
	public static Float integerToFloat(Object value) {
		return toNumber(value, Float.class);
	}
	
	public static double convertMeterToFeets(double meter)
	{
		return meter*FEETS_TO_METER;
	}
	
	public static String concatenateCollectionAccordingToSplitter(Collection collection, String splitter) {
		if(collection == null)
			return "";
		StringBuffer buffer = new StringBuffer();
		for (Object o : collection)
			buffer.append(o.toString() + "" + splitter);
		
		if(buffer.length() >= splitter.length())
			return buffer.substring(0, buffer.length() - splitter.length());
		return "";
	}
	
	public static <T> List<T>  convertCollectionToList(Collection<T> collection)
	{
		if(collection==null)
			return new ArrayList<T>();
		return new ArrayList<T>(collection);
	}
	
	public static Long toLong(Number number) {
		return number == null ?  null : number.longValue();
	}
	
	public static Float toFloat(Number number) {
		return number == null ? null : number.floatValue();
	}
	
	public static double convertKmToM(double km)
	{
		return km*1000;
	}
	
	public static Integer toInteger(Number number)
	{
		return number == null ? null : number.intValue();
	}
}
