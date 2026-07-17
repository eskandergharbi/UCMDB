package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ANTENNASUPPORTTYPE")
public class AntennaSupportType extends NodeType{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8368645880035902551L;
	
	private String name;

	/** default constructor */
	public AntennaSupportType() {
		super();
	}

	

	// Property accessors
	@Id
	@Column(name = "AntennaSupportTypeID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "CatalogID")
//	@XmlIDREF
//	public NpsCatalog getCatalog() {
//		return this.catalog;
//	}
//	
//	public void setCatalog(NpsCatalog catalog) {
//		this.catalog = catalog;
//	}
	
	public String toString() {
		return getName();
	}
	
}
