package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;

@Entity
@Table(name="SERVICE_TRAIL")
public class ServiceTrail extends Followed{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8449778970794005404L;
	
	private String trailLabel;
	private String subscriber;
	private ServiceType serviceType;
	private CustomerServiceNeRelationStatus status;
	private String versionId;
	private String woNo;
	private String request;
	private String ontConnectivityStatus;
	private String tid;
	@Transient
	private List<ServiceTrailHop> hops;

	// Default Constructor
	public ServiceTrail() {
		
	}

	
	public ServiceTrail(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String trailLabel, String subscriber, ServiceType serviceType, CustomerServiceNeRelationStatus status,
			String versionId, String woNo, String request,String ontConnectivityStatus, String tid) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.trailLabel = trailLabel;
		this.subscriber = subscriber;
		this.serviceType = serviceType;
		this.status = status;
	
		this.versionId = versionId;
		this.woNo = woNo;
		this.request = request;
		this.ontConnectivityStatus=ontConnectivityStatus;
		this.tid = tid;
	}

	
	public ServiceTrail(String trailLabel, String subscriber, ServiceType serviceType, CustomerServiceNeRelationStatus status,
			List<ServiceTrailHop> hops, String tid, String versionId) {
		this.trailLabel = trailLabel;
		this.subscriber = subscriber;
		this.serviceType = serviceType;
		this.status = status;
		this.hops = hops;
		this.versionId = versionId;
		this.tid = tid;
	}
	

	//Minimal Constructor
	public ServiceTrail(String id) {
		this.id = id;
	}
	
	/*
	 * public ServiceTrail(String trailLabel, Subscriber subscriber, ServiceType
	 * serviceType, CustomerServiceNeRelationStatus status, List<ServiceTrailHop>
	 * hops, String tid, String versionId) { this.trailLabel = trailLabel;
	 * this.subscriber = subscriber; this.serviceType = serviceType; this.status =
	 * status; this.hops = hops; this.versionId = versionId; this.tid = tid; }
	 * 
	 * public ServiceTrail(String trailLabel, Subscriber subscriber, Request
	 * request,ServiceType serviceType, CustomerServiceNeRelationStatus status,
	 * List<ServiceTrailHop> hops, String tid, String versionId) { this.trailLabel =
	 * trailLabel; this.subscriber = subscriber; this.serviceType = serviceType;
	 * this.status = status; this.hops = hops; this.request = request;
	 * this.versionId = versionId; this.tid = tid; }
	 * 
	 */

	


	@Id
	@Column(name="ID")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name="TRAIL_LABEL")
	public String getTrailLabel() {
		return trailLabel;
	}
	public void setTrailLabel(String trailLabel) {
		this.trailLabel = trailLabel;
	}
	
	@Column(name="SUBSCRIBER")
	public String getSubscriber() {
		return subscriber;
	}
	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name="SERVICE_TYPE")
	public ServiceType getServiceType() {
		return serviceType;
	}
	public void setServiceType(ServiceType serviceType) {
		this.serviceType = serviceType;
	}

	@Enumerated(EnumType.STRING)
	@Column(name="STATUS")
	public CustomerServiceNeRelationStatus getStatus() {
		return status;
	}

	public void setStatus(CustomerServiceNeRelationStatus status) {
		this.status = status;
	}
	
	@Column(name="VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name="WO_NO")
	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	@Column(name="REQUEST_ID")
	public String getRequest() {
		return request;
	}

	public void setRequest(String request) {
		this.request = request;
	}
	
	
	@Column(name="ONT_CONNECT_STATUS")
	public String getOntConnectivityStatus() {
		return ontConnectivityStatus;
	}



	public void setOntConnectivityStatus(String ontConnectivityStatus) {
		this.ontConnectivityStatus = ontConnectivityStatus;
	}
	
	@Column(name="TID")
	public String getTid() {
		return tid;
	}



	public void setTid(String tid) {
		this.tid = tid;
	}

	@Transient
	public void setHops(List<ServiceTrailHop> hops) {
		this.hops=hops;
		
	}

	@Transient
	public List<ServiceTrailHop> getHops() {
		return hops;
	}
			
	



	/*
	 * @Transient public void incrementTrailHops(int i) { if(getHops() != null) {
	 * for(ServiceTrailHop hop : getHops()) { if(hop.getOrder() != null)
	 * hop.setOrder(hop.getOrder()+i); } } }
	 */
	
	/*
	 * @Transient public void invertTrailHops() { if(getHops() != null) { int length
	 * = getHops().size(); for(ServiceTrailHop hop : getHops()) { if(hop.getOrder()
	 * != null) hop.setOrder(length-1 - hop.getOrder()); } } }
	 * 
	 * @Transient public List<ServiceTrailHop> getSortedTrailHops() {
	 * List<ServiceTrailHop> hops = new ArrayList<>(); if(getHops() != null) {
	 * hops.addAll(getHops()); hops.stream().sorted(new
	 * Comparator<ServiceTrailHop>() {
	 * 
	 * @Override public int compare(ServiceTrailHop o1, ServiceTrailHop o2) { return
	 * o1.getOrder().compareTo(o2.getOrder()); }
	 * 
	 * }); } return hops; }
	 */

}
