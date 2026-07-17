package com.nettom.ace.ucmdb.domain.model;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

/**
 * 
 * @author nsamman
 *
 */
@MappedSuperclass
public class MplsWoObject extends Followed {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String woStatusDescription;
	private String requestId;
	private String submitter;
	
	protected MplsWoObject() {
		
	}
	
	protected MplsWoObject(String id, LocalDateTime changedate, String changedby, LocalDateTime insertdate, String woStatusDescription, String requestId, String submitter) {
		super(id, changedate, changedby, insertdate);
		this.woStatusDescription = woStatusDescription;
		this.requestId = requestId;
		this.submitter = submitter;
	}
	
	/**
	 * WORK ORDER ATTRIBUTE
	 */
	@Column(name = "WO_STATUS_DESCRIPTION")
	public String getWoStatusDescription() {
		return woStatusDescription;
	}
	
	public void setWoStatusDescription(String woStatusDescription) {
		this.woStatusDescription = woStatusDescription;
	}
	
	/**
	 * WORK ORDER ATTRIBUTE
	 */
	@Column(name = "REQUEST_ID")
	public String getRequestId() {
		return requestId;
	}
	
	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}
	
	/**
	 * WORK ORDER ATTRIBUTE
	 */
	@Column(name = "SUBMITTER")
	public String getSubmitter() {
		return submitter;
	}
	
	public void setSubmitter(String submitter) {
		this.submitter = submitter;
	}
	
}

