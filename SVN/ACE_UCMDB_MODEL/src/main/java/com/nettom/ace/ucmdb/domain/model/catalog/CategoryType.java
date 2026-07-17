package com.nettom.ace.ucmdb.domain.model.catalog;

import java.io.Serializable;

public enum CategoryType implements Serializable {
	CATALOG(1),
	NODE(2);

	private int value;

	private CategoryType(int value) {
		this.value = value;
	}

	public int toInt() {
		return value;
	}

	//Should be discussed for the default values ???!!!!
	public static CategoryType fromInt(int value) {
		switch (value)
		{

		case 2:
			return NODE;
		case 1:
			return CATALOG;
		}
		return null;
	}

	@Override
	public String toString() {
		switch (this)
		{
		case NODE:
			return "NODE";
		case CATALOG:
			return "CATALOG";

		}
		return null;
	}
}
