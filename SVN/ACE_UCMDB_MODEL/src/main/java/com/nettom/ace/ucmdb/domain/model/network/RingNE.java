package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "RING_NE")
public class RingNE extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public enum RingNeRole {
		Master, Backup, NONE
	}

	private PossibleNodeType neType;
	private String neId;
	private RingNeRole neRole = RingNeRole.NONE;
	private Boolean isReference;
	private String versionId;
	private String ringId;

	public RingNE() {

	}

	public RingNE(PossibleNodeType neType, String neId, RingNeRole neRole, String versionId) {
		this.neType = neType;
		this.neId = neId;
		this.neRole = neRole;
		this.versionId = versionId;
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NeType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNeType() {
		return neType;
	}

	public void setNeType(PossibleNodeType neType) {
		this.neType = neType;
	}

	@Column(name = "NeId")
	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	@Column(name = "NeRole")
	@Enumerated(EnumType.STRING)
	public RingNeRole getNeRole() {
		return neRole;
	}

	public void setNeRole(RingNeRole neRole) {
		this.neRole = neRole;
	}

	@Column(name = "IS_REFERENCE")
	public Boolean getIsReference() {
		return isReference;
	}

	public void setIsReference(Boolean isReference) {
		this.isReference = isReference;
	}

	@Column(name = "VersionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "RINGID")
	public String getRingId() {
		return ringId;
	}

	public void setRingId(String ringId) {
		this.ringId = ringId;
	}
	
	
}