package com.nettom.ace.ucmdb.domain.model.vlan;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "RESERVEDVLAN")
public class ReservedVlan extends NepObject {

	/** Serial VersionUID */
	private static final long serialVersionUID = 1L;

	private String description;
	private String requester;
	private String assingnedBy;
	private LocalDateTime date;

	private String vlan;
	private String site;
	private String zone;

	private String nodeId;
	private String versionId;

	private PossibleNodeType nodeType;

	/**
	 * Default Constructor
	 */
	public ReservedVlan() {

	}

	/**
	 * Constructor with id
	 * 
	 * @param id
	 */
	public ReservedVlan(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "RESERVEDVLAN_ID")
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "vlan", nullable = false)
	public String getVlan() {
		return vlan;
	}

	public void setVlan(String vlan) {
		this.vlan = vlan;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "requester")
	public String getRequester() {
		return requester;
	}

	public void setRequester(String requester) {
		this.requester = requester;
	}

	@Column(name = "assingnedBy")
	public String getAssingnedBy() {
		return assingnedBy;
	}

	public void setAssingnedBy(String assingnedBy) {
		this.assingnedBy = assingnedBy;
	}

	@Column(name = "INSERTDATE")
	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

	@Column(name = "site")
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "zone")
	public String getZone() {
		return zone;
	}

	public void setZone(String zone) {
		this.zone = zone;

	}

	@Column(name = "nodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "nodetype", length = 100)
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "versionId")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String version) {
		this.versionId = version;
	}

	public void copy(ReservedVlan nodeReservedTo) {

		setDescription(nodeReservedTo.description);
		setRequester(nodeReservedTo.requester);
		setAssingnedBy(nodeReservedTo.assingnedBy);
		setDate(nodeReservedTo.date);

		setNodeId(nodeReservedTo.nodeId);
		setNodeType(nodeReservedTo.nodeType);

	}
}