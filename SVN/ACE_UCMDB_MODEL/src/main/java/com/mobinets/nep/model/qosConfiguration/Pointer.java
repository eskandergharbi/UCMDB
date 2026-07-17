package com.mobinets.nep.model.qosConfiguration;

import java.util.ArrayList;
import java.util.List;

public class Pointer extends ValueValidator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String commandName;
	private String parameterName;
	private List<ValueValidator> validators = new ArrayList<>();
	
	public Pointer() {
		
	}
	
	public Pointer(String commandName, String parameterName) {
		
	}

	public String getCommandName() {
		return commandName;
	}

	public void setCommandName(String commandName) {
		this.commandName = commandName;
	}

	public String getParameterName() {
		return parameterName;
	}

	public void setParameterName(String parameterName) {
		this.parameterName = parameterName;
	}

	public List<ValueValidator> getValidators() {
		return validators;
	}

	public void setValidators(List<ValueValidator> validators) {
		this.validators = validators;
	}
	
}
