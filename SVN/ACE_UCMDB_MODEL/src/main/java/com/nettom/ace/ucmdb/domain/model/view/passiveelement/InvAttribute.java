package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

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
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.AttributeType;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.Role;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;

@Entity
@Table(name = "UCMDB_VERTEX_TYPE_ATTRIBUTE") 
@XmlRootElement(name = "attribute")
@XmlType(propOrder = { "name", "attributeType" })
public class InvAttribute extends NepObject implements Comparable<InvAttribute> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -80702589001197618L;

	private String name;
	private Integer index;
	private Boolean mandatory = false;
	private String role;
	private Boolean readOnly;
	private AttributeType attributeType = null;
	private String attributeTypeDetails;
	private String roleName;
	private String category;

	public InvAttribute() {
		super();
	}

	public InvAttribute(String id) {
		super(id);
	}

	public InvAttribute(String name, AttributeType attributeType, Integer index, Boolean mandatory) {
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
	public int compareTo(InvAttribute o) {
		return index - o.getIndex();
	}

	@XmlTransient
	@Transient
	@Override
	public String getXmlID() {
		return null;
	}

	@Transient
	public InvAttribute copy() {
		InvAttribute attribute = new InvAttribute();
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

	@Column(name = "ROLE_NAME")
	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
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
	
	/*@Column(name = "VERTEXTYPE",columnDefinition = "VERTEXTYPE",nullable = true, insertable = true, updatable = true)
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	*/
	@Transient
	public Role getRoles() {
		if(role == null || role.isEmpty()) return null;
		Role role = new Role();
		role.setRoleName(getRoleName());
		role.setId(getRole());
		return role;
	}
	
	public void setRoles(Role role) {
		if (role != null) {
			setRole(role.getId());
			setRoleName(role.getRoleName());
		}
	}

	public Attribute toAttribute() {
	    Attribute attribute = new Attribute();
	    attribute.setId(this.getId());
	    attribute.setName(this.getName());
	    attribute.setMandatory(this.getMandatory());
	    attribute.setAttributeType(this.getAttributeType());
	    attribute.setIndex(this.getIndex());
	    attribute.setRole(this.getRole());
	    attribute.setCategory(this.getCategory());
	    return attribute;
	}

	@Column(name = "VERTEXTYPE",columnDefinition = "VERTEXTYPE",nullable = true, insertable = true, updatable = true)
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
}
