package com.mobinets.nep.model.qosConfiguration;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class IntegerValueValidator extends ValueValidator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Integer min;
	private Integer max;
	
	/** default constructor */
	public IntegerValueValidator() {
		
	}
	
	/** full constructor */
	public IntegerValueValidator(Integer min, Integer max) {
		this.min = min;
		this.max = max;
	}
	
	public Integer getMin() {
		return min;
	}
	public void setMin(Integer min) {
		this.min = min;
	}
	public Integer getMax() {
		return max;
	}
	public void setMax(Integer max) {
		this.max = max;
	}
	
	@Override
	@JsonIgnore
	public boolean isValidFormat(String value) {
		Long integer = null;
		if(value == null || value.isEmpty())
			return true;
		try
		{
			
			integer = Long.valueOf(value.trim());
		}
		catch(Exception e)
		{
			return false;
		}
		
		if(min != null && integer < min)
			return false;
		
		if(max != null && integer > max)
			return false;
		
		return true;
	}
	
	
	
}
