package com.nettom.ace.ucmdb.ui.utils;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class MathematicalUtils {
	public static float round(float value, int rpl) {
		float p = (float)Math.pow(10,rpl);
		value = value * p;
		float tmp = Math.round(value);
		return (float)tmp/p;
	}
	public static float Round(double value, int rpl) {
		float p = (float)Math.pow(10,rpl);
		value = value * p;
		float tmp = Math.round(value);
		return (float)tmp/p;
	}
	public static String twoDigitsFraction(double number){
		DecimalFormat df= new DecimalFormat();
		DecimalFormatSymbols symbols = DecimalFormatSymbols.getInstance();
		symbols.setDecimalSeparator('.');
		df.setDecimalFormatSymbols(symbols);
		df.setMinimumFractionDigits(0);
		df.setMaximumFractionDigits(2);
		return df.format(number);
	}
	public static double convertToDd(int degrees, int minutes, double seconds)
	{
		double conversion;
		conversion = (degrees) + (minutes * 1/(double)60 ) + (seconds * 1/60 * 1/60);
		return (Math.round(conversion*100000))/(double)100000;        
	}
}
