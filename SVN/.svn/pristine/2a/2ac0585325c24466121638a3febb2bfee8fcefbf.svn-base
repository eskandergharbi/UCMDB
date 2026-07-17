package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.catalog.CategoryType;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.PassiveElementStatus;

@Entity
@Table(name = "UCMDB_VERTEX_TYPE_VW")
public class InvPassiveCategory extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String catalogName;
	private String description;
	private String peStatusName;
	private CategoryType vertexCategory;
	private List<InvAttribute> attributes = new ArrayList<>();
	private String catalogCategory;
	private String passiveElementStatusDefaultValue;
	
	
	@Id
	@Column(name = "VERTEXTYPEID")
	@Override
	public String getId() {
 		return super.getId();
	}
	
	@Column(name = "NAME")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "CATALOG_NAME")
	public String getCatalogName() {
		return catalogName;
	}
	public void setCatalogName(String catalogName) {
		this.catalogName = catalogName;
	}


	@Column(name = "PE_STATUS_NAME")
	public String getPeStatusName() {
		return peStatusName;
	}

	public void setPeStatusName(String peStatusName) {
		this.peStatusName = peStatusName;
	}

	@Column(name = "VERTEXCATEGORY")
	@Enumerated(EnumType.STRING)
	public CategoryType getVertexCategory() {
		return vertexCategory;
	}

	public void setVertexCategory(CategoryType vertexCategory) {
		this.vertexCategory = vertexCategory;
	}
	
	@Transient
	public InvPassiveCategory getCategory() {
		InvPassiveCategory category = new InvPassiveCategory();
		category.setCatalogCategory(this.getCatalogCategory());
		category.setCatalogName(this.getCatalogName());
		
		return category;
	}
	
	public void setCategory(InvPassiveCategory category) {
		if (category != null) {
			setCatalogCategory(category.getCatalogCategory());
			setCatalogName(category.getCatalogName());
		}
	}
	
	@Transient
	public PassiveElementStatus getPassiveElementStatus() {
		PassiveElementStatus passiveElementStatus = new PassiveElementStatus();
		passiveElementStatus.setId(this.getPassiveElementStatusDefaultValue());
		passiveElementStatus.setName(getPeStatusName());
		
		return passiveElementStatus;
	}
	
	public void setPassiveElementStatus(PassiveElementStatus passiveElementStatus) {
		if (passiveElementStatus != null) {
			setPassiveElementStatusDefaultValue(passiveElementStatus.getId());
			setPeStatusName(passiveElementStatus.getName());
		}
	}

	public Category toInvPassiveCategory(InvPassiveCategory invPassiveCategory) {
		Category category = new Category();
		category.setId(this.getId());
		category.setName(this.getName());
		category.setType(this.getVertexCategory());
		category.setDescription(this.getDescription());
		category.setCatalogCategory(this.getCatalogCategory());
		category.setPassiveElementStatusDefaultValue(this.getPassiveElementStatusDefaultValue());
		category.setAttributes(this.getAttributes());
		return category;
		
	}
	@Transient
	public List<InvAttribute> getAttributes() {
	    if (attributes == null) {
	        attributes = new ArrayList<>();
	    }
	    return attributes;
	}

	public void setAttributes(List<InvAttribute> attributes) {
	    this.attributes = (attributes != null) ? attributes : new ArrayList<>();
	}

	
	@Column(name = "VERTEXPTID", nullable = true, insertable = true, updatable = true)
	public String getCatalogCategory() {
		return catalogCategory;
	}

	public void setCatalogCategory(String catalogCategory) {
		this.catalogCategory = catalogCategory;
	}
	
	@Column(name = "PE_STATUS_ID", nullable = true, insertable = true, updatable = true)
	public String getPassiveElementStatusDefaultValue() {
		return passiveElementStatusDefaultValue;
	}

	public void setPassiveElementStatusDefaultValue(String passiveElementStatusDefaultValue) {
		this.passiveElementStatusDefaultValue = passiveElementStatusDefaultValue;
	}
	
}
