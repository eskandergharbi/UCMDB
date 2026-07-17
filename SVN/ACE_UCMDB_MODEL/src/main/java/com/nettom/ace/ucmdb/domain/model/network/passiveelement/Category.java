package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvAttribute;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;

@Entity
@Table(name = "VERTEXTYPE")
@XmlRootElement(name = "passiveCategory")
@XmlType(name = "passiveCategory")
public class Category extends NepObject implements NptObject<Category> {

	private static final long serialVersionUID = 1L;

	private String name;
	private String description;
	private CategoryType type;
	private String catalogCategory;
	private String passiveElementStatusDefaultValue;
	private Boolean removable = true;
	private List<InvAttribute> attributes = new ArrayList<>();

	public Category() {
		super();
	}

	public Category(String id) {
		super(id);
	}

	@Id
	@Column(name = "VERTEXTYPEID", nullable = false)
	@XmlTransient
	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	
	@Column(name = "NAME", length = 255)
	@XmlElement(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	
	@Column(name = "DESCRIPTION", length = 400)
	@XmlTransient
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "VERTEXCATEGORY", length = 10)
	@XmlTransient
	public CategoryType getType() {
		return type;
	}

	public void setType(CategoryType type) {
		this.type = type;
	}

	@Column(name = "VERTEXPTID", nullable = true, insertable = true, updatable = true)
	public String getCatalogCategory() {
		return catalogCategory;
	}

	public void setCatalogCategory(String catalogCategory) {
		this.catalogCategory = catalogCategory;
	}

	@Override
	public String toString() {
		return name;
	}

	@Override
	@XmlTransient
	@Transient
	public String getXmlID() {
		return null;
	}

	@Column(name = "PE_STATUS_ID", nullable = true, insertable = true, updatable = true)
	public String getPassiveElementStatusDefaultValue() {
		return passiveElementStatusDefaultValue;
	}

	public void setPassiveElementStatusDefaultValue(String passiveElementStatusDefaultValue) {
		this.passiveElementStatusDefaultValue = passiveElementStatusDefaultValue;
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	@XmlTransient
	public Category getNptView() {
		return this;
	}

	@Transient
	@XmlTransient
	public Category getCategory() {
		return this;
	}

	@Transient
	@XmlTransient
	public String getKey() {
		return getType() + "_" + getName();
	}

	@Override
	public int compareTo(Object o) {

		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

	@Column(name = "REMOVABLE")
	public Boolean isRemovable() {
		return removable;
	}

	public void setRemovable(Boolean removable) {
		this.removable = removable;
	}

	@Transient
	public List<InvAttribute> getAttributes() {
		return attributes;
	}

	public void setAttributes(List<InvAttribute> attributes) {
		this.attributes = attributes;
	}
	
	public InvPassiveCategory toCategory() {
	    InvPassiveCategory invPassiveCategory = new InvPassiveCategory();
	    invPassiveCategory.setId(this.getId());
	    invPassiveCategory.setName(this.getName());
	    invPassiveCategory.setVertexCategory(this.getType());
	    invPassiveCategory.setDescription(this.getDescription());
	    invPassiveCategory.setCatalogCategory(this.getCatalogCategory());
	    invPassiveCategory.setPassiveElementStatusDefaultValue(this.getPassiveElementStatusDefaultValue());
	    invPassiveCategory.setAttributes(this.getAttributes());
	    return invPassiveCategory;
	}

}
