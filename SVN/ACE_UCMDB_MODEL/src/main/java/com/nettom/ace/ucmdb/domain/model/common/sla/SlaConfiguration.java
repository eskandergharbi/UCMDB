package com.nettom.ace.ucmdb.domain.model.common.sla;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.ActivationStatus;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.common.sla.enums.SlaConfigObjectType;

@Entity
@Table(name = "SLA_CONFIGURATION")
public class SlaConfiguration extends Followed{

	private static final long serialVersionUID = -4331845052289419923L;
	
	private SlaConfigObjectType objectType;
	private SlaCategory category;
	private String shortName;
	private Integer slaId;
	private String fromTime;
	private String toTime;
	private String description;
	private ActivationStatus activationStatus;

	public SlaConfiguration() {
	
	}
	
	public SlaConfiguration(String id) {
		this.id=id;
	}
	
	public SlaConfiguration(String id,SlaCategory category) {
		this.id=id;
		this.category=category;
	}

	public SlaConfiguration(String id,SlaConfigObjectType objectType, SlaCategory category, String shortName, Integer slaId, String fromTime,String toTime, String description,ActivationStatus activationStatus) {
		this.objectType = objectType;
		this.category = category;
		this.shortName = shortName;
		this.slaId = slaId;
		this.fromTime = fromTime;
		this.toTime = toTime;
		this.activationStatus=activationStatus;
	}

	@Id
	@Column(name = "ID")
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "OBJECT_TYPE")
	public SlaConfigObjectType getObjectType() {
		return this.objectType;
	}

	public void setObjectType(SlaConfigObjectType objectType) {
		this.objectType = objectType;
	}

	@Column(name = "CATEGORY")
	@Enumerated(EnumType.STRING)
	public SlaCategory getCategory() {
		return this.category;
	}

	public void setCategory(SlaCategory category) {
		this.category = category;
	}

	@Column(name = "SHORT_NAME")
	public String getShortName() {
		return this.shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	@Column(name = "SLA_ID")
	public Integer getSlaId() {
		return this.slaId;
	}

	public void setSlaId(Integer slaId) {
		this.slaId = slaId;
	}

	@Column(name = "FROM_TIME")
	public String getFromTime() {
		return this.fromTime;
	}

	public void setFromTime(String fromTime) {
		this.fromTime = fromTime;
	}

	@Column(name = "TO_TIME")
	public String getToTime() {
		return this.toTime;
	}

	public void setToTime(String toTime) {
		this.toTime = toTime;
	}

	@Column(name = "DESCRIPTION")
	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name="ACTIVATION_STATUS")
	public ActivationStatus getActivationStatus() {
		return activationStatus;
	}


	public void setActivationStatus(ActivationStatus activationStatus) {
		this.activationStatus = activationStatus;
	}


	@Override
	public String toString() {
		if(getId()!=null && getObjectType()!=null){
			return getObjectType()+" : "+getId();
		}
		return null;
	}
	
	@Transient
	public static Map<SlaCategory, SlaConfiguration> getSlaConfigurationByCategory(List<SlaConfiguration> slaConfigurations) {
		Map<SlaCategory, SlaConfiguration> result = new HashMap<SlaCategory, SlaConfiguration>();
		if(slaConfigurations != null)
		{
			for (SlaConfiguration configuration : slaConfigurations)
				if(configuration.getCategory() != null)
					result.put(configuration.getCategory(), configuration);
		}
		return result;
	}

}
