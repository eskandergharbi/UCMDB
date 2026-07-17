package com.nettom.ace.ucmdb.domain.model.view;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;

@Entity
@Table(name = "GIS_VW")
public class InvGis extends InvNode{ // extends of InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = 3927453392447167239L;
	private String moName;
	private String versionId;
	private String address;
	private String zoneName;
	
	@Id
	@Column(name = "siteid")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}

	@PropertyUI(displayName = "Mo Name", order = 0)
	@Column(name = "MO_NAME")
	public String getMoName() {
		return moName;
	}

	public void setMoName(String moName) {
		this.moName = moName;
	}

	@PropertyUI(displayName = "Site", order = 1)
	@Override
	public String getName() {
		return super.getName();
	}
	
	@PropertyUI(displayName = "Longitude", order = 2)
	@Column(name = "Longitude")
	@Override
	public Double getSiteLong() {
		return super.getSiteLong();
	}
	
	@PropertyUI(displayName = "Latitude", order = 3)
	@Column(name = "Latitude")
	@Override
	public Double getSiteLat() {
		// TODO Auto-generated method stub
		return super.getSiteLat();
	}
	
	@PropertyUI(displayName = "MR_Province", order = 4)
	public String getAddress() {
		return address;
	}

	@PropertyUI(displayName = "MR_State", order = 5)
	@Column(name = "ZONE_NAME")
	public String getZoneName() {
		return zoneName;
	}

	public void setZoneName(String zoneName) {
		this.zoneName = zoneName;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
}
