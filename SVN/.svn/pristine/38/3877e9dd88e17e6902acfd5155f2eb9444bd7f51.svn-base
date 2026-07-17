package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CircuitTransMode;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;

@Entity
@Table(name = "CCINFORMATION")
public class CCInformation extends NepObject {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public enum CrossConnectionType {
		E1, E1_VC12, VC12, VC3, VC4
	}

	private String cc1;
	private String cc2;
	private String tribDetails1;
	private String tribDetails2;
	private String versionId;
	private String desciption;
	private String comment;

	private String nodeId;

	private String bpcc1;
	private String bpcc2;

	private CrossConnectionType crossConnection;
	private String trLink1;
	private String trLink2;

	private CircuitTransMode transmissionMode;
	protected ImporterConnector importerConnector;

	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}

	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}

	/** Default Constructor */
	public CCInformation() {
		super();
	}

	/** Minimal Constructor */
	public CCInformation(String id) {
		super(id);
	}

	@Id
	@Column(name = "CCInformationId", nullable = false)
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "nodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "cc1")
	public String getCc1() {
		return cc1;
	}

	public void setCc1(String cc1) {
		this.cc1 = cc1;
	}

	@Column(name = "cc2")
	public String getCc2() {
		return cc2;
	}

	public void setCc2(String cc2) {
		this.cc2 = cc2;
	}

	@Column(name = "tribdetails1")
	public String getTribDetails1() {
		return tribDetails1;
	}

	public void setTribDetails1(String tribDetails1) {
		this.tribDetails1 = tribDetails1;
	}

	@Column(name = "tribdetails2")
	public String getTribDetails2() {
		return tribDetails2;
	}

	public void setTribDetails2(String tribDetails2) {
		this.tribDetails2 = tribDetails2;
	}

	@Column(name = "description")
	public String getDesciption() {
		return desciption;
	}

	public void setDesciption(String desciption) {
		this.desciption = desciption;
	}

	@Column(name = "usercomment")
	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	@Column(name = "bpcc1")
	public String getBpcc1() {
		return bpcc1;
	}

	public void setBpcc1(String bpcc1) {
		this.bpcc1 = bpcc1;
	}

	@Column(name = "bpcc2")
	public String getBpcc2() {
		return bpcc2;
	}

	public void setBpcc2(String bpcc2) {
		this.bpcc2 = bpcc2;
	}

	@Column(name = "transmissionMode")
	public CircuitTransMode getTransmissionMode() {
		return transmissionMode;
	}

	public void setTransmissionMode(CircuitTransMode transmissionMode) {
		this.transmissionMode = transmissionMode;
	}

	@Transient
	public CrossConnectionType getCrossConnection() {
		return crossConnection;
	}

	public void setCrossConnection(CrossConnectionType crossConnection) {
		this.crossConnection = crossConnection;
	}

	@Transient
	public String getTrLink1() {
		return trLink1;
	}

	public void setTrLink1(String trLink1) {
		this.trLink1 = trLink1;
	}

	@Transient
	public String getTrLink2() {
		return trLink2;
	}

	public void setTrLink2(String trLink2) {
		this.trLink2 = trLink2;
	}
}
