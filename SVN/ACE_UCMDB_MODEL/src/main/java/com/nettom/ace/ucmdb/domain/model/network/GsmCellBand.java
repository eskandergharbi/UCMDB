package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "GSMCELLBAND")
public class GsmCellBand extends Followed implements Comparable<GsmCellBand>{

	private static final long serialVersionUID = 1L;
	
	// Fields
	private String gsmCell;
	private String frequencyBand;
	private int order;
	private String versionId;
	
	public GsmCellBand() {
		
	}

	public GsmCellBand(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "GsmCellBandId", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@XmlTransient
	@Column(name = "cellId", nullable = false)
	public String getGsmCell() {
		return gsmCell;
	}
	
	public void setGsmCell(String cell) {
		this.gsmCell = cell;
	}

	@Column(name = "radioFreqChannelNum", nullable = false)
	public String getFrequencyBand() {
		return frequencyBand;
	}

	public void setFrequencyBand(String band) {
		this.frequencyBand = band;
	}

	@Column(name = "Bandorder")
	public int getOrder() {
		return order;
	}

	public void setOrder(int order) {
		this.order = order;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Override
    public int compareTo(GsmCellBand o) {
	    if(order > o.getOrder())
	    	return 1;
	    else if(order < o.getOrder())
	    	return -1;
	    return 0;
    }
}