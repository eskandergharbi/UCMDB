package com.nettom.ace.ucmdb.domain.model;

public abstract class Versioned extends Followed {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	protected String datasetVd;
	protected String owner;
	protected String version;
	
	public Versioned() {
		
	}
	
	public Versioned(String id, String dataset, String owner, String version) {
		super(id);
		this.datasetVd = dataset;
		this.owner = owner;
		this.version = version;
	}
	
	public String getVdDataset() {
		return datasetVd;
	}
	
	public void setVdDataset(String dataset) {
		this.datasetVd = dataset;
	}
	
	public String getOwner() {
		return owner;
	}
	
	public void setOwner(String owner) {
		this.owner = owner;
	}
	
	public String getVersion() {
		return version;
	}
	
	public void setVersion(String version) {
		this.version = version;
	}
	
}
