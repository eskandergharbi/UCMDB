package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.ArrayList;
import java.util.List;

import com.mobinets.nep.model.qosConfiguration.ValueValidator;

public class ParameterDescriptor extends Descriptor {


	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6688133423803293063L;
	private List<ValueValidator> valueValidators = new ArrayList<ValueValidator>();
	private boolean isMandatory;
	
	/** default constructor */
	public ParameterDescriptor() {
		
	}
	
	/** full constructor */
	public ParameterDescriptor(List<ValueValidator> formatValidators, List<OS> compatibleOS, boolean isMandatory) {
		super();
		this.valueValidators = formatValidators;
		this.compatibleOS = compatibleOS;
		this.isMandatory = isMandatory;
	}

	
	public List<ValueValidator> getValueValidators() {
		return valueValidators;
	}

	public void setValueValidators(List<ValueValidator> valueValidators) {
		this.valueValidators = valueValidators;
	}

	public boolean isMandatory() {
		return isMandatory;
	}

	public void setMandatory(boolean isMandatory) {
		this.isMandatory = isMandatory;
	}

}
