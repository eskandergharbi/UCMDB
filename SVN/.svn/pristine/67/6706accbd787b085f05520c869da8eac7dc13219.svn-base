package com.nettom.ace.ucmdb.domain.model.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class DateUtils {
	
	private static final Log log = LogFactory.getLog(DateUtils.class);
	public static final String LONG_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
	public static final String MM_DD_YYYY_HH_MM_SS = "MM-dd-yyyy H:mm:ss";

	public static String getChoiceOfDateFormat() {

		return MM_DD_YYYY_HH_MM_SS;
	}
	public static String convertStringDateToOtherFormat(String value, SimpleDateFormat dateFormatter1, SimpleDateFormat dateFormatter2) {
		
		try
		{
			if(value != null)
				value = dateFormatter2.format(dateFormatter1.parse(value));
		}
		catch(ParseException e)
		{
			log.debug(e.getMessage());
		}
		catch(Exception e)
		{
			log.debug(e.getMessage());
		}
		return value;
	}
	
	public static boolean isValidDate(LocalDateTime localDateTime) {
		
		Date date=Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
		
		if(date == null)
			return true;
		
		Calendar cal = Calendar.getInstance();
		cal.setLenient(false);
		cal.setTime(date);
		try
		{
			cal.getTime();
			if(cal.get(Calendar.YEAR) <= 9999 && cal.get(Calendar.YEAR) >= -4712)
				return true;
			else
				return false;
		}
		catch(Exception e)
		{
			System.out.println("Invalid date: " + e.getMessage());
			return false;
		}
	}
	
	public enum DayOfWeek{
		Sunday(Calendar.SUNDAY),Monday(Calendar.MONDAY),Tuesday(Calendar.TUESDAY),Wednesday(Calendar.WEDNESDAY),
		Thursday(Calendar.THURSDAY),Friday(Calendar.FRIDAY),Saturday(Calendar.SATURDAY); 
		
		private Integer dayIndex;
		
		DayOfWeek(Integer dayIndex){
			this.dayIndex=dayIndex;
		}
		
		public static DayOfWeek fromDayIndex(Integer dayIndex){
			switch(dayIndex){
			case Calendar.SUNDAY:
				return Sunday;
			case Calendar.MONDAY:
				return Monday;
			case Calendar.TUESDAY:
				return Tuesday;
			case Calendar.WEDNESDAY:
				return Wednesday;
			case Calendar.THURSDAY:
				return Thursday;
			case Calendar.FRIDAY:
				return Friday;
			case Calendar.SATURDAY:
				return Saturday;
				default:
					return DayOfWeek.Sunday;
			}
		}
		
		public int toDayIndex(){
			return dayIndex;
		}
	}
	
	public static Date getPreviousDate(Date _date)
	{
		if(_date != null)
		{
			// Use the Calendar class to get previous day
	        Calendar calendar = Calendar.getInstance();
	        calendar.setTime(_date);
	        calendar.add(Calendar.DAY_OF_YEAR, -1);
	        return calendar.getTime();
		}
		return null;
	}
	
	public static boolean is14DaysDecomissioned(Date date, LocalDate today, SimpleDateFormat formatter, ZoneId zoneId) {
		if(date == null)
			return false;
		try
		{
			if(getDateFromString(formatter.format(date), formatter).toInstant().atZone(zoneId).toLocalDate().until(today, ChronoUnit.DAYS) > 14)
				return true;
		}
		catch(Exception e)
		{
			log.error(e.getMessage(), e);
		}
		return false;
	}
	
	public static Date getDateFromString(String str, SimpleDateFormat formatter) {
		if (str != null && !str.isEmpty()) {
			try {
				return formatter.parse(str);
			} catch (ParseException e) {
				log.error(e.getMessage(), e);
				return null;
			}
		}
		return null;
	}
}
