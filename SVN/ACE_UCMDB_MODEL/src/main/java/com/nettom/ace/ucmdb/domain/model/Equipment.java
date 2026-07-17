package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.TransmissionLinkType;

/**
 * Equipment entity. @author radhami
 */
@Entity
@Table(name = "EQUIPMENTTYPE")
public class Equipment extends NepObject implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	// Fields

	private static final Log log = LogFactory.getLog(Equipment.class);
	private TransmissionLinkType transmissionLinkType;
	private boolean isConfigured;
	private String capacity;

	/** minimal constructor */
	public Equipment(String devidx) {
		this.id = devidx;
	}

	public Equipment() {
	}

	@Id
	@Column(name = "DEVIDX", unique = true, nullable = false, length = 32)
	public String getDevidx() {
		return this.id;
	}

	public void setDevidx(String devidx) {
		this.id = devidx;
	}

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@PrimaryKeyJoinColumn
	public TransmissionLinkType getTransmissionLinkType() {
		return transmissionLinkType;
	}

	public void setTransmissionLinkType(TransmissionLinkType transmissionLinkType) {
		this.transmissionLinkType = transmissionLinkType;
	}

	@Column(name = "isconfigured", nullable = true)
	public boolean getIsConfigured() {
		return isConfigured;
	}

	public void setIsConfigured(boolean isConfigured) {
		this.isConfigured = isConfigured;
	}
	
	@Column(name = "CAPACITY", length = 24)
	public String getCapacity() {
		return this.capacity;
	}

	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
}
