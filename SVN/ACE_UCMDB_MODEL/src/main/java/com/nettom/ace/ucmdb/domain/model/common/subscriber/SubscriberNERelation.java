package com.nettom.ace.ucmdb.domain.model.common.subscriber;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.common.customer.NeRelation;

@Entity
@Table(name = "SUBSC_NE_RELATION")
public class SubscriberNERelation extends NeRelation {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7767696742288222364L;
	private String subscriber;
	private SubscriberNERelationType subscriberNERelationType;
	private String portKey;
	private String cabinetId;

	public SubscriberNERelation() {

	}

	@Column(name = "SUBSCRIBER_NUMBER")
	public String getSubscriber() {
		return subscriber;
	}

	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	@Column(name = "RELATION_TYPE")
	@Enumerated(EnumType.STRING)
	public SubscriberNERelationType getSubscriberNERelationType() {
		return subscriberNERelationType;
	}

	public void setSubscriberNERelationType(SubscriberNERelationType subscriberNERelationType) {
		this.subscriberNERelationType = subscriberNERelationType;
	}

	@Column(name = "PORT_KEY")
	public String getPortKey() {
		return portKey;
	}

	public void setPortKey(String portKey) {
		this.portKey = portKey;
	}

	@Column(name = "CABINET_ID")
	public String getCabinetId() {
		return cabinetId;
	}

	public void setCabinetId(String cabinetId) {
		this.cabinetId = cabinetId;
	}
}
