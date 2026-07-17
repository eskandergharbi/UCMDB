package com.nettom.ace.ucmdb.domain.model.slaconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "UCMDB_SLA_CONFIGURATION_VW")
public class InvSlaConfiguration extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = 5923997596272129256L;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "CATEGORY")
	@Override
	public String getName() {
		return super.getName();
	}

}
