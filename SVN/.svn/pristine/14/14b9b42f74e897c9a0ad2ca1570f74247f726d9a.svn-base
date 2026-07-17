package com.nettom.ace.ucmdb.domain.model.ipaddress;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.IPStatus;
import com.nettom.ace.ucmdb.domain.model.utils.ipmpls.IPSubnetUtils;

@Entity
@Table(name = "IPRANGE")
public class IPRange extends Followed {
	
	private static final long serialVersionUID = 1L;
	
	private String fromIP;
	private String toIP;
	private String mask;
	private String description;
	private IPStatus rangeStatus;
	private String versionId;
	private String zone;
	private String requester;
	private LocalDateTime date;
	private String assignedBy;
	private String site;
	private String role;
	
	private int fromIpInt = -1, toIpInt = -1;
	
	// Constructors
	/** default constructor */
	public IPRange() {
	}
	
	/** minimal constructor */
	public IPRange(String id) {
		super(id);
	}
	
	public IPRange(String id, String fromIP, String toIP, String mask, String description, IPStatus rangeStatus, String versionId) {
		super(id);
		this.fromIP = fromIP;
		this.toIP = toIP;
		this.mask = mask;
		this.description = description;
		this.rangeStatus = rangeStatus;
		this.versionId = versionId;
		setFromIpToInt();
		setToIpToInt();
	}
	
	@Id
	@Column(name = "IPRANGEID", nullable = false)
	public String getIPRangeId() {
		return this.id;
	}
	
	public void setIPRangeId(String id) {
		this.id = id;
	}
	
	@Column(name = "FROMIP")
	public String getFromIP() {
		return fromIP;
	}
	
	public void setFromIP(String fromIP) {
		this.fromIP = fromIP;
		setFromIpToInt();
	}
	
	@Column(name = "TOIP")
	public String getToIP() {
		return toIP;
	}
	
	public void setToIP(String toIP) {
		this.toIP = toIP;
		setToIpToInt();
	}
	
	@Column(name = "MASK")
	public String getMask() {
		return mask;
	}

	public String x() {
		return mask;
	}
	
	public void setMask(String mask) {
		this.mask = mask;
	}
	
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "RANGESTATUS")
	@Enumerated(EnumType.STRING)
	public IPStatus getRangeStatus() {
		return rangeStatus;
	}
	
	public void setRangeStatus(IPStatus rangeStatus) {
		this.rangeStatus = rangeStatus;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "ZONE_ID")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;
	}

	@Column(name = "REQUESTER")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	@Column(name = "ASSIGNEDBY")
	public String getAssignedBy() {
		return assignedBy;
	}

	public void setAssignedBy(String assignedBy) {
		this.assignedBy = assignedBy;
	}

	@Column(name = "IPRANGEDATE")
	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	
	@Column(name = "SITEID")
	public String getSite() {
	    return site;
    }

	public void setSite(String site) {
	    this.site = site;
    }
	
	@Transient
	private void setFromIpToInt() {
		try {
			fromIpInt = IPSubnetUtils.toInteger(fromIP);
		}catch(Exception e) {
			fromIpInt = -1;
		}
	}
	
	@Transient
	private void setToIpToInt() {
		try {
			toIpInt = IPSubnetUtils.toInteger(toIP);
		}catch(Exception e) {
			toIpInt = -1;
		}
	}

	@Transient
	public int getFromIpInt() {
		return fromIpInt;
	}
	
	@Transient
	public int getToIpInt() {
		return toIpInt;
	}

	@Column(name="ROLE")
	public String getRole() {
	    return role;
    }

	public void setRole(String role) {
	    this.role = role;
    }
}
