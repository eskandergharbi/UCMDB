package com.nettom.ace.ucmdb.domain.model.network.service;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;

@Entity(name = "CsServiceForNetwork")
public class CsServiceForNetwork extends ServiceForNetwork implements NptObject<CsServiceForNetwork> {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String id;
	private String name;
	private String network;
	private String service;
	
	// Constructors
	
	/** Default Constructor */
	public CsServiceForNetwork() {
		super();
	}
	
	// Property accessors
	@Id
	@Column(name = "Service4NetworkID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name")
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "CsServiceID")
	@XmlIDREF
	public String getService() {
		return service;
	}
	
	public void setService(String service) {
		this.service = service;
	}
	
	@Transient
	@JoinColumn(name = "NETWORK_ID")
	@XmlIDREF
	public String getNetwork() {
		return network;
	}
	
	@Transient
	public void setNetwork(String network) {
		this.network = network;
	}
	
	@Override
	@Transient
	@XmlTransient
	public CsServiceForNetwork getNptView() {
		return this;
	}
	
	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {		
		return getId();
	}
	
	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}
	
	@Override
	public String toString() {
		return getName();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}
}