package com.nettom.ace.ucmdb.domain.model.view.network.qos.cir;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "QOS_CIR_VIEW")
public class InvQosCir extends NepObject {

	private static final long serialVersionUID = 1L;

	private Integer cir;
	private Integer pir;
	private String qosProfile;
	private String peer;
	private String versionId;
	private String parentVpnId;
	private String routerVpnInstanceID;

	public InvQosCir() {
		super();
	}

	public InvQosCir(String parentVpnId, String routerVpnInstanceID) {
		this.parentVpnId = parentVpnId;
		this.routerVpnInstanceID = routerVpnInstanceID;
	}

	@Id
	@Column(name = "id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "Cir")
	public Integer getCir() {
		return cir;
	}

	public void setCir(Integer cir) {
		this.cir = cir;
	}

	@Column(name = "Pir")
	public Integer getPir() {
		return pir;
	}

	public void setPir(Integer pir) {
		this.pir = pir;
	}

	@Column(name = "QosProfile")
	public String getQosProfile() {
		return qosProfile;
	}

	public void setQosProfile(String qosProfile) {
		this.qosProfile = qosProfile;
	}

	@Column(name = "Peer")
	public String getPeer() {
		return peer;
	}

	public void setPeer(String peer) {
		this.peer = peer;
	}

	@Column(name = "PARENTVPNID")
	public String getParentVpnId() {
		return parentVpnId;
	}

	public void setParentVpnId(String parentVpnId) {
		this.parentVpnId = parentVpnId;
	}

	@Column(name = " RouterVpnInstanceID")
	public String getRouterVpnInstanceID() {
		return routerVpnInstanceID;
	}

	public void setRouterVpnInstanceID(String routerVpnInstanceID) {
		this.routerVpnInstanceID = routerVpnInstanceID;
	}

	@Column(name = " VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

}
