package com.nettom.ace.ucmdb.domain.dto;

import java.time.LocalDateTime;
import com.nettom.ace.ucmdb.domain.model.common.transferred.TransferredFollowed;
import com.nettom.ace.ucmdb.domain.model.network.PairStatus;



public class TransferredServiceTrailHop extends TransferredFollowed{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8098878340018213772L;
	private String serviceTrailId;
	private TransferredOspConnection ospConnection;
	private Integer order;
	private String versionId;
	private PairStatus pairStatus;
	
	public TransferredServiceTrailHop() {
		super(null, null, null, null, null);
	}
	
	
	
	public TransferredServiceTrailHop(TransferredOspConnection ospConnection, Integer order, String versionId) {
		super();
		this.ospConnection = ospConnection;
		this.order = order;
		this.versionId = versionId;
	}



	public TransferredServiceTrailHop(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String serviceTrailId, Integer order, String versionId, PairStatus pairStatus) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.serviceTrailId = serviceTrailId;
		this.order = order;
		this.versionId = versionId;
		this.pairStatus = pairStatus;
	}



	public TransferredServiceTrailHop(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate) {
		super(id, insertBy, insertdate, changedby, changedate);
	}
	

	public String getServiceTrailId() {
		return serviceTrailId;
	}

	public void setServiceTrailId(String serviceTrailId) {
		this.serviceTrailId = serviceTrailId;
	}

	public TransferredOspConnection getOspConnection() {
		return ospConnection;
	}

	public void setOspConnection(TransferredOspConnection ospConnection) {
		this.ospConnection = ospConnection;
	}

	public Integer getOrder() {
		return order;
	}

	public void setOrder(Integer order) {
		this.order = order;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public PairStatus getPairStatus() {
		return pairStatus;
	}

	public void setPairStatus(PairStatus pairStatus) {
		this.pairStatus = pairStatus;
	}
	
	

}
