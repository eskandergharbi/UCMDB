package com.nettom.ace.ucmdb.domain.model.view.serviceaccount;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceType;

@Entity
@Table(name = "UCMDB_SERVICE_TYPE_CONFIGURATION_VW")
public class InvServiceTypeConfiguration extends Followed {

	private static final long serialVersionUID = 6275299526405150568L;
	private static final String separator = ",";

	private String serviceType;
	private String slaConfigurationIds;
	private String classOfService;
	private ServiceTechnology serviceTechnology;
	private String slaConfigurationCategries;
	private Set<String> slaCategories;
	private Set<ServiceType> serviceTypes;

	public InvServiceTypeConfiguration() {
	}

	public InvServiceTypeConfiguration(String serviceType, String slaConfigurationIds, String classOfService,
			ServiceTechnology serviceTechnology) {
		super();
		this.serviceType = serviceType;
		this.slaConfigurationIds = slaConfigurationIds;
		this.classOfService = classOfService;
		this.serviceTechnology = serviceTechnology;
	}

	public InvServiceTypeConfiguration(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, String serviceType, String slaConfigurationIds, String classOfService,
			ServiceTechnology serviceTechnology) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.serviceType = serviceType;
		this.slaConfigurationIds = slaConfigurationIds;
		this.classOfService = classOfService;
		this.serviceTechnology = serviceTechnology;
	}

	@Id
	public String getId() {
		return id;
	}

	@PropertyUI(displayName = "Service Type Name",order = 0)
	@Column(name = "SERVICE_TYPE")
	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	@Column(name = "SLA_CONFIGURATION_IDS")
	public String getSlaConfigurationIds() {
		return slaConfigurationIds;
	}

	public void setSlaConfigurationIds(String slaConfigurationIds) {
		this.slaConfigurationIds = slaConfigurationIds;
	}

	@PropertyUI(displayName = "Service Category", order = 2)
	@Column(name = "CLASS_OF_SERVICE")
	public String getClassOfService() {
		return classOfService;
	}

	public void setClassOfService(String classOfService) {
		this.classOfService = classOfService;
	}

	
	@PropertyUI(displayName = "Copper/Fiber technology",order = 3)
	@Column(name = "SERVICE_TECHNOLOGY")
	@Enumerated(EnumType.STRING)
	public ServiceTechnology getServiceTechnology() {
		return serviceTechnology;
	}

	public void setServiceTechnology(ServiceTechnology serviceTechnology) {
		this.serviceTechnology = serviceTechnology;
	}

	@Transient
	public List<String> getSlaIdsAsList() {
		if (slaConfigurationIds == null)
			return new ArrayList<>();
		return Arrays.asList(slaConfigurationIds.split(separator));
	}

	@Transient
	public List<ServiceType> getClassOfServices() {
		if (classOfService != null && !classOfService.isEmpty()) {
			return Arrays.asList(classOfService.split(separator)).stream().map(type -> ServiceType.valueOf(type))
					.collect(Collectors.toList());
		}
		return new ArrayList<>();
	}

	public void setClassOfServices(List<ServiceType> serviceTypes) {
		if (serviceTypes != null && !serviceTypes.isEmpty()) {
			this.classOfService = serviceTypes.stream().map(type -> type.name()).collect(Collectors.joining(separator));
		} else
			this.classOfService = null;
	}

	@Override
	public String toString() {
		return serviceType;
	}

	@PropertyUI(displayName = "SLA CONFIGURATIONS",order = 1)
	@Column(name = "SLA_CONFIGURATION_CATEGRIES")
	public String getSlaConfigurationCategries() {
		return slaConfigurationCategries;
	}
	public void setSlaConfigurationCategries(String slaConfigurationCategries) {
		this.slaConfigurationCategries = slaConfigurationCategries;
	}
	
	@Transient
	public Set<String> getSlaCategories() {
		return slaCategories;
	}

	@Transient
	public void setSlaCategories(Set<String> slaCategories) {
		this.slaCategories = slaCategories;
	}
	
	@Transient
	public Set<ServiceType> getServiceTypes() {
		return serviceTypes;
	}

	@Transient
	public void setServiceTypes(Set<ServiceType> serviceTypes) {
		this.serviceTypes = serviceTypes;
	}
}
