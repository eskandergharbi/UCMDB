package com.nettom.ace.ucmdb.domain.model.view.subscriber;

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

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.CustomerServiceNeRelationStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.OperationalStatus;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.Subscriber;
import com.nettom.ace.ucmdb.domain.model.dwdm.NetworkStatus;

@Entity
@Table(name = "UCMDB_SUBSCRIBER_VW")
public class InvSubscriber extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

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
	private String serviceTypeName;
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
	private Boolean hasSla;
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

	private String serviceCategory;
	private String statusName;
	private String profileType;

	@Id
	@Column(name = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@PropertyUI(displayName = "Subscriber Number", order = 0)
	@Column(name = "SUBSCRIBER_NUMBER")
	public String getSubscribreNumber() {
		return subscribreNumber;
	}

	public void setSubscribreNumber(String subscribreNumber) {
		this.subscribreNumber = subscribreNumber;
	}

	@Column(name = "FULL_NAME")
	@PropertyUI(displayName = "Full Name", order = 18)
	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	@Column(name = "CONTRACT_NUMBER")
	@PropertyUI(displayName = "Contract Number", order = 20)
	public String getContractNumber() {
		return contractNumber;
	}

	public void setContractNumber(String contractNumber) {
		this.contractNumber = contractNumber;
	}

	@PropertyUI(displayName = "Subscriber Type", order = 1)
	@Column(name = "SUBSCRIBER_TYPE")
	public String getSubscriberType() {
		return subscriberType;
	}

	public void setSubscriberType(String subscriberType) {
		this.subscriberType = subscriberType;
	}

	@Column(name = "ADDRESS")
	@PropertyUI(displayName = "Address", order = 19)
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

	@Column(name = "SERVICE_TYPE_NAME")
	@PropertyUI(displayName = "Service Type", order = 2)
	public String getServiceTypeName() {
		return serviceTypeName;
	}

	public void setServiceTypeName(String serviceTypeName) {
		this.serviceTypeName = serviceTypeName;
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

	@PropertyUI(displayName = "Cooper Fiber techno", order = 4)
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
	@PropertyUI(displayName = "Connection Date", order = 21)
	public LocalDateTime getCompletionDate() {
		return completionDate;
	}

	public void setCompletionDate(LocalDateTime completionDate) {
		this.completionDate = completionDate;
	}

	@Column(name = "DISCONTINUE_DATE")
	@PropertyUI(displayName = "Discontinue Date", order = 23)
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
	@PropertyUI(displayName = "Connectivity Status", order = 9)
	public CustomerServiceNeRelationStatus getStatus() {
		return status;
	}

	public void setStatus(CustomerServiceNeRelationStatus status) {
		this.status = status;
	}

	@Column(name = "SERVICE_PROFILE_DESCRIPTION")
	@PropertyUI(displayName = "Service Description", order = 24)
	public String getServiceProfileDescription() {
		return serviceProfileDescription;
	}

	public void setServiceProfileDescription(String serviceProfileDescription) {
		this.serviceProfileDescription = serviceProfileDescription;
	}

	@Column(name = "CUSTOMER_CATEGORY")
	@PropertyUI(displayName = "Subscriber Category",order = 14)
	public String getCustomerCategory() {
		return customerCategory;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	@Column(name = "CUSTOMER_ID")
	@PropertyUI(displayName = "Customer ID", order = 15)
	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	@Column(name = "CUSTOMER_GROUP")
	@PropertyUI(displayName = "Customer Group", order = 16)
	public String getCustomerGroup() {
		return customerGroup;
	}

	public void setCustomerGroup(String customerGroup) {
		this.customerGroup = customerGroup;
	}

	@Column(name = "ACCOUNT_NO")
	@PropertyUI(displayName = "Account Number", order = 17)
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
		Subscriber cloned = new Subscriber(fullName, contractNumber, subscriberType, address, serviceTypeName,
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
	@PropertyUI(displayName = "First Contact Number", order = 25)
	public String getFirstContactNumber() {
		return firstContactNumber;
	}

	public void setFirstContactNumber(String firstContactNumber) {
		this.firstContactNumber = firstContactNumber;
	}

	@Column(name = "SECOND_CONTACT_NUMBER")
	@PropertyUI(displayName = "Second Contact Number", order = 26)
	public String getSecondContactNumber() {
		return secondContactNumber;
	}

	public void setSecondContactNumber(String secondContactNumber) {
		this.secondContactNumber = secondContactNumber;
	}

	@Column(name = "HAS_SLA")
	@PropertyUI(displayName = "Has SLA", order = 27)
	public Boolean isHasSla() {
		return hasSla;
	}

	public void setHasSla(Boolean hasSla) {
		this.hasSla = hasSla;
	}

	@Column(name = "EXCHANGE_1")
	@PropertyUI(displayName = "Exchange 1", order = 28)
	public String getExchange1() {
		return exchange1;
	}

	public void setExchange1(String exchange1) {
		this.exchange1 = exchange1;
	}

	@Column(name = "EXCHANGE_2")
	@PropertyUI(displayName = "Exchange 2", order = 29)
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
	@PropertyUI(displayName = "Network Status", order = 30)
	@Enumerated(EnumType.STRING)
	public NetworkStatus getNetworkStatus() {
		return networkStatus;
	}

	public void setNetworkStatus(NetworkStatus networkStatus) {
		this.networkStatus = networkStatus;
	}

	@Column(name = "LAST_AUTO_DISCOVERY_DATE")
	@PropertyUI(displayName = "Last Auto Discovery Date", order = 31)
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

	@Column(name = "SERVICE_CATEGORY")
	@PropertyUI(displayName = "Serivce Category", order = 3)
	public String getServiceCategory() {
		return serviceCategory;
	}

	public void setServiceCategory(String serviceCategory) {
		this.serviceCategory = serviceCategory;
	}

	@Column(name = "STATUS_NAME")
	@PropertyUI(displayName = "Status", order = 8)
	public String getStatusName() {
		return statusName;
	}

	public void setStatusName(String statusName) {
		this.statusName = statusName;
	}
	
	@Column(name = "PROFILE_TYPE")
	@PropertyUI(displayName = "Service Technology", order = 8)
	public String getProfileType() {
		return profileType;
	}

	public void setProfileType(String profileType) {
		this.profileType = profileType;
	}
}
