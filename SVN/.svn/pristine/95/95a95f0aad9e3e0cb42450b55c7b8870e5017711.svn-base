package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;

import com.mobinets.nep.client.model.common.PersistentEntity;

@Entity
@IdClass(StatusAttributeSubNetStatusId.class)
@Table(name = "STATUSATTRIBUTE_SUBNETSTATUS")
public class StatusAttributeSubNetStatusRelation implements
PersistentEntity<StatusAttributeSubNetStatusId> {
	@Id()
	@Column(name = "NEPSTATUSATTRIBUTE_ID", nullable = false, updatable = false)
	
	private String nepStatusAttributeId;
	@Id()
	@Column(name = "SUBNETSTATUS_ID", nullable = false, updatable = false) 

	private String subNetStatusId;
	
	public StatusAttributeSubNetStatusRelation() {
	}
	
	public StatusAttributeSubNetStatusRelation(String nepStatusAttributeId, String subNetStatusId) {
        this.nepStatusAttributeId = nepStatusAttributeId;
        this.subNetStatusId = subNetStatusId;
    }
	

	public String getNepStatusAttributeId() {
		return nepStatusAttributeId;
	}
	
		public String getSubNetStatusId() {
		return subNetStatusId;
	}

	public void setNepStatusAttributeId(String nepStatusAttributeId) {
		this.nepStatusAttributeId = nepStatusAttributeId;
	}

	public void setSubNetStatusId(String subNetStatusId) {
		this.subNetStatusId = subNetStatusId;
	}

	@Override
	public StatusAttributeSubNetStatusId getId() {
 		return null;
	}

}
