package com.nettom.ace.ucmdb.domain.model;

public enum HSBConfigBothEndEnum {
	MAIN_HSB_SITE_B, HSB_SITE_A_MAIN, HSB_SITE_A_HSB_SITE_B, UNKNOWN;
	public static HSBConfigBothEndEnum getHSBConfigBothEndEnum(String value) {

		if (HSBConfigBothEndEnum.MAIN_HSB_SITE_B.toString().equalsIgnoreCase(value))
			return MAIN_HSB_SITE_B;
		else if (HSBConfigBothEndEnum.HSB_SITE_A_MAIN.toString().equalsIgnoreCase(value))
			return HSB_SITE_A_MAIN;
		else if (HSBConfigBothEndEnum.HSB_SITE_A_HSB_SITE_B.toString().equalsIgnoreCase(value))
			return HSB_SITE_A_HSB_SITE_B;
		return UNKNOWN;
	}

	public String toString() {

		switch (this) {
		case MAIN_HSB_SITE_B:
			return "Main - HSB Site B";
		case HSB_SITE_A_MAIN:
			return "HSB Site A - Main";
		case HSB_SITE_A_HSB_SITE_B:
			return "HSB Site A - HSB Site B";
		case UNKNOWN:
			return "";
		default:
			return "";
		}
	}

}
