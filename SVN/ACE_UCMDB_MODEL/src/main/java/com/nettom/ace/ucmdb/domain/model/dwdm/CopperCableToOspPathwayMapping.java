package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "COPPERCABLETOOSPPATHWAYMAPPING")
public class CopperCableToOspPathwayMapping extends Followed implements CableToOspPathwayMapping<CopperCable>{
	
	/**
     * 
     */
	private static final long serialVersionUID = 1L;
	@XmlTransient
	private String copperCable;
	private String ospPathway;
	
	private int index;
	
	/** default constructor */
	public CopperCableToOspPathwayMapping() {
		
	}
	
	public CopperCableToOspPathwayMapping(String id, String foCable, String ospPathway) {
		
		this.id = id;
		this.copperCable = foCable;
		this.ospPathway = ospPathway;
	}
	
	@Id
	@Column(name = "ID")
	public String getId() {
		return super.getId();
	}
	
	
	//@XmlIDREF
	@XmlTransient
	@Column(name = "COPPERCABLEID")
	public String getCopperCable() {
		return copperCable;
	}
	
	public void setCopperCable(String foCable) {
		this.copperCable = foCable;
	}
	
	@Column(name = "osppathwayId")
	@XmlIDREF
	public String getOspPathway() {
		return ospPathway;
	}
	
	public void setOspPathway(String ospPathway) {
		this.ospPathway = ospPathway;
	}
	
	@Column(name = "count")
	public int getIndex() {
		return index;
	}
	
	public void setIndex(int index) {
		this.index = index;
	}


	
}

