package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.util.ArrayList;
import java.util.List;

public class CommandDescriptor extends Descriptor {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3563989881648647931L;
	private List<ParameterConstraint> parameterConstraints = new ArrayList<>();

	/** default constructor */
	public  CommandDescriptor() {
		
	}
	
	/** full constructor */
	public CommandDescriptor(List<ParameterConstraint> parameterConstraints, List<OS> compatibleOS) {
		this.parameterConstraints = parameterConstraints;
		this.compatibleOS = compatibleOS;
	}
	
	public List<ParameterConstraint> getParameterConstraints() {
		return parameterConstraints;
	}

	public void setParameterConstraints(List<ParameterConstraint> parameterConstraints) {
		this.parameterConstraints = parameterConstraints;
	}
	

}
