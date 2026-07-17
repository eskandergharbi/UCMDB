package com.nettom.ace.ucmdb.domain.model;

public abstract class NepPhysicalLink extends FollowedVersioned {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected String name;
	
	/** Default Constructor */
	public NepPhysicalLink() {
		super();
	}
	
	/** Minimal Constructor */
	public NepPhysicalLink(String id) {
		this.id = id;
	}
	
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
}

