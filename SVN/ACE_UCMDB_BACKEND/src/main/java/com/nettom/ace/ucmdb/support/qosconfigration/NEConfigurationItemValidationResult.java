package com.nettom.ace.ucmdb.support.qosconfigration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.qosConfiguration.NEConfigurationItem;

public class NEConfigurationItemValidationResult implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8027694985998433859L;
	private NEConfigurationItem neConfigurationItem = new NEConfigurationItem();
	private List<UcmdbException> errors = new ArrayList<UcmdbException>();
	//private List<NptWarning> warnings = new ArrayList<NptWarning>();
	
	public NEConfigurationItemValidationResult() {
		
	}
	
	public NEConfigurationItem getNeConfigurationItem() {
		return neConfigurationItem;
	}
	
	public void setNeConfigurationItem(NEConfigurationItem neConfigurationItem) {
		this.neConfigurationItem = neConfigurationItem;
	}
	
	public List<UcmdbException> getErrors() {
		return errors;
	}
	
	public void setErrors(List<UcmdbException> errors) {
		this.errors = errors;
	}
	/*
	public List<NptWarning> getWarnings() {
		return warnings;
	}
	
	public void setWarnings(List<NptWarning> warnings) {
		this.warnings = warnings;
	}*/
	
}
