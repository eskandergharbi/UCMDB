package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class SystemInterface extends LogicalInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public SystemInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.SYSTEM);
	}
	
	@Transient
	public boolean isSystemInterface() {
		return true;
	}
	
	@Transient
	public boolean isLoopBack() {
		return true;
	}		
}