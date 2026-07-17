package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "CATALOG")
@DiscriminatorColumn(name = "DTYPE")
public class Catalog extends Followed {
	
	private static final long serialVersionUID = 1L;
	
	protected String rootId;
	protected String name;
	protected Long version = 0L;
	protected String dtype;
	
	public Catalog() {
	}
	
	public Catalog(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "CatalogID", nullable = false)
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
	
	@Column(name = "RootID")
	public String getRootId() {
		return this.rootId;
	}
	
	
	public void setRootId(String root) {
		this.rootId = root;
	}
	
	@Column(name = "VERSION")
	public Long getVersion() {
		return version;
	}
	
	public void setVersion(Long version) {
		this.version = version;
	}
	
	@Column(name = "DTYPE", insertable = false, updatable = false)
	public String getDtype() {
		return dtype;
	}
	
	public void setDtype(String dtype) {
		this.dtype = dtype;
	}
}