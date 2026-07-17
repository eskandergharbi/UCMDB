package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "FOCABLETOOSPPATHWAYMAPPING")
public class FoCableToOspPathwayMapping extends Followed implements CableToOspPathwayMapping<FoCable> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	@XmlTransient
	private String foCable;
	private String ospPathway;

	private int index;

	/** default constructor */
	public FoCableToOspPathwayMapping() {

	}

	public FoCableToOspPathwayMapping(String id, String foCable, String ospPathway) {

		this.id = id;
		this.foCable = foCable;
		this.ospPathway = ospPathway;
	}

	@Override
	@Id
	@Column(name = "id")
	public String getId() {
		return super.getId();
	}

	@Column(name = "focableId")
	// @XmlIDREF
	@XmlTransient
	public String getFoCable() {
		return foCable;
	}

	public void setFoCable(String foCable) {
		this.foCable = foCable;
	}

	@Override
	@Column(name = "osppathwayId")
	@XmlIDREF
	public String getOspPathway() {
		return ospPathway;
	}

	@Override
	public void setOspPathway(String ospPathway) {
		this.ospPathway = ospPathway;
	}

	@Override
	@Column(name = "count")
	public int getIndex() {
		return index;
	}

	@Override
	public void setIndex(int index) {
		this.index = index;
	}
	@Transient
	@XmlTransient
	public String getCable() {
		return foCable;
	}

	public void setCable(String cable) {
		this.foCable = cable;
	}

}
