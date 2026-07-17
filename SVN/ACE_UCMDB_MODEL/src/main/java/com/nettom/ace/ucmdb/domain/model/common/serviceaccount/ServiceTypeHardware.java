package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.subscriber.ServiceTechnology;

@Entity
@Table(name = "SERVICE_TYPE_HARDWARE")
public class ServiceTypeHardware extends Followed {

	private static final long serialVersionUID = -1405817408986473732L;

	private ServiceTechnology mediumType;
	private String serviceTypeId;

	public ServiceTypeHardware() {
		super();
	}

	public ServiceTypeHardware(String id, String insertBy, LocalDateTime insertdate, String changedby,
			LocalDateTime changedate, ServiceTechnology mediumType, String serviceTypeId) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.mediumType = mediumType;
		this.serviceTypeId = serviceTypeId;
	}

	@Id
	public String getId() {
		return id;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "MEDIUM_TYPE")
	public ServiceTechnology getMediumType() {
		return mediumType;
	}

	public void setMediumType(ServiceTechnology mediumType) {
		this.mediumType = mediumType;
	}

	@Column(name = "SERVICE_TYPE_ID")
	public String getServiceTypeId() {
		return serviceTypeId;
	}

	public void setServiceTypeId(String serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
	}
}