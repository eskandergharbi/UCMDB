package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ENODEB_TYPE_VW")
public class ENodeBType extends NodeType {
	
/**
	 * 
	 */
	private static final long serialVersionUID = 6039174236678715145L;
	private String roleTypeContainer;
	 private Float maxNbCells;
     private Float maxNbOutgoingPorts;
     private Float maxNbUsersSupp;
     private Float uplinkPeakThroughput;
     private Float downlinkPeakThroughput;
     private Float maxPowerInDownlink;
	 private String dType;
	 private Boolean tddSupported;
	 private Boolean uplink64QAMSupported;
	 private Boolean icicSupported;
	 
	@Column(name = "ROLE_TYPE_CONTAINER")
	public String getRoleTypeContainer() {
		return roleTypeContainer;
	}
	
	@Id
	@Column(name = "type_id")
	@Override
	public String getId() {
		return super.getId();
	}


	public void setRoleTypeContainer(String roleTypeContainer) {
		this.roleTypeContainer = roleTypeContainer;
	}

	@Column(name = "MaxNbCells")
	public Float getMaxNbCells() {
		return maxNbCells;
	}

	public void setMaxNbCells(Float maxNbCells) {
		this.maxNbCells = maxNbCells;
	}

	@Column(name = "MaxNbOutgoingPorts")
	public Float getMaxNbOutgoingPorts() {
		return maxNbOutgoingPorts;
	}

	public void setMaxNbOutgoingPorts(Float maxNbOutgoingPorts) {
		this.maxNbOutgoingPorts = maxNbOutgoingPorts;
	}

	@Column(name = "MaxNbUsersSupp")
	public Float getMaxNbUsersSupp() {
		return maxNbUsersSupp;
	}

	public void setMaxNbUsersSupp(Float maxNbUsersSupp) {
		this.maxNbUsersSupp = maxNbUsersSupp;
	}

	@Column(name = "UplinkPeakThroughput")
	public Float getUplinkPeakThroughput() {
		return uplinkPeakThroughput;
	}

	public void setUplinkPeakThroughput(Float uplinkPeakThroughput) {
		this.uplinkPeakThroughput = uplinkPeakThroughput;
	}

	@Column(name = "DownlinkPeakThroughput")
	public Float getDownlinkPeakThroughput() {
		return downlinkPeakThroughput;
	}

	public void setDownlinkPeakThroughput(Float downlinkPeakThroughput) {
		this.downlinkPeakThroughput = downlinkPeakThroughput;
	}

	@Column(name = "MaxPowerInDownlink")
	public Float getMaxPowerInDownlink() {
		return maxPowerInDownlink;
	}

	public void setMaxPowerInDownlink(Float maxPowerInDownlink) {
		this.maxPowerInDownlink = maxPowerInDownlink;
	}
	@Column(name = "DTYPE")
	public String getdType() {
		return dType;
	}
	public void setdType(String dType) {
		this.dType = dType;
	}
	
	@Column(name = "TddSupported")
	public Boolean getTddSupported() {
		if(tddSupported != null)
			return tddSupported;
		return false;
	}
	
	public void setTddSupported(Boolean tddSupported) {
		this.tddSupported = tddSupported;
	}
	
	@Column(name = "Uplink64QAMSupported")
	public Boolean getUplink64QAMSupported() {
		if(uplink64QAMSupported != null)
			return uplink64QAMSupported;
		return false;
	}
	
	public void setUplink64QAMSupported(Boolean uplink64QAMSupported) {
		this.uplink64QAMSupported = uplink64QAMSupported;
	}
	
	@Column(name = "IcicSupported")
	public Boolean getIcicSupported() {
		if(icicSupported != null)
			return icicSupported;
		else
			return false;
	}
	
	public void setIcicSupported(Boolean icicSupported) {
		this.icicSupported = icicSupported;
	}
	
}