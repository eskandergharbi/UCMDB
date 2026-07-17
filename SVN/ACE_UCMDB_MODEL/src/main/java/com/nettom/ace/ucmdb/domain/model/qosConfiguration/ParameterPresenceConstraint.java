package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.io.Serializable;

public class ParameterPresenceConstraint implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -3984648519749537792L;
	private String parameter;
	private boolean shouldBeFilled;
	
	/** Minimal Constructor */
	public ParameterPresenceConstraint() {
		
	}
	
	public ParameterPresenceConstraint(String parameter, boolean shouldBeFilled) {
		this.parameter = parameter;
		this.shouldBeFilled = shouldBeFilled;
	}
	
	public String getParameter() {
		return parameter;
	}
	public void setParameter(String parameter) {
		this.parameter = parameter;
	}
	public boolean isShouldBeFilled() {
		return shouldBeFilled;
	}
	public void setShouldBeFilled(boolean shouldBeFilled) {
		this.shouldBeFilled = shouldBeFilled;
	}
	
	public String toString() {
		if(parameter == null || parameter.isEmpty())
			return "";
		if(shouldBeFilled)
			return parameter + " should be filled";
		else
			return parameter + " should be filled";
	}

}
