package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "L2VPN_FAMILY")
public class L2VPNFamily extends BGPFamily {

	private static final long serialVersionUID = 1L;
	private String versionId;
	private String bgpId;

	public L2VPNFamily() {

	}

	public L2VPNFamily(String id) {
		super();
		this.id = id;
	}

	@Column(name = "L2VPN_FAMILY_ID")
	@Id
	public String getId() {
		return super.getId();
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "BGP_ID")
	public String getBgpId() {
		return bgpId;
	}

	public void setBgpId(String bgpId) {
		this.bgpId = bgpId;
	}

	@Transient
	public void copy(L2VPNFamily l2vpnFamily) {
		setBgpId(l2vpnFamily.getBgpId());
		setDumpsScript(getDumpsScript());
	}

	@Column(name = "FamilyCommand")
	@Lob
	public String getFamilyCommand() {
		return super.getFamilyCommand();
	}

	public void setFamilyCommand(String familyCommand) {
		super.setFamilyCommand(familyCommand);
	}

	@Override
	protected void computeImportableId() {
		String generatedId = "";
		if (versionId != null) {
			generatedId += versionId + "_";
		}
		if (bgpId != null) {
			generatedId += bgpId + "_";
		}

		setId(generatedId);
	}
}
