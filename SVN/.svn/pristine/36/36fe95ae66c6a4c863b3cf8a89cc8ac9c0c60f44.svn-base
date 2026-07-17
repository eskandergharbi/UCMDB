package com.nettom.ace.ucmdb.domain.model;

import java.time.LocalDateTime;

public abstract class FollowedVersioned extends Followed{


	private static final long serialVersionUID = -3481511403005630374L;
	
	protected LocalDateTime insertdate;
	protected LocalDateTime changedate;
	
	protected String changedby;
	protected String dataset;
	
	protected String owner;
	protected String version;
	
	public FollowedVersioned() {
		
	}
	
	public FollowedVersioned(String id, LocalDateTime changedate, String changedby, String dataset, LocalDateTime insertdate, String owner, String version) {
		super(id);
		this.changedate = changedate;
		this.changedby = changedby;
		this.dataset = dataset;
		this.insertdate = insertdate;
		this.owner = owner;
		this.version = version;
	}
	
	public LocalDateTime getChangedate() {
		return changedate;
	}
	
	public void setChangedate(LocalDateTime changedate) {
		this.changedate = changedate;
	}
	
	public String getChangedby() {
		return changedby;
	}
	
	public void setChangedby(String changedby) {
		this.changedby = changedby;
	}
	
	public String getDataset() {
		return dataset;
	}
	
	public void setDataset(String dataset) {
		this.dataset = dataset;
	}
	
	public LocalDateTime getInsertdate() {
		return insertdate;
	}
	
	public void setInsertdate(LocalDateTime insertdate) {
		this.insertdate = insertdate;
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
