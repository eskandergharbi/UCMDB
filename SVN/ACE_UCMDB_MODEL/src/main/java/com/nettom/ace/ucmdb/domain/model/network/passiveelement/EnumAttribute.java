package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import java.util.LinkedList;
import java.util.List;

public class EnumAttribute extends AttributeType {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private List<String> possibleValues = new LinkedList<>();
	
	@Override
	public String getQualifiedName() {
		return "Enumaration";
	}
	
	public List<String> getPossibleValues() {
		return possibleValues;
	}
	
	public void setPossibleValues(List<String> possibleValues) {
		this.possibleValues = possibleValues;
	}
	
	@Override
	public Class<?> getEquivalentJavaClass() {
		return String.class;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof EnumAttribute)
			return getPossibleValues().equals(((EnumAttribute) obj).getPossibleValues());
		
		return false;
	}
}
