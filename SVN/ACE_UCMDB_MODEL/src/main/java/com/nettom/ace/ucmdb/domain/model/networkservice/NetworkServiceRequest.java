package com.nettom.ace.ucmdb.domain.model.networkservice;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.networkservice.enums.NetworkServiceTechnology;

@Entity(name = "NETWORK_SERVICE_REQUEST")
public class NetworkServiceRequest extends Followed{

	private static final long serialVersionUID = -7014253624309682240L;
	
	
	private NetworkServiceTechnology technology;
	private Long workOrderNb;
	private String requester;
	private LocalDateTime requestDate;
	private String refNb;
	private String subject;
	private String letterRegNb;
	private String versionId;
	private Boolean isDeleted;
	private String deletedBy;
	private LocalDateTime deletionDate;
	private String restoredBy;
	private LocalDateTime restoreDate;
	private String requestVia;
	private String networkVendor;
	
	public NetworkServiceRequest(){
		
	}
	
	public NetworkServiceRequest(NetworkServiceTechnology technology, Long workOrderNb, String requester, LocalDateTime requestDate, String refNb, String subject,
			String letterRegNb, String netStatus, String versionId){
		this.technology = technology;
		this.workOrderNb = workOrderNb;
		this.requester = requester;
		this.requestDate = requestDate;
		this.refNb = refNb;
		this.subject = subject;
		this.letterRegNb = letterRegNb;
		this.netStatus = netStatus;
		this.versionId = versionId;
	}
	
	public NetworkServiceRequest(String id,NetworkServiceTechnology technology, Long workOrderNb, String requester, LocalDateTime requestDate, String refNb, String subject,
			String letterRegNb, String netStatus, String versionId,Boolean isDeleted,String restoredBy,LocalDateTime restoreDate, String requestVia, String networkVendor) {
		this.id=id;
		this.technology = technology;
		this.workOrderNb = workOrderNb;
		this.requester = requester;
		this.requestDate = requestDate;
		this.refNb = refNb;
		this.subject = subject;
		this.letterRegNb = letterRegNb;
		this.netStatus = netStatus;
		this.versionId = versionId;
		this.isDeleted=isDeleted;
		this.restoredBy = restoredBy;
		this.restoreDate = restoreDate;
		this.requestVia = requestVia;
		this.networkVendor = networkVendor;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	@Column(name = "TECHNOLOGY")
	@Enumerated(EnumType.STRING)
	public NetworkServiceTechnology getTechnology() {
		return technology;
	}

	public void setTechnology(NetworkServiceTechnology technology) {
		this.technology = technology;
	}

	@Column(name = "WORK_ORDER_NUMBER")
	public Long getWorkOrderNb() {
		return workOrderNb;
	}
	@Transient
	public String getWorkOrderNbKey() {
		if(technology!=null && workOrderNb!=null)
			return workOrderNb+technology.toString();
		return null;
	}

	public void setWorkOrderNb(Long workOrderNb) {
		this.workOrderNb = workOrderNb;
	}

	@Column(name = "REQUESTER")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}
	
	@Column(name = "REQUESTVIA")
	public String getRequestVia() {
		return requestVia;
	}

	public void setRequestVia(String requester) {
		this.requestVia = requestVia;
	}

	@Column(name = "NETWORK_VENDOR")
	public String getNetworkVendor() {
		return networkVendor;
	}

	public void setNetworkVendor(String networkVendor) {
		this.networkVendor = networkVendor;
	}
	
	@Column(name = "REQUEST_DATE")
	public LocalDateTime getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(LocalDateTime requestDate) {
		this.requestDate = requestDate;
	}

	@Column(name = "REF_NO")
	public String getRefNb() {
		return refNb;
	}

	public void setRefNb(String refNb) {
		this.refNb = refNb;
	}

	@Column(name = "SUBJECT")
	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	@Column(name = "LETTER_REG_NO")
	public String getLetterRegNb() {
		return letterRegNb;
	}

	public void setLetterRegNb(String letterRegNb) {
		this.letterRegNb = letterRegNb;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "IS_DELETED")
	public Boolean getIsDeleted() {
		if(isDeleted==null)
			return false;
		return isDeleted;
	}

	public void setIsDeleted(Boolean isDeleted) {
		this.isDeleted = isDeleted;
	}
	
	@Column(name = "DELETED_BY")
	public String getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(String deletedBy) {
		this.deletedBy = deletedBy;
	}

	@Column(name = "DELETION_DATE")
	public LocalDateTime getDeletionDate() {
		return deletionDate;
	}

	public void setDeletionDate(LocalDateTime deletionDate) {
		this.deletionDate = deletionDate;
	}
	
	@Column(name = "RESTORED_BY")
	public String getRestoredBy() {
		return restoredBy;
	}

	public void setRestoredBy(String restoredBy) {
		this.restoredBy = restoredBy;
	}
	
	@Column(name = "RESTORATION_DATE")
	public LocalDateTime getRestoreDate() {
		return restoreDate;
	}

	public void setRestoreDate(LocalDateTime restoreDate) {
		this.restoreDate = restoreDate;
	}	
	
	@Transient
	public static Map<String,NetworkServiceRequest> getNetworkServiceRequestsById(List<NetworkServiceRequest> networkServiceRequests){
		Map<String,NetworkServiceRequest> res = new HashMap<>();
		if(networkServiceRequests!=null && !networkServiceRequests.isEmpty()){
			for (NetworkServiceRequest networkServiceRequest : networkServiceRequests) {
				if(networkServiceRequest.getId()!=null)
					res.put(networkServiceRequest.getId(), networkServiceRequest);
			}
		}
		return res;
	}
	
	@Transient
	public static Map<String,NetworkServiceRequest> getNetworkServiceRequestsByWoNbKey(List<NetworkServiceRequest> networkServiceRequests){
		Map<String,NetworkServiceRequest> res = new HashMap<>();
		if(networkServiceRequests!=null && !networkServiceRequests.isEmpty()){
			for (NetworkServiceRequest networkServiceRequest : networkServiceRequests) {
				if(networkServiceRequest.getWorkOrderNbKey()!=null)
					res.put(networkServiceRequest.getWorkOrderNbKey(), networkServiceRequest);
			}
		}
		return res;
	}
	
}