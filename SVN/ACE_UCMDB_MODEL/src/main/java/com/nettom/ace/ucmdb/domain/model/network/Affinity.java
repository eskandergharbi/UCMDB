package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "AFFINITY")
public class Affinity extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String affinityId;
	private String name;
	private String adminGroup;
	private String bitMask;
	private String comment;
	
	public Affinity() {
		super();
	}
	
	public Affinity(String id) {
		super(id);
	}
	
	@Id
	@Column(name = "AFFINITYID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "IDENTIFIER")
	public String getAffinityId() {
		return affinityId;
	}
	
	public void setAffinityId(String affinityId) {
		this.affinityId = affinityId;
	}
	
	@Column(name = "Name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "ADMIN_GROUP")
	public String getAdminGroup() {
		return adminGroup;
	}
	
	public void setAdminGroup(String adminGroup) {
		this.adminGroup = adminGroup;
	}
	
	@Column(name = "BITMASK")
	public String getBitMask() {
		return bitMask;
	}
	
	public void setBitMask(String bitMask) {
		this.bitMask = bitMask;
	}
	
	
	@Column(name = "COMMENTS")
	public String getComment() {
		return comment;
	}
	
	public void setComment(String comment) {
		this.comment = comment;
	}

	@Override
    public String toString() {
	    return "Affinity [ID=" + affinityId + ", Name=" + name + "]";
    }
	
	
}
