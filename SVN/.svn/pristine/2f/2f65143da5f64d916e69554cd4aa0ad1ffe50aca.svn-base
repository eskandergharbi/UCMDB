package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;

@Entity
@Table(name = "E1STATUS_VW")
public class InvTrLinkE1Status implements PersistentEntity<String> {


	private String objectId;
	private String versionId;
	private Integer Defected;
	private Integer Reserved;
	private Integer ConvertedToLan;
	private String id;



	@Id
	@Column(name = "TRLINKID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "OBJECTID", length = 200)
	@PropertyUI(displayName = "Transmission Link ID", order = 0)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "DEFECTED")
	@PropertyUI(displayName = "Defective", order = 1)
	public Integer getDefected() {
		return Defected;
	}

	public void setDefected(Integer defected) {
		Defected = defected;
	}

	@Column(name = "RESERVED")
	@PropertyUI(displayName = "Reserved", order = 2)
	public Integer getReserved() {
		return Reserved;
	}

	public void setReserved(Integer reserved) {
		Reserved = reserved;
	}

	@Column(name = "CONVERTEDTOLAN")
	@PropertyUI(displayName = "Converted To Lan", order = 3)
	public Integer getConvertedToLan() {
		return ConvertedToLan;
	}

	public void setConvertedToLan(Integer convertedToLan) {
		ConvertedToLan = convertedToLan;
	}
}

