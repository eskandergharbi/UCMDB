package com.nettom.ace.ucmdb.domain.model.qosConfiguration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ParameterConstraint implements Serializable {
	

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2952612287720374517L;
	
private List<ParameterPresenceConstraint> presenceConstraint = new ArrayList<ParameterPresenceConstraint>();
	
	
	/** minimal constructor */
	public ParameterConstraint() {
		
	}
	
	public List<ParameterPresenceConstraint> getPresenceConstraint() {
		return presenceConstraint;
	}
	
	public void setPresenceConstraint(List<ParameterPresenceConstraint> presenceConstraint) {
		this.presenceConstraint = presenceConstraint;
	}
	
	
	
	private boolean evaluateParamerterPresence(ParameterPresenceConstraint constraint,ParameterInstanceDto parameterInstance) {
		return !constraint.isShouldBeFilled() && parameterInstance == null || !constraint.isShouldBeFilled() && parameterInstance.getParameterValue() == null
		        || !constraint.isShouldBeFilled() && parameterInstance.getParameterValue().isEmpty()
		        || constraint.isShouldBeFilled() && parameterInstance != null && parameterInstance.getParameterValue() != null;
	}
	
	public String toString() {
		if(presenceConstraint == null || presenceConstraint.isEmpty())
			return "";
		return presenceConstraint.stream().map(constraint -> constraint.toString()).collect(Collectors.joining(","));
	}
	
	public boolean evaluate(CommandInstanceDto instance) {
	    Map<String, ParameterInstanceDto> parameterInstanceByName = new HashMap<>();
	    instance.getParameterInstances()
	            .forEach(pi -> parameterInstanceByName.put(pi.getParameterDisplayName(), pi));

	    ParameterPresenceConstraint breachedContract = presenceConstraint.stream()
	        .filter(constraint -> 
	            !evaluateParamerterPresence(
	                constraint,
	                parameterInstanceByName.get(constraint.getParameter())
	            )
	        )
	        .findFirst()
	        .orElse(null);

	    return breachedContract == null;
	}

	
	
}
