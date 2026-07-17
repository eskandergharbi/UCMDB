package com.nettom.ace.ucmdb.domain.model.failure;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.FailureLevel;

public class FailedNe implements Serializable{
	private static final long serialVersionUID = -1505337038434437712L;
	
	private NepRiaRequestResult ne;
	private FailureLevel failureStatus;
	
	public FailedNe(NepRiaRequestResult ne, FailureLevel failureStatus) {
		super();
		this.ne = ne;
		this.failureStatus = failureStatus;
	}
	
	public String getId() {
		return ne.getNeId();
	}
	
	public NepRiaRequestResult getNe() {
		return ne;
	}
	
	public void setNe(NepRiaRequestResult ne) {
		this.ne = ne;
	}
	
	public FailureLevel getFailureStatus() {
		return failureStatus;
	}
	
	public void setFailureStatus(FailureLevel failureStatus) {
		this.failureStatus = failureStatus;
	}
}
