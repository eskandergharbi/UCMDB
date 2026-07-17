package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "DISTRIBUTION_FRAME_CONNECTIVITY_VW")
public class InvDistributionFrameConnectivity extends InvNode{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6806877141510888101L;
 	
	@Id
	@Override
	@Column(name = "MDFID")
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@PropertyUI(displayName = "Name", order = 0)
	@Override
	@Column(name = "NAME")
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
