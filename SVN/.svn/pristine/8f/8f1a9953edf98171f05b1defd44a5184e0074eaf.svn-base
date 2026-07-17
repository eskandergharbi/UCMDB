package com.nettom.ace.ucmdb.domain.jasperreports;

import java.io.Serializable;

public class CreatorInfo implements Serializable{
	
	private static final long serialVersionUID = -5023916005307173840L;
	public static final String NAME_ATTRIBUTE="Name";
	public static final String DATE_ATTRIBUTE="Date";
	public static final String FUNCTION_ATTRIBUTE="Function";
	public static final String DATE_FORMAT="dd-MM-yyyy";
	
	private String attribute;
	private String prepared;
	private String reviewed;
	private String approved;
	
	public CreatorInfo(){
		
	}

	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	public String getPrepared() {
		return prepared;
	}

	public void setPrepared(String prepared) {
		this.prepared = prepared;
	}

	public String getReviewed() {
		return reviewed;
	}

	public void setReviewed(String reviewed) {
		this.reviewed = reviewed;
	}

	public String getApproved() {
		return approved;
	}

	public void setApproved(String approved) {
		this.approved = approved;
	}
	
	public CreatorInfo copyTo(CreatorInfo info) {
		info.setAttribute(getAttribute());
		info.setPrepared(getPrepared());
		info.setReviewed(getReviewed());
		info.setApproved(getApproved());
		return info;
	}
	
	

}
