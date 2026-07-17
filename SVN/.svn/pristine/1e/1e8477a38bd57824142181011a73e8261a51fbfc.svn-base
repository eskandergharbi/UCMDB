package com.nettom.ace.ucmdb.utils;

public class CellUtil {

	public static String getCGIFragment(String value, int nb) {
		int X = 0;
		if (value != null) {
			X = value.length() - nb;
			if (X > 0) {
				value = value.substring(0, nb);
			} else if (X < 0) {
				for (int i = 0; i < Math.abs(X); i++) {
					value = value.replace(value, "0" + value);
				}
			}
		} else {
			value = "";
			for (int i = 0; i < nb - X; i++) {
				value += 0;
			}
		}
		return value;
	}
}
