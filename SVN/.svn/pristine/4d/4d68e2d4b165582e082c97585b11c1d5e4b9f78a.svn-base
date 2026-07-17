package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.Encapsulation;
import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class BDInterface extends PortChannelInterface {
	
	private static final long serialVersionUID = 1L;
	
	private String splitHorizon;//optional
	private Encapsulation encapsulation;//optional
	
	public BDInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.BDI);
	}

	@Column(name = "splitHorizon")
	public String getSplitHorizon() {
		return splitHorizon;
	}

	public void setSplitHorizon(String splitHorizon) {
		this.splitHorizon = splitHorizon;
	}

	@Column(name = "encapsulation")
	public Encapsulation getEncapsulation() {
		return encapsulation;
	}

	public void setEncapsulation(Encapsulation encapsulation) {
		this.encapsulation = encapsulation;
	}
}