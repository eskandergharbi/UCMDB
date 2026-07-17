package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.dwdm.NetworkStatus;

@Entity
@Table(name = "SUBSCRIBER")
public class Subscriber extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6410132167563666357L;

	public static final String PENDING_INSTALLATION_STATUS = "Pending installation";
	public static final String DISCONNECTED_STATUS = "Disc. for Admin. Request";
	public static final String ACTIVE_STATUS = "Active";
	public static final String TERMINATED_STATUS = "Terminated";
	public static final String SUSPENDED = "Suspended due to Nonpayment";

	// ##############################################
	// SUBSCRIBER BASIC ATTRIBUTES
	// ##############################################
	private String subscribreNumber;
	private String fullName;
	private String contractNumber;
	private String subscriberType;
	private String address;
	private OperationalStatus operationalStatus;
	// ##############################################
	// SERVICE-PROFILE
	// ##############################################
	private String serviceTypeId;
	private String serviceProfileId;
	private String serviceProfileId2;
	private String cpeType;
	private String cpeSerialNumber;
	private String serviceProfileDescription;
	// ##############################################
	// SERVICE-PROFILE
	// ##############################################
	private ServiceTechnology serviceTechnology;
	// ##############################################
	// ORDER-DETAILS
	// ##############################################
	private String reservationId;
	private String orderNumber;
	private String orderType;
	private LocalDateTime appointementDate;
	private LocalDateTime completionDate;
	private LocalDateTime discontinueDate;
	private String orderedBy;
	private Float rentalCharge;

	private CustomerServiceNeRelationStatus status;

	private String exchange1;
	private String exchange2;

	// ##############################################
	// Customer-DETAILS
	// ##############################################

	private String customerCategory;
	private String customerId;
	private String customerGroup;
	private String accountNo;

	private String firstContactNumber;
	private String secondContactNumber;
	private String custPhone1;
	private String custPhone2;
	private Boolean hasSla = false;
	private String postalCode;
	private String postalArea;
	private String serviceInfo;

	private NetworkStatus networkStatus;
	private LocalDateTime lastAutoDiscoveryDate;

	private String voicePassword;
	private String adslLogin;

	private String mplsTechnology;

	// ##############################################
	// SUBSCRIBER-ADDITIONAL-DETAILS
	// ##############################################

	private String billFname;
	private String billLname;
	private String custAddress1;
	private String custAddress3;
	private String remark;
	private String billMinit;
	private String billTitle;
	private String titleCj;
	private String arTiltleCj;
	private String arBillFnameCj;
	private String arBillMinitCj;
	private String arBillTitleCj;
	private String arBillLnameCj;

	private String obcTag;
	private String obbSequenceNumber;

	private String preconnectTag;

	private String salesCode;

	public Subscriber() {

	}

	public Subscriber(String id, String subscriberNumber, ServiceTechnology serviceTechnology) {
		this.id = id;
		this.subscribreNumber = subscriberNumber;
		this.serviceTechnology = serviceTechnology;

	}

	public Subscriber(String id, String subscriberNumber, ServiceTechnology serviceTechnology,
			CustomerServiceNeRelationStatus status) {
		this.id = id;
		this.subscribreNumber = subscriberNumber;
		this.serviceTechnology = serviceTechnology;
		this.status = status;
	}

	public Subscriber(String fullName, String contractNumber, String subscriberType, String address,
			String serviceTypeId, String serviceProfileId, String serviceProfileId2, String cpeType,
			String cpeSerialNumber, String serviceProfileDescription, ServiceTechnology serviceTechnology,
			String reservationId, String orderNumber, String orderType, LocalDateTime appointementDate,
			LocalDateTime completionDate, LocalDateTime discontinueDate, String orderedBy, Float rentalCharge,
			CustomerServiceNeRelationStatus status, String customerCategory, String customerId, String customerGroup,
			String accountNo, String serviceProfileType, String serviceProfile2Type) {
		super(null, null, null, null, null);
		this.fullName = fullName;
		this.contractNumber = contractNumber;
		this.subscriberType = subscriberType;
		this.address = address;
		this.serviceTypeId = serviceTypeId;
		this.serviceProfileId = serviceProfileId;
		this.serviceProfileId2 = serviceProfileId2;
		this.cpeType = cpeType;
		this.cpeSerialNumber = cpeSerialNumber;
		this.serviceProfileDescription = serviceProfileDescription;
		this.serviceTechnology = serviceTechnology;
		this.reservationId = reservationId;
		this.orderNumber = orderNumber;
		this.orderType = orderType;
		this.appointementDate = appointementDate;
		this.completionDate = completionDate;
		this.discontinueDate = discontinueDate;
		this.orderedBy = orderedBy;
		this.rentalCharge = rentalCharge;
		this.status = status;
		this.customerCategory = customerCategory;
		this.customerId = customerId;
		this.customerGroup = customerGroup;
		this.accountNo = accountNo;
		this.serviceProfileType = serviceProfileType;
		this.serviceProfile2Type = serviceProfile2Type;
	}

	public Subscriber(String id, String subscribreNumber) {
		super(id);
		this.subscribreNumber = subscribreNumber;
	}

	public Subscriber(String subscribreNumber) {
		this.subscribreNumber = subscribreNumber;
	}

	/*
	 * public Subscriber(String subscribreNumber, String subscriberType) {
	 * this.subscribreNumber = subscribreNumber; this.subscriberType =
	 * subscriberType; }
	 */

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SUBSCRIBER_NUMBER")
	public String getSubscribreNumber() {
		return subscribreNumber;
	}

	public void setSubscribreNumber(String subscribreNumber) {
		this.subscribreNumber = subscribreNumber;
	}

	@Column(name = "FULL_NAME")
	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	@Column(name = "CONTRACT_NUMBER")
	public String getContractNumber() {
		return contractNumber;
	}

	public void setContractNumber(String contractNumber) {
		this.contractNumber = contractNumber;
	}

	@Column(name = "SUBSCRIBER_TYPE")
	public String getSubscriberType() {
		return subscriberType;
	}

	public void setSubscriberType(String subscriberType) {
		this.subscriberType = subscriberType;
	}

	@Column(name = "ADDRESS")
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	@Column(name = "OPERATIONAL_STATUS")
	@Enumerated(EnumType.STRING)
	public OperationalStatus getOperationalStatus() {
		return operationalStatus;
	}

	public void setOperationalStatus(OperationalStatus operationalStatus) {
		this.operationalStatus = operationalStatus;
	}

	@Column(name = "SERVICE_TYPE_ID")
	public String getServiceTypeId() {
		return serviceTypeId;
	}

	public void setServiceTypeId(String serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
	}

	@Column(name = "SERVICE_PROFILE_ID")
	public String getServiceProfileId() {
		return serviceProfileId;
	}

	public void setServiceProfileId(String serviceProfileId) {
		this.serviceProfileId = serviceProfileId;
	}

	@Column(name = "CPE_TYPE")
	public String getCpeType() {
		return cpeType;
	}

	public void setCpeType(String cpeType) {
		this.cpeType = cpeType;
	}

	@Column(name = "CPE_SERIAL_NUMBER")
	public String getCpeSerialNumber() {
		return cpeSerialNumber;
	}

	public void setCpeSerialNumber(String cpeSerialNumber) {
		this.cpeSerialNumber = cpeSerialNumber;
	}

	@Column(name = "SERVICE_TECHNOLOGY")
	@Enumerated(EnumType.STRING)
	public ServiceTechnology getServiceTechnology() {
		return serviceTechnology;
	}

	public void setServiceTechnology(ServiceTechnology serviceTechnology) {
		this.serviceTechnology = serviceTechnology;
	}

	@Column(name = "RESERVATION_ID")
	public String getReservationId() {
		return reservationId;
	}

	public void setReservationId(String reservationId) {
		this.reservationId = reservationId;
	}

	@Column(name = "ORDER_NUMBER")
	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	@Column(name = "ORDER_TYPE")
	public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	@Column(name = "APPOINTEMENT_DATE")
	public LocalDateTime getAppointementDate() {
		return appointementDate;
	}

	public void setAppointementDate(LocalDateTime appointementDate) {
		this.appointementDate = appointementDate;
	}

	@Column(name = "COMPLETION_DATE")
	public LocalDateTime getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(LocalDateTime completionDate) {
		this.completionDate = completionDate;
	}

	@Column(name = "DISCONTINUE_DATE")
	public LocalDateTime getDiscontinueDate() {
		return discontinueDate;
	}

	public void setDiscontinueDate(LocalDateTime discontinueDate) {
		this.discontinueDate = discontinueDate;
	}

	@Column(name = "ORDER_BY")
	public String getOrderedBy() {
		return orderedBy;
	}

	public void setOrderedBy(String orderedBy) {
		this.orderedBy = orderedBy;
	}

	@Column(name = "RENTAL_CHARGE")
	public Float getRentalCharge() {
		return rentalCharge;
	}

	public void setRentalCharge(Float rentalCharge) {
		this.rentalCharge = rentalCharge;
	}

	@Column(name = "SERVICE_PROFILE_ID_2")
	public String getServiceProfileId2() {
		return serviceProfileId2;
	}

	public void setServiceProfileId2(String serviceProfileId2) {
		this.serviceProfileId2 = serviceProfileId2;
	}

	@Column(name = "STATUS")
	@Enumerated(EnumType.STRING)
	public CustomerServiceNeRelationStatus getStatus() {
		return status;
	}

	public void setStatus(CustomerServiceNeRelationStatus status) {
		this.status = status;
	}

	@Column(name = "SERVICE_PROFILE_DESCRIPTION")
	public String getServiceProfileDescription() {
		return serviceProfileDescription;
	}

	public void setServiceProfileDescription(String serviceProfileDescription) {
		this.serviceProfileDescription = serviceProfileDescription;
	}

	@Column(name = "CUSTOMER_CATEGORY")
	public String getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	@Column(name = "CUSTOMER_ID")
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	@Column(name = "CUSTOMER_GROUP")
	public String getCustomerGroup() {
		return customerGroup;
	}

	public void setCustomerGroup(String customerGroup) {
		this.customerGroup = customerGroup;
	}

	@Column(name = "ACCOUNT_NO")
	public String getAccountNo() {
		return accountNo;
	}

	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}

	@Transient
	public static Map<String, Subscriber> getSubscribersBySubscriberNumber(Collection<Subscriber> subscribers) {
		if (subscribers == null || subscribers.isEmpty())
			return new HashMap<>();
		return subscribers.stream()
				.collect(Collectors.toMap(Subscriber::getSubscribreNumber, Function.identity(), (key1, key2) -> key2));
	}

	@Transient
	public static Map<String, Subscriber> getSubscriberByUpperNumber(List<Subscriber> subscribers) {
		Map<String, Subscriber> res = new HashMap<String, Subscriber>();
		if (subscribers == null)
			return res;
		for (Subscriber subscriber : subscribers) {
			if (subscriber.getSubscribreNumber() != null) {
				res.put(subscriber.getSubscribreNumber().toUpperCase(), subscriber);
			}
		}

		return res;
	}

	// FOR Import XML ONLY
	private String serviceProfileType;
	private String serviceProfile2Type;

	@Transient
	public String getServiceProfileType() {
		return serviceProfileType;
	}

	public void setServiceProfileType(String serviceProfileType) {
		this.serviceProfileType = serviceProfileType;
	}

	@Transient
	public String getServiceProfile2Type() {
		return serviceProfile2Type;
	}

	public void setServiceProfile2Type(String serviceProfile2Type) {
		this.serviceProfile2Type = serviceProfile2Type;
	}

	@Override
	public String toString() {
		return subscribreNumber;
	}

	public Subscriber clone() {
		Subscriber cloned = new Subscriber(fullName, contractNumber, subscriberType, address, serviceTypeId,
				serviceProfileId, serviceProfileId2, cpeType, cpeSerialNumber, serviceProfileDescription,
				serviceTechnology, reservationId, orderNumber, orderType, appointementDate, completionDate,
				discontinueDate, orderedBy, rentalCharge, status, customerCategory, customerId, customerGroup,
				accountNo, serviceProfileType, serviceProfile2Type);
		cloned.setFirstContactNumber(firstContactNumber);
		cloned.setSecondContactNumber(secondContactNumber);
		return cloned;
	}

	@Column(name = "NET_STATUS")
	@XmlIDREF
	public String getNetStatus() {
		return netStatus;
	}

	@Column(name = "FIRST_CONTACT_NUMBER")
	public String getFirstContactNumber() {
		return firstContactNumber;
	}

	public void setFirstContactNumber(String firstContactNumber) {
		this.firstContactNumber = firstContactNumber;
	}

	@Column(name = "SECOND_CONTACT_NUMBER")
	public String getSecondContactNumber() {
		return secondContactNumber;
	}

	public void setSecondContactNumber(String secondContactNumber) {
		this.secondContactNumber = secondContactNumber;
	}

	@Column(name = "HAS_SLA")
	public Boolean isHasSla() {
		return this.hasSla;
	}

	public void setHasSla(Boolean hasSla) {
		this.hasSla = hasSla;
	}

	@Column(name = "EXCHANGE_1")
	public String getExchange1() {
		return exchange1;
	}

	public void setExchange1(String exchange1) {
		this.exchange1 = exchange1;
	}

	@Column(name = "EXCHANGE_2")
	public String getExchange2() {
		return exchange2;
	}

	public void setExchange2(String exchange2) {
		this.exchange2 = exchange2;
	}

	@Column(name = "POSTAL_CODE")
	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	@Column(name = "POSTAL_AREA")
	public String getPostalArea() {
		return postalArea;
	}

	public void setPostalArea(String postalArea) {
		this.postalArea = postalArea;
	}

	@Column(name = "SERVICE_INFO")
	public String getServiceInfo() {
		return serviceInfo;
	}

	public void setServiceInfo(String serviceInfo) {
		this.serviceInfo = serviceInfo;
	}

	@Column(name = "NETWORK_STATUS")
	@Enumerated(EnumType.STRING)
	public NetworkStatus getNetworkStatus() {
		return networkStatus;
	}

	public void setNetworkStatus(NetworkStatus networkStatus) {
		this.networkStatus = networkStatus;
	}

	@Column(name = "LAST_AUTO_DISCOVERY_DATE")
	public LocalDateTime getLastAutoDiscoveryDate() {
		return lastAutoDiscoveryDate;
	}

	public void setLastAutoDiscoveryDate(LocalDateTime lastAutoDiscoveryDate) {
		this.lastAutoDiscoveryDate = lastAutoDiscoveryDate;
	}

	@Column(name = "VOICE_PASSWORD")
	public String getVoicePassword() {
		return voicePassword;
	}

	public void setVoicePassword(String voicePassword) {
		this.voicePassword = voicePassword;
	}

	@Column(name = "ADSL_LOGIN")
	public String getAdslLogin() {
		return adslLogin;
	}

	public void setAdslLogin(String adslLogin) {
		this.adslLogin = adslLogin;
	}

	@Column(name = "MPLS_TECHNOLOGY")
	public String getMplsTechnology() {
		return mplsTechnology;
	}

	public void setMplsTechnology(String mplsTechnology) {
		this.mplsTechnology = mplsTechnology;
	}

	@Column(name = "BILL_FNAME")
	public String getBillFname() {
		return billFname;
	}

	public void setBillFname(String billFname) {
		this.billFname = billFname;
	}

	@Column(name = "BILL_LNAME")
	public String getBillLname() {
		return billLname;
	}

	public void setBillLname(String billLname) {
		this.billLname = billLname;
	}

	@Column(name = "CUSTOMER_ADDRESS_1")
	public String getCustAddress1() {
		return custAddress1;
	}

	public void setCustAddress1(String custAddress1) {
		this.custAddress1 = custAddress1;
	}

	@Column(name = "CUSTOMER_ADDRESS_3")
	public String getCustAddress3() {
		return custAddress3;
	}

	public void setCustAddress3(String custAddress3) {
		this.custAddress3 = custAddress3;
	}

	@Column(name = "REMARK")
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	@Column(name = "BILL_MINIT")
	public String getBillMinit() {
		return billMinit;
	}

	public void setBillMinit(String billMinit) {
		this.billMinit = billMinit;
	}

	@Column(name = "BILL_TITLE")
	public String getBillTitle() {
		return billTitle;
	}

	public void setBillTitle(String billTitle) {
		this.billTitle = billTitle;
	}

	@Column(name = "TITLE_CJ")
	public String getTitleCj() {
		return titleCj;
	}

	public void setTitleCj(String titleCj) {
		this.titleCj = titleCj;
	}

	@Column(name = "AR_TITLE_CJ")
	public String getArTiltleCj() {
		return arTiltleCj;
	}

	public void setArTiltleCj(String arTiltleCj) {
		this.arTiltleCj = arTiltleCj;
	}

	@Column(name = "AR_BILL_FNAME_CJ")
	public String getArBillFnameCj() {
		return arBillFnameCj;
	}

	public void setArBillFnameCj(String arBillFnameCj) {
		this.arBillFnameCj = arBillFnameCj;
	}

	@Column(name = "AR_BILL_MINIT_CJ")
	public String getArBillMinitCj() {
		return arBillMinitCj;
	}

	public void setArBillMinitCj(String arBillMinitCj) {
		this.arBillMinitCj = arBillMinitCj;
	}

	@Column(name = "AR_BILL_TITLE_CJ")
	public String getArBillTitleCj() {
		return arBillTitleCj;
	}

	public void setArBillTitleCj(String arBillTitleCj) {
		this.arBillTitleCj = arBillTitleCj;
	}

	@Column(name = "AR_BILL_LNAME_CJ")
	public String getArBillLnameCj() {
		return arBillLnameCj;
	}

	public void setArBillLnameCj(String arBillLnameCj) {
		this.arBillLnameCj = arBillLnameCj;
	}

	@Column(name = "OBC_TAG")
	public String getObcTag() {
		return obcTag;
	}

	public void setObcTag(String obcTag) {
		this.obcTag = obcTag;
	}

	@Column(name = "OBB_NUMBER")
	public String getObbSequenceNumber() {
		return obbSequenceNumber;
	}

	public void setObbSequenceNumber(String obbSequenceNumber) {
		this.obbSequenceNumber = obbSequenceNumber;
	}

	@Column(name = "SALES_CODE")
	public String getSalesCode() {
		return salesCode;
	}

	public void setSalesCode(String salesCode) {
		this.salesCode = salesCode;
	}

	@Column(name = "PRECONNECT_TAG")
	public String getPreconnectTag() {
		return preconnectTag;
	}

	public void setPreconnectTag(String preconnectTag) {
		this.preconnectTag = preconnectTag;
	}

	@Transient
	public static boolean isMpls(String subscriberNo) {
		if (subscriberNo != null && subscriberNo.trim().startsWith("9"))
			return true;
		return false;
	}

	@Column(name = "CUST_PHONE1")
	public String getCustPhone1() {
		return custPhone1;
	}

	public void setCustPhone1(String custPhone1) {
		this.custPhone1 = custPhone1;
	}

	@Column(name = "CUST_PHONE2")
	public String getCustPhone2() {
		return custPhone2;
	}

	public void setCustPhone2(String custPhone2) {
		this.custPhone2 = custPhone2;
	}
}
