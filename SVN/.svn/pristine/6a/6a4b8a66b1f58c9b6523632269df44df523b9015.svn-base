package com.nettom.ace.ucmdb.domain.model.network;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.dimension.DimRouteLink;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "LEVEL1LINK")
public class Level1Link extends Followed implements DimRouteLink, NptObject<Level1Link>,EntryWithObjectId {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	
	private String versionId;
	private String name;
	private String objectId;
	private String node1id;
	private String node2id;
	
	private String clumpKind;
	
	// transient attributes
	private String loopId;
	private Node nodeFrom;
	private Node nodeTo;
	
	// transient attribute used for Abis Optimization
	private List<TransmissionLink> trLinks = new ArrayList<TransmissionLink>();

	private String smthToDisplay;
	
	 
	// *********************
	
	// Constructors
	/** default constructor */
	public Level1Link() {
		 
	}
	
	/** minimal constructor */
	public Level1Link(String id) {
		this();
		this.id = id;
	}
	
	public Level1Link(Node fromNode, Node toNode) {
		this();
		setNodeFrom(fromNode);
		setNodeTo(toNode);
		setId(UUID.randomUUID().toString().replaceAll("-", "").toUpperCase());
	}
	
	// Property accessors
	@Id
	@Column(name = "L1LinkID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "Name", length = 200)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "ObjectID", length = 200)
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "Node1ID", nullable = false)
	public String getNode1id() {
		return this.node1id;
	}
	
	public void setNode1id(String node1id) {
		this.node1id = node1id;
	}
	
	@Column(name = "Node2ID", nullable = false)
	public String getNode2id() {
		return this.node2id;
	}
	
	public void setNode2id(String node2id) {
		this.node2id = node2id;
	}
	
	@Column(name = "ClumpKind")
	public String getClumpKind() {
		return clumpKind;
	}
	
	public void setClumpKind(String clumpKind) {
		this.clumpKind = clumpKind;
	}
	
	@Column(name = "LoopID")
	public String getLoopId() {
		return loopId;
	}
	
	public void setLoopId(String loopId) {
		this.loopId = loopId;
	}
	
	@Transient
	public Node getNodeFrom() {
		return nodeFrom;
	}
	
	public void setNodeFrom(Node nodeFrom) {
		this.nodeFrom = nodeFrom;
//		this.node1id = nodeFrom.getId();
	}
	
	@Transient
	public Node getNodeTo() {
		return nodeTo;
	}
	
	public void setNodeTo(Node nodeTo) {
		this.nodeTo = nodeTo;
//		this.node2id = nodeTo.getId();
	}
 
	
	public void setTrLinks(List<TransmissionLink> trLinks) {
		this.trLinks = trLinks;
	}
	
	//**************** Functions from Bean
	 
	
	@Override
	@Transient
	public String getEntryName() {
		return getNptName();
	}
	
	@Override
	public String toString() {
		return getNptName();
	}
	
	@Override
	public int compareTo(Object o) {		
		return toString().compareTo(o.toString());
	}
	
 
	
	
	@Transient
	public String getLinkId() {
		return getID_NPT();
	}


	@Override
	@Transient
	public String getID_NPT() {

		return getId();
	}

	@Override
	@Transient
	public Level1Link getNptView() {
		return this;
	}

	@Transient
	@Override
	public String getNptName() {
 		return name;
	}
	
	@Transient
	public String getSmthToDisplay() {
		return smthToDisplay;
	}
	
	public void setSmthToDisplay(String smthToDisplay) {
		this.smthToDisplay = smthToDisplay;
	}
 
}
