package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;

@Entity
@Table(name = "CRAMER_CIRCUIT_DETAILS")
public class CramerCircuitDetails implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String supplierReference;
	private String leasedStatus;
	private String rootCircuitStatus;
	private CircuitDetailsIdentifier detailsIdentifier;

	public CramerCircuitDetails() {
		// TODO Auto-generated constructor stub
	}

	@EmbeddedId
	public CircuitDetailsIdentifier getDetailsIdentifier() {
		return detailsIdentifier;
	}

	public void setDetailsIdentifier(CircuitDetailsIdentifier detailsIdentifier) {
		this.detailsIdentifier = detailsIdentifier;
	}

	@Column(name = "SUPPLIER_REFERENCE")
	public String getSupplierReference() {
		return supplierReference;
	}

	public void setSupplierReference(String supplierReference) {
		this.supplierReference = supplierReference;
	}

	@Column(name = "LEASED_STATUS")
	public String getLeasedStatus() {
		return leasedStatus;
	}

	public void setLeasedStatus(String leasedStatus) {
		this.leasedStatus = leasedStatus;
	}

	@Column(name = "ROOT_CIRCUIT_STATUS")
	public String getRootCircuitStatus() {
		return rootCircuitStatus;
	}

	public void setRootCircuitStatus(String rootCircuitStatus) {
		this.rootCircuitStatus = rootCircuitStatus;
	}

	public enum CircuitTechnology {
		GSM(0), UMTS(1);

		int i;

		private CircuitTechnology(int i) {
			this.i = i;
		}

		public CircuitTechnology valueOf(int i) {
			if (i == 0) {
				return GSM;
			} else {
				return UMTS;
			}
		}
	}

	public enum RouteSpec {
		MAIN(0), SPARE(1);

		int i;

		private RouteSpec(int i) {
			this.i = i;
		}

		public RouteSpec valueOf(int i) {
			if (i == 0) {
				return MAIN;
			} else {
				return SPARE;
			}
		}
	}
}