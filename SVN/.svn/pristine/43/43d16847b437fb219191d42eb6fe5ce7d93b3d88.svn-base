package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Entity;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class LoopBackInterface extends LogicalInterface {

	private static final long serialVersionUID = 1L;

	public LoopBackInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.LOOPBACK);

	}

	@Transient
	public boolean isLoopBack() {
		return true;
	}
}