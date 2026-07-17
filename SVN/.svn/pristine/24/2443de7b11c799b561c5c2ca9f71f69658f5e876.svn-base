package com.nettom.ace.ucmdb.domain.model.catalog.template;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "SHELFTEMP")
public class InvShelfTemplate extends Followed {

	private static final long serialVersionUID = 1L;

	private String cabinetTemp;
	private int shelfIndex;
	private int startRu;
	protected String shelfType;

	public InvShelfTemplate() {
		super();
	}

	public InvShelfTemplate(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "shelfTempId", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "cabinetTempId")
	@XmlIDREF
	public String getCabinetTemp() {
		return cabinetTemp;
	}

	public void setCabinetTemp(String cabinetTemp) {
		this.cabinetTemp = cabinetTemp;
	}

	@Column(name = "shelfIndex")
	public int getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(int shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	@Column(name = "shelfTypeId")
	@XmlIDREF
	public String getShelfType() {
		return shelfType;
	}

	public void setShelfType(String shelfType) {
		this.shelfType = shelfType;
	}

	@Column(name = "startRu")
	public int getStartRu() {
		return startRu;
	}

	public void setStartRu(int startRu) {
		this.startRu = startRu;
	}

}