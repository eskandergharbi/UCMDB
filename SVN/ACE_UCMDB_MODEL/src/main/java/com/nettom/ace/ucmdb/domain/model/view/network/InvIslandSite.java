package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ISLAND_SITE_VW")
public class InvIslandSite extends InvNode { // extends InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = 5295793689975582803L;
	
	@Id
	@Column(name = "SITEID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	

}
