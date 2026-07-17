package com.nettom.ace.ucmdb.domain.model.autoimporter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "CIRCUITLABELMATCHING")
public class CircuitLabelMatching extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String circuitLabel;

	private PossibleNodeType nodeType;// BTS, NodeB, etc...

	private String nodeName;

	// BTS Piece for BTS
	// CONTROL, REALTIME, PRIORITY, INTERACTIVE and BESTEFFORT for NodeB
	private String routeName;

	private String versionId;

	/** default constructor */
	public CircuitLabelMatching() {
		super();
	}

	/**
	 * @param circuitLabel
	 * @param nodeType
	 * @param nodeName
	 * @param routeName
	 * @param versionId
	 */
	public CircuitLabelMatching(String circuitLabel, PossibleNodeType nodeType, String nodeName, String routeName) {
		super();
		this.circuitLabel = circuitLabel;
		this.nodeType = nodeType;
		this.nodeName = nodeName;
		this.routeName = routeName;
	}

	/** @return the NpsObject's ID */
	@Id
	@Column(name = "clmId")
	public String getId() {
		return id;
	}

	/**
	 * @param id Set the NpsObject ID to id
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @return the circuitLabel
	 */
	@Column(name = "circuitLabel")
	public String getCircuitLabel() {
		return circuitLabel;
	}

	/**
	 * @param circuitLabel the circuitLabel to set
	 */
	public void setCircuitLabel(String circuitLabel) {
		this.circuitLabel = circuitLabel;
	}

	/**
	 * @return the nodeType
	 */
	@Column(name = "nodeType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	/**
	 * @param nodeType the nodeType to set
	 */
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	/**
	 * @return the nodeName
	 */
	@Column(name = "nodeName")
	public String getNodeName() {
		return nodeName;
	}

	/**
	 * @param nodeName the nodeName to set
	 */
	public void setNodeName(String nodeName) {
		this.nodeName = nodeName;
	}

	/**
	 * @return the routeName
	 */
	@Column(name = "routeName")
	public String getRouteName() {
		return routeName;
	}

	/**
	 * @param routeName the routeName to set
	 */
	public void setRouteName(String routeName) {
		this.routeName = routeName;
	}

	/**
	 * @return the versionId
	 */
	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	/**
	 * @param versionId the versionId to set
	 */
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return getCircuitLabel();
	}

}