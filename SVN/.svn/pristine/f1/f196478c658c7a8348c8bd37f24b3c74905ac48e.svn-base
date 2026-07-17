package com.nettom.ace.ucmdb.domain.model.utils;

import java.awt.Color;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class NptUtils {

	/**
	 * returns a string :"hourï¿½ï¿½ï¿½ min' sec''" resulting from the conversion of
	 * the param coordinate to hourï¿½ï¿½ï¿½ min' sec''
	 **/
	private static final Log log = LogFactory.getLog(NptUtils.class);

	public static final int DEFAULT_MAX_TEXT_LENGHT = 4000;
	public static final String DEFAULT_DATE_TIME_FORMAT = "dd-MM-yyyy";

	public static String convertToDegree(double coordinate) {
		int hour = (int) (coordinate);
		int min = (int) ((coordinate - hour) * 60);
		String sec = (((coordinate - hour) * 60 - min) * 60) + "";
		if (sec.length() > 5)
			sec = sec.substring(0, 5);
		return hour + "ï¿½ï¿½ï¿½ " + min + "' " + sec + "''";
	}

	public static Color getColorFromStringR_G_B(String R_G_B) {
		try {
			String[] rgb = R_G_B.toLowerCase().trim().split("_");
			int red = Integer.parseInt(rgb[0]);
			int green = Integer.parseInt(rgb[1]);
			int blue = Integer.parseInt(rgb[2]);
			return new Color(red, green, blue);
		} catch (Exception e) {

			return Color.white;
		}
	}
	
	public static List <String> removeEmptyNullValues(List <String> inputs){
		List <String> results = new ArrayList<>();
		if(inputs != null && !inputs.isEmpty()){
			for(String input:inputs){
				if(input != null && !input.equals("")){
					results.add(input);
				}
			}
		}
		return results;
	}

	public static Color getDarkerColor(Color color) {
		int red = color.getRed();
		int green = color.getGreen();
		int blue = color.getBlue();
		return new Color(red * 3 / 4, green * 3 / 4, blue * 3 / 4);
	}

	public static String getHexaDecimalColor(Color color) {
		String hexaColor = "#FFFFFF";
		if (color != null) {
			hexaColor = String.format("#%02X%02X%02X", color.getRed(), color.getGreen(), color.getBlue());
		}
		return hexaColor.toUpperCase();
	}

	public static File bytesToFile(byte[] bytes) throws IOException {

		File f = File.createTempFile("temp", ".nep");
		f.deleteOnExit();
		return bytesToFile(bytes, f);

	}

	public static File bytesToFile(byte[] bytes, File f) throws IOException, FileNotFoundException {

		FileWriter fileWriter = new FileWriter(f);
		String s = new String(bytes, System.getProperty("file.encoding", "UTF-8"));
		fileWriter.write(s);
		fileWriter.flush();
		fileWriter.close();

		return f;
	}

	public static byte[] fileToBytes(File file) throws IOException, FileNotFoundException {

		byte[] b = new byte[(int) file.length()];

		FileInputStream fileInputStream = new FileInputStream(file);
		fileInputStream.read(b);
		fileInputStream.close();

		return b;
	}

	public static byte[] inputStreamToBytes(InputStream inputStream) throws IOException {

		byte[] resultBuff = new byte[0];
		byte[] buff = new byte[1024];
		int k = -1;

		while ((k = inputStream.read(buff, 0, buff.length)) > -1) {
			byte[] tbuff = new byte[resultBuff.length + k]; // temp buffer size
															// = bytes already
															// read + bytes last
															// read
			System.arraycopy(resultBuff, 0, tbuff, 0, resultBuff.length); // copy
																			// previous
																			// bytes
			System.arraycopy(buff, 0, tbuff, resultBuff.length, k); // copy
																	// current
																	// lot
			resultBuff = tbuff; // call the temp buffer as your result buff
		}

		return resultBuff;
	}

	public static String generateNameNotFoundException(String siteName, String elementType) {

		return "The following " + elementType + " is not found!";

	}

	public static void deleteDirectory(File file) {
		if (file.isDirectory()) {

			// directory is empty, then delete it
			if (file.list().length == 0) {

				file.delete();
			} else {

				// list all the directory contents
				String files[] = file.list();

				for (String temp : files) {
					// construct the file structure
					File fileDelete = new File(file, temp);

					// recursive delete
					deleteDirectory(fileDelete);
				}

				// check the directory again, if empty then delete it
				if (file.list().length == 0) {
					file.delete();
				}
			}

		} else {
			// if file, then delete it
			file.delete();

		}

	}

	public static float getDistanceInMeters(double lng1, double lat1, double lng2, double lat2) {
		double earthRadius = 3958.75;
		double dLat = Math.toRadians(lat2 - lat1);
		double dLng = Math.toRadians(lng2 - lng1);
		double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) + Math.cos(Math.toRadians(lat1))
				* Math.cos(Math.toRadians(lat2)) * Math.sin(dLng / 2) * Math.sin(dLng / 2);
		double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
		double dist2 = earthRadius * c;

		int meterConversion = 1609;

		return (new Float(dist2 * meterConversion).floatValue());
	}

	public static boolean siteCoordinatesAreApproximately(Double longitude, Double latitude, String longituStr,
			String latitudeStr) {
		try {
			if (longitude != null) {
				if (latitude != null) {
					if (longitude.compareTo(Double.parseDouble(longituStr)) == 0) {
						if (latitude.compareTo(Double.parseDouble(latitudeStr)) == 0) {
							return true;
						}
					}
					// do not take in consideration 0.00001
					if (Math.abs(longitude - Double.parseDouble(longituStr)) < 0.00001) {
						if (Math.abs(latitude - Double.parseDouble(latitudeStr)) < 0.00001) {
							return true;
						}
					}
				}

			}
		} catch (Exception e) {
			log.error(e);
		}
		return false;
	}

	public static <T> T deAttachObject(T obj) throws IOException, ClassNotFoundException {
		/*
		 * ByteArrayOutputStream out = new ByteArrayOutputStream(); ObjectOutputStream
		 * objOut = new ObjectOutputStream(out); objOut.writeObject(obj);
		 * objOut.close(); ObjectInputStream objIn = new ObjectInputStream(new
		 * ByteArrayInputStream(out.toByteArray())); T deatachedObject = (T)
		 * objIn.readObject();
		 * 
		 * return deatachedObject;
		 */
		File tempFile = File.createTempFile(obj.getClass().getSimpleName(), ".dmp");
		OutputStream fos = new FileOutputStream(tempFile);
		OutputStream bos = new BufferedOutputStream(fos);
		ObjectOutput output = new ObjectOutputStream(bos);
		output.writeObject(obj);
		output.flush();
		output.close();
		InputStream fis = new FileInputStream(tempFile);
		InputStream bis = new BufferedInputStream(fis);
		ObjectInput input = new ObjectInputStream(bis);
		T deatachedObject = (T) input.readObject();
		input.close();

		try {
			tempFile.delete();
		} catch (Exception e) {
		}
		return deatachedObject;
	}

	public static boolean compare(Object object1, Object object2) {

		if (object1 == null && object2 == null)
			return true;

		else if (object1 == null && object2 != null)
			return false;

		else if (object2 == null && object1 != null)
			return false;

		else {
			if (object1.equals(object2))
				return true;
			else
				return false;
		}
	}

	public static Double parseDouble(String value) {
		Double res = null;
		if (value != null && !value.isEmpty()) {
			try {
				value = value.replaceAll(" ", "");
				res = Double.parseDouble(value);
			} catch (Exception e) {
				res = null;
			}
		}
		return res;
	}

	public static Double parseDouble(Object value) {
		if (value != null) {
			return parseDouble(value.toString());
		}
		return null;
	}

	public static Integer parseInt(Object value) {
		if (value != null) {
			return parseInt(value.toString());
		}
		return null;
	}

	public static Integer parseInt(String value) {
		Integer res = null;
		if (value != null && !value.isEmpty()) {
			try {
				value = value.replaceAll(" ", "");
				res = Integer.parseInt(value);
			} catch (Exception e) {
				res = null;
			}
		}
		return res;
	}

	public static Boolean parseBoolean(String value) {
		Boolean res = null;
		if (value != null && !value.isEmpty()) {
			try {
				value = value.replaceAll(" ", "");
				res = Boolean.parseBoolean(value);
			} catch (Exception e) {
				res = null;
			}
		}
		return res;
	}

	public static List<String> convertStringToList(String expression, String splitExp) {
		List<String> res = new ArrayList<String>();

		if (expression == null)
			return res;

		if (expression.contains(splitExp)) {
			String[] expressions = expression.split(splitExp);
			for (String cs : expressions)
				res.add(cs);
			return res;
		} else {
			res.add(expression);
		}
		return res;
	}

	public static String convertListToString(List<String> values, String splitExp) {
		String res = null;
		if (values != null && values.size() > 0 && splitExp != null) {
			if (values.size() == 1) {
				res = values.get(0);
			} else {
				res = "";
				int index = 1;
				for (String value : values) {
					if (index < values.size())
						res += value + splitExp;
					else
						res += value;
					index++;
				}
			}
		}
		return res;
	}

	public static Date parseDate(String dateFormat, String dateValue) {
		Date date = null;
		if (dateFormat != null && dateValue != null && !dateValue.isEmpty()) {
			try {
				dateValue = dateValue.trim();
				SimpleDateFormat format = new SimpleDateFormat(dateFormat);
				date = format.parse(dateValue);
			} catch (Exception e) {
				date = null;
			}
		}
		return date;
	}

	public static Double round(Object value, Integer places) {
		return round((Double) value, places);
	}

	public static Double round(Double value, Integer places) {
		if (value != null && places != null) {

			if (places < 0)
				throw new IllegalArgumentException();

			long factor = (long) Math.pow(10, places);
			value = value * factor;
			long tmp = Math.round(value);
			return (double) tmp / factor;
		}
		return null;
	}

	public static double truncate(double value, int places) {
		if (places < 0) {
			throw new IllegalArgumentException();
		}

		long factor = (long) Math.pow(10, places);
		value = value * factor;
		long tmp = (long) value;
		return (double) tmp / factor;
	}

	public static String[] getDateFormats() {
		String[] dateFormats = { "yyyy/MM/dd", "yyyy-MM-dd", "yyyy MMM dd", "dd-MM-yyyy", "dd/MM/yyyy", "dd MMM yyyy",
				"MM-dd-yyyy", "MM/dd/yyyy", "MMM dd yyyy", "d-MMM-yy" };
		return dateFormats;
	}

	public static String[] getTimeFormats() {
		String[] formats = { "HH:mm:ss", "hh:mm a" };
		return formats;
	}

	public static long getDateDiffrenceInDays(Date startDate, Date endDate) {
		long diff = 0;
		if (startDate != null && endDate != null) {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(startDate);
			long startValue = calendar.getTimeInMillis();
			calendar.setTime(endDate);
			long endValue = calendar.getTimeInMillis();
			diff = (endValue - startValue) / (24 * 60 * 60 * 1000);
		}
		return diff;
	}

	public static Date getZeroTimeDate(Date date) {
		Date res = date;
		if (date != null) {

			Calendar calendar = Calendar.getInstance();

			calendar.setTime(date);
			calendar.set(Calendar.HOUR_OF_DAY, 0);
			calendar.set(Calendar.MINUTE, 0);
			calendar.set(Calendar.SECOND, 0);
			calendar.set(Calendar.MILLISECOND, 0);
			res = calendar.getTime();
		}
		return res;
	}

	public static Date getEndTimeOfTheDay(Date date) {
		Date res = date;
		if (date != null) {

			Calendar calendar = Calendar.getInstance();
			calendar.setTime(getNextDate(getZeroTimeDate(date), 1));
			calendar.add(Calendar.MILLISECOND, -1);
			res = calendar.getTime();
		}
		return res;
	}

	public static Date getFirstDayOfWeek(Date date) {
		Calendar calendar = Calendar.getInstance();
		calendar.setFirstDayOfWeek(Calendar.MONDAY);
		calendar.setTime(date);
		calendar.setMinimalDaysInFirstWeek(4);
		calendar.set(Calendar.DAY_OF_WEEK, calendar.getFirstDayOfWeek());
		return calendar.getTime();
	}

	public static Integer getDateField(Date date, int field) {
		Calendar calendar = Calendar.getInstance();
		calendar.setFirstDayOfWeek(Calendar.MONDAY);
		calendar.setMinimalDaysInFirstWeek(4);
		calendar.setTime(date);
		return calendar.get(field);
	}

	public static Date getYesterdayDate() {
		Date collectionDate = new Date();
		Calendar calendar = Calendar.getInstance();

		calendar.setTime(collectionDate);
		calendar.add(Calendar.DATE, -1);// Date for yesterday
		calendar.set(Calendar.HOUR_OF_DAY, 0);
		calendar.set(Calendar.MINUTE, 0);
		calendar.set(Calendar.SECOND, 0);
		calendar.set(Calendar.MILLISECOND, 0);

		collectionDate = calendar.getTime();
		return collectionDate;
	}

	public static Double increaseByPerc(Double value, Double perc) {
		if (value != null && perc != null) {
			value = value + (value * perc / 100);
			return value;
		}
		return null;
	}

	/**
	 * STANDARD_DATE_FORMAT="dd-MM-yyyy"
	 * 
	 * @return
	 */
	public static String formatDateAsStandardDateFormat(Date date) {
		return NptUtils.formatDate(date, "dd-MM-yyyy");
	}

	public static String formatDate(Date date, String format) {
		String formattedDate = "";
		try {
			if (date != null) {
				SimpleDateFormat dateFormat = new SimpleDateFormat(format);
				formattedDate = dateFormat.format(date);
			}
		} catch (Exception e) {
			formattedDate = "";
		}
		return formattedDate;
	}

	public static String getDefaultDateFormat() {
		return "dd-MM-yyyy";
	}

	public static Date getNextDate(Date currentDate, int increment) {
		Date nextDate = currentDate;
		if (currentDate != null) {
			Calendar c = Calendar.getInstance();
			c.setTime(currentDate);
			c.add(Calendar.DATE, increment);
			nextDate = c.getTime();
		}
		return nextDate;
	}

	public static Integer get24BasedTimeSlotIndex(Date date, boolean roundHourUp) {
		try {
			String formatedDate = NptUtils.formatDate(date, "HH:mm:ss");
			String[] timeParts = formatedDate.split(":");
			Integer timeValue = Integer.parseInt(timeParts[0]);
			Integer minuteValue = Integer.parseInt(timeParts[1]);
			if (minuteValue > 0 && roundHourUp)
				timeValue += 1;
			return timeValue;
		} catch (Exception e) {
			log.error("Error while calculating 24 Based Time Slot Index " + e.getMessage());
		}
		return 0;
	}

	public static Integer get96BasedTimeSlotIndex(Date date, boolean roundMinutesUp) {
		try {
			String formatedDate = NptUtils.formatDate(date, "HH:mm:ss");
			String[] timeParts = formatedDate.split(":");
			Integer hourIndex = Integer.parseInt(timeParts[0]) * 4;
			Integer minuteDelta = getMinuteDelta(Integer.parseInt(timeParts[1]));
			if (roundMinutesUp && minuteDelta < 95)
				minuteDelta += 1;
			return hourIndex + minuteDelta;
		} catch (Exception e) {
			log.error("Error while calculating 96 Based Time Slot Index " + e.getMessage());
		}
		return 0;
	}

	public static Date get96BasedDateTimeValueByIndex(Date date, Integer timeSlotIndex) {
		if (date != null && timeSlotIndex != null && timeSlotIndex >= 0 && timeSlotIndex < 96) {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			Double hourValue = NptUtils.truncate(timeSlotIndex / 4, 0);
			calendar.set(Calendar.HOUR_OF_DAY, hourValue.intValue());
			Integer minuteDelta = Math.floorMod(timeSlotIndex, 4);
			calendar.set(Calendar.MINUTE, getMinuteValue(minuteDelta));
			calendar.set(Calendar.SECOND, 0);
			calendar.set(Calendar.MILLISECOND, 0);
			return calendar.getTime();
		}
		return date;
	}

	public static Date get24BasedDateTimeValueByIndex(Date date, Integer timeSlotIndex) {
		if (date != null && timeSlotIndex != null && timeSlotIndex >= 0 && timeSlotIndex < 24) {
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(date);
			calendar.set(Calendar.HOUR_OF_DAY, timeSlotIndex);
			calendar.set(Calendar.MINUTE, 0);
			calendar.set(Calendar.SECOND, 0);
			calendar.set(Calendar.MILLISECOND, 0);
			return calendar.getTime();
		}
		return date;
	}

	private static int getMinuteDelta(Integer minuteValue) {
		int minuteDelta = 0;
		if (minuteValue >= 0 && minuteValue < 15)
			minuteDelta = 0;
		else if (minuteValue >= 15 && minuteValue < 30)
			minuteDelta = 1;
		else if (minuteValue >= 30 && minuteValue < 45)
			minuteDelta = 2;
		else if (minuteValue >= 45)
			minuteDelta = 3;
		return minuteDelta;
	}

	private static int getMinuteValue(Integer minuteDelta) {
		int minuteValue = 0;
		if (minuteDelta.equals(1))
			minuteValue = 15;
		else if (minuteDelta.equals(2))
			minuteValue = 30;
		else if (minuteDelta.equals(3))
			minuteValue = 45;
		return minuteValue;
	}

	public static Number findItemsOfNumberByInteger(Number fees, int diffMonth) {
		Number total = null;
		if (fees != null) {
			if (fees.getClass() == Integer.class)
				total = (Integer) fees * diffMonth;
			else if (fees.getClass() == Float.class)
				total = (Float) fees * diffMonth;
			else if (fees.getClass() == Double.class)
				total = (Double) fees * diffMonth;
		}
		return total;
	}

	private static List<File> getFilesByLastModifiedDate(List<File> files) {

		Collections.sort(files, new Comparator<Object>() {
			public int compare(Object o1, Object o2) {

				if (((File) o1).lastModified() > ((File) o2).lastModified()) {
					return -1;
				} else if (((File) o1).lastModified() < ((File) o2).lastModified()) {
					return +1;
				} else {
					return 0;
				}
			}

		});
		return files;
	}

	public static String removeAllNonNumeric(String str) {
		if (str != null && !str.isEmpty())
			return str.replaceAll("[^\\d.]", "");
		return str;
	}

	public static boolean isBlank(String str) {
		boolean nullOrEmpty = str == null || str.isEmpty();
		if (nullOrEmpty)
			return true;

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (!isChar(ch)) {
				return false;
			}
		}
		return true;
	}

	public static boolean isValidEmail(String emailValue) {
		if (emailValue != null && !emailValue.isEmpty()) {
			return emailValue
					.matches("^[_A-Za-z0-9-]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*(\\.[A-Za-z]{2,})$");
		}
		return false;
	}

	public static String deleteInvalidChar(String str) {
		boolean nullOrEmpty = str == null || str.isEmpty();
		if (nullOrEmpty)
			return str;
		String s = "";
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (Character.isLetterOrDigit(ch)) {
				s += ch;
			}

		}
		return s;
	}

	private static boolean isChar(char ch) {
		return ch == ' ' || ch == '\n' || ch == '\r' || ch == '\t';
	}

	public static String trimAll(String str) {
		if (str == null)
			return null;
		return str.replaceAll("^\\s+|\\s+$", "");
	}
	
	public static Long parseLong(String value) {
		Long res = null;
		if (value != null && !value.isEmpty()) {
			try {
				value = value.replaceAll(" ", "");
				res = Long.parseLong(value);
			} catch (Exception e) {
				res = null;
			}
		}
		return res;
	}
	
	public static String numberLeadingZerros(Long num, Integer digits) {
		if(num==null)
			return "";
		if(digits==null || digits==0)
			return num+"";
	    String output = Long.toString(num);
	    while (output.length() < digits) output = "0" + output;
	    return output;
	}
	
	public static Integer findMissingNumber(TreeSet<Integer>integers){
		int count = 1;
		for(Integer index : integers)
		{
			if(index!=0){
				if(index - count != 0)
					break;
				count++;
			}
		}
		
		return count;
	}
	public static String generateStringFromInteger(Integer integer,Map<Integer,String> lettersByNumber){
		String result = "";
		if(lettersByNumber==null || lettersByNumber.isEmpty())
			return result;
		
		if(lettersByNumber.containsKey(integer))
			result =  lettersByNumber.get(integer);
		
		return result;
	}

	public static TreeSet<Integer> generateIntegersFromStrings(TreeSet<String>strings,Map<String,Integer> lettersNumbers){
		TreeSet<Integer> result = new TreeSet<>();
		if(lettersNumbers==null || lettersNumbers.isEmpty())
			return result;
		
		for(String string:strings)
			result.add(lettersNumbers.get(string.toUpperCase()));
		
		return result;
	}
    public static Date convertToDate(LocalDateTime localDateTime) {
        if (localDateTime == null) return null;
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }
}
