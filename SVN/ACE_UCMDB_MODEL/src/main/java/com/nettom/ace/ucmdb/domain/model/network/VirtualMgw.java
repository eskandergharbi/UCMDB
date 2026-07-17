package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.Followed;

@Entity
@Table(name = "VIRTUALMGW")
public class VirtualMgw extends Followed{

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private String mgw;
	private String value;
	
	public VirtualMgw(){
		
	}
	
	@Id
	@Column(name = "virtualMgwId", nullable = false)
	public String getId() {
		return this.id;
	}	

	@Column(name = "MGWID", nullable = false)
	@XmlIDREF
	public String getMgw() {
		return mgw;
	}

	public void setMgw(String mgw) {
		this.mgw = mgw;
	}

	@Column(name = "value")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
}

