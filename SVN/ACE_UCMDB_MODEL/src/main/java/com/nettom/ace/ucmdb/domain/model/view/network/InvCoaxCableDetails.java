package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;

@Entity
@Table(name = "COAX_CABLE_DETAILS_VW")
public class InvCoaxCableDetails extends InvNode{ // extends of InvNode should be removed
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -465261128755826528L;
 	private String coaxPairName;
	private String coaxSubUnitName;
	
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
 		return super.getId();
	}

	@PropertyUI(displayName = "Coax Pair", order = 0)
	@Column(name = "COAX_PAIR_NAME")
	public String getCoaxPairName() {
		return coaxPairName;
	}

	public void setCoaxPairName(String coaxPairName) {
		this.coaxPairName = coaxPairName;
	}

	@PropertyUI(displayName = "Coax Sub Unit", order = 1)
	@Column(name = "COAX_SUB_UNIT_NAME")
	public String getCoaxSubUnitName() {
		return coaxSubUnitName;
	}

	public void setCoaxSubUnitName(String coaxSubUnitName) {
		this.coaxSubUnitName = coaxSubUnitName;
	}

	@PropertyUI(displayName = "Coax Cable", order = 2)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
 		return super.getNetStatusName();
	}
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
}
