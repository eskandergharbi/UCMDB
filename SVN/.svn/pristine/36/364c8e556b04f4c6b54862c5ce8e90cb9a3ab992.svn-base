package com.nettom.ace.ucmdb.domain.model.mpls.vpn;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.mpls.vpn.Vpn.VrfStatus;

@Entity
public class VpnRange extends Followed {
	
	private static final long serialVersionUID = 1L;
	
	private Long fromRd;
	private Long toRd;
	private String description;
	private String versionId;
	private VrfStatus vrfStatus;
	private String zone;
	private String owner;
	private String assignedBy;
	
	// Constructors
	/** default constructor */
	public VpnRange() {
		super();
	}
	
	/** minimal constructor */
	public VpnRange(String id) {
		super(id);
	}
	
	public VpnRange(String id, Long fromRd, Long toRd, String description, String versionId) {
		super(id);
		this.fromRd = fromRd;
		this.toRd = toRd;
		this.description = description;
		this.versionId = versionId;
	}
	
	@Id
	@Column(name = "VPNRANGEID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "FROMRD")
	public Long getFromRd() {
		return fromRd;
	}
	
	public void setFromRd(Long from) {
		this.fromRd = from;
	}
	
	@Column(name = "TORD")
	public Long getToRd() {
		return toRd;
	}
	
	public void setToRd(Long to) {
		this.toRd = to;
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
	
	@Column(name = "vrfstatus")
	@Enumerated(EnumType.STRING)
	public VrfStatus getVrfStatus() {
		return vrfStatus;
	}
	
	public void setVrfStatus(VrfStatus vrfStatus) {
		this.vrfStatus = vrfStatus;
	}
	
	@Column(name = "zone")
	public String getZone() {
		return zone;
	}
	
	public void setZone(String zone) {
		this.zone = zone;
	}
	
	@Column(name = "owner")
	public String getOwner() {
		return owner;
	}
	
	public void setOwner(String owner) {
		this.owner = owner;
	}
	
	@Column(name = "assignedBy")
	public String getAssignedBy() {
		return assignedBy;
	}
	
	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}
}
