package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;

@Entity
@Table(name = "RING_LINK")
public class RingLink extends Followed implements NptObject<RingLink> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String linkId;
	private String versionId;
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		return 0;
	}
	
	@Override
	@Transient
	public String getEntryName() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}
	
	@Override
	@Transient
	public String getNptName() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	@Transient
	public RingLink getNptView() {
		return this;
	}

	@Column(name = "LinkId", nullable = false)
	public String getLinkId() {
		return linkId;
	}

	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}
	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
}