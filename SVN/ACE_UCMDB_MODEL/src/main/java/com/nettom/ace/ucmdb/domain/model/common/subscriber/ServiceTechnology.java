package com.nettom.ace.ucmdb.domain.model.common.subscriber;

public enum ServiceTechnology {
	Copper, Fiber;

	public static ServiceTechnology getDefaultServiceTechnology() {
		return Copper;
	}

	public static ServiceTechnology valueOfString(String value) {
		if (value == null || value.isEmpty())
			return null;
		if (Copper.toString().equalsIgnoreCase(value))
			return Copper;

		if (Fiber.toString().equalsIgnoreCase(value))
			return Fiber;

		return null;

	}
}
