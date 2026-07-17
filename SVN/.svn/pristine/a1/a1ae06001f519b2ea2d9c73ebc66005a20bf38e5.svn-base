package com.nettom.ace.ucmdb.domain.model.network.view;



import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;




@Entity
@Table(name = "LOGICAL_VIEW_LAYER_STYLE")
public class LogicalViewLayerStyle extends NepObject{
	private static final long serialVersionUID = 5576891913720278718L;

	private String name;
	private float strokeWidth;
	private int color;
	private boolean visible = true;
	private boolean dashed = true;
	private LogicalViewLayer layer;
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Column(name = "STROKE_WIDTH")
	public float getStrokeWidth() {
		return strokeWidth;
	}

	public void setStrokeWidth(float strokeWidth) {
		this.strokeWidth = strokeWidth;
	}

	@Column(name = "COLOR")
	public int getColor() {
		return color;
	}

	public void setColor(int color) {
		this.color = color;
	}

	@Column(name = "VISIBLE")
	public boolean isVisible() {
		return visible;
	}

	public void setVisible(boolean visible) {
		this.visible = visible;
	}

	@Column(name = "DASHED")
	public boolean isDashed() {
		return dashed;
	}

	public void setDashed(boolean dashed) {
		this.dashed = dashed;
	}
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name = "LAYER_ID", referencedColumnName="ID")
	public LogicalViewLayer getLayer() {
		return layer;
	}

	public void setLayer(LogicalViewLayer layer) {
		this.layer = layer;
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj != null && obj instanceof LogicalViewLayerStyle && id != null){
			return ((LogicalViewLayerStyle)obj).getId().equals(id);
		}
		return false;
	}
	
	public void copyFrom(LogicalViewLayerStyle lineStyle){
		this.setId(lineStyle.getId());
		this.setName(lineStyle.getName());
		this.setColor(lineStyle.getColor());
		this.setDashed(lineStyle.isDashed());
		this.setStrokeWidth(lineStyle.getStrokeWidth());
		this.setVisible(lineStyle.isVisible());
		this.setLayer(lineStyle.getLayer());
	}
}

