package com.nettom.ace.ucmdb.domain.model.ddf;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "DDFCABINET")
public class DdfCabinet extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String name;
	private String cabinetType;

	private String ddfId;

	/** default constructor */
	public DdfCabinet() {
	}

	/** minimal constructor */
	public DdfCabinet(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "cabinetid", nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "cabinetTypeId")
	public String getCabinetType() {
		return cabinetType;
	}

	public void setCabinetType(String cabinetType) {
		this.cabinetType = cabinetType;
	}

	@Column(name = "DdfId")
	public String getDdfId() {
		return ddfId;
	}

	public void setDdfId(String ddfId) {
		this.ddfId = ddfId;
	}

	public String toString() {
		return getName();
	}

}
