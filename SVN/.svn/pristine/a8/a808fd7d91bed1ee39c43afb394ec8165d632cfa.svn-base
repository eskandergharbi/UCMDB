package com.nettom.ace.ucmdb.domain.model.network.mpls;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.nettom.ace.ucmdb.domain.dto.LightCustomerExtended;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightSlaConfiguration;
import com.nettom.ace.ucmdb.domain.model.CustomNeDetailsMPLS;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.common.YesNoOption;
import com.nettom.ace.ucmdb.domain.model.common.sla.SlaCategory;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.LightSubscriber;
import com.nettom.ace.ucmdb.domain.model.common.transferred.TransferredFollowed;


public class TransferredMplsDetails extends TransferredFollowed implements Serializable {

	private static final long serialVersionUID = 8691017968755932390L;

	protected LightCustomerExtended customer;
	protected LightSubscriber subscriber;
	protected LightServiceAccount serviceAccount;
	protected LightSlaConfiguration slaConfiguration;
	protected String versionId;
	
	private CustomNeDetailsMPLS ceRouter;
	private CustomNeDetailsMPLS peDevice;
	private CustomNeDetailsMPLS accessDevice;
	private String accessTerminated;

	private String serviceDeliveryWoNo;
	private ConnectivityType connectivityType;
	private String cePhysicalLocation;
	private TopologyType topologyType;
	private String subContractorConnectivityType;
	private SlaCategory typeOfMaintenance;

	private String ceConfiguration;
	private String peConfiguration;
	private String notes;

	private String woStatusDescription ;
	private NetStatus status;
	
	private String outSourced;
	private String contactEmail;
	private String contactPerson;
	private String contactNo;
	private LocalDateTime atpDate;
	
	private String hqFlag;
	//##############################################
	//		     I&R Details
	private String teamLeaderNameNo;
	private String technicianNameNo;
	private String managerNameNo;
	
	private String requestId, submitter;
	
	public TransferredMplsDetails(){
		super(null, null, null, null, null);
	}

	
	public TransferredMplsDetails(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate){
		super(id, insertBy, insertdate, changedby, changedate);
	}
	
	public TransferredMplsDetails(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String id2, LightCustomerExtended customer, LightServiceAccount serviceAccount,
			LightSlaConfiguration slaConfiguration, String versionId, CustomNeDetailsMPLS ceRouter,
			CustomNeDetailsMPLS peDevice, CustomNeDetailsMPLS accessDevice, String serviceDeliveryWoNo,
			ConnectivityType connectivityType, String cePhysicalLocation, TopologyType topologyType,
			String subContractorConnectivityType, SlaCategory typeOfMaintenance, String ceConfiguration,
			String peConfiguration, String notes, String woStatusDescription, NetStatus status,String outSourced,
	        String contactEmail,String contactPerson,String contactNo,LocalDateTime atpDate,String teamLeaderNameNo,
	        String technicianNameNo,String managerNameNo) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.id = id;
		this.customer = customer;
		this.serviceAccount = serviceAccount;
		this.slaConfiguration = slaConfiguration;
		this.versionId = versionId;
		this.ceRouter = ceRouter;
		this.peDevice = peDevice;
		this.accessDevice = accessDevice;
		this.serviceDeliveryWoNo = serviceDeliveryWoNo;
		this.connectivityType = connectivityType;
		this.cePhysicalLocation = cePhysicalLocation;
		this.topologyType = topologyType;
		this.subContractorConnectivityType = subContractorConnectivityType;
		this.typeOfMaintenance = typeOfMaintenance;
		this.ceConfiguration = ceConfiguration;
		this.peConfiguration = peConfiguration;
		this.notes = notes;
		this.woStatusDescription = woStatusDescription;
		this.status = status;
		this.outSourced = outSourced;
		this.contactEmail = contactEmail;
		this.contactPerson = contactPerson;
		this.contactNo = contactNo;
		this.atpDate = atpDate;
		this.teamLeaderNameNo = teamLeaderNameNo;
		this.technicianNameNo = technicianNameNo;
		this.managerNameNo = managerNameNo;
	}


	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}


	public LightCustomerExtended getCustomer() {
		return customer;
	}

	public void setCustomer(LightCustomerExtended customer) {
		this.customer = customer;
	}

	public CustomNeDetailsMPLS getCeRouter() {
		return ceRouter;
	}

	public void setCeRouter(CustomNeDetailsMPLS ceRouter) {
		this.ceRouter = ceRouter;
	}

	public CustomNeDetailsMPLS getPeDevice() {
		return peDevice;
	}

	public void setPeDevice(CustomNeDetailsMPLS peDevice) {
		this.peDevice = peDevice;
	}

	public CustomNeDetailsMPLS getAccessDevice() {
		return accessDevice;
	}

	public void setAccessDevice(CustomNeDetailsMPLS accessDevice) {
		this.accessDevice = accessDevice;
	}

	public LightServiceAccount getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(LightServiceAccount serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	public String getServiceDeliveryWoNo() {
		return serviceDeliveryWoNo;
	}

	public void setServiceDeliveryWoNo(String serviceDeliveryWoNo) {
		this.serviceDeliveryWoNo = serviceDeliveryWoNo;
	}

	public ConnectivityType getConnectivityType() {
		return connectivityType;
	}

	public void setConnectivityType(ConnectivityType connectivityType) {
		this.connectivityType = connectivityType;
	}

	public String getCePhysicalLocation() {
		return cePhysicalLocation;
	}

	public void setCePhysicalLocation(String cePhysicalLocation) {
		this.cePhysicalLocation= cePhysicalLocation;
	}

	public TopologyType getTopologyType() {
		return topologyType;
	}

	public void setTopologyType(TopologyType topologyType) {
		this.topologyType = topologyType;
	}

	public String getSubContractorConnectivityType() {
		return subContractorConnectivityType;
	}

	public void setSubContractorConnectivityType(String subContractorConnectivityType) {
		this.subContractorConnectivityType = subContractorConnectivityType;
	}

	public String getCeConfiguration() {
		return ceConfiguration;
	}

	public void setCeConfiguration(String ceConfiguration) {
		this.ceConfiguration = ceConfiguration;
	}

	public String getPeConfiguration() {
		return peConfiguration;
	}

	public void setPeConfiguration(String peConfiguration) {
		this.peConfiguration = peConfiguration;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public String getWoStatusDescription() {
		return woStatusDescription;
	}

	public void setWoStatusDescription(String woStatusDescription) {
		this.woStatusDescription = woStatusDescription;
	}

	public NetStatus getStatus() {
		return status;
	}

	public void setStatus(NetStatus status) {
		this.status = status;
	}
	
	public String getOutSourced() {
		return outSourced;
	}

	public void setOutSourced(String outSourced) {
		this.outSourced = outSourced;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getContactPerson() {
		return contactPerson;
	}

	public void setContactPerson(String contactPerson) {
		this.contactPerson = contactPerson;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	public LocalDateTime getAtpDate() {
		return atpDate;
	}

	public void setAtpDate(LocalDateTime atpDate) {
		this.atpDate = atpDate;
	}

	public String getTeamLeaderNameNo() {
		return teamLeaderNameNo;
	}

	public void setTeamLeaderNameNo(String teamLeaderNameNo) {
		this.teamLeaderNameNo = teamLeaderNameNo;
	}

	public String getTechnicianNameNo() {
		return technicianNameNo;
	}

	public void setTechnicianNameNo(String technicianNameNo) {
		this.technicianNameNo = technicianNameNo;
	}

	public String getManagerNameNo() {
		return managerNameNo;
	}

	public void setManagerNameNo(String managerNameNo) {
		this.managerNameNo = managerNameNo;
	}

	public LightSlaConfiguration getSlaConfiguration() {
		return slaConfiguration;
	}

	public void setSlaConfiguration(LightSlaConfiguration slaConfiguration) {
		this.slaConfiguration = slaConfiguration;
	}
	
	public SlaCategory getTypeOfMaintenance() {
		return typeOfMaintenance;
	}

	public void setTypeOfMaintenance(SlaCategory typeOfMaintenance) {
		this.typeOfMaintenance = typeOfMaintenance;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
	public LightSubscriber getSubscriber() {
		return subscriber;
	}


	public void setSubscriber(LightSubscriber subscriber) {
		this.subscriber = subscriber;
	}
	
	


	public MplsDetails toMplsDetails() {
		
		MplsDetails mplsDetails = new MplsDetails(id,insertBy,insertdate,changedby,changedate);
		mplsDetails.setCustomer( customer!=null?customer.getId():null);
		mplsDetails.setSubscriber(subscriber != null ? subscriber.getId() : null);
		mplsDetails.setVersionId(versionId);
		mplsDetails.setServiceAccount(serviceAccount!=null?serviceAccount.getId():null);
		mplsDetails.setServiceDeliveryWoNo(serviceDeliveryWoNo);
		mplsDetails.setConnectivityType(connectivityType);
		mplsDetails.setCePhysicalLocation(cePhysicalLocation);
		mplsDetails.setTopologyType(topologyType);
		if (status != null) {
		    mplsDetails.setNetStatus(status.getId());
		}	
		mplsDetails.setSubContractorConnectivityType(subContractorConnectivityType);
		mplsDetails.setTypeOfMaintenance(typeOfMaintenance);

		mplsDetails.setCeConfiguration(ceConfiguration);
		mplsDetails.setPeConfiguration(peConfiguration);
		mplsDetails.setNotes(notes);
		mplsDetails.setWoStatusDescription(woStatusDescription);
		mplsDetails.setOutSourced(outSourced);
		mplsDetails.setContactEmail(contactEmail);
		mplsDetails.setContactPerson(contactPerson);
		mplsDetails.setContactNo(contactNo);
		mplsDetails.setAtpDate(atpDate);
		mplsDetails.setTeamLeaderNameNo(teamLeaderNameNo);
		mplsDetails.setTechnicianNameNo(technicianNameNo);
		mplsDetails.setManagerNameNo(managerNameNo);
		
		mplsDetails.setAccessTerminated(accessTerminated);
		mplsDetails.setHqFlag(hqFlag);
		
		if(ceRouter!=null){			
			mplsDetails.setCeId(ceRouter.getId());
			mplsDetails.setCeNeName(ceRouter.getName());
			mplsDetails.setCeLoopBackIp(ceRouter.getCeLoopBackIp());
			mplsDetails.setCeNeType(ceRouter.getType());
			mplsDetails.setCeWanIp1(ceRouter.getCeWanIp1());
			mplsDetails.setCeWanIp2(ceRouter.getCeWanIp2());
			mplsDetails.setCeLanIp(ceRouter.getCeLanIp());
			mplsDetails.setCeInterfaceSpeed(ceRouter.getCeInterfaceSpeed());
			mplsDetails.setCeInterfaceSpeedUnit(ceRouter.getCeInterfaceSpeedUnit());
			mplsDetails.setCeEnable(ceRouter.getEnable());

		}
		if(peDevice!=null){
			mplsDetails.setPeTerminatedDeviceId(peDevice.getId());
			mplsDetails.setPeDeviceName(peDevice.getName());
			mplsDetails.setPeDeviceType(peDevice.getType());
			mplsDetails.setPeIpAddress(peDevice.getPeIpAddress());
			mplsDetails.setVlanId(peDevice.getVlanId());
			mplsDetails.setRoutingProtocoltype(peDevice.getRoutingProtocoltype());
			if(peDevice.getLightInterface()!=null){
				mplsDetails.setVrfName(peDevice.getLightInterface().getVrfName());
				mplsDetails.setRdIdVpn(peDevice.getLightInterface().getRdIdVpn());
				mplsDetails.setInterfaceName(peDevice.getLightInterface().getInterfaceName());
				mplsDetails.setPeInterfaceDesc(peDevice.getLightInterface().getDescription());
				mplsDetails.setPeInterfaceIndex(peDevice.getLightInterface().getInterfaceIndex());
				mplsDetails.setPeInterfaceKind(peDevice.getLightInterface().getInterfaceKind());
				mplsDetails.setPeInterfaceParentName(peDevice.getLightInterface().getParentInterfaceName());
				}

		}

		if(accessDevice!= null)
		{
			mplsDetails.setAccessDeviceId(accessDevice.getId());
			mplsDetails.setAccessDeviceName(accessDevice.getName());
			mplsDetails.setAccessDeviceType(accessDevice.getAccessDeviceType());
			mplsDetails.setAccessNodeType(accessDevice.getType());
			mplsDetails.setManageIp(getAccessDevice().getManageIp());
			if(accessDevice.getLightInterface()!=null){
				mplsDetails.setAccessPortType(accessDevice.getLightInterface().getInterfaceType());
				mplsDetails.setAccessPortNo(accessDevice.getLightInterface().getCaption());
			}			
		}
		return mplsDetails;
	}

	public String getCeRouterEnable(){
		if(ceRouter==null || ceRouter.getEnable()==null){
			return null;
		}
		return ceRouter.getEnable();
	}

	public String getCeRouterSpeed(){
		if(ceRouter==null || ceRouter.getCeInterfaceSpeed()==null || ceRouter.getCeInterfaceSpeedUnit()==null){
			return null;
		}
		return ceRouter.getCeInterfaceSpeed().toString()+ " " + ceRouter.getCeInterfaceSpeedUnit().toString();
	}
	public String getCustomerSlaString(){
		
		if(subscriber !=null && subscriber.getHasSla()!=null && subscriber.getHasSla())
			return YesNoOption.Yes.toString();

		if(subscriber!=null && subscriber.getHasSla()!=null && !subscriber.getHasSla())
			return YesNoOption.No.toString();
		
		if(customer!=null && customer.getHasSla()!=null && customer.getHasSla())
			return YesNoOption.Yes.toString();

		if(customer!=null && customer.getHasSla()!=null && !customer.getHasSla())
			return YesNoOption.No.toString();
		
		return null;	
	}

	public String getAccessDeviceType(){
		if(accessDevice==null || accessDevice.getAccessDeviceType()==null)
			return null;

		return accessDevice.getAccessDeviceType().toString();
	}

	public String getAccesseInterfaceCaption(){
		if(accessDevice==null || accessDevice.getLightInterface()==null)
			return null;

		return accessDevice.getLightInterface().getCaption();
	}

	public String getAccesseInterfaceType(){
		if(accessDevice==null || accessDevice.getLightInterface()==null)
			return null;

		return accessDevice.getLightInterface().getInterfaceType();
	}


	public String getPeInterfaceCaption(){
		if(peDevice==null || peDevice.getLightInterface()==null)
			return null;

		return peDevice.getLightInterface().getCaption();
	}

	public String getPeInterfaceDescription(){
		if(peDevice==null || peDevice.getLightInterface()==null)
			return null;
		return peDevice.getLightInterface().getDescription();
	}

	public String getPeInterfaceVrfName(){
		if(peDevice==null || peDevice.getLightInterface()==null)
			return null;
		return peDevice.getLightInterface().getVrfName();
	}

	public String getPeInterfaceRdIdVpn(){
		if(peDevice==null || peDevice.getLightInterface()==null)
			return null;
		return peDevice.getLightInterface().getRdIdVpn();
	}

	public String getMplsDetailsKey() {
	    String customerName = getCustomer() != null ? getCustomer().getCustomerName() : "UNKNOWN_CUSTOMER";
	    String accountNumber = getServiceAccount() != null ? getServiceAccount().getAccountNumber() : "UNKNOWN_ACCOUNT";
	    String routerName = ceRouter != null ? ceRouter.getName() : "UNKNOWN_ROUTER";
	    
	    if (getCustomer() != null) {
	        return customerName + "-" + accountNumber + "-" + routerName;
	    } else if (getSubscriber() != null) {
	        return getSubscriber().getSubscriberNumber();
	    } else {
	        return "UNKNOWN_KEY";
	    }
	}


	public String getAccessTerminated() {
		return accessTerminated;
	}


	public void setAccessTerminated(String accessTerminated) {
		this.accessTerminated = accessTerminated;
	}


	public String getHqFlag() {
		return hqFlag;
	}


	public void setHqFlag(String hqFlag) {
		this.hqFlag = hqFlag;
	}


	public String getAccountNo() {
		if(subscriber != null && subscriber.getAccountNo() != null)
			return subscriber.getAccountNo();
		return null;
	}


	public String getCustomerCategory() {
		if(subscriber != null && subscriber.getCustomerCategory() != null)
			return subscriber.getCustomerCategory();
		if(customer != null && customer.getCustomerCategory() != null)
			return customer.getCustomerCategory().toString();
		return null;
	}


	public String getCustomerName() {
		if(subscriber != null && subscriber.getFullName() != null)
			return subscriber.getFullName();
		if(customer != null && customer.getCustomerName() != null)
			return customer.getCustomerName();
		return null;
	}


	public String getCustomerId() {
		if(subscriber != null && subscriber.getCustomerId() != null)
			return subscriber.getCustomerId();
		if(customer != null && customer.getCustomerId() != null)
			return customer.getCustomerId();
		return null;
	}


	public String getCustomerGroup() {
		if(subscriber != null && subscriber.getCustomerGroup() != null)
			return subscriber.getCustomerGroup();
		if(customer != null && customer.getGroup() != null)
			return customer.getGroup().toString();
		return null;
	}


	public String getRequestId() {
		return requestId;
	}


	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}


	public String getSubmitter() {
		return submitter;
	}


	public void setSubmitter(String submitter) {
		this.submitter = submitter;
	}



}
