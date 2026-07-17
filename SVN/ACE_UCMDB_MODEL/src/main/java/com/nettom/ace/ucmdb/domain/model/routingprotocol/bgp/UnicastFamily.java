package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;

@Entity
@Table(name = "UNICAST_FAMILY")
public class UnicastFamily extends BGPFamily {

	private static final long serialVersionUID = 1L;
	private String versionId;
	private String bgpId;

	public UnicastFamily() {
		// TODO Auto-generated constructor stub
	}

	public UnicastFamily(String id) {
		super();
		this.id = id;
	}

	@Column(name = "UNICAST_FAMILY_ID")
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

	@Column(name = "FamilyCommand")
	@Lob
	public String getFamilyCommand() {
		return super.getFamilyCommand();
	}

	public void setFamilyCommand(String familyCommand) {
		super.setFamilyCommand(familyCommand);
	}
}
