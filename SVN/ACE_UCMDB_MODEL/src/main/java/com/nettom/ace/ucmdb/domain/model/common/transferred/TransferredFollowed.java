package com.nettom.ace.ucmdb.domain.model.common.transferred;

import java.time.LocalDateTime;

public class TransferredFollowed extends TransferredNepObject {

	private static final long serialVersionUID = -9155910375229793850L;

	protected LocalDateTime changedate;
	protected String changedby;
	protected String insertBy;
	protected LocalDateTime insertdate;

	public TransferredFollowed() {
		super();
	}

	public TransferredFollowed(String id) {
		super(id);
	}

	public TransferredFollowed(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate) {
		super(id);
		this.changedate = changedate;
		this.changedby = changedby;
		this.insertBy = insertBy;
		this.insertdate = insertdate;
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

	public String getInsertBy() {
		return insertBy;
	}

	public void setInsertBy(String insertBy) {
		this.insertBy = insertBy;
	}

	public LocalDateTime getInsertdate() {
		return insertdate;
	}

	public void setInsertdate(LocalDateTime insertdate) {
		this.insertdate = insertdate;
	}

	public void setFollowedAttributes(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate) {
		this.id = id;
		this.insertBy = insertBy;
		this.insertdate = insertdate;
		this.changedby = changedby;
		this.changedate = changedate;
	}

	public void copyFromFollowed(TransferredFollowed srcObject) {
		this.id = srcObject.getId();
		this.changedate = srcObject.getChangedate();
		this.changedby = srcObject.getChangedby();
		this.insertBy = srcObject.getInsertBy();
		this.insertdate = srcObject.getInsertdate();
	}
}
