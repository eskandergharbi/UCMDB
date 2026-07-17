package com.nettom.ace.ucmdb.domain.model.network.pointtemplate;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "POINTTEMPLATE")
@Cacheable
public class PointTemplate extends NepObject implements Comparable<PointTemplate> {
	
	/** versionId */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private byte[] image;
	private String color = "#00FFFF";
	private Boolean isShape = false;
	
	// label separator
	private String seperator = " - ";
	private String labelColor = "#000000";
	
	private Byte offset = 0;
	// label size
	private Byte size = 19;
	
	private Byte labelPosition = 2;
	// label highlight
	private Byte labelStyle = 0;
	
	private List<TemplateLabelCriteria> criteriasList = new ArrayList<TemplateLabelCriteria>();
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "IMAGE")
	@Lob
	public byte[] getImage() {
		return image;
	}
	
	public void setImage(byte[] image) {
		this.image = image;
	}
	
	@Column(name = "color")
	public String getColor() {
		return color;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	@Column(name = "isshape")
	public Boolean getIsShape() {
		return isShape;
	}
	
	@Transient
	public void setIsShape(Boolean isShape) {
		this.isShape = isShape;
	}
	
	@Column(name = "seperator")
	public String getSeparator() {
		return seperator;
	}
	
	public void setSeparator(String separator) {
		this.seperator = separator;
	}
	
	@Column(name = "labelColor")
	public String getLabelColor() {
		return labelColor;
	}
	
	public void setLabelColor(String labelColor) {
		this.labelColor = labelColor;
	}
	
	@Column(name = "labelPosition")
	public Byte getLabelPosition() {
		return labelPosition;
	}
	
	public void setLabelPosition(Byte labelPosition) {
		this.labelPosition = labelPosition;
	}
	
	@Column(name = "labelStyle")
	public Byte getLabelStyle() {
		return labelStyle;
	}
	
	public void setLabelStyle(Byte labelStyle) {
		this.labelStyle = labelStyle;
	}
	
	@Column(name = "offset")
	public Byte getOffset() {
		return offset;
	}
	
	public void setOffset(Byte offset) {
		this.offset = offset;
	}
	
	@Column(name = "labelsize")
	public Byte getSize() {
		return size;
	}
	
	public void setSize(Byte size) {
		this.size = size;
	}
	
	
	@OneToMany(fetch = FetchType.EAGER)
	@JoinColumn(name = "templateid", insertable = false, updatable = false)
	public List<TemplateLabelCriteria> getCriteriasList() {
		return criteriasList;
	}
	
	public void setCriteriasList(List<TemplateLabelCriteria> criteriasList) {
		this.criteriasList = criteriasList;
	}
	
	public int compareTo(PointTemplate o) {
		return toString().compareToIgnoreCase(o.toString());
	}
	
	@Override
	public String toString() {
		return name;
	}
	
}

