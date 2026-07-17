package com.nettom.ace.ucmdb.domain.validation;

import java.text.ParseException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BeanValidation {

	/**
	 * check if String is empty or null
	 * 
	 * @param text
	 */
	public static boolean isEmpty(String text) {
		// check if is Blank or Empty
		return text == null || text.trim().length() == 0;
	}

	/**
	 * check if text doesn't exceed the max length
	 * 
	 * @param text
	 * @param maxlength
	 * @return
	 */
	public static boolean isLessThan(String text, int maxlength) {
		if (!isEmpty(text) && text.length() > maxlength)
			return false;
		return true;
	}

	/**
	 * Convert object to String
	 * 
	 * @param object
	 * @return null if object is null or empty
	 */
	public static String toStringWithNull(Object object) {
		if (object != null) {
			String value = object.toString().trim();
			if (!value.isEmpty())
				return value;
		}
		return null;

	}

	/**
	 * Convert object to String
	 * 
	 * @param object
	 * @return empty if object is null or empty
	 */
	public static String toString(Object object) {
		String value = toStringWithNull(object);
		return value == null ? "" : value;
	}

	/**
	 * check if object is null
	 * 
	 * @param object
	 * @return
	 */
	public static boolean isNull(Object object) {
		return object == null;
	}

	/**
	 * Convert String to Integer,if it is not a number a exception displays
	 * 
	 * @param num
	 * @return
	 */
	public static Integer convertToInteger(String num) throws Exception {
		try {
			int i = Integer.parseInt(num);
			return i;
		} catch (Exception e) {
			throw new Exception("Parse Failed : " + num);
		}

	}

	/**
	 * Convert String to Integer,if it is not a number return null
	 * 
	 * @param num
	 * @return
	 */
	public static Integer convertStringToInteger(String num) {
		try {
			return convertToInteger(num);
		} catch (Exception e) {

		}
		return null;
	}

	/**
	 * convert String to float
	 * 
	 * @param text
	 * @return null if text is not a float number or Float
	 */
	public static Float convertStringToFloat(String text) {
		try {
			return Float.parseFloat(text);
		} catch (Exception e) {

		}
		return null;
	}

	/**
	 * convert integer to double
	 * 
	 * @param value
	 * @return
	 */
	public static Double convertIntegerToDouble(Integer value) {
		if (isNull(value))
			return null;

		return Double.parseDouble(String.valueOf(value));
	}

	/**
	 * check if String is number
	 * 
	 * @param num
	 * @return
	 */
	public static boolean isNumber(String num) {
		try {
			Integer.parseInt(num);
			return true;
		} catch (Exception e) {

		}
		return false;
	}

	/**
	 * check if num is less than or Equal max
	 * 
	 * @param num
	 * @param upper
	 * @return
	 */
	public static boolean isNumLessThanOrEqual(Integer num, Integer upper) {
		if (isNull(num) || isNull(upper))
			return false;

		return num <= upper;
	}

	/**
	 * check if num is less than or Equal max
	 * 
	 * @param num
	 * @param lower
	 * @return
	 */
	public static boolean isNumGreaterThanOrEqual(Integer num, Integer lower) {
		if (isNull(num) || isNull(lower))
			return false;

		return num >= lower;
	}

	public static boolean isBetweenAndEqual(Integer lower, Integer upper, Integer num) {
		return isNumLessThanOrEqual(num, upper) && isNumGreaterThanOrEqual(num, lower);
	}

	public static Float toFloat(String num) {
		try {
			return Float.parseFloat(num);
		} catch (Exception e) {
			return new Float(0);
		}
	}

	public static Double toDouble(String num) {
		try {
			return Double.parseDouble(num);
		} catch (Exception e) {
			return new Double(0);
		}
	}

	public static Integer toInteger(String num) {
		try {
			return Integer.parseInt(num);
		} catch (Exception e) {
			return new Integer(0);
		}

	}

	public static void checkAttributeType(String attribute, Class<?> origin, Class<?> destination) throws Exception {

		if (attribute != null && origin != null && origin != destination)
			throw new Exception("Attribute " + attribute + " should have the " + origin.getSimpleName() + " format !");
	}

	static Pattern datePattern = Pattern.compile("\"([0-9]{1,2})-([0-9]{1,2})-([0-9]{4})\"");

	public static void checkDateFormat(String input) throws ParseException {
		Matcher matcher = datePattern.matcher(input);
		if (!matcher.matches())
			throw new ParseException("'" + input + "' should have the following format : dd-MM-YYYY !", -1);
	}

	public static boolean isTextGreaterThan(String text, int max) {
		return text != null ? text.length() > max : false;
	}

	public static boolean toBoolean(String num) {
		try {
			return Boolean.parseBoolean(num);
		} catch (Exception e) {
			return false;
		}
	}
}
