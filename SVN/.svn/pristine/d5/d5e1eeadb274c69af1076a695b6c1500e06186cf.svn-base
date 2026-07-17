package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;


@Entity
@Table(name = "ATTRIBUTE")
@XmlRootElement(name = "attribute")
@XmlType(propOrder = { "name", "attributeType" })
public class Attribute extends NepObject implements Comparable<Attribute> {

	private static final long serialVersionUID = 1L;

	private String name;
	private Integer index;
	private Boolean mandatory = false;
	private String role;
	private Boolean readOnly;
	private AttributeType attributeType = null;
	private String attributeTypeDetails;
	private String category;

	public Attribute() {
		super();
	}

	public Attribute(String id) {
		super(id);
	}

	public Attribute(String name, AttributeType attributeType, Integer index, Boolean mandatory) {
		super();
		this.name = name;
		this.attributeType = attributeType;
		this.index = index;
		this.mandatory = mandatory;
	}

	@Id
	@Column(name = "ATTRIBUTEID", nullable = false, length = 255)
	@XmlTransient
	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME", length = 100, nullable = false)
	@XmlElement(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "GUIINDEX", nullable = false)
	@XmlTransient
	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	@Column(name = "MANDATORY", nullable = false)
	@org.hibernate.annotations.Type(type = "true_false")
	@XmlTransient
	public Boolean getMandatory() {
		return mandatory;
	}

	public void setMandatory(Boolean mandatory) {
		this.mandatory = mandatory;
	}

	@Override
	public String toString() {
		return name;
	}

	/**
	 * Sort list following index order
	 */
	@Override
	public int compareTo(Attribute o) {
		return index - o.getIndex();
	}

	@XmlTransient
	@Transient
	@Override
	public String getXmlID() {
		return null;
	}

	@Transient
	public Attribute copy() {
		Attribute attribute = new Attribute();
		attribute.setId(getId());
		attribute.setIndex(getIndex());
		attribute.setMandatory(getMandatory());
		attribute.setName(getName());
		// attribute.setClassName(getClassName());
		attribute.setAttributeTypeDetails(getAttributeTypeDetails());
		return attribute;
	}

	@Column(name = "ROLE_ID")
	@XmlTransient
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	
	@Column(name = "READ_ONLY")
	@XmlTransient
	public Boolean getReadOnly() {
		if (readOnly == null)
			return false;
		return readOnly;
	}

	public void setReadOnly(Boolean readOnly) {
		this.readOnly = readOnly;
	}


	@Transient
	public AttributeType getAttributeType() {
		return attributeType;
	}

	public void setAttributeType(AttributeType attributeType) {
		this.attributeType = attributeType;
		this.attributeTypeDetails = SerializationUtils.writeJackson(attributeType);
	}

	@Lob
	@XmlTransient
	@Column(name = "ATTRIBUTE_TYPE", length = 4000, nullable = false)
	public String getAttributeTypeDetails() {
		return attributeTypeDetails;
	}

	public void setAttributeTypeDetails(String attributeTypeDetails) {
		this.attributeTypeDetails = attributeTypeDetails;
		if(attributeTypeDetails != null)
			attributeType = SerializationUtils.readJackson(attributeTypeDetails, AttributeType.class);
		else
			attributeType = null;

	}
	
	@Column(name = "VERTEXTYPE",columnDefinition = "VERTEXTYPE",nullable = true, insertable = true, updatable = true)
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
}
