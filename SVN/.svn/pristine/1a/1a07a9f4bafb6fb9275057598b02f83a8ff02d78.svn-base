package com.nettom.ace.ucmdb.domain.model.vlan;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "VLANRANGE")
public class VlanRange extends Followed {
	
	private static final long serialVersionUID = 1L;
	
	private Integer fromVlanTag;
	private Integer toVlanTag;
	private String description;
	private String versionId;
	
	// Constructors
	/** default constructor */
	public VlanRange() {
		super();
	}
	
	/** minimal constructor */
	public VlanRange(String id) {
		super(id);
	}
	
	public VlanRange(String id, int fromVlan, int toVlan, String description, String versionId) {
		super(id);
		this.fromVlanTag = fromVlan;
		this.toVlanTag = toVlan;
		this.description = description;
		this.versionId = versionId;
	}

	@Id
	@Column(name = "VLANRANGEID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "FROMVLANTAG")
	public Integer getFromVlanTag() {
		return fromVlanTag;
	}
	
	public void setFromVlanTag(Integer fromVlanTag) {
		this.fromVlanTag = fromVlanTag;
	}
	
	@Column(name = "TOVLANTAG")
	public Integer getToVlanTag() {
		return toVlanTag;
	}
	
	public void setToVlanTag(Integer toVlanTag) {
		this.toVlanTag = toVlanTag;
	}
	
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
}
