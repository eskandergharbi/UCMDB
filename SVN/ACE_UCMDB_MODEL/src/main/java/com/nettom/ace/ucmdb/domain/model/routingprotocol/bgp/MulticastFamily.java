package com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "MULTICASTFAMILY")
public class MulticastFamily extends BGPFamily {

	private static final long serialVersionUID = 1L;
	private String versionId;
	private String bgpId;

	public MulticastFamily() {

	}

	public MulticastFamily(String id) {
		super();
		this.id = id;
	}

	@Column(name = "MULTICAST_FAMILY_ID")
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
	public void copy(MulticastFamily multicastFamily) {
		setBgpId(multicastFamily.getBgpId());
		setDumpsScript(multicastFamily.getDumpsScript());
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
