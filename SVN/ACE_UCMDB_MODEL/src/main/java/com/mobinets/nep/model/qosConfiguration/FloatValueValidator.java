package com.mobinets.nep.model.qosConfiguration;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class FloatValueValidator extends ValueValidator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private Float min;
	private Float max;
	
	/**  default descriptor */
	public FloatValueValidator() {
		
	}
	
	/** full constructor */
	public FloatValueValidator(Float min, Float max) {
		this.min = min;
		this.max = max;
	}

	public Float getMin() {
		return min;
	}

	public void setMin(Float min) {
		this.min = min;
	}

	public Float getMax() {
		return max;
	}

	public void setMax(Float max) {
		this.max = max;
	}
	
	@Override
	@JsonIgnore
	public boolean isValidFormat(String value) {
		Float integer = null;
		try
		{
			integer = Float.valueOf(value);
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
