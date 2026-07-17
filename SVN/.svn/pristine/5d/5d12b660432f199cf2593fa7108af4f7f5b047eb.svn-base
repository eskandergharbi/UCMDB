package com.nettom.ace.ucmdb.domain.model;

public enum HSBConfigTypeEnum {
	BOTHENDS, SITE_A, SITE_B, UNKNOWN;

	public static HSBConfigTypeEnum getHSBConfigTypeEnum(String value) {

		if (HSBConfigTypeEnum.BOTHENDS.toString().equalsIgnoreCase(value))
			return BOTHENDS;
		else if (HSBConfigTypeEnum.SITE_A.toString().equalsIgnoreCase(value))
			return SITE_A;
		else if (HSBConfigTypeEnum.SITE_B.toString().equalsIgnoreCase(value))
			return SITE_B;
		return UNKNOWN;
	}

	public String toString() {

		switch (this) {
		case BOTHENDS:
			return "Both Ends";
		case SITE_A:
			return "Site A";
		case SITE_B:
			return "Site B";
		case UNKNOWN:
			return "";
		default:
			return "";
		}
	}

}
