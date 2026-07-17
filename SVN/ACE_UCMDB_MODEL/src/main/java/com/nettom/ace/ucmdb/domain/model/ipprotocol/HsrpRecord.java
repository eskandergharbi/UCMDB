package com.nettom.ace.ucmdb.domain.model.ipprotocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
public class HsrpRecord extends IpInterfaceProtocol{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public enum HsrpType {
		HSRP, VRRP, LACP, ANYCAST;
	}
	
	private Integer hsrpGroup;
	private Integer hsrpPriority;
	private String hsrpId;
	private boolean hasDefaultGroup;
	private boolean hasDefaultPriority;
	private HsrpType hsrpType = HsrpType.VRRP;
	private String track;
	private Integer reduction;
	private String authentication;
	
	
	public HsrpRecord() {
		super();
	}

	public HsrpRecord(String generateId){
		super(generateId);
	}
 
	@PropertyUI(displayName = "Group", order = 1)
	@Column(name="HsrpGroup")
	public Integer getHsrpGroup() {
		return hsrpGroup;
	}

	public void setHsrpGroup(Integer hsrpGroup) {
		this.hsrpGroup = hsrpGroup;
	}
 
	@PropertyUI(displayName = "Piority", order = 2)
	@Column(name = "HsrpPriority")
	public Integer getHsrpPriority() {
		return hsrpPriority;
	}

	public void setHsrpPriority(Integer hsrpPriority) {
		this.hsrpPriority = hsrpPriority;
	}

	@PropertyUI(displayName = "ID", order = 0)
	@Column(name = "HsrpId")
	public String getHsrpId() {
		return hsrpId;
	}

	public void setHsrpId(String hsrpId) {
		this.hsrpId = hsrpId;
	}
	
	@Column(name = "hasdefaultgroup")
	public boolean isHasDefaultGroup() {
		return hasDefaultGroup;
	}
	
	public void setHasDefaultGroup(boolean hasDefaultGroup) {
		this.hasDefaultGroup = hasDefaultGroup;
	}
	
	@Column(name = "hasdefaultpriority")
	public boolean isHasDefaultPriority() {
		return hasDefaultPriority;
	}
	
	public void setHasDefaultPriority(boolean hasDefaultPriority) {
		this.hasDefaultPriority = hasDefaultPriority;
	}
	
	@Column(name = "HsrpType")
	@Enumerated(EnumType.STRING)
	public HsrpType getHsrpType() {
		return hsrpType;
	}
	
	public void setHsrpType(HsrpType hsrpType) {
		this.hsrpType = hsrpType;
	}

	@PropertyUI(displayName = "Track", order = 3)
	@Column(name = "Track")
	public String getTrack() {
	    return track;
    }

	public void setTrack(String track) {
	    this.track = track;
    }

	@PropertyUI(displayName = "Reduction", order = 4)
	@Column(name = "Reduction")
	public Integer getReduction() {
	    return reduction;
    }

	public void setReduction(Integer reduction) {
	    this.reduction = reduction;
    }

	@PropertyUI(displayName = "Authentication", order = 5)
	@Column(name = "Authentication")
	public String getAuthentication() {
	    return authentication;
    }

	public void setAuthentication(String authentication) {
	    this.authentication = authentication;
    }
	
	@Override
	public void computeImportableId() {
		String generatedId="";
		if(hsrpId!=null){
			generatedId+=hsrpId+"_";
		}
		if(authentication!=null){
			generatedId+=authentication+"_";
		}
		if(hsrpGroup!=null){
			generatedId+=hsrpGroup+"_";
		}
		if(hsrpPriority!=null){
			generatedId+=hsrpPriority+"_";
		}
		if(indexOnSlot!=null){
			generatedId+=indexOnSlot+"_";
		}
		if(logicalInterfacename!=null){
			generatedId+=logicalInterfacename+"_";
		}
		if(nodeId!=null){
			generatedId+=nodeId+"_";
		}
		if(portIndex!=null){
			generatedId+=portIndex+"_";
		}
		setId(generatedId);
	}
	
	public HsrpRecord copy()
	{
		HsrpRecord record = new HsrpRecord(getId());
		record.setHsrpGroup(getHsrpGroup());
		record.setHsrpPriority(getHsrpPriority());
		record.setHsrpId(getHsrpId());
		record.setHasDefaultGroup(isHasDefaultGroup());
		record.setHasDefaultPriority(isHasDefaultPriority());
		record.setHsrpType(getHsrpType());
		record.setTrack(getTrack());
		record.setReduction(getReduction());
		record.setAuthentication(getAuthentication());
		return record;
	}
}
