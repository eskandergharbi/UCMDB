package com.nettom.ace.ucmdb.domain.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.common.serviceaccount.TransferredServiceTypeConfiguration;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Request;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.common.transferred.TransferredFollowed;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrail;
import com.nettom.ace.ucmdb.domain.model.network.ServiceTrailHop;



public class TransferredServiceTrail extends TransferredFollowed {

	private static final long serialVersionUID = 2315649829442834350L;
	
	
	private String trailLabel;
	private Subscriber subscriber;
	private ServiceType serviceType;
	private CustomerServiceNeRelationStatus status;
	private List<TransferredServiceTrailHop> hops;
	private String versionId;
	private String woNo;
	private Request request;
	private String exchange;
	private String exchange2;
	private String ontConnectivityStatus;
	private String tid;
	
	@XmlTransient private TransferredServiceTypeConfiguration transferredServiceTypeConfiguration;

	public TransferredServiceTrail() {
		super(null, null, null, null, null);
	}
	

	public TransferredServiceTrail(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate) {
		super(id, insertBy, insertdate, changedby, changedate);
	}
	
	public TransferredServiceTrail(String trailLabel, Subscriber subscriber, ServiceType serviceType, CustomerServiceNeRelationStatus status,
			String versionId, String woNo, String tid) {
		super(null, null, null, null, null);
		this.trailLabel = trailLabel;
		this.subscriber = subscriber;
		this.serviceType = serviceType;
		this.status = status;
		this.versionId = versionId;
		this.woNo = woNo;
		this.tid = tid;
	}
	
	public TransferredServiceTrail(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String trailLabel, Subscriber subscriber, ServiceType serviceType, CustomerServiceNeRelationStatus status,
			String versionId, String woNo, Request request, String tid) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.trailLabel = trailLabel;
		this.subscriber = subscriber;
		this.serviceType = serviceType;
		this.status = status;
		this.versionId = versionId;
		this.woNo = woNo;
		this.request = request;
		this.tid = tid;
	}


	
	public String getTrailLabel() {
		return trailLabel;
	}

	public void setTrailLabel(String trailLabel) {
		this.trailLabel = trailLabel;
	}

	public Subscriber getSubscriber() {
		return subscriber;
	}

	public void setSubscriber(Subscriber subscriber) {
		this.subscriber = subscriber;
	}

	public ServiceType getServiceType() {
		return serviceType;
	}

	public void setServiceType(ServiceType serviceType) {
		this.serviceType = serviceType;
	}

	public CustomerServiceNeRelationStatus getStatus() {
		return status;
	}

	public void setStatus(CustomerServiceNeRelationStatus status) {
		this.status = status;
	}

	public List<TransferredServiceTrailHop> getHops() {
		return hops;
	}

	public void setHops(List<TransferredServiceTrailHop> hops) {
		this.hops = hops;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getWoNo() {
		return woNo;
	}

	public void setWoNo(String woNo) {
		this.woNo = woNo;
	}

	public Request getRequest() {
		return request;
	}

	public void setRequest(Request request) {
		this.request = request;
	}
	
	
	public String getExchange() {
		return exchange;
	}


	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getOntConnectivityStatus() {
		return ontConnectivityStatus;
	}


	public void setOntConnectivityStatus(String ontConnectivityStatus) {
		this.ontConnectivityStatus = ontConnectivityStatus;
	}
	

	public String getExchange2() {
		return exchange2;
	}


	public void setExchange2(String exchange2) {
		this.exchange2 = exchange2;
	}

	public String getTid() {
		return tid;
	}


	public void setTid(String tid) {
		this.tid = tid;
	}


	public ServiceTrail toServiceTrail(){
		List<ServiceTrailHop>serviceTrailHops = new ArrayList<>();
		for (TransferredServiceTrailHop transferredServiceTrailHop : hops) {
			OspConnection ospConnection = transferredServiceTrailHop.getOspConnection()!=null?transferredServiceTrailHop.getOspConnection().getOspConnection():null;
			serviceTrailHops.add(new ServiceTrailHop(transferredServiceTrailHop.getId(), transferredServiceTrailHop.getInsertBy(), transferredServiceTrailHop.getInsertdate(), transferredServiceTrailHop.getChangedby(), transferredServiceTrailHop.getChangedate(), transferredServiceTrailHop.getServiceTrailId(), ospConnection.getId(), transferredServiceTrailHop.getOrder(), transferredServiceTrailHop.getVersionId(), transferredServiceTrailHop.getPairStatus()));
		}
		return new ServiceTrail(id, insertBy, insertdate, changedby, changedate, trailLabel, subscriber.getId(), serviceType, status, versionId, woNo, request.getId(),ontConnectivityStatus,tid);
	}

				 
	public static void sort(List<TransferredServiceTrail> trails)
	{
		trails.sort(new Comparator<TransferredServiceTrail>() {

			@Override
			public int compare(TransferredServiceTrail o1, TransferredServiceTrail o2) {
				return o1.getTrailLabel().compareTo(o2.getTrailLabel());
			}
		});
	}
	
	public TransferredServiceTrail clone(){
		TransferredServiceTrail newTrail = new TransferredServiceTrail(id, insertBy, insertdate, changedby, changedate, trailLabel, subscriber, serviceType, status, versionId, woNo, request,tid);
		List<TransferredServiceTrailHop>newHops  = new ArrayList<>();
		for (TransferredServiceTrailHop transferredServiceTrailHop : hops) {
			TransferredServiceTrailHop newHop = new TransferredServiceTrailHop(transferredServiceTrailHop.getId(), transferredServiceTrailHop.getInsertBy(), transferredServiceTrailHop.getInsertdate(), transferredServiceTrailHop.getChangedby(), transferredServiceTrailHop.getChangedate(), transferredServiceTrailHop.getServiceTrailId(), transferredServiceTrailHop.getOrder(), transferredServiceTrailHop.getVersionId(), transferredServiceTrailHop.getPairStatus());
			newHop.setOspConnection(transferredServiceTrailHop.getOspConnection());
			newHops.add(newHop);
			
		}
		
		newTrail.setHops(newHops);
		return newTrail;
	}


	@XmlTransient
	public TransferredServiceTypeConfiguration getTransferredServiceTypeConfiguration() {
		return transferredServiceTypeConfiguration;
	}


	public void setTransferredServiceTypeConfiguration(TransferredServiceTypeConfiguration transferredServiceTypeConfiguration) {
		this.transferredServiceTypeConfiguration = transferredServiceTypeConfiguration;
	}


	/*public String getDisplayName() {
		
		String dispalyName = trailLabel;
		
		if(serviceType != null)
		{
			switch (serviceType)
			{
				case CopperCombo:
					dispalyName = "DATA, VOICE";
					break;
				case FiberCombo:
					if(transferredServiceTypeConfiguration != null && transferredServiceTypeConfiguration.getClassOfServicesAsString() != null)
						dispalyName = transferredServiceTypeConfiguration.getClassOfServicesAsString().toUpperCase();
					break;
				case P2P:
				case LL:
				case iLL:
				case MPLS:
					dispalyName = serviceType.toString().toUpperCase() + " " + trailLabel;
					break;
				
				default:
					dispalyName = serviceType.toString().toUpperCase();
					break;
			}
		}
		
		return dispalyName;
	}*/
	
}
