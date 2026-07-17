package com.nettom.ace.ucmdb.domain.model.catalog.association.customitemcode;


import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;


@Entity
@Table(name = "NEP_CATALOG_CLASSIFICATION")
public class NepCatalogClassification  extends Followed implements Serializable {
	
	private static final long serialVersionUID = 7313308361635541606L;

	private PossibleNodeType nepNodeType;
	private String nepTypeCategory;
	private Integer categoryId;
	private String defaultCatalogName;

	public NepCatalogClassification() {
		super();
	}	

	public NepCatalogClassification(
	        String id,
	        String insertBy,
	        LocalDateTime insertDate,
	        String changedBy,
	        LocalDateTime changeDate,
	        PossibleNodeType nepNodeType,
	        String nepTypeCategory,
	        Integer categoryId,
	        String defaultCatalogName) {
	    
	    super(id, insertBy, insertDate, changedBy, changeDate);
	    this.nepNodeType = nepNodeType;
	    this.nepTypeCategory = nepTypeCategory;
	    this.categoryId = categoryId;
	    this.defaultCatalogName = defaultCatalogName;
	}

	@Id
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "NEP_NODE_TYPE")
	public PossibleNodeType getNepNodeType() {
		return nepNodeType;
	}

	public void setNepNodeType(PossibleNodeType nepNodeType) {
		this.nepNodeType = nepNodeType;
	}


	@Column(name = "NEP_CATEGORY_TYPE")
	public String getNepTypeCategory() {
		return nepTypeCategory;
	}



	public void setNepTypeCategory(String nepTypeCategory) {
		this.nepTypeCategory = nepTypeCategory;
	}


	@Column(name = "CATEGORY_ID")
	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}


	
	@Column(name = "DEFAULT_CATALOG_NAME")
	public String getDefaultCatalogName() {
		return defaultCatalogName;
	}

	public void setDefaultCatalogName(String defaultCatalogName) {
		this.defaultCatalogName = defaultCatalogName;
	}
	
}