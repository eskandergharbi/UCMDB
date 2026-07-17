package com.mobinets.nep.model.qosConfiguration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class RegexValidator extends ValueValidator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String regex;
	
	/** default constructor */
	public RegexValidator() {
		
	}
	
	/** full constructor */
	public RegexValidator(String regex) {
		this.regex = regex;
	}
	public String getRegex() {
		return regex;
	}

	public void setRegex(String regex) {
		this.regex = regex;
	}
	
	@Override
	@JsonIgnore
	public boolean isValidFormat(String value) {
		try
		{
			Pattern p = Pattern.compile(regex);
			Matcher m = p.matcher(value);
			return m.matches();
		}
		catch(Exception e)
		{
			return true;
		}
	}
	
}

