package com.nettom.ace.ucmdb.domain.model.network.threeg;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.SpuType;

/**
 * @author sdeeb
 *
 */
@Entity
@Table(name = "SPUSFORRNC")
public class SpusForRnc extends NepObject {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private SpuType spuType;
	private double bhca;
	private String mainSpu;
	private String slot;
	private String versionId;
	private String rnc;

	public SpusForRnc() {
		super();
	}

	public SpusForRnc(String id) {
		super(id);
	}

	@Id
	@Column(name = "SPUSFORRNCID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SPUTYPE")
	@Enumerated(EnumType.STRING)
	public SpuType getSpuType() {
		return spuType;
	}

	public void setSpuType(SpuType spuType) {
		this.spuType = spuType;
	}

	@Column(name = "BHCA")
	public double getBhca() {
		return bhca;
	}

	public void setBhca(double bhca) {
		this.bhca = bhca;
	}

	@Column(name = "MAINSPU")
	public String getMainSpu() {
		return mainSpu;
	}

	public void setMainSpu(String mainSpu) {
		this.mainSpu = mainSpu;
	}

	public String getSlot() {
		return slot;
	}

	@Column(name = "SLOT")
	public void setSlot(String slot) {
		this.slot = slot;
	}

	@Override
	public String toString() {
		return slot;
	}

	@Column(name = "RNCID", nullable = false)
	@XmlIDREF
	public String getRnc() {
		return rnc;
	}

	public void setRnc(String rnc) {
		this.rnc = rnc;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
}