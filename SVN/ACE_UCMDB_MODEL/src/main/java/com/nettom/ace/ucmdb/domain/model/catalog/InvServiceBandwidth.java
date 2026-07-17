package com.nettom.ace.ucmdb.domain.model.catalog;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.BandwitdthTechnology;
import com.nettom.ace.ucmdb.domain.model.network.mpls.SpeedUnit;

@Entity
@Table(name = "UCMDB_SERVICE_BANDWIDTH_VW")
public class InvServiceBandwidth extends Followed {
	private static final long serialVersionUID = -1336958828558218788L;

	private String bwName;
	private BandwitdthTechnology techno;
	private Double capacity;
	private SpeedUnit unit;
	private String description;

	
	
	public InvServiceBandwidth() {
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@PropertyUI(displayName = "BW Name",order = 0)
	@Column(name = "BW_NAME")
	public String getBwName() {
		return bwName;
	}

	public void setBwName(String bwName) {
		this.bwName = bwName;
	}

	@PropertyUI(displayName = "Capacity Value",order = 2)
	@Column(name = "CAPACITY")
	public Double getCapacity() {
		return capacity;
	}

	public void setCapacity(Double capacity) {
		this.capacity = capacity;
	}

	@PropertyUI(displayName = "Description",order = 4)
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return bwName;
	}
	
	@PropertyUI(displayName = "Unit", order = 3)

	@Column(name = "UNIT")
	@Enumerated(EnumType.STRING)
	public SpeedUnit getUnit() {
		return unit;
	}
	
	public void setUnit(SpeedUnit unit) {
		this.unit = unit;
	}
	@PropertyUI(displayName = "Techno", order = 1)
	@Column(name = "TECHNO")
	@Enumerated(EnumType.STRING)
	public BandwitdthTechnology getTechno() {
		return techno;
	}
	
	public void setTechno(BandwitdthTechnology techno) {
		this.techno = techno;
	}
	
	@Transient
	public static Set <String> getServiceBandwidthIds(List<InvServiceBandwidth> serviceBandwidths){
		Set <String> serviceBandwidthIds = new HashSet<String>();
		if(serviceBandwidths == null)
			return serviceBandwidthIds;

		for(InvServiceBandwidth serviceBandwidth:serviceBandwidths){
			if(serviceBandwidth.getId() != null){
				serviceBandwidthIds.add(serviceBandwidth.getId());
			}
		}
		return serviceBandwidthIds;
	}
}
