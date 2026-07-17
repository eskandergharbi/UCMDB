package com.nettom.ace.ucmdb.domain.model.catalog.template;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "CABINETTEMP")
public class InvCabinetTemplate extends Followed {

	private static final long serialVersionUID = 1L;

	private String physConfTemp;
	private int cabinetIndex;
	private String cabinetType;

	public InvCabinetTemplate() {
		super();
	}

	public InvCabinetTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "cabinetTempId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "physConfTempId")
	@XmlIDREF
	public String getPhysConfTemp() {
		return physConfTemp;
	}

	public void setPhysConfTemp(String physConfTemp) {
		this.physConfTemp = physConfTemp;
	}

	@Column(name = "cabinetIndex")
	public int getCabinetIndex() {
		return cabinetIndex;
	}

	public void setCabinetIndex(int cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	@Column(name = "cabinetTypeId")
	@XmlIDREF
	public String getCabinetType() {
		return cabinetType;
	}

	public void setCabinetType(String cabinetType) {
		this.cabinetType = cabinetType;
	}

}