package com.nettom.ace.ucmdb.domain.model.network.logical;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author amallat
 */
@Entity
@Table(name = "RANINTERFACEPARTICIPANT")
public class RanInterfaceParticipant extends Followed{


	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String instanceId;
	private String interfaceRef;
	private PossibleNodeType nodeType;
	private String nextHopIp;


	// Constructors
	/** Default Constructor */
	public RanInterfaceParticipant() {
		super();
	}

	/** Minimal Constructor */
	public RanInterfaceParticipant(String id) {
		super();
		this.id = id;
	}

	@Override
	@Id
	@Column(name = "participant_id", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "instanceId")
	public String getInstanceId() {
		return instanceId;
	}

	public void setInstanceId(String instanceId) {
		this.instanceId = instanceId;
	}

	@Column(name = "interface_Id", nullable = false)
	@XmlIDREF
	public String getInterfaceRef() {
		return interfaceRef;
	}

	public void setInterfaceRef(String interfaceId) {
		interfaceRef = interfaceId;
	}

	@Column(name = "nodeType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "nextHopIp")
	public String getNextHopIp() {
		return nextHopIp;
	}

	public void setNextHopIp(String nextHopIp) {
		this.nextHopIp = nextHopIp;
	}

	@Transient
	public void init(String instanceId,String interfaceRef,PossibleNodeType nodeType,String nextHopIp) {
		this.instanceId=instanceId;
		this.interfaceRef=interfaceRef;
		this.nodeType=nodeType;
		this.nextHopIp=nextHopIp;
	}
}
