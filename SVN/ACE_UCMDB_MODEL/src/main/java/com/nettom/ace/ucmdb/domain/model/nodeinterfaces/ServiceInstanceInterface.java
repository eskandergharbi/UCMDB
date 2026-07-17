package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.Encapsulation;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ServiceInstanceType;

@Entity
@Table(name = "SERVICEINSTANCEINTERFACE")
public class ServiceInstanceInterface extends Followed {

	private static final long serialVersionUID = 1L;

	private String nodeInterfaceId;// mandatory
	private Integer serviceInstanceId;// mandatory
	private ServiceInstanceType serviceInstanceType;// mandatory
	private String bridgeDomain;
	private Encapsulation encapsulation;// mandatory
	private String vid;
	protected InterfaceState state = InterfaceState.UP;
	private String rewrite;

	public ServiceInstanceInterface() {

	}

	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "nodeinterfaceId")
	public String getNodeInterfaceId() {
		return nodeInterfaceId;
	}

	public void setNodeInterfaceId(String nodeInterfaceId) {
		this.nodeInterfaceId = nodeInterfaceId;
	}

	@Column(name = "serviceInstanceType")
	public ServiceInstanceType getServiceInstanceType() {
		return serviceInstanceType;
	}

	public void setServiceInstanceType(ServiceInstanceType serviceInstanceType) {
		this.serviceInstanceType = serviceInstanceType;
	}

	@Column(name = "serviceInstanceId")
	public Integer getServiceInstanceId() {
		return serviceInstanceId;
	}

	public void setServiceInstanceId(Integer serviceInstanceId) {
		this.serviceInstanceId = serviceInstanceId;
	}

	@Column(name = "encapsulation")
	public Encapsulation getEncapsulation() {
		return encapsulation;
	}

	public void setEncapsulation(Encapsulation encapsulation) {
		this.encapsulation = encapsulation;
	}

	@Column(name = "vid")
	public String getVid() {
		return vid;
	}

	public void setVid(String vid) {
		this.vid = vid;
	}

	@Column(name = "bridgeDomain")
	public String getBridgeDomain() {
		return bridgeDomain;
	}

	public void setBridgeDomain(String bridgeDomain) {
		this.bridgeDomain = bridgeDomain;
	}

	@Column(name = "rewrite")
	public String getRewrite() {
		return rewrite;
	}

	public void setRewrite(String rewrite) {
		this.rewrite = rewrite;
	}

	@Column(name = "state")
	public InterfaceState getState() {
		return state;
	}

	public void setState(InterfaceState state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return "service-instance " + serviceInstanceId;
	}
}