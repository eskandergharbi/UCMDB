package com.mobinets.nep.model.qosConfiguration;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.QosConfigurationEnums;
import com.nettom.ace.ucmdb.domain.model.utils.NptUtils;

public class ConstantValueValidator extends ValueValidator {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Log log = LogFactory.getLog(ConstantValueValidator.class);

	private String possibleValues;
	
	/** default constructor */
	public ConstantValueValidator() {
		
	}
		
	public String getPossibleValues() {
		return possibleValues;
	}

	public void setPossibleValues(String possibleValues) {
		this.possibleValues = possibleValues;
	}

	@JsonIgnore
	public List<String> getPossibleValuesList() {
		return NptUtils.convertStringToList(possibleValues, QosConfigurationEnums.SPLIT_SEPERATOR);
	}
	
	@JsonIgnore
	public void setPossibleValuesList(List<String> possibleValues) { 
		this.possibleValues =  NptUtils.convertListToString(possibleValues, QosConfigurationEnums.SPLIT_SEPERATOR);
	}
	
	@Override
	@JsonIgnore
	public boolean isValidFormat(String value) {
		boolean matches = false;
		try {
			matches =  getPossibleValues().toLowerCase().contains(value.toLowerCase());
		}catch(Exception e){
			log.error(e.getMessage(), e);
		}
		return matches;
	}
}

