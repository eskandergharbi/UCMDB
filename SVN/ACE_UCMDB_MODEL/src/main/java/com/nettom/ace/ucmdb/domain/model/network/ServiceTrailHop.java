package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name="SERVICE_TRAIL_HOP")
public class ServiceTrailHop extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4866922552720838925L;
	
	private String serviceTrailId;
	public String ospConnectionId;
	private Integer order = 0;
	private String versionId;
	private PairStatus pairStatus;
	
	
	//Default Constructor
	public ServiceTrailHop() {
		
	}
	
	
	public ServiceTrailHop(String ospConnection, Integer order, String versionId,
			PairStatus pairStatus) {
		this.ospConnectionId = ospConnection;
		this.order = order;
		this.versionId = versionId;
		this.pairStatus = pairStatus;
	}

	

	public ServiceTrailHop(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String serviceTrailId, String ospConnection, Integer order, String versionId,
			PairStatus pairStatus) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.serviceTrailId = serviceTrailId;
		this.ospConnectionId = ospConnection;
		this.order = order;
		this.versionId = versionId;
		this.pairStatus = pairStatus;
	}

	//Minimal Constrcutor
	public ServiceTrailHop(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name="ID")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name="SERVICE_TRAIL_ID")
	public String getServiceTrailId() {
		return serviceTrailId;
	}
	public void setServiceTrailId(String serviceTrailId) {
		this.serviceTrailId = serviceTrailId;
	}
	
	
	@Column(name="OSP_CONNECTION", insertable = false, updatable = false)
	public String getOspConnectionId() {
		return ospConnectionId;
	}
	public void setOspConnectionId(String ospConnectionId) {
		this.ospConnectionId = ospConnectionId;
	}
	
	@Column(name="HOP_ORDER")
	public Integer getOrder() {
		return order;
	}
	public void setOrder(Integer order) {
		this.order = order;
	}

	@Column(name="VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name="PAIR_STATUS")
	@Enumerated(EnumType.STRING)
	public PairStatus getPairStatus() {
		return pairStatus;
	}

	public void setPairStatus(PairStatus pairStatus) {
		this.pairStatus = pairStatus;
	}
	
	

}
