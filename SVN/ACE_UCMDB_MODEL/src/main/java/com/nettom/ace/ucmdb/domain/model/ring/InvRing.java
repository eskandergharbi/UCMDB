package com.nettom.ace.ucmdb.domain.model.ring;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "UCMDB_CONFIGURED_RING_VW")
public class InvRing extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5868182153607370370L;
	private String versionId;
	
	@Id
	@Column(name = "id")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Column(name = "ringname")
	@Override
	public String getName() {
		return super.getName();
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	


}
