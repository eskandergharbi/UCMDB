package com.nettom.ace.ucmdb.domain.jasperreports;


import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "DECOMISSIONED_LINK")
public class DecomissionedLink implements java.io.Serializable {

	private static final long serialVersionUID = 1L;

	// Fields
	
	private String id;
	private String username;
	private Date decomissionDate;
	private String versionId;
	private String linkId;
	private String linkName;
	private String node1Id;
	private String node1Type;
	private String node1Name;
	private String node2Id;
	private String node2Type;
	private String node2Name;
	private String site1Id;
	private String site2Id;
	private String site1Name;
	private String site2Name;
	private String interface1Name;
	private String interface2Name;
	private String interface1Caption;
	private String interface2Caption;
	private boolean isMicrowave;
	
	
	public DecomissionedLink() {
		decomissionDate = new Date(System.currentTimeMillis());
	}

	public void init(String id,
			String versionId, String linkId, String linkName, String node1Id,
			String node1Type, String node1Name, String node2Id,
			String node2Type, String node2Name, String site1Id, String site2Id,
			String site1Name, String site2Name, String interface1Name,
			String interface2Name, String interface1Caption,
			String interface2Caption, boolean isMicrowave) {
		this.id = id;
		this.versionId = versionId;
		this.linkId = linkId;
		this.linkName = linkName;
		this.node1Id = node1Id;
		this.node1Type = node1Type;
		this.node1Name = node1Name;
		this.node2Id = node2Id;
		this.node2Type = node2Type;
		this.node2Name = node2Name;
		this.site1Id = site1Id;
		this.site2Id = site2Id;
		this.site1Name = site1Name;
		this.site2Name = site2Name;
		this.interface1Name = interface1Name;
		this.interface2Name = interface2Name;
		this.interface1Caption = interface1Caption;
		this.interface2Caption = interface2Caption;
		this.isMicrowave = isMicrowave;
	}
	
	public void init(String username, Date decomissionDate) {
		this.username = username;
		this.decomissionDate = decomissionDate;

	}
	
	public void init(String id, String username, Date decomissionDate,
			String versionId, String linkId, String linkName, String node1Id,
			String node1Type, String node1Name, String node2Id,
			String node2Type, String node2Name, String site1Id, String site2Id,
			String site1Name, String site2Name, String interface1Name,
			String interface2Name, String interface1Caption,
			String interface2Caption, boolean isMicrowave) {
		
		init(username, decomissionDate);
		init(id, versionId, linkId, linkName, node1Id, node1Type, node1Name, node2Id, node2Type, node2Name, site1Id, site2Id, site1Name, site2Name, interface1Name, interface2Name, interface1Caption, interface2Caption, isMicrowave);
	}
	
	public DecomissionedLink(String id, String username, Date decomissionDate,
			String versionId, String linkId, String linkName, String node1Id,
			String node1Type, String node1Name, String node2Id,
			String node2Type, String node2Name, String site1Id, String site2Id,
			String site1Name, String site2Name, String interface1Name,
			String interface2Name, String interface1Caption,
			String interface2Caption, boolean isMicrowave) {

		init(id, username, decomissionDate, versionId, linkId, linkName, node1Id, node1Type, node1Name, node2Id, node2Type, node2Name, site1Id, site2Id, site1Name, site2Name, interface1Name, interface2Name, interface1Caption, interface2Caption, isMicrowave);
	}


	// Property accessors
	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 100)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "USERNAME", nullable = false, length = 100)
	public String getUsername() {
		return this.username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	@Column(name = "DECOMISSION_DATE", length = 7)
	public Date getDecomissionDate() {
		return this.decomissionDate;
	}

	public void setDecomissionDate(Date decomissionDate) {
		this.decomissionDate = decomissionDate;
	}

	@Column(name = "LINK_ID", length = 100)
	public String getLinkId() {
		return this.linkId;
	}

	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}

	@Column(name = "LINK_NAME")
	public String getLinkName() {
		return linkName;
	}

	public void setLinkName(String linkName) {
		this.linkName = linkName;
	}


	@Column(name = "VERSION_ID", length = 100)
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "NODE1_TYPE", length = 100)
	public String getNode1Type() {
		return this.node1Type;
	}

	public void setNode1Type(String node1Type) {
		this.node1Type = node1Type;
	}
	
	@Column(name = "NODE1_NAME", length = 100)
	public String getNode1Name() {
		return node1Name;
	}

	public void setNode1Name(String node1Name) {
		this.node1Name = node1Name;
	}


	@Column(name = "NODE1_ID", length = 100)
	public String getNode1Id() {
		return node1Id;
	}

	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}

	@Column(name = "NODE2_ID", length = 100)
	public String getNode2Id() {
		return node2Id;
	}

	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}

	@Column(name = "NODE2_TYPE", length = 100)
	public String getNode2Type() {
		return node2Type;
	}

	public void setNode2Type(String node2Type) {
		this.node2Type = node2Type;
	}

	@Column(name = "NODE2_NAME", length = 100)
	public String getNode2Name() {
		return node2Name;
	}
	
	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}


	@Column(name = "SITE1_ID", length = 100)
	public String getSite1Id() {
		return site1Id;
	}

	public void setSite1Id(String site1Id) {
		this.site1Id = site1Id;
	}

	@Column(name = "SITE2_ID", length = 100)
	public String getSite2Id() {
		return site2Id;
	}

	public void setSite2Id(String site2Id) {
		this.site2Id = site2Id;
	}

	@Column(name = "SITE1_NAME", length = 100)
	public String getSite1Name() {
		return site1Name;
	}

	public void setSite1Name(String site1Name) {
		this.site1Name = site1Name;
	}

	@Column(name = "SITE2_NAME", length = 100)
	public String getSite2Name() {
		return site2Name;
	}

	public void setSite2Name(String site2Name) {
		this.site2Name = site2Name;
	}

	@Column(name = "INTERFACE1_NAME", length = 100)
	public String getInterface1Name() {
		return interface1Name;
	}


	public void setInterface1Name(String interface1Name) {
		this.interface1Name = interface1Name;
	}

	@Column(name = "INTERFACE2_NAME", length = 100)
	public String getInterface2Name() {
		return interface2Name;
	}

	public void setInterface2Name(String interface2Name) {
		this.interface2Name = interface2Name;
	}

	@Column(name = "INTERFACE1_CAPTION", length = 100)
	public String getInterface1Caption() {
		return interface1Caption;
	}

	public void setInterface1Caption(String interface1Caption) {
		this.interface1Caption = interface1Caption;
	}

	@Column(name = "INTERFACE2_CAPTION", length = 100)
	public String getInterface2Caption() {
		return interface2Caption;
	}

	public void setInterface2Caption(String interface2Caption) {
		this.interface2Caption = interface2Caption;
	}

	@Column(name = "IS_MICROWAVE")
	public boolean isMicrowave() {
		return isMicrowave;
	}

	public void setMicrowave(boolean isMicrowave) {
		this.isMicrowave = isMicrowave;
	}

	public boolean matchNode1( String node1Type, String node1Id) {
		return this.node1Type.equals(node1Type) && this.node1Id.equals(node1Id);
	}
	
	public boolean matchNode2(String node2Type, String node2Id) {
		return this.node2Type.equals(node2Type) && this.node2Id.equals(node2Id);
	}
	
}
