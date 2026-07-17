package com.nettom.ace.ucmdb.domain.model.vlan;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "VLAN")
public class Vlan extends Followed {

	private static final long serialVersionUID = 1L;

	public enum VlanStatus {
		Free, NotFree;

		public String toString() {
			switch (this) {
			case Free:
				return "Free";
			case NotFree:
				return "Not Free";
			default:
				break;
			}
			return super.toString();
		}
	}

	private Integer vlanTag;
	private String description;
	private String versionId;
	private String vlanRange;
	private String circuitType;

	// Constructors
	/** default constructor */
	public Vlan() {
		super();
	}

	/** minimal constructor */
	public Vlan(String id) {
		super(id);
	}

	public Vlan(Integer vlanTag) {
		this.vlanTag = vlanTag;
	}

	@Id
	@Column(name = "VLANID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VLANTAG")
	public Integer getVlanTag() {
		return vlanTag;
	}

	public void setVlanTag(Integer vlanTag) {
		this.vlanTag = vlanTag;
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

	@Column(name = "VLANRANGEID")
	public String getVlanRange() {
		return vlanRange;
	}

	public void setVlanRange(String vlanRange) {
		this.vlanRange = vlanRange;
	}

	@Column(name = "VLANCIRCUITTYPEID")
	public String getCircuitType() {
		return circuitType;
	}

	public void setCircuitType(String circuitType) {
		this.circuitType = circuitType;
	}
}
