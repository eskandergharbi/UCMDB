package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "SITE_POWER_COOLING_VW")
public class InvSitePowerCooling  extends InvNode{

	
	private static final long serialVersionUID = -8523762017021124433L;
	private String versionId;
	
	@Id
	@Override
	@Column(name = "siteid")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "Site Name", order = 0)
	@Column(name = "name")
	@Override
	public String getSiteName() {
		// TODO Auto-generated method stub
		return super.getSiteName();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
