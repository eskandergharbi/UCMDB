package com.nettom.ace.ucmdb.domain.model.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum YesNoOption {
	Yes,No;

	public Boolean toBooleanValue(){
		switch (this){
		case Yes:
			return true;
		case No:
			return false;

		default:
			return false;
		}
	}

	public static YesNoOption fromBooleanValue(Boolean value){
		if(value==null)
			return null;
		if(value)
			return Yes;
		return No;
	}

	public static List<YesNoOption> toList(){
		return new ArrayList<YesNoOption>(Arrays.asList(YesNoOption.values()));
	}

	public static YesNoOption valueOfString(String value){
		if(value==null || value.isEmpty())
			return null;
		if(Yes.toString().equalsIgnoreCase(value))
			return Yes;
		if(No.toString().equalsIgnoreCase(value))
			return No;
		return null;
	}

	@Override
	public String toString() {
		switch (this){
		case Yes:
			return "Yes";
		case No:
			return "No";
		default:
			return "No";
		}
	}
}
