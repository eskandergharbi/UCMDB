package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.Serializable;
import java.util.Date;

public class Revision implements Serializable{
	
	private static final long serialVersionUID = 4562907523584395172L;
	
	private String name;
	private Date date;
	private String description;
	
	public Revision() {
		
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public Date getDate() {
		return date;
	}
	
	public void setDate(Date date) {
		this.date = date;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public Revision copyTo(Revision revision) {
		revision.setDate(getDate());
		revision.setName(getName());
		revision.setDescription(getDescription());
		return revision;
	}
	

}
