package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "COAX_CABLE_OSP_PATHWAY_MAPPING")
public class CoaxCableToOspPathwayMapping extends Followed implements CableToOspPathwayMapping<CoaxCable> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private String coaxCable;
	private String ospPathway;
	private int index;

	public CoaxCableToOspPathwayMapping() {

	}

	public CoaxCableToOspPathwayMapping(String id, String coaxCable, String ospPathway) {

		this.id = id;
		this.coaxCable = coaxCable;
		this.ospPathway = ospPathway;
	}

	@Override
	@Id
	@Column(name = "ID")
	public String getId() {
		return super.getId();
	}

	@Override
	@Column(name = "OSPPATHWAY_ID")
	@XmlIDREF
	public String getOspPathway() {
		return ospPathway;
	}

	@Override
	public void setOspPathway(String ospPathway) {
		this.ospPathway = ospPathway;

	}

	@Override
	@Column(name = "COUNT")
	public int getIndex() {
		return index;
	}

	@Override
	public void setIndex(int index) {
		this.index = index;
	}

	@Column(name = "CABLE_ID")
	@XmlIDREF
	public String getCoaxCable() {
		return coaxCable;
	}

	public void setCoaxCable(String coaxCable) {
		this.coaxCable = coaxCable;
	}

}
