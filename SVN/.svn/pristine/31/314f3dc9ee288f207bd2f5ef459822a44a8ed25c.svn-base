package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author amallat
 */
@Entity
@Table(name = "LOGICALCONNECTIONPARTICIPANT")
public class LogicalConnectionParticipant extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Fields
	private String instanceId;
	private String logicalConnection;
	private PossibleNodeType nodeType;

	// Constructors
	/** Default Constructor */
	public LogicalConnectionParticipant() {
		super();
	}

	/** Minimal Constructor */
	public LogicalConnectionParticipant(String id) {
		super();
		this.id = id;
	}

	@Id
	@Column(name = "participant_id", nullable = false)
	public String getId() {
		return this.id;
	}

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

	@Column(name = "logicalConnection_Id", nullable = false)
	@XmlIDREF
	public String getLogicalConnection() {
		return logicalConnection;
	}

	public void setLogicalConnection(String connId) {
		logicalConnection = connId;
	}

	@Column(name = "nodeType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
}
