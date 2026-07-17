package com.nettom.ace.ucmdb.domain.model.network.additionalInfo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CommunicationProtocol;



@Entity
@Table(name = "AccessConfiguration")
public class AccessConfiguration extends NepObject{

    private static final long serialVersionUID = 1L;
    
    private String nodeId;
	private String nodeType;
	private String versionId;
	private String ipAddress;
	private String userName;
	private String nePassword;
	private Integer port;
	private CommunicationProtocol communicationProtocol;
	
	@Id
	@Column(name = "ACCESS_CONFIGURATION_ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String accessConfigurationId) {
		this.id = accessConfigurationId;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "IP_ADDRESS")
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	@Column(name = "USER_NAME")
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}

	@Column(name = "NE_PASSWORD")
	public String getNePassword() {
		return nePassword;
	}
	public void setNePassword(String nePassword) {
		this.nePassword = nePassword;
	}

	@Column(name = "COMMUNICATION_PROTOCOL")
	public CommunicationProtocol getCommunicationProtocol() {
		return communicationProtocol;
	}
	public void setCommunicationProtocol(CommunicationProtocol communicationProtocol) {
		this.communicationProtocol = communicationProtocol;
	}
	
	@Column(name = "PORT")
	public Integer getPort() {
		return port;
	}

	public void setPort(Integer port) {
		this.port = port;
	}

	@Column(name = "VERSION_ID")
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Transient
	public static String getNodeTypeCaption() {
		return "Type";
	}
	
	@Transient 
	public static String getUserNameCaption() {
		return "User Name";
	}
	
	@Transient 
	public static String getIpAddressCaption(){
		return "IP";
	}
	
	@Transient
	public static String getNePasswordCaption() {
		return "Password";
	}
	
	@Transient
	public static String getCommunicationProtocolCaption() {
		return "Protocol";
	}
	
	@Transient
	public static String getPortCaption() {
		return "Port";
	}
	

}
