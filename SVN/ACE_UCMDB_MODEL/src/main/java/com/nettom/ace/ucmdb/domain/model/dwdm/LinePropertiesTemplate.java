package com.nettom.ace.ucmdb.domain.model.dwdm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;




/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author TTalib
 */

@Entity
@Table(name = "LINE_PROPERTIES")
public class LinePropertiesTemplate extends Followed {
	
	/**/
	private static final long serialVersionUID = 1L;
	
	/**/
	
	// Fields
	private String name;
	private String color;
	private Integer linewidth;
	private Integer lineStroke;
	
	// Constructors
	
	/** default constructor */
	public LinePropertiesTemplate() {
	}
	
	/** minimal constructor */
	public LinePropertiesTemplate(String id) {
		this.id = id;
		
	}
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "name", length = 200)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "Color", length = 200)
	public String getColor() {
		return color;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	@Column(name = "linewidth", nullable = false)
	public Integer getLinewidth() {
		return linewidth;
	}
	
	public void setLinewidth(Integer linewidth) {
		this.linewidth = linewidth;
	}
	
	@Column(name = "linestroke", nullable = false)
	public Integer getLineStroke() {
		return lineStroke;
	}
	
	public void setLineStroke(Integer lineStroke) {
		this.lineStroke = lineStroke;
	}

	@Override
    public String toString() {
	    return getName();
    }
	
		
}