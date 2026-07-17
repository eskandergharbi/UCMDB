package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "FUNCTIONALROLE")
public class FunctionalRole extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String name;
	private String catalog;
	
	// Constructors
	/** default constructor */
	public FunctionalRole() {
	}
	
	/** minimal constructor */
	public FunctionalRole(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "FunctionalRoleID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "CatalogId")
	@XmlIDREF
	public String getCatalog() {
		return this.catalog;
	}
	
	public void setCatalog(String catalog) {
		this.catalog = catalog;
	}
}
