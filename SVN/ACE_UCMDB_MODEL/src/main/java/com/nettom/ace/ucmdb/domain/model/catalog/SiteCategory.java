package com.nettom.ace.ucmdb.domain.model.catalog;


import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;



@Entity
@Table(name = "SITE_CATEGORY_VW")
public class SiteCategory extends ElementCategory {
	
	public SiteCategory() {
		super();
	}
	
	public SiteCategory(String id, String name) {
		super(id, name);
	}

	@Transient
	public boolean isExchange() {
		return "EXC".equals(getName());
	}
	
}
