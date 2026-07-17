package com.nettom.ace.ucmdb.domain.model.network.zone;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "ZONEPOINT")
@Cacheable
public class ZonePoint extends Followed{

	private static final long serialVersionUID = 1L;
	
	private Double vertexX;
	private Double vertexY;
	private Integer pointOrder;
	
	private String zone;	
	
	public ZonePoint()
	{
		super();
	}
	
	public ZonePoint(String id)
	{
		super(id);
	}
	
	@Id
	@Column(name = "ZONEPOINTID", unique = true, nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "ZONE_ID")
	@XmlIDREF
	public String getZone() {
    	return zone;
    }

	public void setZone(String zone) {
    	this.zone = zone;
    }

	@Column(name = "VERTEXX")
	public Double getVertexX() {
	    return vertexX;
    }

	public void setVertexX(Double vertexX) {
	    this.vertexX = vertexX;
    }

	@Column(name = "VERTEXY")
	public Double getVertexY() {
	    return vertexY;
    }

	public void setVertexY(Double vertexY) {
	    this.vertexY = vertexY;
    }
	
	@Column(name = "POINTORDER")
	public Integer getPointOrder() {
	    return pointOrder;
    }

	public void setPointOrder(Integer order) {
	    this.pointOrder = order;
    }
}
